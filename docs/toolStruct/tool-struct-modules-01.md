# toolStruct 模块 — 基础工具类深度精读（第二批：13个类）

> 精读来源：ASMRandom, AngleRange(Kt), ArraysKt, BuffersKt, CMath, InlineTypesKt,
> MutableIterableKt, YawPitchPair, VlsModuleCell, Link11Mode, CustomTileEntity,
> EntityBasicInfo。

---

## 1.【重大发现】CMath — 自建的查表法三角函数库（性能优化）

```kotlin
object CMath {
    val sinMap: DoubleArray = DoubleArray(3600)   // 0.1度精度正弦查找表
    fun sin(t: Double): Double = sinMap[round(wrapAngleToPiPiDouble(t)/PI*3600)%3600] * 正负号
    fun cos(t: Double): Double = sin(t + PI/2)     // 90度相位差算cos，不建独立cos表
    fun resolveQuadraticEquation(a,b,c): Set<Double>   // 一元二次方程求根公式
    fun wrapAngleToAngleRange(from, speed, range): Double  // 炮塔/雷达转动限位
}
```

**专门为性能优化定制的三角函数库**——不直接调用`Math.sin/cos`（标准库涉及较
昂贵的泰勒级数等计算），而是**预算好3600项查找表**（每0.1度一个采样点），
运行时只需查表。在"每tick为大量炮塔/雷达/导弹计算旋转角度"的场景下是立竿见影
的性能优化——**解释了炮塔转向、雷达扫描这些高频三角函数调用为何能保持流畅**。
**第九个证明原作者工程能力扎实的发现**（继CD拦截解算/LaunchingItem状态机/
Cable协议/CoreMod注入/雷达聚类算法/ActsWorld引擎定制/Coefficients手写最小
二乘/NanBlocker之后）。

`resolveQuadraticEquation`存在暗示项目某处可能有**解析法**的弹道/几何计算
（与calcTimeToCollision的数值积分法互补），待后续武器模块精读时留意调用点。

## 2. AngleRange — 跨边界角度区间处理

```kotlin
class AngleRange(min, max) {  // 构造时归一化到-180~180
    operator fun contains(angle) =
        if (max < min)  // 表示区间"跨越角度归零点"(如170到-170，覆盖170~180和-180~-170)
            angle <= max || min <= angle
        else angle in min..max
}
```
标准"环形角度区间"处理技巧——`max < min`不是错误而是表达跨界区间的方式，类似
"23点到2点"的跨午夜时间段判断。`IPitchRange`/`IYawRange`推测基于此实现。

## 3. YawPitchPair — 瞄准系统的核心几何计算

```kotlin
fun calculateFromVector(vec: Vec3D): YawPitchPair =
    YawPitchPair(yaw=atan2(vec.z,vec.x)转角度, pitch=-atan2(vec.y,sqrt(vec.x²+vec.z²))转角度)
fun calculateFromFromToPos(from, to) = calculateFromVector(to - from)
```
"给定方向向量，算出需要的偏航角+俯仰角"——**所有炮塔瞄准/雷达指向的底层数学**，
配合AngleRange限位检查、CMath快速三角函数查表，构成完整的瞄准系统数学基础设施。

## 4.【确认】InlineTypesKt — 证实MissileId/GunLIId是value class

```kotlin
fun DataInput.readMissileId(): MissileId / writeMissileId / ByteBuf版本
fun DataInput.readGunLIId(): GunLIId / writeGunLIId / ByteBuf版本
```
证实此前基于方法名name mangling(`--F96kBE`后缀)的推测——MissileId/GunLIId
确实是独立value class，各配专属网络序列化扩展，与vector模块给Vec3D/Vec3I做的
序列化扩展是同一套设计模式。

## 5.【重要发现】MutableIterableKt — checkIsSpited依赖的通用遍历工具

```kotlin
inline fun <T> MutableIterable<T>.forEachWithRemove(block: (MutableIterator<T>, T) -> Unit)
inline fun <T> MutableList<T>.forEachWithOperator(index: Int = 0, block: (MutableListIterator<T>, T) -> NextOp)
```
**这就是ComplexServerRadarEntityData.checkIsSpited（编队分裂BFS/DFS算法）依赖
的通用工具！** `forEachWithOperator`让调用方遍历时通过返回`NextOp.Next/Previous`
控制"接下来往哪个方向遍历"——`NextOp`定义方向语义，`MutableIterableKt`提供
遍历框架，两者配合让checkIsSpited能写出简洁的双向图遍历代码。**这条线索现在
彻底闭环。**

## 6. CustomTileEntity — 全项目TileEntity公共基类

