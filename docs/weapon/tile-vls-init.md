# TileVLS.init() — VLS初始化核心逻辑精读

> 这是此前Vineflower反编译失败、通过CFR补救后才能读到的方法（见
> weapon_VLS与收官.md第5节的技术债记录）。CFR产出为Java语法，变量名较乱
> （i2被同时用作变量名和循环计数，itemStackArrayArray被反复复用），但
> 整体逻辑可读。

---

## init() 完整逻辑

```
输入: vlsData(该VLS型号具体数据接口), maxStackSize(总格数上限), name(显示名)

size = maxStackSize
size = (size/8) * 8   // 向下取整到8的倍数！确保总格数一定是8的整数倍
si8 = size / 8          // 模块数量 = 总格数/8

# 第一步：初始化物品栏——二维结构[模块][模块内格子(0-7)]
itemStack = Array(si8) { Array(8) { null } }

# 第二步：根据已有物品初始化每格发射状态
for i in 0 until inventorySize:
    is = itemStack[i/8][i%8]
    cellMissileStatus[i] =
        if (is==null 或 是储运罐类型): NONE
        else: STARE   // 格子里是真实导弹(非罐子)时，初始状态设为STARE

# 第三步：舱门相关数组，按size+si8分配（+si8余量含义待确认）
cellAngleList = FloatArray(size + si8)
cellOpenList = CellOpen数组(size + si8)
cellOpenTimeList = IntArray(size + si8)

# 第四步：重新初始化cellMissileStatus为全NONE（覆盖了第二步的结果！）
cellMissileStatus = Array(size) { NONE }

# 第五步：构造Module对象数组，每个Module包一组8格物品
modules = Array(si8) { i -> Module(itemStack[i], i) }
initModule()   // 触发所有模块初始化(此前读过的Module.init()，统计多数派型号)

customName = name
inventorySize = size
accessibleSlotsFromSide = IntArray(size) { it }   // 每个槽位对自己可见，无侧面限制
```

## 关键发现

### 1.【重要修正】STARE状态的真实含义——"已装弹待命"，非"末端寻的"

```kotlin
cellMissileStatus[i] = if (是null 或 是罐子): NONE else STARE
```

**这修正了此前对STARE状态的猜测**——格子里预装真实导弹（非罐子物品）时，
初始状态直接是STARE，不是NONE。结合CellMissileStatus完整序列
(`NONE→Lunch→Lunched→STARE→Explode`)，这暗示**STARE更可能是"格子已装弹、
待命瞄准"状态**（"stare"字面意为凝视/待命），表示导弹已装填、系统正"盯着"
它随时可发射，**而不是"发射后的末端寻的阶段"**（此前在network.missile
精读时的猜测）。这个理解修正了之前的记录，待后续读到STARE状态的实际转换
触发点时进一步验证。

### 2.【疑似问题】cellMissileStatus被覆盖两次，第二步计算结果从未被使用

代码先按inventorySize初始化一次cellMissileStatus（第二步，正确计算了
STARE/NONE），然后立刻又按size重新创建一次全NONE的数组（第四步），**把第
二步辛苦算出来的状态直接覆盖掉了**。

**这看起来是一个真实的逻辑缺陷或未完成的重构痕迹**——第二步的计算结果实际上
从未被使用（所有格子最终都以NONE状态启动，不管预装了什么物品）。**待办**：
如果重写时想保留"预装弹药格子初始状态为STARE"这个设计意图，需要移除第四步
这次多余的覆盖，否则该行为会永久失效。**建议用javap核对字节码确认这是否
真实存在于原始编译产物中**（排除CFR反编译artifact的可能性，虽然这次是简单
的顺序赋值语句，不涉及循环resugar，可信度较高，但按项目一贯的"验证优先"
原则仍建议交叉核实）。

### 3.【待确认】size+si8的舱门数组余量

三个舱门相关数组(cellAngleList/cellOpenList/cellOpenTimeList)都分配了
`size + si8`（总格数+模块数）大小，而非单纯的size。推测多出的si8可能对应
"每个模块自己有一个额外的、代表整个模块的舱门状态"（模块级总舱门，区别于
单格舱门），但缺少更多上下文无法确认，标记为待验证。

## 待续
- `func_145845_h`(482行, updateEntity主循环)
- `mqiLaunchSer`两个重载(712/750行，真正的发射逻辑：打固定坐标 vs 打雷达实体)
- `launchCellOpen`(685行，舱门开启动画触发)

---

# func_145845_h 精读（482-604行，updateEntity主循环：舱门动画+发射状态机）

## 完整逻辑

