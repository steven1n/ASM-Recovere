# ComplexServerRadarEntityData — 深度精读（全项目最大文件，929行/88.5KB）

> 精读来源：`radarEntity/server/ComplexServerRadarEntityData.kt`。
> 编队/复合目标追踪的核心实现，与Single共同构成ServerRadarEntityData体系。

---

## 1. 核心定位：基于距离的自动编队聚类系统

```kotlin
tryRegisterEntity(candidate):
    if entityList中任意成员与candidate距离 < 5格:
        registerEntity(candidate)   // 自动加入编队

isNotValidComplex(): entityList.size() in {0, 1}   // 少于2个成员不算真正编队
```
真实雷达"航迹合批"的简化建模——距离足够近的多个目标被合并识别成一个航迹点。

## 2. update() — 编队位置是全体成员的质心

```kotlin
update(worldTime, config):
    avgPos = entityList.map { it.entityPos }.average()   // 调用vector.average()
    super.update(avgPos, worldTime, config)                // 质心纳入历史缓冲区
    resetVisibleSystems()
```
**解释了`vector/UtilKt.average()`的实际用途**——编队"位置"是全体成员的几何中心，
这个质心被喂进基类的历史缓冲区，参与`TargetPosCreator`轨迹预测。**对CD的拦截解算
而言，一个编队就是单一运动质点（质心），不管内部有多少个体成员。**

`entityHeight`（编队高度）= 全体成员`(entityPos.y + entityHeight)`的最大值 减去
全体成员`entityPos.y`的最小值——即编队的"包围盒高度"。

## 3.【重大发现】checkIsSpited — 基于连通分量的编队分裂检测（图算法）

方法名应为"checkIsSplit"的笔误。**此方法Vineflower反编译完全失败**（同样的Kotlin
插件bug），但原始字节码可读，通过追踪指令序列可还原算法逻辑：

```
输入: createComplex（工厂函数，用于创建新Complex对象）

entitySet = entityList可变副本（先按某条件removeIf过滤）
processedSet = 空集合（已分配到某簇的成员）

while entitySet非空:
    取entitySet中第一个成员作为种子
    cluster = [种子]  （用NextOp.Next/Previous实现的双向遍历列表结构）
    while cluster未遍历完:
        取出node
        if node仍在entitySet里（未被其他簇抢先处理）:
            entitySet.remove(node); processedSet.add(node)
            for near in node.getNearEntities():
                if near不在processedSet 且 不在cluster里:
                    cluster.add(near)     // 继续BFS/DFS扩展当前簇
    （cluster即一个连通分量，用createComplex()包装成新Complex对象）
```

**这是标准的图论"连通分量"算法（BFS/DFS变体），应用于"距离邻近关系"图**。
`checkIsSpited`语义：周期性检查编队是否因成员散开而"分裂"成多个互不相连的子群，
若是，把每个连通子群拆分成独立的新Complex对象。

**与`tryRegisterEntity`构成完整的一对操作**：
- 靠近时：`tryRegisterEntity`自动把新目标并入已有编队
- 散开时：`checkIsSpited`检测连通性断裂，拆分成多个独立航迹

**技术水准评价**：不是简单的距离判断，而是构建完整邻接图做连通分量分析，处理
"一群目标飞行中逐渐散开，雷达应重新识别为多个独立航迹"这种真实雷达系统的复杂
行为——**这是继CD拦截解算、LaunchingItem统一抽象、Cable端口协议、CoreMod字节码
注入之后，第七个体现原作者扎实工程能力的证据**，而且是目前发现的算法复杂度
最高的单个方法之一（真正的图论应用）。

## 4. 网络同步细节

`registerEntity`在加入编队时会发送`AllyShareMessage`网络包，同步该实体的敌我
状态给"请求共享数据的玩家"（`shareRequestedEDP`）——呼应此前cable/network模块
发现的"按需/按订阅同步"设计哲学，不是无差别广播。

## 5. 待续

文件共929行，已深度精读约350行（核心聚类/分裂机制）。剩余部分（数据同步细节、
NBT读写、具体的网络消息处理等）体量仍大，如需要可继续分段精读，但核心算法
（聚类+分裂检测+质心追踪）已经吃透，这是本文件对整个拦截系统的贡献所在。