```kotlin
abstract class CustomTileEntity : TileEntity {
    var isInited: Boolean
    open fun initEntity() {}
    fun tryInitEntity() { if (!isInited) { initEntity(); isInited=true } }
    open fun updateEntity() {}   // func_145845_h，每tick回调，子类override
    fun PacketHandlerASM.sendToLoadingPlayers(message: IMessage) { ... }  // 定义在这里！
}
```
**确认`sendToLoadingPlayers`（依赖CoreMod注入的getLoadingPlayersAt）定义在
CustomTileEntity上**——任何TileEntity继承此基类即可直接调用"只发给区块观察者"
的网络优化方法，不需每个具体Tile各自实现。全项目TileEntity的公共基础设施。

## 7. EntityBasicInfo — 印证ServerEntityRadarAccess缓存内容

```kotlin
data class EntityBasicInfo(trackNo: Int, ally: Ally, complexTrackNo: Int?) {
    override fun equals: 只比较trackNo  // 与ServerRadarEntityData一致的"仅track号判等"哲学
}
```
`complexTrackNo`（若属于某编队则记录编队track号）印证Single/Complex关联机制。

## 8.【已知反编译artifact，无需verification】

`ASMRandom`和`CMath.sinMap`的初始化循环都带有
`// $VF: Unable to resugar Kotlin loop from Java for loop`注释——**这是Vineflower
自己承认转换失败的标记**，比此前几次需要javap验证的情况更直接（反编译器自己
承认失败），无需再用字节码验证，可直接确认是反编译artifact，非真实bug。

## 9. VlsModuleCell / Link11Mode / ArraysKt / BuffersKt — 简单确认，无新架构信息
- `VlsModuleCell(tileV, module, cellNumber)`：确认`Module`确实是独立类型（呼应
  network.missile精读时发现的value class候选）
- `Link11Mode(Open/Join/Single/NotConnect)`：与enums模块认知一致，`getDebugTypeFromInt`
  对0值显式抛异常（保留值/无效标记）
- `ArraysKt.checkNoNulls` / `BuffersKt.toFloatBuffer`：标准工具函数，无新信息

## 10. 待续（toolStruct剩余约14个类）
- IO：InputFile, OutputFile
- GUI辅助：GLTool, SmallGuiButton, UnicodeFontRenderer, UnicodeGuiButton, Tool
- 发射项：MissileLaunchingItemTcTM, MissileLaunchingItemViewOfGunLI
- 网络/武器数据：NormalNetworkData, KotlinUtil, WeaponEntity(Data), WeaponRadarEntityData
---

## 11.【抢救产出】`Coefficients.Companion.calculateCoefficientsByLeastSquaresMethod`
### —— Vineflower 彻底失败方法的三路互证复原 + 重写版数值验证

> 抢救日期 2026-07-25，agent `decompile-rescuer`。
> 目标：`decompile_clean/asm/toolStruct/Coefficients.kt:139`
> （源码里只有 `// $VF: Couldn't be decompiled` + KNewExprent.toJava IndexOutOfBounds
> + 约 90 行字节码注释）。
>
> **归档在本文件而非新建文件的依据**：javap 显示
> `SourceFile: "CMath.kt"` —— `Coefficients` 与本文件第 1 节的 `CMath`
> 是同一个源文件，属同一批。

### 11.0 三条路径的结论对比

| 路径 | 结果 | 说明 |
|---|---|---|
| **CFR 0.152**（`tool/cfr.jar`） | ✅ **完全成功** | 目标方法解出干净的 Java，无 artifact |
| **javap -c** | ✅ 完全成功 | 逐指令，作为最终依据 |
| **Vineflower 字节码注释** | ✅ 可读 | 与 javap 一致 |

**三者对目标方法逐条一致 ⇒ 置信度 `HIGH`。**

⚠️ **偏移量进制陷阱**：源码注释里的偏移是**十六进制**，javap 是**十进制**。
注释 `14: bipush 2` ＝ javap `20: iconst_2`（0x14=20）。本节引用一律标注 `javap N`
或 `VF-注释 0xNN`，勿混用。

**CFR 唯一失真处**：`calcST`/`insST`/`sweepOut` 三个辅助方法 CFR 丢了归纳变量
（`void i;` / `void k;` 的 "WARNING - void declaration"），并把
`iload 8 … iinc 8,1` 错渲染为**前置** `++j`（如 `int n3 = ++j;`）。
javap 证明是**后置**语义（值先用，`iinc` 在循环尾部：`javap 68-80`）。
→ 这三个方法**以 javap 为准**，不采信 CFR 的索引形态。

### 11.1 复原结果（置信度 HIGH）

