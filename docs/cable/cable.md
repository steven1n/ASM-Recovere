# Cable 模块 — 全项目第二基础设施深度精读

> 精读来源：cable全部核心文件（MasterPort/SlavePort/Connection/PortsContainer/
> InfinitySlavePorts/SignalKind/CableKind等）+ cable/serializer（ConnectionHandler
> Client/Server/Common）。被41个包依赖，是设备互联的核心基础设施。

---

## 1. 信号/电缆颜色编码——类型安全的连接规则

```kotlin
enum class CableKind { White, Gray, Black }
enum class SignalKind {
    White -> cables = {White, Black}   // 白信号可走白线或黑线
    Gray  -> cables = {Gray, Black}    // 灰信号可走灰线或黑线
    // (通过Companion.init()用反射事后赋值——第三处枚举前向引用workaround，
    //  与enums模块GunLaunchItemPhase/MissileLaunchItemPhase手法一致)
}
```
黑色电缆是"万能线"，同时承载两种信号。`CableConnectableInfo(connectableSignals)`让
每个设备声明自己支持哪些信号，是连接时的类型安全校验依据。

## 2. Master/Slave 端口连接协议

**建立连接**（`MasterPort.tryConnectTo`）：
```
for slaveType in slaveTypes:
    沿物理电缆网络(getNearCable)做flatMap图搜索
    过滤: 接受连接(accept=true) && 空闲(!hasConnection) && 类型匹配
    找到第一个满足条件的 → new Connection(this, slave, signalKind)
```
**这是真实的图搜索，不是配置绑定**——沿电缆网络实际寻路找到匹配的空闲对端。

**连接有效性校验**（`Connection.isValid`）：
```
if 任一方TileEntity已移除: 无效
if 任一方不再accept: 无效
if 实际方块位置与记录不符: 无效
if 沿当前电缆网络重新搜索找不到对方: 无效  ← 物理断线检测
```
**电缆被物理拆除后，连接在下次校验时自动失效**——不靠事件通知，而是每次校验都
重新走一遍图搜索确认连通性，保守但正确（能应对拓扑在两次校验间反复变化的情况）。

## 3. InfinitySlavePorts — 按需增长的"无限插座排"

```kotlin
class InfinitySlavePorts<Master,Slave>(me) : Sequence<SlavePort<Master,Slave>> {
    // 自定义iterator逻辑：
    // 列表为空 → 创建首个空闲端口
    // 最后一个端口未连接 → 复用（还有空位）
    // 最后一个已占用 → 追加新的空闲端口
}
```
这是CD中 `surfaceRadarPorts: InfinitySlavePorts<TileUYK44SurfaceRadar,TileUYK43_CD>`
"可接无限个对海雷达"的实现原理——端口列表像自动扩容插座排，永远保持"最后一个是空的"，
用完自动长出新位置。干净的懒加载式无限容器设计。

## 4.【图遍历】PortsContainer.Walker — 电缆网络BFS（协程实现）

```kotlin
private class Walker(container: PortsContainer) {
    willWalk: MutableList<ICableUpdateTile>    // 待访问队列
    lookedSet: MutableSet<ICableUpdateTile>    // 已访问去重集合

    fun addOthers(container) {
        // 把container上所有Master/Slave/InfinitySlave端口连接的对端设备
        // 全部加入待访问队列(去重)
    }
    fun walk(): Iterator<ICableUpdateTile> {
        // sequence{yield}协程实现的BFS迭代器（第三处Kotlin协程证据，
        // 与vector/Vec3IRange.iterator、missile发射tick逻辑并列）
    }
}
```
电缆网络的广度优先遍历——从一个设备出发，沿所有连接端口访问网络内互联的全部设备。
**这很可能是"整个供电网络统一断电/通电""数据链网络统一广播"的实现基础**，
呼应此前发现的`PowerCategory`电力系统——供电范围判定大概率靠这个BFS实现。

## 5.【解谜】doSomethingPhase 之前的疑点已解开

CD笔记里"名字可疑不知道是什么"的`doSomethingPhase()`现在完全清楚——它是
**`ICableUpdateTile`接口的标准生命周期方法**，在电缆网络更新周期中按固定顺序调用：

```
每次电缆更新周期（仅当needUpdate=true才触发，非每tick强制执行，性能优化）：
1. doResetPhase()     — 校验所有连接，断开失效的
2. doConnectPhase()   — 尝试建立新连接
3. doSomethingPhase() — 【设备自己的业务逻辑钩子】，比如实际电力分配/信号传递
4. sendPackets()      — 同步连接状态给客户端(GZIP压缩)
```
`doSomethingPhase`**不是占位符或调试残留**，而是每个实现`ICableUpdateTile`的设备
"这个更新周期要做什么"的钩子方法——生命周期第三阶段，留给具体设备实现自己的行为。

