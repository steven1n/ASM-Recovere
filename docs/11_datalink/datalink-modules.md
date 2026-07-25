# Datalink 模块 — Link11数据链完整精读（5/5文件）

> 精读来源：RadarSystemInfo, ILink11Member, Link11Channel, BmdExtraRadarInfo,
> Link11。这是network.link11一直引用但从未深入的模块本体，此次完整覆盖。

---

## 1. RadarSystemInfo — 数据链传输的"压缩摘要"设计

```kotlin
data class RadarSystemInfo(
    val pos: Vec3D,                            // 本舰位置
    val listSingle: List<SingleTargetInfo>,    // 单目标摘要(非完整ServerRadarEntityData)
    val listComplex: List<ComplexTargetInfo>,  // 编队目标摘要
)
```

**这是`CD.getRadarSysteminfo()`（updateEntity精读时提到"汇总雷达信息供Link11共享"）
的真实数据结构**——不是直接传输完整`ServerRadarEntityData`，而是先压缩提炼成
轻量摘要（只保留位置/track号/敌我状态等跨舰真正需要共享的字段，不含历史缓冲区、
多项式系数等只有本舰计算用的内部状态）。**合理设计**：数据链带宽有限，不应
传输"如何计算"的实现细节，只传"计算结果"。

## 2.【解谜】Link11Channel — 信道距离限制的具体实现

```kotlin
class Link11Channel(number: Int) {
    participated: MutableList<ILink11Member>

    fun getValidMembers(from: ILink11Member): List<ILink11Member> =
        participated.filter { it != from && it.pos.distance(from.pos) <= MAX_DISTANCE }
}
```

**这就是`ShowToastLink11ChannelTooFar`提示的触发依据**——Link11Channel不是简单
"信道内成员互相共享"，而是**每次查询"有效成员"时都做距离过滤**，超出
`MAX_DISTANCE`的成员即使同信道也不共享数据。是真实Link11视距/超视距通信距离
限制的简化建模。

## 3.【重大发现】BmdExtraRadarInfo — 专为弹道导弹防御设计的数据链扩展

```kotlin
data class BmdExtraRadarInfo(
    val trackNo: Int,
    val predictedImpactPoint: Vec3D?,   // 预测弹道导弹落点
    val timeToImpact: Int?,             // 预计还有多久落地
    // 威胁等级等其余字段
)
```

**揭示了Link11在BMD场景下的专门扩展**——普通`RadarSystemInfo`只共享"目标在哪、
敌是友"，但**弹道导弹威胁需要额外共享"预测落点"和"还有多久命中"这类更具体的
战术数据**。这是真实宙斯盾BMD协同作战"合作交战能力(CEC)"的核心——多艘配备BMD
能力的军舰通过数据链共享弹道解算结果，让未直接探测到来袭导弹的僚舰也能参与
拦截决策。**相当高级的战术系统建模，此前完全未被发现。**

## 4. ILink11Member — 数据链参与者的统一接口契约

```kotlin
interface ILink11Member {
    val pos: Vec3D
    val link11ChannelNum: Int
    fun getRadarSysteminfo(): RadarSystemInfo
    fun getBmdExtraRadarInfo(): List<BmdExtraRadarInfo>?  // 可选的BMD扩展
}
```
`TileUYK43_CD`实现的接口，现在看到完整契约——任何想接入Link11的设备都需提供
雷达摘要和可选的BMD扩展数据。

## 5. Link11 — 全局信道管理器（单例/companion）

```kotlin
object Link11 {
    channels: Map<Int, Link11Channel>
    fun init() { ... }              // worldUnload时重置的方法(ModAegisSystem.worldUnload调用)
    fun getOrCreateChannel(number): Link11Channel
    fun joinChannel(member, number)
    fun leaveChannel(member)
}
```
管理服务器上所有Link11信道的生命周期。`init()`印证了ModAegisSystem.worldUnload
的调用点——世界卸载时重置所有信道状态，避免跨世界/跨存档的信道数据残留。

## 6. datalink模块精读100%完成总结

**核心贡献**：
1. 解开了`ShowToastLink11ChannelTooFar`的触发依据（距离过滤逻辑）
2. 发现BMD专用的数据链扩展（弹道预测落点/命中时间共享）——CEC协同作战能力建模
3. 确认了"压缩摘要传输"的带宽优化设计
4. 完整的信道生命周期管理（全局单例+加入/离开/重置）

**与已读模块的关系**：
- 与`network.link11`（信道设置往返协议）形成完整闭环：network.link11管"怎么
  设置信道"，datalink管"信道内部怎么运作、谁能收到谁的数据、BMD场景额外共享什么"
- 与`TileUYK43_CD.updateEntity`第3步（Link11数据融合）呼应，现在完整理解了
  融合的数据来源和格式

## 7. 下一步
按"模块读完才切换"规则，下一批候选：`radar`（8个子包，具体雷达型号实现）、
`machineO`（14个子包）、`machineI.uyk44`、`weapon`、`missile.entity`、`gui`、
`gui.newGui`、`toolStruct`剩余部分、`radarEntity`剩余部分（recording/debugPoint）