```kotlin
// 全部 javap 偏移为十进制
private fun calculateCoefficientsByLeastSquaresMethod(
    M: Int, x: DoubleArray, y: DoubleArray
): Array<DoubleArray>? {
    if (M + 1 > x.size) return null              // javap 0-9    (VF 0x00-0x09)
    if (M + 1 > y.size) return null              // javap 10-19  (VF 0x0a-0x13)
    val s = DoubleArray(2 * M + 1)               // javap 20-27  幂和 S[k]=Σx^k
    val t = DoubleArray(M + 1)                   // javap 29-34  加权和 T[k]=Σx^k·y
    val a = Array(M + 1) { DoubleArray(M + 2) }  // javap 36-98  增广矩阵 [S|T]
    calcST(s, t, x, y, M)                        // javap 100-111
    insST(a, s, t, M)                            // javap 114-125
    if (!sweepOut(a, M)) return null             // javap 128-146
    return a                                     // javap 147-149
}
```

即**正规方程 + 高斯-约当消元**的教科书最小二乘多项式拟合。
`a` 是 `(M+1) × (M+2)` 增广矩阵，第 `M+1` 列（最后一列）是右端项。

### 11.2 逐段字节码对照

| javap 偏移 | 指令要点 | 语义 |
|---|---|---|
| `0-5` | `iload_1; iconst_1; iadd; aload_2; arraylength; if_icmple 10` | `if (M+1 <= x.size) 继续` |
| `8-9` | `aconst_null; areturn` | 否则 **返回 null**（样本数不足守卫①） |
| `10-15` | 同上换 `aload_3` | `if (M+1 <= y.size) 继续` |
| `18-19` | `aconst_null; areturn` | 否则返回 null（守卫②） |
| `20-27` | `iconst_2; iload_1; imul; iconst_1; iadd; newarray double` | `s = DoubleArray(2*M+1)` |
| `29-34` | `iload_1; iconst_1; iadd; newarray double` | `t = DoubleArray(M+1)` |
| `36-46` | `iload_1;iconst_1;iadd;istore 7; iload 7; anewarray "[D"` | 外层 `arrayOfNulls<DoubleArray>(M+1)` |
| `51-90` | `if_icmpge 93` 循环，体内 `iload_1;iconst_2;iadd;newarray double` | 每行 `DoubleArray(M+2)`，`for (i in 0 until M+1)` |
| `93-98` | `checkcast [[D` | Kotlin `Array(M+1){...}` 的惯用编译产物 |
| `100-111` | `invokespecial calcST:([D[D[D[DI)V` | 实参顺序 `(s, t, x, y, M)` |
| `114-125` | `invokespecial insST:([[D[D[DI)V` | 实参顺序 `(a, s, t, M)` |
| `128-138` | `invokespecial sweepOut:([[DI)Z; istore 7` | 布尔结果存局部 7 |
| `140-146` | `iload 7; ifne 147; aconst_null; areturn` | **`ifne` ⇒ 真则跳过 return null**，即 `if (!ok) return null`。**极性正向，未反转** |
| `147-149` | `aload 6; areturn` | 返回矩阵本身（系数在最后一列） |

`ifne` 极性已按契约 2.1 单独核对：`sweepOut` 返回 `true`(1) 时跳到 147 返回矩阵，
返回 `false`(0) 时落到 145 返回 null。**没有布尔极性反转。**

### 11.3 三个辅助方法的 javap 核实（Vineflower 失真定位）

三个方法 Vineflower **反编译"成功"但循环形态可疑**，逐个核实：

#### `calcST`（`Coefficients.kt:246`）— ⚠️ **Vineflower 外层循环确实是坏的**

Vineflower 渲染：`label45@ for (var7 in Math.max(X.length, y.length)..i)` ← **错**

javap 真实语义（`javap 0-30, 133-139`）：
```
  0: iconst_0; istore 6              // i = 0            ← i 是归纳变量
 15: iload 8; iload 9;
     invokedynamic #7 → Math.max(II)I ; istore 7         // var7 是上界，不是循环变量
 26: iload 6; iload 7; if_icmpge 139 // if (i >= 上界) return
133: iinc 6, 1; goto 26
```
BSM #7 已核实：`args=[1, java/lang/Math, (II)I, "max"]` ⇒ 确为 `Math.max`。

**Vineflower 把归纳变量和上界整个搞反了**（`i` 与 `var7` 对调）。真实形态：

```kotlin
// HIGH
private fun calcST(s: DoubleArray, t: DoubleArray, X: DoubleArray, y: DoubleArray, M: Int) {
    for (i in 0 until Math.max(X.size, y.size)) {          // javap 26 / 133
        for (k in 0..2 * M) s[k] += Math.pow(X[i], k.toDouble())          // javap 33-78
        for (k in 0..M)     t[k] += Math.pow(X[i], k.toDouble()) * y[i]   // javap 81-130
    }
}
```
两个内层循环边界均已核实为**闭区间 `0..上界`**（`if_icmpgt` 入口守卫 + 尾部
`if_icmpeq 退出`，`javap 42/70` 与 `88/122`），Vineflower 此处**没有**错。

