# Vector 模块 — 全项目地基层（深度精读）

> 精读来源：`vector/` 全部8个文件（Vec2D, Vec3D, Vec3I, Vec3IRange, CastKt, RangeKt, UtilKt, +Range/Cast相关）。
> 被44个包依赖，是拓扑排序里唯一零依赖的模块，全项目的数学地基。

---

## 1. 类型体系

```
Vec2D(x: Double, y: Double)              — 2D向量，data class
Vec3D(x: Double, y: Double, z: Double)   — 3D向量(浮点)，data class，主力类型
Vec3I(x: Int, y: Int, z: Int)            — 3D向量(整数，方块坐标)，data class
Vec3IRange(start: Vec3I, end: Vec3I)     — 方块坐标范围，可迭代
```
三个向量类型结构几乎完全相同（dot/cross/plus/minus/times/div/normalized/equals/hashCode），
一次性设计好模式后复制到三个类型。混合类型运算齐全（Vec3D±Vec3I返回Vec3D、
Vec3I×Double返回Vec3D等），类型提升规则清晰。

**data class的副作用**：Kotlin默认参数+多类型重载(Int/Double/Float混合传参)导致
编译器生成了大量重载constructor和copy方法（Vec3D有26个constructor重载！），
这是编译产物膨胀的一个来源（呼应此前"846源文件→约4000class"的推算）。

## 2. 核心设计：惰性求值 + 缓存（性能地基）

```kotlin
val normPow2: Double by lazy { this.dot(this) }      // 模长平方
val norm: Double by lazy { Math.sqrt(this.normPow2) } // 模长(含开方)
val normOnXZ: Double by lazy { Math.sqrt(x*x + z*z) } // 水平面模长
```

**这是全项目"用距离平方比较避免开方"设计哲学的源头**：
- 只调用 `normPow2` 时，`norm`（更贵的开方）根本不会被计算
- 因为向量是不可变data class，`by lazy` 缓存绝对安全，同一对象重复访问不重复计算

**直接解释了CD拦截算法为何能大量用 `longTargetSquared` 做比较**——vector层已经把
开方操作惰性化+缓存化，上层算法只需要用平方比较（避免开方）就能获得最佳性能，
这是从地基到应用层贯穿一致的性能设计。

## 3.【已用javap字节码确认为真实Bug】Vec3IRange.contains 逻辑确实反了

**javap字节码验证结果（与Mat3x3D.pow/getXSpeedAverage的情况不同，这次是真实bug）**：
```
19: if_icmpge 92    // start.x >= value.x  → 跳转到92(返回true)
33: if_icmpge 92    // value.x >= end.x    → 跳转到92(返回true)
47: if_icmpge 92    // start.y >= value.y  → 跳转到92(返回true)
61: if_icmpge 92    // value.y >= end.y    → 跳转到92(返回true)
75: if_icmpge 92    // start.z >= value.z  → 跳转到92(返回true)
89: if_icmplt 96    // value.z <  end.z    → 跳转到96(返回false)
92: return true (iconst_1)
96: return false (iconst_0)
```

翻译：`contains(value)`返回true，当且仅当满足以下任意一个条件（即value在任意一个
维度越界或贴边）：`start.x>=value.x` 或 `value.x>=end.x` 或同理y/z。只有value
严格落在(start,end)内部（每维度都真正夹在中间，不含边界）时才返回false。

**这次是真实存在的逻辑反转，非反编译artifact**——因为这是简单的if-else条件跳转链
（`if_icmpge`/`if_icmplt`直接比较跳转），不涉及Vineflower在循环"resugar"环节的
已知系统性问题（该问题只影响`for`循环边界重构，不影响简单条件分支的反编译准确度）。
**`contains()`确实把"命中/越界"语义完全搞反了：点越界时返回true，点真正在范围内
时返回false。**