## 6. 网络同步协议：GZIP压缩 + 200字节分片传输

`ConnectionHandlerServer.sendPackets`把所有设备端口状态序列化，**GZIP压缩后按
200字节切片**打包成`CableConnectionDataPacketMessage`，经`PacketHandlerASM`广播。
`ConnectionHandlerClient`按包ID重组分片、解压、按tag(-1=新tile起始/-2=结束)重放，
对每个tile按类名+坐标校验、再委托给`PortsContainer.doIo`还原每个端口状态。

**分片设计（200字节/片）是应对Minecraft/Forge包大小限制的专业优化**——电缆网络
状态可能很庞大（全服所有连接），压缩+分片避免单个超大数据包和网络拥塞。

**性能优化**：`needUpdate`标记控制，只在有变化时才跑完整的
reset→connect→doSomething→send流程，不是无条件每tick跑。

## 7. Master/Slave 具体反编译问题记录

`MasterPort.$$setData`（客户端接收网络数据、重建连接用的方法）**Vineflower完全
反编译失败**（"Couldn't be decompiled"），但字节码注释里保留了完整逻辑：
按坐标查找TileEntity → 遍历slaveTypes判断类型是否匹配 → 通过slavePortGetter
取得对应SlavePort → 建立Connection。逻辑可从字节码注释还原，只是没有.kt源码形式。

## 8. 完成度与设计质量总结

| 维度 | 评价 |
|---|---|
| Master/Slave连接协议 | ✅ 完整，真实图搜索+物理断线检测 |
| 信号类型安全 | ✅ 完整的颜色编码规则 |
| 无限端口(InfinitySlavePorts) | ✅ 巧妙的懒加载无限容器 |
| 网络BFS遍历 | ✅ 完整实现（协程），支持网络范围操作 |
| 网络同步协议 | ✅ 专业级（压缩+分片+按需更新） |
| 反编译完整度 | ⚠️ MasterPort.$$setData 完全失败，需查字节码 |

**结论**：cable模块是一套完整、设计良好的分布式设备互联系统，包含类型安全的
连接协议、物理拓扑感知的有效性校验、支持无限连接的容器设计、图遍历能力、
以及专业级的网络同步协议。是继拦截解算之后，第三个体现原作者扎实工程能力的系统
（前两个：CD拦截算法、LaunchingItem统一状态机抽象）。

## 9. 待办
- [x] 从字节码补全 `MasterPort.$$setData` 的Kotlin语义（见第10节；重写工程的
  客户端恢复入口仍待B层消息接入）
- [ ] 确认 `doSomethingPhase` 在各设备的具体实现（尤其machineI/uyk43和machineO
  各类，看电力/信号具体怎么传递）
- [ ] 探索 PortsContainer.Walker 的BFS在何处被实际调用（PowerCategory电力系统
  的连接可能性）
---

## 10. 【抢救】`MasterPort.$$setData` 完整还原 + 与重写版逐条比对

> 本节由 `decompile-rescuer` 于 2026-07-25 产出，**结清第 9 节待办第 1 条**。
> 第 7 节当年只从字节码注释读出了大致流程；本节用三条互证路径把它读到指令级，
> 并据此复查已经重写完（CableTest 6 项 + CableWireFormatTest 8 项全绿）的
> `Aegis-System-Mod/src/main/kotlin/mil/usn/asm/cable/Ports.kt`。
>
> **⚠️ 结论提前说：重写版查出 3 处真实缺陷（D3/D4/D5）+ 1 处放大缺陷（D6）+
> 1 处整体缺失（D1）。三处真实缺陷全部落在 `Ports.kt`，且现有测试全绿——
> 因为测试把错误行为当成了正确行为。**
>
> **2026-08-29修复状态**：D3-D6已在重写工程`Ports.kt`修复，并把
> `Connection`恢复为持有两端port的双向生命周期对象；`CableTest`从6项增至
> 11项且全绿。D1（客户端全量清空+按坐标恢复）仍待
> `CableConnectionDataPacketMessage`落地时一起实现。下文D3-D6保留为问题发现记录。

### 10.0 三条路径的一致性（HIGH）