> 🔎 **注意 `Math.max` 不是笔误也不是 artifact**——字节码确凿。这意味着若
> `x.size != y.size`，原版会越界读较短的数组。但唯一调用方
> `calculateByLeastSquaresMethod` 已在入口强制 `x.size == y.size`
> （`javap 16-65` 抛 `IllegalArgumentException`），所以**不可达**。
> 归类为**原版遗留的防御性写法瑕疵**，非 bug。

#### `insST`（`Coefficients.kt:278`）— Vineflower 正确

```kotlin
// HIGH
private fun insST(a: Array<DoubleArray>, s: DoubleArray, t: DoubleArray, M: Int) {
    for (i in 0..M) {                                    // javap 7 / 51-58
        System.arraycopy(s, i, a[i], 0, M + 1)           // javap 21-33, BSM #9
        a[i][M + 1] = t[i]                               // javap 38-50
    }
}
// ⇒ a[i][j] = s[i+j]  (j in 0..M)，a[i][M+1] = t[i]
```
`s` 的最大下标 `i+j = 2M`，恰好等于 `s.size-1 = 2M` ✅ 维度自洽。
`javap 14-18` 的 `if (M+1 >= 0)` 是 Kotlin 为 `arraycopy` 长度插的编译期检查，恒真，非逻辑。

#### `sweepOut`（`Coefficients.kt:297`）— Vineflower 正确

```kotlin
// HIGH
private fun sweepOut(a: Array<DoubleArray>, M: Int): Boolean {
    for (k in 0..M) {                                    // javap 5 / 153-159
        val p = a[k][k]                                  // javap 11-16 ← 归一化【之前】读取
        if (p == 0.0) return false                       // javap 18-26 ← 精确等零，无选主元
        for (i in k..M + 1) a[k][i] /= p                 // javap 27-63  ← 起点 i = k，不是 0
        for (i in 0..M) {                                // javap 66-72 / 140-147
            if (i != k) {                                // javap 79-82
                val d = a[i][k]                          // javap 85-91 ← 内层循环【之前】读取
                for (j in k..M + 1) a[i][j] -= d * a[k][j]   // javap 93-137
            }
        }
    }
    return true                                          // javap 165-166
}
```

三点关键核实：
1. **`p` 的取值时机**：`javap 11-16` `dstore 5` 在 `javap 42` 的除法循环之前。✅
2. **归一化起点 `i = k`**：`javap 27 iload_3(k); istore 7`。`a[k][0..k-1]` **不被除**。
   已推演确认无害：第 `k'<k` 步归一化后 `a[k'][k']` 是 `x/x` ⇒ **精确 1.0**，
   于是消元 `a[k][k'] -= a[k][k']*1.0` ⇒ **精确 0.0**。故左侧列在两版本中都是精确零。
3. **`==0.0` 的 NaN 行为**：`javap 21 dcmpg` 对 NaN 返回 1 ⇒ `ifne` 跳转 ⇒
   **NaN 主元不触发 `return false`，会一路算出全 NaN 系数**。
   （这正是同模块 `NanBlocker` 存在的原因，与其诊断闭环呼应。）
   `-0.0` 会触发 `return false`（`dcmpg(-0.0, 0.0) == 0`）。

### 11.4 顺手核实：`calculateByLeastSquaresMethod` 的结果提取（原疑点已澄清）

任务书怀疑 `Coefficients.kt:127-132` 的 `var25[var8] = var16[var8][var18]`
里 `var18` 被复用成行数、"看着可疑"。**javap 证明这不是 bug**：

```
215-224: aload 4; checkcast [[D; checkcast [Ljava/lang/Object;
         arraylength; istore 5        // 局部 5 复用：先是降阶循环的 degree，此处覆盖为 a.size
226-230: iload 5; newarray double; astore 7   // result = DoubleArray(a.size)
235-239: iload 8; iload 5; if_icmpge 283      // for (i in 0 until a.size)
257-267: aload 4; iload 9(=i); aaload; iload 5; daload   // ← 取 a[i][a.size]
270-276: dastore                                        // result[i] = a[i][a.size]
```

`a.size = M+1`，每行长 `M+2`，所以下标 `M+1` **正是最后一列**（右端项）。
局部槽 5 的复用是 Kotlin 编译器的槽位重用，`a.size` 恰等于最后一列下标，**语义正确**。
置信度 `HIGH`。

