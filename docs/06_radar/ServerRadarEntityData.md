# ServerRadarEntityData（sealed基类）— 深度精读

> 精读来源：`radarEntity/server/ServerRadarEntityData.kt`（565行，sealed class，
> Single/Complex的共同基类）。这是雷达追踪算法的真正核心，直接为TargetPosCreator
> 提供数据来源。

---

## 1.【核心机制】自适应分辨率的"对数时间轴"历史缓冲区

```kotlin
posBuff: LateInitArray<Vec3D>(10)   // 位置历史，10槽位
spdBuff: DoubleArray(10)             // 速度历史
timeBuff: IntArray(10)               // 相对时间历史
buffEnabledLength                    // 实际填充槽位数
usingDataSize = 7                    // 实际参与计算的槽位数
```

`update()`核心逻辑：
```
每次更新：新样本写入槽位0
每5次更新(cntUP%5==0)：较老历史样本往后挪一格（压缩）
每30次更新(cntUP%30==0)：更大幅度重排（进一步压缩最老历史）
```

**近期历史保持高密度采样，越老的历史被逐渐压缩到越稀疏的时间间隔**——在10个
槽位的有限空间里，既能精确捕捉近期速度（密集采样），又能覆盖足够长时间跨度约束
轨迹曲率（稀疏但跨度大的老历史）。这是`TargetPosCreator`多项式回归的**数据来源
基础**，完整链路现已确认：

```
ServerRadarEntityData维护自适应缓冲区
  → getCoefficientsOfNThDegreeFunctionOfY/X/Z/XZ/ZX()
  → Coefficients.calculateByLeastSquaresMethod()  ← 确认是最小二乘法拟合
  → 产出多项式系数 → TargetPosCreator用于未来位置外推
```
这直接证实了此前对TargetPosCreator的猜测——多项式回归确实用最小二乘法，数据源
就是这个自适应缓冲区。

## 2.【已用javap字节码证伪】getXSpeedAverage/getZSpeedAverage 并非真实bug

**javap字节码验证结果**：
```
35-36: var5(=i) = 1 （循环变量从1开始）
38-40: var9 = pointCount
42-46: if_icmpge → 如果 i >= pointCount 则跳出循环
49-...: sumSpd += posBuff[i-1].x - posBuff[i].x 的差分计算
```
**这是标准的 `for(i=1; i<pointCount; i++)` 递增循环，字节码完全正确**，用
`posBuff[i-1]`和`posBuff[i]`做正向有限差分计算速度，逻辑正确、能产生非零结果。

**结论：getXSpeedAverage/getZSpeedAverage功能完好，目标运动预测机制从未损坏。**
之前反编译源码显示的`pointCount..var19(=1)`诡异区间语法，是Vineflower对该类
递增循环的错误"解糖"渲染，纯属反编译器显示缺陷，与`Mat3x3D.pow()`是同一种
系统性反编译问题（Vineflower某些循环控制流重建有bug，但不影响实际字节码执行）。

**对拦截系统的意义**：`TargetPosCreator`的"主轴降维"目标预测机制是真实有效的，
运动目标不会被误判为静止，此前的担忧已解除。

（以下是最初基于反编译源码的疑似bug记录，现已被字节码证伪，保留作为反编译陷阱案例）

## 2.【严重疑似Bug#3（已证伪，见上）】getXSpeedAverage/getZSpeedAverage —— 循环方向反转，
## 可能导致目标"永远被判定为静止"

```kotlin
fun getXSpeedAverage(): Double {
    val pointCount = min(buffEnabledLength, usingDataSize)
    var sumSpd = 0.0
    var var19 = 1
    for (var9 in pointCount..var19) {     // 循环变量var9从未被使用
        sumSpd += (posBuff[var19-1].x - posBuff[var19].x) / (timeBuff[var19] - timeBuff[var19-1])
    }
    return sumSpd / (pointCount - 1)
}
```

**两处异常**：①循环体内用固定不变的`var19`(恒为1)而非循环变量`var9`；
②区间`pointCount..var19`(即`pointCount..1`)只有`pointCount<=1`才有元素。

**推测原始代码**（被错误反编译的downTo递减循环）：
```kotlin
for (i in (pointCount - 1) downTo 1) {
    sumSpd += (posBuff[i-1].x - posBuff[i].x) / (timeBuff[i] - timeBuff[i-1])
}
```

**若此bug真实存在（非反编译artifact）**：对所有`pointCount>1`情况，循环体
从不执行，`getXSpeedAverage`/`getZSpeedAverage`**恒为0**。回溯到
`TargetPosCreator.invoke`：
```kotlin
xSpeed = target.getXSpeedAverage()  // 若恒为0
zSpeed = target.getZSpeedAverage()  // 若恒为0
if (xSpeed==0 && zSpeed==0): Movies.NotMoving   // 所有目标被误判为"静止"！
```
**若成立，"主轴降维"目标预测机制可能从未真正生效，所有运动目标被当作静止处理**，
只依赖高度Y的多项式外推，X/Z坐标假定不变——严重削弱对平飞/机动目标的预测精度。

**这是第三处同类"循环/区间方向反转"疑似bug**（前两处：`Vec3IRange.contains`、
`Mat3x3D.pow()`），且**这次直接位于拦截解算核心链路上，优先级最高，必须用javap
核对字节码验证**：是Vineflower对某类循环模式的系统性反编译缺陷，还是原作者的
真实功能性bug。

## 3. 其他机制

- **状态机内嵌于属性setter**：`lostCnt`的setter里嵌入状态转换（`lostCnt>=2`→
  `NotFound`）；`status`的setter里`Found`状态自动重置`notFoundAt=-1`。紧凑但
  不完全符合单一职责原则的写法。
- **equals/hashCode只用trNo**：两个`ServerRadarEntityData`仅track编号相同即判定
  相等，不比较位置/速度——合理设计（track号是雷达系统唯一标识）。
- **`getKind()`**：调用`DefaultImpls.getKind(this)`，是Kotlin接口默认方法在
  Java字节码层面的桥接产物。

## 4. 待办
- [ ] **最高优先级**：用javap核对`getXSpeedAverage`/`getZSpeedAverage`的真实
  字节码循环结构，确认bug#3是否真实存在
- [ ] 若bug#3成立，检查其对整个拦截系统实战表现的影响范围
- [ ] 精读`Coefficients.calculateByLeastSquaresMethod`的具体实现（toolStruct包）
- [ ] 精读`ComplexServerRadarEntityData`（88.5KB，全项目最大文件）