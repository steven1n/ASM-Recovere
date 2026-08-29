# radar 模块 — 核心引擎深度精读（第一批：4个核心/基类文件）

> 精读来源：EntityRadar, IRadarAntenna, TileSPY1D, TileSurfaceRadarBase。
> 这批发现了全项目雷达探测算法的真正主引擎（EntityRadar.updateRadar），
> 此前只知道CD每tick调用它，从未深入过内部实现。

---

## 1.【核心发现】EntityRadar.updateRadar — 全项目雷达探测的真正驱动引擎（830行单例）

### 层1：周期性全量重扫 + checkIsSpited真正的触发点

```kotlin
if 距上次全量扫描已过 ASMConfigCore.rsUptime tick(可配置):
    对所有ComplexServerRadarEntityData调用 checkIsSpited(...)   ← 编队分裂检测的真正触发点！
    更新所有有效编队
    检查现有雷达目标: if trNo==-1 或 丢失时长>=ASMConfigCore.rsLost: 判定丢失
```
**找到了ComplexServerRadarEntityData.checkIsSpited（编队分裂图论算法）的调用来源**
——不是每tick触发，而是按可配置周期(rsUptime)触发全量重扫时调用一次。

### 层2：预算式分批实体扫描——真正的"探测"发生地

```kotlin
if 尚未完成全量扫描:
    每tick只处理 ASMConfigCore.rsUpdateCount 个实体(预算限流)
    处理骑乘链(玩家骑怪骑怪...递归展开)
    分配EntityBasicInfo(Ally+trackNo)，新实体则createTrackNoAndAlly
    调用 getEntityVisibleRadarSystems(entity, radarSysteminfos)
    有雷达系统能看到: 创建/更新SingleServerRadarEntityData
```
"雷达怎么把游戏世界实体变成雷达目标"的完整流程，与CD自动目标分配同款"分摊到
多tick、避免卡顿"的预算限流哲学。

### 层3【重要性能优化】getEntityVisibleRadarSystems

```kotlin
候选 = radarSysteminfos.filter { it.tileCD.radarEnabled }
舰队分布范围 = (maxX-minX候选CD坐标) + (maxZ-minZ)
if 舰队分布范围 >= 10000:  // 舰队分散得很开
    候选按到目标实体距离排序(从近到远)   // 先查近的，提前退出优化
for 候选 in 候选:
    for antenna in 候选.radarAntennas:
        if antenna.canSeeEntityAt(目标位置, 目标实体): 命中
```
**明确的性能优化**：数据链网络里舰船分布超过10000格时，先按距离排序优先检查
最近的雷达系统（最可能命中，提前退出），而非无脑挨个检查全部连接的雷达系统。
这是"多舰协同/Link11共享雷达画面"在大规模场景下的性能考量。

### 层4：BMD专用目标的独立处理路径

```kotlin
for bmdExtraInfo in 携带BMD扩展信息的RadarSystemInfo:
    for targetId in bmdExtraInfo.bmdTargetEntityIds:
        if bmdExtraInfo.bmdRadar.canSeeEntityAt(...):
            单独创建/更新该BMD目标的雷达追踪
```
**BMD目标走完全独立的检测路径**，不与普通实体扫描混合——印证datalink模块发现
的`BmdExtraRadarInfo`（预测落点+命中时间的数据链扩展）在这里被真正消费，是
"跨舰共享BMD弹道数据"机制的落地实现。

### 收尾：一次性订阅+每10tick同步

```kotlin
finally: (临时订阅onAdd/onRemove/onModification收集变更，处理完立刻退订)
if worldTime % 10 == 0:
    有变更则打包RadarDataUpdateMessage
        发给所有shareRequestedEDP订阅玩家
        同时通知所有RadarDataRecorder(录像系统)
```
**证实实时网络同步和录制/回放系统共用同一套事件流**，都由这个函数驱动。

## 2. IRadarAntenna — 极简的"能否看见"契约

```kotlin
interface IRadarAntenna { fun canSeeEntityAt(pos: Vec3D, entity: Entity): Boolean }
```
`TileSurfaceRadarBase`(OPS20/24B/28/SPS49公共基类)直接实现此接口——**这条链路
比SPY1D简单**：表面搜索雷达可独立探测，不需要像SPY1D那样通过TileUYK43_SPY1D
聚合代理才能工作。

## 3.【确认】TileSPY1D vs TileUYK43_SPY1D的分工——罗德里格公式的实际游戏应用

```kotlin
// TileSPY1D(单个雷达面)
fun getPosDiff(meta: Int): Vec3D =
    Mat3x3D.rotateMatrix(角度, Vec3D(0,1,0)).times(Vec3D(0, 0.5, 2.5))
```
**确认Mat3x3D.rotateMatrix（罗德里格公式）不只是数学库摆设，而是实际用于计算
"4个雷达面各自该摆在方块的哪个位置"**——根据方块朝向(meta)用旋转矩阵算出每个
面相对中心的偏移坐标。真正的探测逻辑(canSeeEntityAt)在TileUYK43_SPY1D(聚合
代理)里，TileSPY1D(单个面)只负责物理定位和通电状态。

## 4. TileSurfaceRadarBase — 表面雷达的自动断连保护

```kotlin
fun doSomethingPhase():
    if 通过uykPort→TileUYK44SurfaceRadar→cdPort 追溯不到CD:
        自动停止天线旋转电机(setRotateONOFFSer(false))
```
与UYQ21/ADS"接线断了自动回退未配置状态"同一套设计哲学的延伸。

## 5. 待续（radar剩余31个类）
- `radar.lsd`(7个文件，雷达显控台，体量最大子包)
- `radar.spy1d_V5` / `spy1d_V6` / `sps49` / `ops28` / `ops24b` / `ops20`
  (6个具体雷达型号，各4文件，预计高度模板化)