完整的公开入口（反编译成功部分，已用 javap 复核）：
```kotlin
fun calculateByLeastSquaresMethod(maxDegree: Int, x: DoubleArray, y: DoubleArray): Coefficients? {
    require(x.size == y.size) { "x.size must be y.size" }   // javap 16-65 抛 IAE
    if (x.size == 0) return null                            // javap 72-87  ★显式空数组检查
    var a: Array<DoubleArray>? = null
    var d = maxDegree
    while (d >= 0) {                                        // javap 100-132 降阶重试
        a = calculateCoefficientsByLeastSquaresMethod(d, x, y)
        if (a != null) break
        d--
    }
    if (a == null) throw IllegalStateException(             // javap 156-214 ★抛异常，不返回 null
        "can't calculate coefficients: " + x.zip(y))        // BSM #3 = ArraysKt.zip
    return Coefficients(DoubleArray(a.size) { a[it][a.size] })
}
```

### 11.5 ⭐ 与重写版本的比对（本次核心产出）

重写版：`Aegis-System-Mod/src/main/kotlin/mil/usn/asm/toolStruct/math/Coefficients.kt`
（`fitLeastSquares` + `trySolve` + `sweepOut`）。

**验证方法**：把原版字节码语义和重写版 Kotlin **各自逐行转写成同一份 Python/float64
参照实现**，再对同一批输入跑差分对比；另外用 `fractions.Fraction`
把**同一组正规方程**解成精确有理数当基准，以区分"算法差异"和"浮点损失"。
脚本：`/private/tmp/.../scratchpad/{cmp,real,final,killer}.py`（临时目录，未入库）。

**调用参数的实际取值**（决定哪些差异真的会发生）：
| 调用点 | 阶数 | 自变量 x | x 量级 |
|---|---|---|---|
| `TargetPosCreator.kt:100` `…FunctionOfY(2, worldTime, age)` | **2** | `age - (timeBuff[..] + dt)` tick 偏移 | `timeBuff` 是**相对**偏移（`timeBuff[0]=0`，逐项 `+updateCnt`），`age = missile.entityAge` ⇒ x ≈ +age，**0 ~ 约 1e3** |
| `TargetPosCreator.kt:115/119` `…FunctionOfXZ(1)` / `ZX(1)` | **1** | **世界 X / Z 坐标** | **1e2 ~ 1e6** |
| `TileUYK43_CD.kt:1418/1461/1466` | 2 / 1 / 1 | 同上，`entityAge` 传 `0` | 小 |

⇒ **实际只用到 1 阶和 2 阶**；世界坐标只用于 1 阶。

#### 比对表

| # | 项目 | 原 mod 真实行为（字节码为证） | 重写版行为 | 是否缺陷 | 对拦截解算的影响 |
|---|---|---|---|---|---|
| 1 | `s` 维度 | `DoubleArray(2*M+1)`（`javap 20-27`） | `DoubleArray(2*degree+1)` | ✅ 一致 | — |
| 2 | `t` 维度 | `DoubleArray(M+1)`（`javap 29-34`） | `DoubleArray(n)`, `n=degree+1` | ✅ 一致 | — |
| 3 | `a` 维度 | `(M+1)` 行 × `DoubleArray(M+2)`（`javap 36-98`） | `Array(n){DoubleArray(n+1)}` | ✅ 一致 | — |
| 4 | **样本数守卫** | `M+1>x.size→null`、`M+1>y.size→null`（`javap 0-19`） | **完全没有** | 🔴 **真实缺陷，见下** | **高** |
| 5 | 空数组 | `x.size==0 → return null`（`javap 72-87`） | 无检查，但全零矩阵 ⇒ 主元 <1e-12 ⇒ null | ⚠️ 结果同，机制不同 | 无（已实测同结果） |
| 6 | 主元奇点判定 | `if (a[k][k]==0.0) return false`，**精确等零、无选主元**（`javap 18-26`） | `abs(pivot)<1e-12` + **部分选主元换行** | ⚠️ 双向偏离，见下 | 中（有条件） |
| 7 | `p` 取值时机 | 归一化循环之前（`javap 11-16` vs `42`） | `pivotValue` 同样在前 | ✅ 一致 | — |
| 8 | 归一化列范围 | `for (i in k..M+1)`，左侧列不除（`javap 27`） | `for (col in pivotCol..n)`，`n=M+1` | ✅ **完全一致** | — |
| 9 | 消元 `d` 取值 | 内层循环之前（`javap 85-91`） | `factor` 同样在前 | ✅ 一致 | — |
| 10 | 消元列范围 | `for (j in k..M+1)` | `for (col in pivotCol..n)` | ✅ 一致 | — |
| 11 | 消元跳过 | 无 `factor==0.0` 短路 | 多了 `if (factor==0.0) continue` | ⚠️ 极轻微 | 仅 NaN/Inf 传播差异：原版 `0.0*Inf=NaN` 会污染整行，重写版跳过。**重写版更稳** |
| 12 | `insST` 填充 | `a[i][j]=s[i+j]`；`a[i][M+1]=t[i]` | `if(col==n) t[row] else s[row+col]` | ✅ **数学等价** | — |
| 13 | 幂的算法 | `Math.pow(X[i], k)` **逐次求幂** | `xPow *= x[i]` **累乘** | ⚠️ 浮点不等价 | 见下（实测量化） |
| 14 | `calcST` 外层上界 | `0 until Math.max(x.size, y.size)` | `for (i in x.indices)` | ⚠️ 仅在 size 不等时有别，入口已保证相等 ⇒ **不可达** | 无 |
| 15 | s/t 内层拆分 | 两个独立循环 `0..2M` 和 `0..M` | 单循环 `k in s.indices` + `if (k<n)` | ✅ 等价（累加顺序也相同） | — |
| 16 | 全阶失败 | **抛 `IllegalStateException`**（`javap 156-214`） | **返回 null** | ⚠️ 语义差异 | **实际无影响**：见下 |
| 17 | `maxDegree<0` | 循环不进入 ⇒ 抛 ISE | 返回 null | ⚠️ 边界差异 | 调用方只传 1/2 ⇒ 不可达 |
| 18 | `require` 消息 | `"x.size must be y.size"` | `"x and y must be the same length"` | 文案差异 | 无（无人匹配文案） |
| 19 | `operator get(degree)` | 有：`degree<0` 抛 IOOBE，`degree>=size` **返回 0.0**（`Coefficients.kt:17-24`） | **缺失** | ⚠️ API 缺口 | 见下 |
| 20 | `toString()` | 有格式化输出，且**原版有排版 bug**（见 11.6） | 无 override | 无（仅调试输出） | 无 |