| 路径 | 命令 / 位置 | 结果 |
|---|---|---|
| ① Vineflower | `decompile_clean/asm/cable/MasterPort.kt:83` | 方法体**彻底失败**（`KFunction.lambda$parse$9` NPE），仅留 100 行字节码注释（十六进制偏移 `00`–`ee`） |
| ② CFR | `java -jar tool/cfr.jar .../MasterPort.class` | **完全成功**，产出可读 Java（`if (toY > 0) {...}`），调用点保留为 `CallSite_ASM.m(...)` 未内联 |
| ③ javap | `javap -v -p com...MasterPort` + 手工解析 `BootstrapMethods` 表把 `invokedynamic` 还原成 `[flag, 目标类, 描述符, 方法名]` | **完全成功**，十进制偏移 `0`–`238` |

**三者逐指令一致，无冲突。** 偏移对应关系：注释里的十六进制 = javap 十进制
（`ee`₁₆ = 238₁₀、`ed`₁₆ = 237₁₀、`b0`₁₆ = 176₁₀ …）。
本节以下所有偏移**统一用 javap 的十进制**，括号内给注释里的十六进制。

额外收获：javap 的 `LocalVariableTable` 保留了**原作者写的局部变量名**——
`tile` / `castedTile` / `slavePort` / `$this$to`，以及内联标记
`$i$f$firstOrNull`、`$i$a$-run-MasterPort$$$setData$1`。
这说明原方法体确实用了 `let/run` + `firstOrNull`，还原出的伪代码结构可信。

### 10.1 两个 lambda 谓词的定论（HIGH，javap 直接给出方法名）

反编译源码 `MasterPort$$$setData$1$slavePort$1.kt` / `$2.kt` 里名字被标了 FIXME。
**用合成类的 `BootstrapMethods` 表定论，不是推测**：

```
$ javap -v -p com...MasterPort$$\$setData$1$slavePort$1 | awk '/BootstrapMethods:/,0'
  3: ... CallSite_ASM.m
    Method arguments:
      #19 0
      #38 com/gitlab/minecraft_defense_force/asm/cable/SlavePort
      #72 ()Z
      #74 getAccept                       ← 目标方法名
```

```
$ javap -v -p com...MasterPort$$\$setData$1$slavePort$2 | awk '/BootstrapMethods:/,0'
  3: ...
      #38 com/gitlab/minecraft_defense_force/asm/cable/SlavePort
      #72 ()Z
      #74 getHasConnection                ← 目标方法名
```

`$2` 的 `invoke` 体里还有显式取反（`ifne 21 / iconst_1 / goto 22 / 21: iconst_0`）：

```
  public final boolean invoke(SlavePort<Master, Slave>);
     0: aload_1
     1: ldc  "it"
     3: invokedynamic  => Intrinsics.checkParameterIsNotNull   ← 编译器插入，非业务逻辑
     8: aload_1
     9: invokedynamic  => SlavePort.getHasConnection()Z
    14: ifne  21
    17: iconst_1
    18: goto  22
    21: iconst_0
    22: ireturn
```

⇒ **`slavePort$1 = { it.accept }`，`slavePort$2 = { !it.hasConnection }`。**

**这回答了"恢复路径是否故意跳过 slave 侧检查"的问题：没有跳过。**
这两个谓词与 `tryConnectTo` 最后两个 filter（`remote$3`/`remote$4`）**完全一致**。
两条路径唯一的区别是候选来源：`tryConnectTo` 沿电缆网络图搜索，
`$$setData` 直接按服务端给的坐标查 TileEntity（见 D8）。

### 10.2 还原后的 Kotlin 伪代码（HIGH）

```kotlin
fun `$$setData`(accept: Boolean, toX: Int, toY: Int, toZ: Int) {
    this.accept = accept                       // ← 走 setter，有副作用（见 10.4）
    if (toY <= 0) return                       // ← 哨兵：无对端

    val self = this                            // 内联 run/let 的产物
    val tile = self.me.worldObj                        // func_145831_w
        .getTileEntity(toX, toY, toZ) ?: return        // func_147438_o；查不到静默返回
    val castedTile = (self.slaveTypes.firstOrNull { it.isInstance(tile) }
        ?.cast(tile) as? TileEntity) ?: return         // 类型不匹配静默返回，不抛不记日志
    val slavePort = self.slavePortGetter(castedTile)   // Sequence<SlavePort<M,S>>
        .filter { it.accept }                          // slavePort$1
        .filter { !it.hasConnection }                  // slavePort$2
        .firstOrNull() ?: return                       // 无空闲匹配端口 → 静默返回
    Connection(self, slavePort, self.signalKind)       // 返回值被 pop 掉：构造器有副作用
}
```

### 10.3 逐段字节码对照