**方法论教训**：不是所有"控制流读起来诡异"的情况都是反编译器的错——循环边界的
resugar容易出错（如Mat3x3D.pow、getXSpeedAverage的案例），但简单的if-else条件链
反编译准确度很高，这种情况下发现的逻辑异常更可能是真实存在的bug。三处"疑似bug"
里，一真两假的结果提醒我们：字节码验证必须逐个具体核实，不能一概而论。

（以下是最初基于反编译源码的疑似bug记录，现已用字节码确认为真实bug）

## 3b.〔原始记录〕Vec3IRange.contains 逻辑可能反了

```kotlin
public operator fun contains(value: Vec3I): Boolean {
    return this.start.x >= value.x || value.x >= this.endInclusive.x
        || this.start.y >= value.y || value.y >= this.endInclusive.y
        || this.start.z >= value.z || value.z >= this.endInclusive.z
}
```
方法名`contains`应表示"value在范围内→true"，但当前实现是**任意一个维度越界就返回true**——
点在范围正中心时全部条件为false，返回false（"不包含"），语义与方法名相反。

**可能原因**：①原作者真实bug；②反编译器对一个原本"`!(越界)`"取反表达式的还原出错
（`&&`被拆成`||`是典型的德摩根定律反编译错误）。**待办**：如果后续用到`in`操作符
判断点是否在某个`Vec3IRange`内，先验证实际运行时行为，不要相信方法名的字面语义。

## 4. Vec3IRange.iterator() —— 又一处Kotlin协程证据

```kotlin
public override operator fun iterator(): Iterator<Vec3I> {
    return SequencesKt.iterator({ ... invokeSuspend ... } as Function2)
}
```
`SequencesKt.iterator` + `invokeSuspend` 是Kotlin `sequence { yield(...) }` **协程构建器**
的产物。反编译器未能还原suspend lambda内容（显示`<unrepresentable>`）。可确定语义：
`Vec3IRange` 支持 `for` 遍历，内部用协程`yield`逐个产出范围内所有`Vec3I`点
（本模块唯一未能完全读懂的部分，但不影响使用）。

## 5. 工具函数层（CastKt / RangeKt / UtilKt）

- **CastKt**：`Vec3D↔Vec3I`互转，`floor()`/`ceil()`取整
- **RangeKt**：`Vec3I..Vec3I` range语法糖，构造`Vec3IRange`
- **UtilKt**（164行，最大的工具文件）：
    - `List<Vec3D>.average()` — 质心计算，用增量平均（`total += pos/size`循环累加而非
      `sum()/size`），可能是为避免大量点求和时的数值问题
    - `rotateFromSouthAroundBlockCenter` — Minecraft方向旋转（配合`EnumFacing`）
    - `Vec3I.up/down/south/north/east/west()` — 六向相邻坐标，Minecraft mod常见工具
    - **【重要】网络序列化扩展**：`DataInput/Output` 和 `ByteBuf` 的
      `readVec3D/writeVec3D/readVec3I/writeVec3I/readUUID/writeUUID`
      —— **vector类型自带网络传输层**，被`network`包大量调用。这解释了vector为何
      被44个包依赖：不仅是数学运算基础，还是网络同步的序列化基础设施。

## 6. 完成度与设计质量总结

| 维度 | 评价 |
|---|---|
| 类型设计 | ✅ 完整、一致，三种向量类型API对齐 |
| 性能设计 | ✅ 惰性求值+平方比较，全项目一致的优化哲学源头 |
| 网络支持 | ✅ 自带序列化扩展，是network模块的基础设施 |
| 已知问题 | ⚠️ Vec3IRange.contains 逻辑疑似反转，需验证 |
| 反编译完整度 | ⚠️ Vec3IRange.iterator的协程lambda未还原(不影响使用) |

**结论**：vector模块设计干净、完成度高，是全项目质量最稳的地基层。作为被44个包
依赖的基础设施，其惰性求值的性能哲学奠定了整个mod（尤其CD拦截解算）的性能基础。
唯一需要警惕的是 `Vec3IRange.contains` 的逻辑疑点。