# Matrix 模块 — Mat3x3D 深度精读

> 精读来源：`matrix/Mat3x3D.kt`（全项目matrix模块唯一文件，417行）。
> 依赖vector模块（Vec3D），是vector之上的薄封装，不构成独立大模块（已在
> 01_module-map.md验证）。

---

## 1. 完整线性代数实现

`Mat3x3D(v11..v33)` 提供矩阵运算全套基础设施：
- 加减、标量乘除、矩阵乘法(`row·col`)、矩阵×向量(Vec3D/Vec3I)
- 幂运算(`pow`，见3节bug)、转置(`transposed`)
- 行列式(`determinant`)——标准3×3余子式展开公式，正确
- 逆矩阵(`inverse`)——标准伴随矩阵/Cramer法则实现，正确
- `by lazy`缓存 row1~3/col1~3（与vector模块一致的性能设计）
- `get(i,j)`索引运算符、equals/hashCode/toString、companion.identity单位矩阵

## 2.【重要发现】rotateMatrix = 标准罗德里格旋转公式（Rodrigues' Rotation Formula）

```kotlin
Companion.rotateMatrix(phi: Double, vector: Vec3D): Mat3x3D {
    v = vector.normalized()
    cosPhi = cos(phi); sinPhi = sin(phi)
    R = cosφ·I + sinφ·[v]×(叉乘矩阵) + (1-cosφ)·(v⊗v)(外积)
}
```

**精确匹配罗德里格公式**（绕任意单位轴v旋转角度φ的旋转矩阵）：
```
R11=cosφ+x²(1-cosφ)   R12=xy(1-cosφ)-z·sinφ   R13=xz(1-cosφ)+y·sinφ
R21=yx(1-cosφ)+z·sinφ  R22=cosφ+y²(1-cosφ)     R23=yz(1-cosφ)-x·sinφ
R31=zx(1-cosφ)-y·sinφ  R32=zy(1-cosφ)+x·sinφ    R33=cosφ+z²(1-cosφ)
```
逐项核对与代码完全吻合。**这是导弹姿态旋转、炮塔转向等一切"绕任意轴旋转"需求的
数学基础**——原作者查阅过标准力学/图形学公式，不是随手拼凑的旋转实现。

## 3.【疑似Bug#2】pow() 循环边界方向错误，功能实际失效

```kotlin
public infix fun pow(times: Int): Mat3x3D {
    var28 = 0
    for (var4 in times..var28) {   // 区间 times..0
        ... // 矩阵幂累乘逻辑（本身正确）
    }
    return Mat3x3D(累积结果)
}
```

**Kotlin区间`a..b`仅在`a<=b`时非空。** `times..0` 只有当 `times<=0` 时才会迭代，
意味着调用 `matrix.pow(2)` 期望求平方，实际循环体**一次都不执行**，直接返回原矩阵
不变——**pow()对所有正整数实际上是失效的**。循环体内部算法（当前累积行×原矩阵列）
本身是矩阵幂的正确算法，只是边界方向反了（应为 `0 until times` 或 `0..times-1`）。

**与之前 `vector/Vec3IRange.contains` 的疑似bug同类型**——提示CFR/Vineflower对
某些循环边界/条件取反的控制流重建存在系统性问题。**后续精读遇到"逻辑读起来颠倒"
的循环/条件时，优先怀疑反编译还原问题，需要对照字节码验证，而非直接断定是原作者bug。**

**待办**：用javap核对Mat3x3D.pow()字节码的循环真实结构，确认是反编译错误还是
原作者真实bug。如果是原作者bug，说明`pow()`在实际游戏里从未被正确调用过
（否则应该早就被发现），值得查一下项目里有没有代码调用了`pow()`。

## 4. get(i,j) 控制流——非bug，只是反编译拆解生硬
```kotlin
if (0 <= j) { if (2 >= j) { ...return... } }
throw IndexOutOfBoundsException("j")
```
逻辑正确（0<=j<=2时返回，否则抛异常），只是`if/else`被反编译器拆成嵌套if+穿透，
读起来别扭但功能无误。

## 5. 完成度总结

| 维度 | 评价 |
|---|---|
| 基础运算(加减乘除/转置/行列式/逆) | ✅ 标准正确实现 |
| rotateMatrix(罗德里格公式) | ✅ 精确匹配标准公式，专业水准 |
| pow()幂运算 | ❌ 循环边界错误，功能实际失效（待字节码核实是否为反编译误差） |
| 性能设计 | ✅ 与vector一致的lazy缓存 |

**结论**：matrix模块只有一个文件（印证此前"matrix非独立模块"的判断），实现质量
总体扎实（尤其rotateMatrix体现真正的3D数学功底），但pow()方法存在功能性缺陷，
是本轮精读发现的第二个疑似bug，建议重建时重点核实并修复。