---

#### 🔴 缺陷 4（唯一的高优先级项）：缺失样本数守卫 ⇒ 少样本时拟合出伪高阶曲线

原版：`javap 0-9` 保证**样本数 < 阶数+1 时立即返回 null**，交给降阶循环退到能解的阶数。
重写版 `trySolve` 没有这个守卫，只能靠 `sweepOut` 的 `abs(pivot)<1e-12`
去发现秩不足。**但正规方程矩阵的元素量级随 x 量级暴涨**
（2 阶时 `s[4]=Σx⁴`，x≈900 时约 `1e12`），
消元后的残余主元是**舍入噪声**，量级约 `1e12·ε ≈ 1e-4` —— **远大于 1e-12**。
于是重写版认为矩阵可解，返回一条由舍入噪声决定的伪二次曲线。

实测（`Y(2)` 拟合，`usingDataSize==3` ⇒ 只有 2 个样本，两点 `y=70.0 / 69.02`）：

```
    age |            x samples |                ORIG (degree 1) | REWRITE
      0 |          [0.0, -5.0] |                deg=1 70, 0.196 | deg=1 70, 0.196
     60 |         [60.0, 55.0] |             deg=1 58.24, 0.196 | deg=1 58.24, 0.196
    120 |       [120.0, 115.0] |             deg=1 46.48, 0.196 | deg=2 49.703233, 0.14111161, 0.00023356761  <<< MISMATCH
    600 |       [600.0, 595.0] |             deg=1 -47.6, 0.196 | deg=2 44.206641, -0.11130794, 0.00025716146  <<< MISMATCH
   1000 |      [1000.0, 995.0] |              deg=1 -126, 0.196 | deg=2 -46.471583, 0.036543526, 7.9928057e-05  <<< MISMATCH
```

**发生频率**：6000 次按真实参数随机取样的 `Y(2)` 调用中，**550 次（9.2%）阶数不一致**，
全部是 `N<=2` 且 `age` 较大的情形。`XZ(1)` 只需 2 样本，随机 4000 次里仅 30 次
（0.75%，都是 `N==1`）不一致，且实测那些情形重写版斜率恰好为 `0`，**数值无害**。
⇒ **危险集中在 `Y(2)`（高度/重力那条，正是弹道最要紧的一维）。**

**外推误差量化**（CD 真正消费的是外推值，不是系数本身）：

```
   age  ahead |       TRUE y |     ORIG err |    REWRITE err     ← 单位：方块
    600     10 |      71.9600 |    +1.16e-11 |        +0.0386
    600     20 |      73.9200 |    +2.09e-11 |         +0.129
    600     40 |      77.8400 |    +3.95e-11 |         +0.463
    600     80 |      85.6800 |    +7.68e-11 |          +1.75
```
20000 次真实参数扫描中 **+40 tick 外推的最坏误差：重写版 508.2 方块**
（原版同输入 `1.92e-11`）：
```
   age=937  x=[920.0, 917.0]  y=[10.8539, 17.1448]
     ORIG    deg=1 ['1940.05', '-2.09695']              err=1.92e-11
     REWRITE deg=2 ['-247327', '540.674', '-0.295466']  err=508      (true y=-73.0241)
```
伪二次项 `-0.295466` 完全由舍入噪声产生，外推时以 `Δt²` 放大。
**表现形式正是"弹道整体失真、不崩溃、单元测试抓不到"** ——
`ToolStructTypesTest` 12 项全绿完全不矛盾，因为测试用的是小 `x`
（`age≈0`），而小 `x` 下两版**恰好**一致（上表 `age=0/60` 行）。

