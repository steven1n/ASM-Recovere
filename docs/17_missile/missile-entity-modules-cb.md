# missile 模块 — 核心/基类 + item 精读（missile模块100%完成）

> 精读来源：MissileQueItem, MissileTarget, MissileTargetEntity,
> MissileTargetEntityClient, MissileTargetEntityServer, MissileTargetPosition,
> 以及missile.item全部15个类（MissileCanister13/14/15/214/21/25Item,
> MissileCanisterItem, MissileESSMItem, MissileItem, MissileSM2Block4Item,
> MissileSM2Item, MissileSM3Item, MissileSRBOCItem, MissileTcTMItem, MissileVLAItem）。

---

## 1.【悬案闭环】MissileQueItem — "80tick发射延迟"的真正实现

```kotlin
class MissileQueItem(missileID, target, tileCD, tileV, Cell, type) {
    wait: Int = 80   // 构造时即为80

    fun tick() {
        wait--
        if (wait<=0):
            if target是实体: tileCD.launchSer(tileV, missileID, target.target, cell, type)
            else if target是固定坐标: tileCD.launchSer(...)
            tileCD.removeMQI(this)   // 完成后移出队列
    }
}
```

**这就是最早精读TileUYK43_CD.canHitTargetEntityByMissileWhenLaunchWithDistance时
看到的`missileAgeOffset=80tick`（"发射响应延迟补偿"）的真正具体实现！** CD决定
发射导弹时不是立刻发射，而是创建MissileQueItem，wait从80倒数到0才真正调用
`tileCD.launchSer(...)`执行发射。模拟真实VLS"计算机决策→舱门打开→导弹点火"
的机械/电子响应延迟，而CD拦截解算在决策阶段就已把这80tick延迟计入预测计算。

**这条线索从逆向工程最早期的CD核心算法精读，一路串到现在missile模块的收尾，
首尾呼应，彻底闭环。**

## 2. MissileTarget — 干净的Client/Server分离密封类

```kotlin
sealed class MissileTarget : Serializable { abstract val position: Vec3D }
data class MissileTargetPosition(target: Vec3D) : MissileTarget         // 固定坐标目标
sealed class MissileTargetEntity : MissileTarget()                      // 实体目标(抽象)
data class MissileTargetEntityServer(target: ServerRadarEntityData) : MissileTargetEntity()  // 服务端
data class MissileTargetEntityClient(target: ClientRadarEntityData) : MissileTargetEntity()  // 客户端
```

与反复见过的"Client/Server分离表示"同一设计语言的延伸——目标可以是固定坐标，
也可以是实体（区分服务端权威数据和客户端展示数据）。

**`writeData`的统一处理技巧**：服务端目标写数据时，先把ServerRadarEntityData
转换成ClientRadarEntityData格式再序列化——无论哪端写，网络传输格式统一，读取
端不需区分来源。

**`MissileTargetEntityServer`显式禁用Java默认序列化**（writeObject/readObject
都抛"serialize unsupported"异常）——强制走自定义writeData/readData，防止误用
Java原生序列化导致数据格式不一致的防御性设计。

## 3. missile.item — 确认是纯粹的空壳委托类（15个类）

```kotlin
class MissileSM2Item : MissileItem(MissileType.SM2)
class MissileESSMItem : MissileItem(MissileType.ESSM)
class MissileCanister13Item : MissileCanisterItem(MissileType.CANI13)
// ... 15个几乎一模一样的单行类
```

确认此前判断——这15个类**无任何逻辑**，纯粹"把一个Item实例和一个MissileType
枚举值绑定"的标记类，`MissileItem.getMSType(item)`能反查物品对应的导弹型号。
纯机械性样板代码，**重写建议**：用统一的参数化类+工厂方法替代15个几乎相同
的子类，避免维护15份重复代码。

## 4. 关于missile.client.renderer

本批材料未出现相关内容，可能该子目录在提取脚本配置中未生成对应材料，或
体量过小/内容不足以被判定为"算法密集"。**待确认**：如需要，可单独检查
`~/IdeaProjects/ASM-Recovere/decompile_clean/asm/missile/client/` 目录是否
存在需要精读的渲染逻辑。

## 5. missile 模块（含missile.entity）精读 100% 完成 —— 全模块总结

**missile模块全部子部分精读完毕**：
- missile.entity（8/8文件）：checkHit近炸引信、EntityMissileBase身份重建机制、
  motion()跨音速空气动力学仿真（全项目技术含量最高发现）、EntitySM2/EntityTcTM
  完整实现
- missile核心（6个类，本次）：MissileQueItem(80tick延迟悬案闭环)、
  MissileTarget密封类体系
- missile.item（15个类，本次）：纯标记类，无逻辑

**跨越整个精读历程的悬案闭环**：从最早的TileUYK43_CD.calcTimeToCollision
（发现missileAgeOffset=80tick的存在但不知具体实现），到toolStruct的
MissileUpdateItem/MissileLaunchingItem辨析，再到今天的MissileQueItem——
三层数据结构（交战意图/物理状态/调度凭证）现在全部对应到了具体实现，
这是本次逆向工程里跨度最长、也最令人满意的一次线索闭环。

**待重建的明确清单（missile模块相关）**：
1. SM-3/ESSM/SM2Block4/SRBOC/VLA需要：完整的EntityXXX类
   （参照EntitySM2/EntityTcTM模式）+ motion()所需的m(质量)/Th(推力)/CD0(阻力系数)
   三元组推进参数（可复用通用的Cd(Mach)跨音速曲线，只需自定义质量/推力曲线）
2. TcTM爆炸半径可能需要重新平衡（当前比SM-2更大，可能不符合"训练弹"定位）
3. missile.item的15个空壳类可考虑合并为参数化实现