| 伪代码段 | javap 偏移（注释十六进制） | 关键指令 / 还原后的调用目标 |
|---|---|---|
| `this.accept = accept` | 0–2（`00`–`02`） | `invokedynamic → MasterPort.setAccept(Z)V`。**走 setter 不是 putfield** |
| `if (toY <= 0) return` | 7–8（`07`–`08`） | `iload_3; ifle 238` → 238（`ee`）就是 `return` |
| `val self = this`（内联脚手架） | 11–28（`0b`–`1c`） | `astore 5` / `checkcast MasterPort` / `astore 8`；6/7/9 号槽是 `$i$…` 内联深度常量，无语义 |
| `me.worldObj.getTileEntity(toX,toY,toZ)` | 30–44（`1e`–`2c`） | `getfield me` → `TileEntity.func_145831_w()` → `World.func_147438_o(III)` |
| `?: return`（tile 为 null） | 49–57（`31`–`39`） | `dup; ifnull 56; goto 60` / `56: pop; goto 237` |
| `slaveTypes.firstOrNull { it.isInstance(tile) }` | 62–130（`3e`–`82`） | `Iterable.iterator/hasNext/next` + `Class.isInstance`；**回边 `122: ifeq 84`，出口 `91: ifeq 130 → aconst_null`** |
| `?.cast(tile) as? TileEntity ?: return` | 131–156（`83`–`9c`） | `Class.cast` → `checkcast TileEntity`；两处 `ifnull 155` 都 `pop; goto 237` |
| `slavePortGetter(castedTile)` | 161–173（`a1`–`ad`） | `getfield slavePortGetter` → `Function1.invoke` → `checkcast Sequence` |
| `.filter { it.accept }` | 176–182（`b0`–`b6`） | `getstatic slavePort$1.INSTANCE` → `SequencesKt.filter` |
| `.filter { !it.hasConnection }` | 187–193（`bb`–`c1`） | `getstatic slavePort$2.INSTANCE` → `SequencesKt.filter` |
| `.firstOrNull() ?: return` | 198–214（`c6`–`d6`） | `SequencesKt.firstOrNull` → `checkcast SlavePort`；`207: ifnull 213 → pop; goto 237` |
| `Connection(self, slavePort, signalKind)` | 219–235（`db`–`eb`） | `new Connection; invokespecial <init>(MasterPort,SlavePort,SignalKind)V; **pop**` |
| 出口 | 236 / 237–238（`ec` / `ed`–`ee`） | 成功 `return` / `nop; return`（所有 `?: return` 汇聚点） |

**循环边界已验（契约 2.1）**：62–130 是标准 `firstOrNull` 内联，
`hasNext` 为假 → 130 压 `aconst_null`；`isInstance` 为假 → `ifeq 84` 回到 `hasNext`。
**方向和退出条件都正确，无 resugar 缺陷。**
顺带把 `tryConnectTo` 的循环也验了（偏移 30–36 `hasNext/ifeq 152`，回边 `149: goto 30`）：
**同样正确。**

### 10.4 `$$setData` 在原 mod 里的真实语境（这是理解一切差异的前提）

调用者只有一处：`serializer/ConnectionHandlerClient.PacketReader.doIo`。
**这是纯客户端的网络反序列化路径**，不是存档恢复路径（存档侧没有调用点）。

服务端写（`ConnectionHandlerServer.PacketSender.doIo`）：

| tag | 条件 | 载荷 | 客户端调用 |
|---|---|---|---|
| `1` | `accept && otherPeer != null` | `x,y,z` | `$$setData(true, x, y, z)` |
| `2` | `accept && otherPeer == null` | — | `$$setData(true, 0, -1, 0)` |
| `3` | `!accept` | — | `$$setData(false, 0, -1, 0)` |

**⭐ 关键：客户端在重放整个包之前会先把所有连接清空。**
`ConnectionHandlerClient.doReceive` 开头：

```kotlin
_nullSetReset.set(true)                                   // ThreadLocal 开关
cableTickUpdateList.values.forEach { it.portContainer.doResetPhase() }
_nullSetReset.remove()
```

而 `MasterPort.checkValid`（javap 偏移 0–25）在 `nullSetReset()` 为真时
**无条件 `connection?.disconnect()`**，跳过所有有效性判断。
`SlavePort.checkValid` 同理。

⇒ **`$$setData` 是"全量重建"，不是增量更新。** 所以它不需要先断旧连接；
`!hasConnection` 谓词的作用是**同一次重放内防止两个 master 抢同一个 slave 端口**，
不是幂等保护。这也解释了 tag=2 为什么只置 `accept=true` 就返回：该断的已经断完了。

### 10.5 与重写版 `Ports.kt` 的逐条比对 ⭐