**修复方向（不由本 agent 实施）**：在 `trySolve` 开头补
```kotlin
if (degree + 1 > x.size) return null
if (degree + 1 > y.size) return null
```
这与原版 `javap 0-19` 一一对应，且**独立于**第 6 项的阈值/选主元争议——
建议无论如何都补上。

#### ⚠️ 缺陷 6：`abs(pivot)<1e-12` 是**绝对**阈值，对未缩放的正规方程矩阵不具尺度不变性

两个方向都存在，需分别看：

**(a) 阈值更严 ⇒ 在原版能算出结果的输入上返回 null（伪奇点）。**
实测确有发生，但需要 `|x| <~ 1e-4`：
```
      x~0.001 (deg2): ORIG deg=2 ['1','2','3']  REWRITE deg=2 ['1','2','3']
      x~0.0001 (deg2): ORIG deg=2 ['1','2','3']  REWRITE deg=1 ['1','2.0021']   <<< MISMATCH
      x~1e-05 (deg2): ORIG deg=2 ['1','2','3']  REWRITE deg=1 ['1','2.00021']   <<< MISMATCH
```
真值是精确二次 `1+2x+3x²`，重写版**把二次项整个丢了**。
**对降阶重试循环的后果**：`fitLeastSquares` 会静默退到低一阶并返回，
调用方拿到的 `coef.size` 变小；配合缺陷 19（`get` 缺失）需注意越界。
**可达性评估：`LOW`。** tick 轴的 x 是整数，最小非零 `|x|=1`；
XZ 轴要求**每个**样本都落在 `|x|<1e-4` 方块内（即贴在世界原点轴上）。
⇒ 记为**已知的理论偏离**，非当前紧急项。

**(b) 选主元更宽松 ⇒ 在原版失败的输入上成功。**
未能构造出可达的实例。原因：原版 `a[k][k]==0.0` 要求**精确**零，而
`a[0][0]=s[0]=N`（样本数）≥1 永不为零；后续步能精确归零的情形（如全部 x 相同）
重写版的 `abs<1e-12` 同样会判为奇点（实测 `all x identical, deg 2`
两版都退到 `deg=0` 且系数完全相同）。⇒ 此方向**未观察到实际偏离**，置信度 `MEDIUM`
（是"没找到"，不是"证明不存在"）。

**换行是否破坏系数提取？** 已推演确认**不破坏**：只换行（方程顺序）不换列（未知量顺序），
高斯-约当完全消元后第 `i` 行仍对应第 `i` 个未知量，`a[row][n]` 仍是正确取法。✅

#### ⚠️ 缺陷 13：`Math.pow` vs 累乘 —— 数学等价，浮点不等价

已用精确有理数基准量化（同一组正规方程，`Fraction` 精确求解）：

| 场景 | ORIG 相对误差 | REWRITE 相对误差 |
|---|---|---|
| `Y(2)` tick 轴，3000 次真实参数随机 | 最坏 `2.64e-03` | 最坏 `2.48e-03` |
| `XZ(1)` 世界坐标 x≈137 | `6.5e-12` ~ `8.8e-13` | `3.5e-12` ~ `3.8e-12` |
| `XZ(1)` 世界坐标 x≈2.3e5 | `2.6e-05` ~ `7.7e-06` | `2.4e-05` ~ `8.4e-06` |

**结论：两者互有胜负，量级相同，没有系统性优劣。**
`x=0.0` 边界也一致（`Math.pow(0,0)=1.0`，累乘 `xPow` 初值 `1.0`；k≥1 时都得 0.0）。
⇒ **不构成缺陷**，但意味着**无法要求与原 mod 逐位一致**；
真正的误差来源是正规方程本身的病态（上表 `x≈2.3e5` 时**两版都**掉到 `1e-5`）。
若将来要提精度，该动的是"改用中心化/正交多项式或 QR"，不是 pow-vs-累乘。

#### ⚠️ 缺陷 16：全阶失败时 `throw` vs `return null` —— 实测不可达

原版 `javap 156-214` 抛 `IllegalStateException`。**但该分支实际上是死代码**：
只要 `x.size >= 1`，降阶最终会到 `degree=0`，此时矩阵是 `[[s0 | t0]] = [[N | Σy]]`，
`N >= 1 != 0.0` ⇒ `sweepOut` **必然成功**。实测：
```
      maxDegree=-1: ORIG=THROW  REWRITE=null
      maxDegree=-5: ORIG=THROW  REWRITE=null
```
只有 `maxDegree < 0` 能触发，而调用方只传 1 和 2。
⇒ **该差异不可达**，重写版返回 null 不构成缺陷。
不过 `x.size == 0` 时原版返回 null 而非抛异常（`javap 72-87`），
重写版也返回 null ⇒ **调用方"null = 没数据"的语义可以保持**。

