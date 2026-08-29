# toolStruct 模块 — 适配器模式与最终收官（第三批：14个类，toolStruct 100%完成）

> 精读来源：InputFile, OutputFile, GLTool, SmallGuiButton, UnicodeFontRenderer,
> UnicodeGuiButton, Tool, MissileLaunchingItemTcTM, MissileLaunchingItemViewOfGunLI,
> NormalNetworkData, KotlinUtil, WeaponEntity, WeaponEntityData, WeaponRadarEntityData。

---

## 1. GLTool — 确认immediate mode渲染 + Unicode字体的重要线索

```kotlin
fun drawCircle(x, y, r, ...):
    GL11.glBegin(...)
    for (i in 0..360): GL11.glVertex2d(x+sin(i)*r, y+cos(i)*r)  // 每度一个顶点
    GL11.glEnd()
```
**确认GUI圆形绘制用immediate mode**（每帧360次glVertex2d）——但这是GUI层绘制
（雷达显示圆圈），量级远小于此前担忧的"模型渲染每帧重提交顶点"场景，性能
影响有限，非优先修复项。

**`UnicodeFontRenderer`/`UnicodeGuiButton`的存在是重要线索**——原mod专门做了
Unicode字体渲染支持（标准Minecraft 1.7.10默认字体不支持多数非拉丁字符）。
**强烈暗示GUI支持日语文字显示**，与"USN+JMSDF双线建模"判断吻合——原作者大概率
希望日文本地化正常显示，**值得重写GUI模块时保留这个能力**。

## 2. Tool.getMSItemStack — 可优化的巨型if-else链（非bug，代码整洁度机会）

```kotlin
fun getMSItemStack(ms: MissileType?) =
    if (ms==SM2) ItemStack(getItemSM2()) else if (ms==VLA) ... (10多个分支)
```
"导弹类型→对应物品实例"映射，纯样板代码。**重写建议**：用`when`表达式或
`Map<MissileType, () -> Item>`替代，明确的代码简洁度改进机会。

## 3. MissileLaunchingItemTcTM序列化 — 印证训练靶弹路径点持久化

`writeData`/`readDataMain`确认`waypoints`完整序列化保存/加载，且有类型安全
检查（若launchingItemWeaponType不是TcTM就抛异常），防止数据错乱。

## 4.【重大架构发现】MissileLaunchingItemViewOfGunLI — 适配器模式的真正实现

```kotlin
class MissileLaunchingItemViewOfGunLI(gunLIId: GunLIId, tileCD: TileUYK43_CD?) : MissileLaunchingItem() {
    override val phase: MissileLaunchItemPhase get() {
        val gunPhase = tileCD?.gunLI?.container?.getLaunchingItemByItemId(gunLIId)?.phase
        return when (gunPhase) {  // 把GunLaunchItemPhase翻译成MissileLaunchItemPhase
            Add/StandBy/Ready -> GunStandBy; Fire -> GunFire; Hit -> GunHit
            Hidden -> GunHidden; Lost -> GunLost
            ManualFire -> GunManualFire; ManualReady -> GunManualReady
            null -> GunStandBy
        }
    }
    override val launchingItemWeaponType: LaunchingItemWeaponType? get() =
        tileCD?.gunLI?.container?.getLaunchingItemByItemId(gunLIId)?.weaponType?.let { LaunchingItemWeapon(it) }
}
```

**这是一个真正的适配器模式(Adapter Pattern)实现！** 之前认为"导弹和火炮的
LaunchingItem是两套镜像但独立的系统"，**现在发现有专门的适配器类，能把一个
GunLaunchingItem"伪装"成MissileLaunchingItem**——解释了CD的`liContainer`
（按MissileLaunchingItem类型存储）如何能同时装下导弹发射项和"看起来像导弹
发射项的火炮发射项"。

**比之前理解的"统一抽象"更深一层**：不是简单"两套并行系统共享枚举/接口"，
而是**通过适配器让底层火炮系统被上层当作导弹系统的特例处理**，GUI/网络同步
等上层代码完全不需区分"这到底是不是真的导弹"。这是继`LaunchingItemWeaponType`
（统一武器类型标签）之后，第二个"统一双重表示"的适配器抽象。

## 5.【架构确认】NormalNetworkData — CD的"设备发现"是动态端口图遍历，非静态缓存

```kotlin
class NormalNetworkData(tileCD) : IASMNetworkData {
    val surfaceRadarEnabled get() = 遍历所有连接的对海雷达.any { it.power }
    val listSurfaceRadar get() = tileCD.surfaceRadarPorts.mapNotNull {
        沿端口链 SPY1D阵列 → surfaceRadarPort → 对端设备
    }
    val tileNora get() = tileCD.satellitePort.otherPeer → norPort.otherPeer
}
```