> 重写版：`/Users/akiyama/IdeaProjects/Aegis-System-Mod/src/main/kotlin/mil/usn/asm/cable/Ports.kt`
> 相关测试：`src/test/kotlin/mil/usn/asm/cable/CableTest.kt`

#### D1 — 恢复路径整体缺失（**不是缺陷，是明确缺口**）

- **原 mod**：`MasterPort.$$setData(accept,x,y,z)` + `SlavePort.$$setData(accept)`
  + `PortsContainer.doIo/doResetPhase/doConnectPhase` + `IConnectionIO` 三重分派。
- **重写版**：`Ports.kt` 无任何 `setData` 等价物；`PortsContainer.kt` 只有
  `registerMaster/registerSlave/registerInfinitySlaves/allPorts/walk`，
  **没有 doIo / doResetPhase / doConnectPhase**；`CableWireFormat.kt` 只做
  GZIP + 200 字节分片，注释里明确写了 per-tile 端口状态还原
  "deliberately out of scope"。
- **是否缺陷**：不是。是有意留的接缝，且注释诚实。
- **影响面**：客户端看不到连接状态（GUI/渲染/`ItemDebugConnections` 都依赖它）；
  写这条路径时必须同时补上 `doResetPhase` 的"全量清空"语义（10.4），
  否则会写成增量更新 —— 那是与原 mod 语义完全不同的东西。

#### D2 — `toY <= 0` 哨兵：重写版没有这个约定（**不是缺陷，但有一个真陷阱**）

- **原 mod**：偏移 7–8 `iload_3; ifle 238`。**注意是 `<= 0` 不是 `== -1`。**
  写端只会发 `-1`，所以 `<= 0` 里的 `== 0` 分支在实际协议下永远不会被 tag 2/3 触发；
  但 tag 1 会把**真实的 y 坐标**传进来 —— 于是
  **一个真正位于 y=0 的对端设备会被静默当作"无连接"丢弃**。
  1.7.10 里 y=0 是基岩层，实践中几乎不可能放设备，所以这是一个**真实存在但打不到的角**。
- **重写版**：用 `Connection?` / `SlavePort.masterPos: Vec3I?` 表达"无连接"，
  **不用魔法值**。这在设计上严格优于原版。
- **是否缺陷**：不是。
- **影响面**：写 D1 那条路径时，**解码端必须在读出 `(0,-1,0)` 后映射到
  `null`，不能构造 `Vec3I(0,-1,0)`**。另外若照抄成 `y == -1` 判断，
  就与原版在 y=0 这个角上不一致（虽然打不到）—— 建议照抄 `y <= 0` 并加注释。

#### D3 — `tryConnectTo` 返回值语义被反转（**真实缺陷**）

- **原 mod**（javap `tryConnectTo`，偏移 0–19，**已核实，不是反编译产物**）：
  ```
   1: invokedynamic => MasterPort.getHasConnection()Z
   6: ifeq 11
   9: iconst_1        ← 已有连接 → 返回 true
  10: ireturn
  12: getfield accept
  15: ifne 20
  18: iconst_1        ← 不接受连接 → 返回 true
  19: ireturn
  ...
 147: iconst_1        ← 新建连接成功 → true
 152: iconst_0        ← 遍历完 slaveTypes 都没找到 → false
  ```
  ⇒ 语义是 **"false 只意味着『我想连但连不上』"**。
  "已连上"和"我不想连"都算 `true`（= 无需再处理）。
- **重写版** `Ports.kt:63`：
  ```kotlin
  if (!accept || hasConnection) return false
  ```
  ⇒ **这两种情况返回 `false`，与原版正好相反。**
- **是否缺陷**：**是。真实语义反转。**
- **为什么测试没抓到**：`CableTest.kt:65` 这条断言
  ```kotlin
  assertFalse(master.tryConnectTo(sequenceOf(b.pos to slave)), "重复连接应返回 false")
  ```
  **把反了的行为写成了期望值**。测试名叫"已连接后再次 tryConnectTo 是空操作"——
  "空操作"是对的（确实没建新连接），但返回值断反了。
- **影响面**：当前唯一调用者是 `PortsContainer.doConnectPhase`，原版**丢弃返回值**
  （javap `doConnectPhase` 只是循环调 `tryConnectTo`），所以**目前无实际后果**。
  但一旦有人拿它写"整网是否全部连通"之类的聚合判断（比如
  `allPorts.all { it.tryConnectTo(...) }` 用来决定是否继续 retry / 是否报警），
  极性就是错的，且会**表现为"设备明明不该连也一直报连接失败"**。
  → **建议改正并同步修测试断言。**

#### D4 — `disconnect()` 只清自己那一侧（**真实缺陷，最严重的一条**）

