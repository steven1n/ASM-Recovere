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