```
遍历所有格子(cellOpenList.length个):
    switch (当前格子CellOpen状态):

    case Open(舱门正在打开):
        计时器递增
        if 已开≥15tick:
            if i>31(模块级/额外余量格): 角度减4.5°/tick(快转)
            else: 角度减2.25°/tick(慢转)
        if 角度到-90°(完全打开): 状态→Opened, 角度锁-90°

    case Close(舱门正在关闭):
        角度往回转(同样区分快转/慢转)
        if 角度回0°: 状态→Closed, 清零计时器

    case Opened(已完全打开——发射尾焰特效主战场):
        计时器递增
        if i超出inventorySize(模块级舱门！印证init()的+si8余量用途):
            if 计时>=620 && 该模块所有单格已关闭: 模块级舱门→Close
        else:
            status = 该格发射状态(STARE/Lunch/Lunched/Explode)
            if 计时>=600:  # 开舱600tick后强制回收
                舱门→Close
                if 之前是Lunched: 状态→STARE   # 发射完成后循环回"待命"！
                if 之前是Lunch: 报错"无法连接服务器，请重启"
            elif 状态在(Lunch,Explode)区间 && 客户端:
                # 尾焰粒子特效，分三阶段逐渐减弱
                pos = ivlsData.getFlueGasPos(i)
                if 计时[140,440): 强度3→0递减(每100tick降一级)，三层粒子
                if 计时[120,140): 强度3(最大)，三层粒子

    case Close(等待关闭确认):
        if 角度<0: 状态→Close(进入正式关闭动画)

# 收尾
所有Module.tick()
发射冷却计时器递减
```

## 关键发现

### 1.【解开悬案】size+si8余量 = 模块级舱门（与单格舱门分层管理）

**确认了init()分析时标记的"待确认"疑点**：`i >= inventorySize`(模块索引)
时处理的是"整个模块的总舱门"，与单格舱门(`i < inventorySize`)是分开管理的
两层状态机。真实VLS确实有"整组舱门"和"单管舱门"两级结构，合理的物理还原。

### 2.【印证修正】Lunched→STARE的循环，证实STARE是"待命"而非"末端"状态

```kotlin
if (计时>=600 && 之前状态==Lunched): 状态→STARE
```
**直接证实上一轮对STARE的修正是对的**——导弹发射完成(Lunched)后，格子状态在
开舱600tick冷却后**回到STARE(待命)**，而非保持某个"末端"状态。形成合理循环：
`装弹待命(STARE)→发射中(Lunch)→已发射(Lunched)→[600tick冷却]→重新待命(STARE)`
——空格子等待重新装填，状态机先标记为"待命"。

### 3. 诚实的运维容错设计——Lunch状态卡住的报错处理

```kotlin
if (之前状态==Lunch): Tool.sendChatMessage("ASM: I Can't Connect Server! Please ReStart!")
```
若格子处于"正在发射(Lunch)"中间状态超600tick仍未转为Lunched（可能因网络/
逻辑异常卡住），系统**主动报错提示玩家重启**——诚实的容错设计，不假装能自动
恢复，而是给出明确指引。

### 4. 尾焰粒子特效的三阶段强度时间轴

```
计时120-140: 强度3(最大，三层粒子不同角度扩散) —— 点火瞬间浓烟滚滚
计时140-440: 强度3→0线性递减(每100tick降一级) —— 逐渐消散
```
模拟真实导弹点火瞬间浓烟最大、随后逐渐消散的物理过程，讲究的视觉时间轴设计。

## 待续
- `mqiLaunchSer`两个重载(712/750行，真正的发射触发逻辑：打固定坐标 vs 打雷达实体)
- `launchCellOpen`(685行，舱门开启动画的触发点)

---

# mqiLaunchSer + launch + 收尾 精读（TileVLS 100%完成）

## 1.【决定性发现】mqiLaunchSer —— 只有SM-2和TcTM有真实的导弹实体类

```kotlin
fun mqiLaunchSer(uyk43Cd, launchingItem, missileID, term/target, cell, type): EntityMissile? {
    pos = ivlsData.getCellPos(cell)
    k = when (type) {
        SM2  -> EntitySM2(uyk43Cd, this, cell, launchingItem, 位置, 目标, missileID, ...)
        TcTM -> EntityTcTM(同上)
        else -> Logger.error("TileVLS mqiLaunchSer() $type isn't set!")   // 其余型号直接报错，不生成实体！
    }
    world.spawnEntity(k)
    itemStack[模块][格子] = getCanister(type)   // 换成空罐子外观
    modules[模块].setLaunched(格子)
    return k
}
```

**目前关于"占位型号完成度"最直接、最确定的证据。** 此前通过参数(maxFlightLong=-1
等)和缺少predictedSpeed override推断SM-3/ESSM/SM2Block4/SRBOC/VLA是"占位"，
那还只是"性能参数没配"。**这次看到的是更根本的缺失——这些型号连专属的
EntityXXX导弹实体类本身都不存在。** 若尝试发射SM-3，系统只打印错误日志，
什么都不会发生（k为null，后续spawnEntity/setLaunched作用在null上，是潜在的
静默失败点）。**这比"占位型号"更严重——是发射管线的最后一环直接缺失。**

