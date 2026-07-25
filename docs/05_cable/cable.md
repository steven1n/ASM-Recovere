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
- [ ] 从字节码补全 `MasterPort.$$setData` 的Kotlin语义（当前只有字节码注释可读）
- [ ] 确认 `doSomethingPhase` 在各设备的具体实现（尤其machineI/uyk43和machineO
  各类，看电力/信号具体怎么传递）
- [ ] 探索 PortsContainer.Walker 的BFS在何处被实际调用（PowerCategory电力系统
  的连接可能性）