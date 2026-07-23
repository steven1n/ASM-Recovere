# TargetPosCreator — 目标轨迹预测（拦截闭环最后一块）

> 精读来源：`machineI/uyk43/TargetPosCreator.kt`（与CD同包，是CD拦截解算专用组件）。
> 拦截闭环：predictedSpeed(速度) + calcTimeToCollision(碰撞时间) +
> canHitTarget(发射决策) + **TargetPosCreator(目标预测)** = 完整。

---

## 1. 核心思想：多项式回归拟合历史轨迹 + 外推预测未来

不是简单的"匀速直线外推"，而是**曲线拟合预测**。从目标的雷达历史数据拟合出
多项式系数，再外推未来位置。三个自由度（X/Y/Z）分开用不同模型建模。

## 2. invoke 工厂方法：从目标状态构造预测器

```kotlin
invoke(target, worldTime, posX, posZ, missilePos, age, nan): TargetPosCreator?
    # Y轴(高度)：拟合成关于时间的2次多项式
    coefficientsOfY = target.getCoefficientsOfNThDegreeFunctionOfY(2, worldTime, age)
    if null: return null   # 拟合失败 → CD收到null → 返回CantPredict

    xSpeed = target.getXSpeedAverage()
    zSpeed = target.getZSpeedAverage()
    if xSpeed==0 && zSpeed==0:  Movies.NotMoving（静止）
    else if |zSpeed| < |xSpeed|:  # X是主运动方向
        Movies.MoviesX; speedXZ=xSpeed
        coefficientsOnXZ = 拟合 Z关于X的1次函数
    else:                          # Z是主运动方向
        Movies.MoviesZ; speedXZ=zSpeed
        coefficientsOnXZ = 拟合 X关于Z的1次函数
```

**三维分离建模的巧妙之处**：
1. **高度Y用2次多项式**（关于时间）：飞行器爬升/俯冲有加速度，高度随时间呈抛物线，
   2次多项式恰好捕捉。
2. **水平面XZ用"主轴降维"技巧**：不直接用时间预测X和Z（转弯时不稳定），而是选
   速度大的轴作自变量，拟合另一轴对它的依赖。这把轨迹预测从**时间域转到空间域**，
   更稳定地捕捉航迹的空间形状（曲线航迹在XZ平面的投影），避免时间参数化的不稳定。

## 3. distanceAt(time)：按运动状态外推

```
NotMoving:  X/Z不变(当前位置), Y=多项式(time+age)  # 静止目标仍可垂直升降
MoviesX:    X = posX + speedXZ*time    # X匀速外推
            Z = 多项式(X)              # Z由X决定(轨迹形状)
            Y = 多项式(time+age)
MoviesZ:    Z = posZ + speedXZ*time    # Z匀速外推
            X = 多项式(Z)
            Y = 多项式(time+age)
```
返回相对missilePos的距离向量Vec3D（预测目标未来位置 - 导弹发射点）。

## 4. NanBlocker 全貌（贯穿拦截系统的NaN监控）

distanceAt结尾的nanBlocking块：算出预测位置后检查X/Y/Z是否NaN。若有NaN：
- 用 `Thread.currentThread().stackTrace[1]` 记录触发位置的栈帧
- 调用 `blocker.nan(信息, 栈帧)` 报告
- **仍返回含NaN的值**（不阻断，只记录）

**NanBlocker是贯穿整个拦截解算的NaN监控基础设施**：在每个可能产生NaN的计算点
（多项式外推、除法、开方）埋点，一旦NaN出现就记录来源栈帧，方便调试"为什么这次
拦截解算失败"。成熟的数值调试设计（对应CD的 canHitTarget 里 `Closeable NanBlocker`）。

## 5. 依赖的组件（待后续精读）
- `Coefficients`（toolStruct）— 多项式系数容器，`calculate_impl` 求多项式值。
  注意 `calculate-impl` 的 `-impl` 后缀说明 Coefficients 是 **inline class(value class)**。
- `ServerRadarEntityData.getCoefficientsOfNThDegreeFunctionOfY/XZ/ZX` —
  从雷达历史数据做多项式回归拟合（最小二乘？）。这是目标预测的数据来源，
  在 radarEntity/server 模块，精读该模块时必看。
- `getXSpeedAverage/getZSpeedAverage` — 目标平均速度。

## 6. 拦截闭环完整总结

至此Aegis拦截系统的完整数学链条已全部精读：

```
1. 探测: 雷达获取目标历史轨迹点 (radarEntity)
   ↓
2. 目标预测: TargetPosCreator 用多项式回归拟合轨迹，外推未来位置
   - Y高度用2次多项式，XZ用主轴降维拟合
   ↓
3. 导弹速度: predictedSpeed 分段多项式(真实弹道拟合)，按高度分层
   ↓
4. 碰撞解算: calcTimeToCollision 数值积分求相遇时间(两级扫描+梯形积分)
   ↓
5. 发射决策: canHitTargetEntityByMissileWhenLaunch 推演能否命中
   - 前置点拦截(打预测相遇点) + 射程包线 + 5种交战判定
   ↓
6. NaN监控: NanBlocker 贯穿全程，埋点记录数值异常
```

**技术水准结论**：这是一套完整的"探测→预测→解算→决策"防空拦截系统，用了
多项式回归、数值积分、分段弹道拟合、前置点拦截、NaN防御等真正的工程方法。
建模精度远超一般Minecraft mod，达到了简化航空航天仿真的水平。