**重写待办清单更新**：补全SM-3/ESSM/SM2Block4/SRBOC/VLA不仅需要完善
predictedSpeed弹道模型和性能参数，还需要**从零创建对应的EntityXXX导弹实体
类**（参照EntitySM2/EntityTcTM的模式）。

## 2.【解谜】launchCellOpen —— "共用排烟口"的真实VLS设计

```kotlin
fun launchCellOpen(cellNum):
    真实格子号 = deList[cellNum]
    打开该格舱门
    flueGasCell = ivlsData.getCellFlueGasNam(cellNum)   // 查询共用排烟口编号
    if flueGasCell != -1:
        打开对应排烟口舱门(位置在 flueGasCell + inventorySize，即模块级舱门区)
```

**解开VLSModelBase里`vls_uptake_hatch.obj`(排烟口舱门模型)的真实用途**——
真实Mk41 VLS确实"多个发射管共用一个排烟通道(uptake)"，不是每管各自排烟。
某格发射时联动打开它所属的"共用排烟口"（存于模块级舱门区），可能被同模块
内多格共享。相当讲究的物理还原。

## 3. launch(MoNum, cell, msType) — 发射编排入口，两级冷却确认

```kotlin
fun launch(模块号, 格子, 导弹型号):
    modules[模块号].moduleLaunch(格子%8, 型号.launchCoolTimeModule)   // 模块级冷却
    launchCellOpen(格子)                                              // 舱门+排烟口动画
    launcherTimer = 型号.launchCoolTimeVLS                            // 整个VLS公共冷却
```
确认`launchCoolTimeModule`(单模块冷却)和`launchCoolTimeVLS`(整个VLS冷却)是
两个粒度的冷却时间，均来自导弹型号自身参数（印证LaunchableMissileType字段
的实际用途）。无参`launch()`是空实现，仅满足TileLauncherBase接口契约。

## 4. NBT持久化 — 角度的定点数编码

```kotlin
保存: a0=floor(角度), a1=(角度%1.0)*100   // 整数部分+小数部分(放大100倍)分开存
读取: 角度 = a0 + a1/100.0
```
把浮点角度拆成整数+定点小数分别存NBT的技巧，可能是历史遗留的保守写法
（避免浮点数精度在存档间不一致，或早期NBT工具链对float支持的兼容性考虑）。

## 5.【确认】setPower — 600tick电源切换冷却

```kotlin
fun setPower(power):
    if changeTimer!=0: return
    if 状态未变: return
    power=power; changeTimer=600   // 切换后600tick(30秒)内不能再切
    tileCD?.handleOnOffVLS()   // 通知CD"VLS电源状态变了"
```
解释了updateEntity里changeTimer递减逻辑的用途——VLS通断电有30秒冷却，防止
频繁开关。`getPowerCategory()=PowerCategory.WeaponMissile`确认VLS的电力分类。

## 6. IInventory实现 — 物品栏变化即时触发Module重新统计

每次takeItem/putItem修改itemStack后立刻调用`modules[cw].init()`——确认
Module.init()（扫描内容统计多数派型号）是**响应式的**，玩家手动放入/取出
导弹都会实时重新计算模块的代表型号和库存量，不只是初始化时算一次。

## 7. TileVLS 精读 100% 完成总结

**1134行全部精读完毕**（含此前CFR补救+本次分3轮精读）。核心贡献：
1. 解开size+si8(模块级舱门)、STARE状态真实含义(待命而非末端)两大悬案
2. 发现cellMissileStatus被覆盖两次的疑似bug（预装弹药初始状态设计从未生效）
3. **决定性确认**：SM-3/ESSM/SM2Block4/SRBOC/VLA不仅弹道模型缺失，
   连EntityXXX导弹实体类本身都不存在——发射会静默失败
4. 解开共用排烟口(uptake)的真实VLS设计
5. 确认两级冷却(模块级+VLS级)、600tick电源切换冷却、定点数角度编码等细节

**weapon模块（含TileVLS完整精读）技术债状态**：
- [x] TileVLS.init()的CFR补救与精读 — 已完成
- [x] WeaponType枚举修正 — 已完成
- [ ] cellMissileStatus二次覆盖疑似bug — 待javap验证（简单赋值语句，可信度较高）
- [ ] SM-3/ESSM/SM2Block4/SRBOC/VLA的EntityXXX实体类 — 明确的开发任务，
  需参照EntitySM2/EntityTcTM实现模式从零创建