**证实CD"知道自己连了什么设备"不是靠存设备列表，而是每次查询都实时沿cable
模块的端口图重新遍历**——`listSurfaceRadar`每次访问都重新走端口链。既是cable
"图搜索式连接"设计的直接应用，也解释了设备物理断开电缆后CD为何能立刻"发现"
设备消失（根本没有缓存，每次都是实时查询）。

## 6.【重要发现】WeaponEntityData — 第三个"统一双重表示"适配器抽象

```kotlin
sealed class WeaponEntityData {
    abstract val posX/posY/posZ/height/isDead/entityString: ...
    abstract fun canAttackWithItem(): Boolean
}
class WeaponEntity(baseEntity: Entity) : WeaponEntityData          // 包装"真实游戏实体"
class WeaponRadarEntityData(baseEntity: ServerRadarEntityData) : WeaponEntityData  // 包装"雷达航迹"
```

**统一"武器瞄准对象"的两种可能来源**：可能是**真实存在、已加载的游戏实体**，
也可能是**雷达探测到但对应实体尚未真正生成/加载的目标**（如超远距离来袭导弹，
雷达已追踪但未进入渲染距离）。武器系统需对两种情况一视同仁地计算瞄准/命中，
此抽象让上层代码无需关心"目标到底是真实体还是纯雷达数据"。

**至此，全项目发现三个"统一双重表示"的适配器模式**：
1. `LaunchingItemWeaponType`：统一导弹武器标签 vs 火炮武器标签
2. `MissileLaunchingItemViewOfGunLI`：统一导弹发射项 vs 火炮发射项（真正的Adapter）
3. `WeaponEntityData`：统一真实游戏实体 vs 雷达追踪航迹

这是原作者一以贯之的架构手法——**用适配器/密封类统一表面上不同、但本质相似的
概念**，让上层业务逻辑无需关心底层的具体来源。

## 7. 其余次要发现
- `InputFile`/`OutputFile`：标准UTF-8文件读写包装，try-catch+printStackTrace的
  简单错误处理，无特殊架构信息
- `KotlinUtil`剩余部分：AABB碰撞箱按朝向旋转(`convertSouthFrontAABBWithFetchingForBlockCollision`)、
  坐标归一化(`normalization`)、`currentWorld`（根据客户端/服务端获取对应World
  对象的标准工具）——支撑性工具函数，无新架构信息
- 反编译中再次出现的已知artifact：`"$VF: Unable to resugar constructor"`（这次
  是构造函数调用而非循环，同一系列反编译显示缺陷的变体，不影响实际逻辑理解）

## 8. toolStruct 模块精读 100% 完成总结

**全部56个类精读完毕**（第一批19个接口契约 + 第二批13个基础工具 + 第三批14个
本批 + 此前已在其他模块精读时覆盖的10个：Coefficients/NanBlocker/LateInitArray/
TickRunnerImpl/TickRunnerKt/MissileLaunchingItem/MissileUpdateItem/GunLaunchingItem/
GunLIId/MissileId）。

**核心技术亮点总结**：
1. `Coefficients`手写最小二乘拟合 + `NanBlocker`诊断闭环（此前已精读）
2. `CMath`自建查表法三角函数库（本批新发现，性能优化）
3. `MutableIterableKt`+`NextOp`：checkIsSpited双向遍历算法的完整实现基础
4. 三个"统一双重表示"适配器模式（`LaunchingItemWeaponType`/
   `MissileLaunchingItemViewOfGunLI`/`WeaponEntityData`）
5. `NormalNetworkData`确认CD设备发现是动态端口图遍历，非静态缓存
6. `UnicodeFontRenderer`暗示GUI支持日语文字（呼应USN+JMSDF双线建模判断）

**已确认非bug的反编译artifact模式再次出现**：多处`$VF: Unable to resugar`
标记（循环和构造函数两种变体），进一步巩固"Vineflower对某些控制流重建有
系统性问题"的方法论结论。

**"性质混杂"的最终定性**：`01_module-map.md`最初标注toolStruct"性质混杂，
需要拆分文档归属"——精读完毕后确认：这个包确实同时包含纯粹工具类（vector风格
的辅助函数、IO包装、GUI辅助）和深度耦合的领域逻辑（发射项管理三层结构、
适配器模式、NormalNetworkData），**重写时建议按本文档系列的分类拆分包结构**，
不宜作为单一"utils"包处理。