# LaunchableMissileType — 导弹性能模型（技术含量最高的模块之一）

> 精读来源：`enums/LaunchableMissileType.kt`（基类）+ `MissileTypeSM2.kt`（override）。
> 这里发现了全项目最精细的建模：用真实弹道数据拟合的分段多项式速度模型。

---

## 1. 架构：sealed class + 策略模式

`LaunchableMissileType` 是密封基类，继承自 `MissileType`。每个导弹型号
（SM2/SM2Block4/SM3/ESSM/VLA/TcTM/SRBOC）是它的子类。基类定义完整性能参数契约：

```kotlin
sealed class LaunchableMissileType(
    name, memberID,
    maxHeight/minHeight,              // 拦截高度上下限
    minFlightLong/maxFlightLong,      // 最小/最大射程
    effectiveRange,                   // 有效射程区间(ClosedFloatingPointRange)
    interceptionStartRadius,          // 拦截启动半径(常规交战)
    interceptionStartRadiusOnBMD,     // 拦截启动半径(反弹道导弹模式，独立一套)
    destroySPD,                       // 摧毁所需速度(动能杀伤阈值)
    launchCoolTimeModule=20,          // 发射冷却(模块式)
    launchCoolTimeVLS=10,             // 发射冷却(垂发VLS)
) : MissileType(name, memberID)
```

**关键设计**：
1. **BMD模式独立拦截半径** — `interceptionStartRadiusOnBMD` 单独一套。反弹道导弹拦截
   与常规防空的交战几何不同，`getInterceptionStartRadiusPow2For(tileCD)` 根据CD是否
   处于 `OperatingMode.BMD` 返回不同拦截半径。
2. **destroySPD 动能杀伤阈值** — 导弹需达到足够速度才能摧毁目标（对应真实动能拦截弹
   如SM-3靠撞击动能而非战斗部）。
3. **预计算平方值** — init中预先算好 `interceptionStartRadiusPow2`、`effectiveRangePow2`，
   避免运行时反复开方（与全项目"用距离平方比较"的性能风格一致）。
4. **两种发射冷却** — 模块式(20 tick)与VLS垂发(10 tick)不同，VLS更快。

## 2. predictedSpeed — 真实弹道拟合的分段多项式模型（核心发现）

基类 `predictedSpeed` 返回0（抽象占位）。各型号override。**SM-2的实现是全项目
最精细的数学建模**：

```
SM-2.predictedSpeed(age, missilePos, targetPos):

  # 阶段1：助推段 (age <= 175 tick ≈ 8.75秒)
  if age <= 175:
      speed = 1.37e-4·age² + 0.122·age + 0.0495
      # 二次多项式，加速度递增的火箭助推段

  # 阶段2：中段 (175 < age <= 750)
  else if age <= 750:
      alt = targetPos.y + targetPos.minus(missilePos).getNormOnXZ()/50 + 600
            # 预测该时刻导弹高度（高抛弹道：水平距离越大高度越高）
      # speed = 关于age的三次多项式，系数又是关于alt(高度)的三次多项式
      # 即 speed = f(age, alt)，双变量高次曲面
      # 按高度分4段拟合：alt<6000 / <11000 / <18000 / >=18000
      speed = (a₃(alt)·age³ + a₂(alt)·age² + a₁(alt)·age + a₀(alt))

  # 阶段3：(750 < age <= 1000) — 未完整读取
```

**为什么速度依赖高度(alt)**：大气密度随高度变化。高空空气稀薄、阻力小，导弹维持
更高速度；低空阻力大，速度衰减快。原作者按大气分层（对流层/平流层等）分4个高度
区间分别拟合，因为不同高度层的空气动力学特性不同。

**系数来源**：那些 `1.04e-16`、`3.15e-12`、`2.25e-8` 等系数不可能手写，几乎必然是
**用真实SM-2导弹的速度-时间-高度数据，通过最小二乘等方法拟合出的多项式系数**。
这是航空航天级别的建模思路，出现在Minecraft mod里非常罕见。

**这解释了 calcTimeToCollision 和发射决策为何反复调用 predictedSpeed** —— 拦截解算
的精度完全依赖这个速度模型的真实性。各型导弹性能差异（SM-3能拦弹道导弹、ESSM近程
点防御等）都源于各自override的速度模型 + 性能参数。

## 3. 其他方法

- `canUseFor(launchingItem)` — 检查目标高度是否在 [minHeight, maxHeight] 内，
  即该型导弹能否用于打这个目标（高度包线检查）
- `toStringGUI()` — GUI显示名
- `Companion.getType(ordinal)` — 按序号取型号（枚举式访问）

## 4. 待办

- [ ] 读完SM-2 predictedSpeed 阶段3 (750<age<=1000)
- [ ] 对比 SM-3 / ESSM 的 predictedSpeed，看它们性能差异如何体现
  （SM-3应有更高速度/射程以拦弹道导弹）
- [ ] 提取各型号的性能参数常量表（maxFlightLong/destroySPD/interceptionStartRadius等）
  作为"导弹性能对照表"，这是理解武器系统平衡的核心数据
- [ ] `getNormOnXZ()`（vector包）— 水平距离，高抛弹道高度预测用
- [ ] 确认 MissileType(基类) 与 LaunchableMissileType 的关系（前者更通用？）