- **原 mod**（javap `Connection.disconnect`，偏移 0–26）：
  ```
   1: getfield from   →  8: invokedynamic => MasterPort.setConnection(null)
  14: getfield to     → 21: invokedynamic => SlavePort.setConnection(null)
  ```
  **`disconnect()` 挂在 `Connection` 上，一次调用清两端。**
  两侧 port 各自的 `checkValid` / `setAccept(false)` 都是调 `connection.disconnect()`，
  所以**在原 mod 里根本不存在只断一侧的可能**。
- **重写版**：`disconnect()` 被拆到了两个类上，各自只清自己：
  ```kotlin
  // MasterPort
  fun disconnect() { connection = null }          // Ports.kt:73-75
  // SlavePort
  fun disconnect() { masterPos = null }           // Ports.kt:96-98
  ```
  **没有任何代码同时调用两者。** `Connection` 是纯数据类，无 `disconnect`。
- **是否缺陷**：**是，且后果是不可逆的资源泄漏。**
  只调 `master.disconnect()` → slave 的 `masterPos` 仍非空 → `slave.hasConnection == true`
  永远为真 → 而 `tryConnectTo` 的候选过滤是 `if (!slave.accept || slave.hasConnection) continue`
  （`Ports.kt:65`）⇒ **这个 slave 端口从此永久不可用，任何 master 都连不上它。**
  对 `InfinitySlavePorts` 更糟：占用的槽不会释放，端口列表只会单向增长。
- **为什么测试没抓到**：`CableTest.kt:67` 那条测试**名叫**
  `` `disconnect 真正清除两侧连接` ``，但它自己手工调了两次：
  ```kotlin
  master.disconnect()
  slave.disconnect()          // ← 测试替 API 补上了 API 该做的事
  assertFalse(master.hasConnection); assertFalse(slave.hasConnection)
  ```
  **测试名断言的性质（"真正清除两侧"）恰恰是被测代码不具备的性质。**
  这是本次抢救价值最高的一条发现。
- **影响面**：一切断线场景 —— 设备被拆、电缆被剪、`accept` 关闭、客户端同步重放。
  只要有一处只调了一侧，那个 slave 端口就废了。**建议改为把 `disconnect` 收回到
  `Connection` 上（或让 `MasterPort.disconnect()` 通过 `connection` 反查并清 slave 侧），
  并把测试改成只调一次。**

#### D5 — `accept = false` 不再自动断开连接（**真实缺陷**）

- **原 mod**（javap，`MasterPort.setAccept` 与 `SlavePort.setAccept` **字节码完全同构**）：
  ```
   2: putfield accept
   5: iload_1
   6: ifne 26                                  ← value 为 true 就什么都不做
  10: getfield connection
  14: ifnull 25
  17: invokedynamic => Connection.disconnect()  ← value 为 false 则断开
  ```
- **重写版**：`Ports.kt:48` 与 `Ports.kt:88` 都是
  ```kotlin
  var accept: Boolean = true      // 普通字段，无 setter 副作用
  ```
- **是否缺陷**：**是。**
- **影响面**：这正是原 mod 里 **tag=3（`accept=false`）拆掉客户端连接的唯一机制**
  （见 10.4 表格）。也是设备下线/断电时释放对端端口的机制。
  重写版里把 `accept` 置 false 后连接依旧存活，且因为 D6 连
  `isValid` 也查不出来 ⇒ **连接会永久保留在一个"不接受连接"的端口上。**
  → 建议实现为带副作用的 setter，或提供显式 `setAccept()` 并禁掉裸字段写。

#### D6 — `Connection.isValid` 丢了两侧的 `accept` 检查（**放大 D5 的缺陷**）

- **原 mod**（`Connection.isValid`，反编译源码 `Connection.kt:21-47`，
  置信度 **HIGH** —— 见本节末主控复验）：
  ```
  from.me.isInvalid  → false
  to.me.isInvalid    → false
  !from.accept       → false          ← ①
  !to.accept         → false          ← ②
  实际方块位置与持有引用不符 → false
  沿当前电缆网络重搜找不到对方 → false
  ```
- **重写版** `Ports.kt:24-29`：只检查两端 tile 存在、未被移除、`reachable(...)`。
  **①② 两条缺失。**
- **是否缺陷**：**是**，且与 D5 复合：`accept=false` 既不触发断开（D5）、
  也不会在下一个 reset 阶段被判定失效（D6）⇒ 幽灵连接可以无限期存活。
- **影响面**：同 D5。两条一起修才有意义。

