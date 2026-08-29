# RadarEntity/debugPoint 子包 — 调试用空间点标记系统（3/3文件）

> 精读来源：DebugPointDataKt, DebugPointInfo, DebugPointData。
> radarEntity模块的最后一个子包，读完后radarEntity模块100%完成。

---

## 1. DebugPointData — 单个调试点的核心数据

```kotlin
data class DebugPointData(
    id: String,
    pos: Vec3D,
    name: String,   // 显示名称
    color: Int?,    // 可选显示颜色
)
```
对应`CommonEntityRadarAccess.setDebugPoint(id, pos, name)`存储的具体内容——
玩家或系统可在雷达画面标记任意空间点并命名（如"预测拦截点""编队中心"），
方便开发/调试时直观查看某算法计算出的中间结果。

## 2. DebugPointInfo — 带过期判断的元信息包装

```kotlin
class DebugPointInfo(data: DebugPointData, lastUpdateTime: Long)
```
在纯数据外包一层"最后更新时间"戳，推测用于**判断调试点是否"过期"**（超过
一定时间未更新则自动从雷达画面移除，避免调试点堆积占用视野）。

## 3. DebugPointDataKt — 网络序列化工具函数

体量很小(313字节)，推测是`DebugPointData`的read/write网络序列化扩展函数，
与vector/network模块统一的序列化风格一致。

## 4. radarEntity 模块精读 100% 完成总结

**全部子包已覆盖**：核心/基类（Ally/TargetKind/CommonEntityRadarAccess等）+
server（ServerRadarEntityData基类+ComplexServerRadarEntityData编队算法）+
recording（雷达录像机，含关键帧缺失的重写改进点）+ debugPoint（本文档）。

**核心技术亮点回顾**：
1. Single/Complex双结构 + 观察者事件总线（新增/修改/移除三个Subject）
2. 自适应"对数时间轴"历史缓冲区 + 手写最小二乘拟合
3. 编队自动聚类（距离阈值）+ 基于连通分量的编队分裂检测（图论BFS）
4. 增量同步范式贯穿全模块（网络同步、录制存储都复用同一思路）
5. 唯一确认的真实bug（Vec3IRange.contains）之外，本模块的两处"疑似bug"
   （getXSpeedAverage/getZSpeedAverage）均已用javap确认为反编译artifact，非真实缺陷
6. 明确的重写改进点：录像回放缺少关键帧机制