#### ⚠️ 缺陷 19：重写版缺 `operator get(degree)`

原版 `Coefficients.kt:17-24`（javap 已确认）：`degree < 0` 抛
`IndexOutOfBoundsException("degree is negative")`，`degree >= size` **返回 0.0**
（而非越界）。这个"高阶项默认为 0"的宽容语义**正好掩盖降阶重试导致的 size 变小**——
调用方可以无脑读 `coef[2]` 拿到 0.0。重写版没有 `get`，若调用方直接索引
`coef` 数组，降阶时会 `ArrayIndexOutOfBoundsException`。
→ 属"C 组铺量易漏的 API 缺口"，请主控核对 `Coefficients` 的调用方是否依赖此语义。

### 11.6 可疑点 / 原版自身的 bug（非重写版问题）

1. **`Coefficients.toString()` 有排版 bug**（原版，javap 已核实
   `Coefficients.toString-impl` `javap 41-106`）：
   真实循环是 `for (i in size-1 downTo 0)`，体内 `if (i != 0) append(" + ")`
   把 `" + "` 加在**每项之前**（除 `i==0`）。
   ⇒ 输出形如 `y =  + c2*x^2 + c1*x^1c0*x^0`：**开头多一个 `+`，
   且常数项前缺分隔符**。纯显示问题（用于 NanBlocker 诊断），
   重写版无 override ⇒ 相当于静默"修掉"了。记录备查。
2. **`calcST` 用 `Math.max(x.size, y.size)`** 而非 `min`/`x.size`——见 11.3，
   靠入口的 size 相等检查兜住，属防御性写法瑕疵。
3. **`sweepOut` 对 NaN 主元不返回 false**（`javap 21 dcmpg`），
   NaN 会一路传播成全 NaN 系数。这解释了 `NanBlocker` 为何存在。
   重写版 `abs(NaN) < 1e-12` 为 `false` ⇒ **同样不拦**，行为一致。✅
4. **两版在 `|x| >~ 1e5` 时都会严重失真**（实测 `x≈2.3e5` 时相对误差 `1e-5`，
   人造的 `x≈1e6` 2 阶算例两版相对误差都是 `1.00`，即完全错）。
   `XZ(1)` 用的就是世界坐标，MC 世界边界 ±3e7。
   ⇒ **这是原 mod 固有的病态，不是重写引入的**，但值得记入风险台账：
   远离原点作战时 CD 的地面航迹拟合精度会下降。

### 11.7 置信度汇总

| 内容 | 置信度 | 依据 |
|---|---|---|
| 目标方法 `calculateCoefficientsByLeastSquaresMethod` 全部复原 | **HIGH** | CFR + javap + VF 注释三路逐条一致 |
| `insST` / `sweepOut` 真实循环边界 | **HIGH** | javap 逐指令 |
| `calcST` 内层两循环边界 | **HIGH** | javap 逐指令 |
| `calcST` 外层循环（VF 渲染错误的那行） | **HIGH** | javap + BSM #7 确认 `Math.max` |
| 结果提取取的是最后一列 | **HIGH** | `javap 215-276` |
| 比对表第 1/2/3/7/8/9/10/12/15 项（一致） | **HIGH** | 逐指令 + 差分实测 |
| 缺陷 4（缺样本数守卫）及其外推误差量级 | **HIGH** | javap 守卫 + 20000 例差分实测 |
| 缺陷 6(a)（阈值伪奇点）存在性 | **HIGH** | 实测复现 |
| 缺陷 6(a) 的**可达性** | **LOW** | 需 `|x|<1e-4`，未能在真实参数下触发；结论是"大概率不可达"而非证明 |
| 缺陷 6(b)（选主元使原版失败输入成功） | **MEDIUM** | 未构造出实例，属"没找到"而非"不存在" |
| 缺陷 13（pow vs 累乘）无系统性优劣 | **MEDIUM** | 有精确有理数基准，但样本是我构造的、未覆盖全部真实分布 |
| 缺陷 16（ISE 不可达）的推理 | **MEDIUM** | 逻辑推演 + 边界实测；未穷举所有 `degree=0` 输入 |
| 11.6 第 4 条（原版固有病态）严重程度 | **LOW** | 需实机验证远离原点时 CD 的实际表现（静态分析不足，契约 2.1：实机测试优先） |

**没有读不通的字节码段落**——本次抢救的 5 个方法（目标 + 3 辅助 + 公开入口）
全部逐指令解出，无需标注 `LOW` 的未解片段。