> **主控复验（2026-07-25）：D6 由 MEDIUM 升为 HIGH，①② 两条确证存在。**
> agent 诚实标注了"未对 `isValid` 单独跑 javap"，主控补跑了。
>
> `javap -p -c com...cable.Connection` 的 `isValid()`，两条 accept 检查在偏移 38–65：
> ```
> 38: getfield from:…/MasterPort; 42: invokedynamic #5 …(MasterPort)Z; 47: ifne 52; 50: iconst_0; 51: ireturn   ← ①
> 52: getfield to:…/SlavePort;    56: invokedynamic #6 …(SlavePort)Z;  61: ifne 66; 64: iconst_0; 65: ireturn   ← ②
> ```
> 两个 `invokedynamic` 的目标由 `javap -v` 的 `BootstrapMethods` 表定名：
> ```
> #5: … args=[0, com/…/cable/MasterPort, ()Z, getAccept]
> #6: … args=[0, com/…/cable/SlavePort,  ()Z, getAccept]
> ```
> `ifne` 跳过 `return false` ⇒ 语义是"`accept` 为假则连接无效"，与 agent 的
> 反编译读法一致。**顺带确证前两条**：`#3 = TileEntity.func_145837_r`
> （= `isInvalid()`），偏移 0–37 即两侧 tile 失效检查。

> **主控复验（2026-07-25）：D4 亦独立确证 HIGH。**
> `Connection.disconnect()` 全长 27 字节，两次 `setConnection(null)`：
> ```
>  1: getfield from:…/MasterPort;  4: aconst_null;  8: invokedynamic #0 …(MasterPort;Connection)V
> 13: getfield to:…/SlavePort;    17: aconst_null; 21: invokedynamic #1 …(SlavePort;Connection)V
> 26: return
> ```
> BSM 表：`#0 = MasterPort.setConnection`、`#1 = SlavePort.setConnection`。
> **结构上不存在"只清一侧"的可能**——重写版把它拆成两个各清自己的方法，
> 是语义损失，agent 判定正确。
>
> **D3 无需补验**：反编译源码 `MasterPort.kt:223-227` 本身就明写
> `if (hasConnection) return true` / `else if (!accept) return true`，
> 与 agent 的 javap 偏移 6–19 两处 `iconst_1; ireturn` 互为独立印证。

#### D7 — 类型不匹配的失败处理：**一致**（无差异，但有一条要记下来）

- **原 mod**：`slaveTypes.firstOrNull { it.isInstance(tile) }` 找不到 →
  偏移 155 `pop; goto 237` → **静默返回，不抛异常、不记日志**。
  `slavePortGetter` 返回的序列过滤后为空 → 偏移 213 同样静默返回。
- **重写版**：`tryConnectTo` 的 `continue` / `return false` 同样静默。
- **是否缺陷**：不是，行为一致。
- **记下来的原因**：写 D1 那条路径时**不要"顺手加个 Logger.warn"** ——
  原 mod 在客户端每个同步包都会跑这条路径，正常情况下类型不匹配会大量出现
  （同一个 tile 上不同信号种类的端口），加日志会刷屏。

#### D8 — 恢复路径**不重新验证电缆连通性**（设计约束，写 D1 前必须知道）

- **原 mod**：`$$setData` 直接 `World.getTileEntity(toX,toY,toZ)`（偏移 44），
  **完全不走 `KotlinUtil.getNearCable` 图搜索**。客户端无条件信任服务端给的坐标。
  对比 `tryConnectTo`（偏移 53–86）是 `getNearCable → flatMap → flatMap`。
- **重写版**：`tryConnectTo(reachableSlaves: Sequence<Pair<Vec3I, SlavePort>>)`
  **强制要求调用方先做可达性搜索**。
- **是否缺陷**：不是。
- **影响面**：**恢复路径不能复用 `tryConnectTo`。** 客户端未必有完整的电缆网络
  拓扑（`CableNetwork` 是服务端 flood-fill 出来的），强行走图搜索会失败。
  需要一个独立的、按坐标直接绑定的 `restoreConnection(accept, pos)` 入口，
  且它**必须绕过 D3 里那个 `hasConnection` 早退**（因为原版靠先全量清空来保证前提）。

#### D9 — `setAccept` 必须先于建连（顺序是承重的，两版都碰巧对）

- **原 mod**：偏移 0–2 先 `setAccept(accept)`，**这是必需的**。
  因为 `Connection.<init>`（javap 偏移 37–50）调的是
  `MasterPort.setConnection(this)` 和 `SlavePort.setConnection(this)`
  两个**属性 setter**，而两个 setter 都有：
  ```kotlin
  if (!accept && value != null) throw IllegalStateException("this port isn't accept now")
  ```
  若顺序颠倒且该 port 之前是 `accept=false`，**会抛异常打断整个包的重放**。
- **重写版**：`tryConnectTo` 里 `if (!accept ...) return false` 前置，
  等价地保证了同一件事，只是用早退代替抛异常。**行为方向一致。**
- **是否缺陷**：不是。
- **但要记下来**：重写版 `Connection` 是纯数据类，赋值不再校验 `accept`。
  写 D1 路径时如果直接 `port.connection = ...` 绕过 `tryConnectTo`，
  这层保护就没了。

### 10.6 原 mod 自身的两个可疑点（不是重写缺陷，但值得记录）

**S1（MEDIUM）— 同一个包内 master 与 slave 的 `accept` 更新有先后，可能少连一次。**
`PortsContainer.doIo` 的顺序已 javap 核实为 **masterPorts → slavePorts → infinitySlavePortses**
（偏移 9 / 48 / 87），而 tile 之间的顺序是 `cableTickUpdateList` 的迭代顺序。
于是：master 在 tile A、目标 slave 在 tile B，若 B 排在 A 之后，
则 A 的 `$$setData` 执行时 **B 的 slave port 还是上一个包留下的 `accept` 值**
（`doResetPhase` 只清 connection，不动 `accept`）。
- 若 slave 上次是 `accept=false` 而这次服务端说 true ⇒
  `filter { it.accept }` 把它排除 ⇒ 本包内连接没恢复，要等下一个同步包。
  表现为客户端连接短暂缺失（一个同步周期的闪烁）。
- 反方向（上次 true 这次 false）是自愈的：先连上，随后 slave 的
  `$$setData(false)` → `setAccept(false)` → `disconnect()` 拆掉。

**S2（MEDIUM）— 线协议只传对端 tile 坐标，不传端口序号。**
一个 tile 上若有多个同类型 slave port（典型是 `InfinitySlavePorts`，
如 CD 的 `surfaceRadarPorts`），客户端用
`filter{accept}.filter{!hasConnection}.firstOrNull()` 挑第一个空闲的，
**未必是服务端实际连上的那一个**。连接数量守恒，但"哪个 master 对应哪个槽"
在客户端可能与服务端不同。对纯显示用途无害；若将来有按端口序号索引的逻辑就会出问题。

### 10.7 置信度汇总

| 项 | 置信度 | 依据 |
|---|---|---|
| `$$setData` 方法体还原（10.2/10.3） | **HIGH** | CFR 完整成功 + javap 逐指令 + 字节码注释，三者一致；偏移逐条对齐 |
| 两个 lambda 谓词 = `accept` / `!hasConnection`（10.1） | **HIGH** | 合成类 `BootstrapMethods` 直接给出 `getAccept` / `getHasConnection` 字面量 + 取反指令 |
| 循环边界正确、无 resugar 缺陷（10.3） | **HIGH** | javap 回边/出口逐条核实（`$$setData` 与 `tryConnectTo` 都验了） |
| `toY <= 0` 哨兵与 tag 1/2/3 对应（10.4） | **HIGH** | javap `ifle` + 反编译成功的 `PacketSender`/`PacketReader` 双向对照 |
| 客户端"先全量清空再重放"（10.4） | **HIGH** | `nullSetReset` ThreadLocal 开关 + javap `MasterPort.checkValid` 偏移 0–25 |
| D3 返回值反转 | **HIGH** | javap `tryConnectTo` 偏移 6–19，两处 `iconst_1; ireturn` |
| D4 `disconnect` 清两端 | **HIGH** | javap `Connection.disconnect` 偏移 0–26 |
| D5 `setAccept(false)` 触发断开 | **HIGH** | javap `MasterPort.setAccept` / `SlavePort.setAccept`，两者字节码同构 |
| D6 `isValid` 含 `accept` 检查 | **HIGH**（主控 2026-07-25 升级） | javap `Connection.isValid` 偏移 38–65 + `BootstrapMethods` #5/#6 = `MasterPort.getAccept`/`SlavePort.getAccept`。~~原为 MEDIUM，agent 未单独跑 javap~~ |
| S1 包内顺序问题 | **MEDIUM** | `doIo` 顺序已 javap 核实；但 `cableTickUpdateList` 的 tile 迭代顺序只据反编译源码，未验 |
| S2 端口序号未传输 | **MEDIUM** | 协议字段已确证（只写 x/y/z）；"实际会导致错配"是推理，未实机验证 |

**没有标 LOW 的段落 —— 本次没有读不通的字节码。** `$$setData` 全部 239 字节
（偏移 0–238）都已还原并逐段对齐，无残留。
