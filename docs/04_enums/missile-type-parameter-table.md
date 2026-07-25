# 导弹型号性能参数对照表

> 精读来源：各 `MissileTypeXXX` 子类的构造调用。
> **重要反编译陷阱见第2节** —— CFR补救的型号参数不可信。

---

## 1. 参数结构（LaunchableMissileType构造器）

```
LaunchableMissileType(
    name, memberID,
    maxHeight,                     最大拦截高度
    minHeight,                     最小拦截高度
    minFlightLong,                 最小射程
    maxFlightLong,                 最大射程
    effectiveRange,                有效射程区间 (start..end)
    interceptionStartRadius,       拦截启动半径（常规）
    interceptionStartRadiusOnBMD,  拦截启动半径（BMD反导模式）
    destroySPD,                    摧毁所需速度（动能杀伤阈值）
    launchCoolTimeModule,          模块式发射冷却
    launchCoolTimeVLS,             VLS垂发冷却
)
```

## 2.【关键陷阱】CFR反编译丢失了Kotlin默认参数的真实值

CFR补救的型号（SM3/ESSM/SM2Block4/VLA/TcTM/SRBOC —— 那13个Vineflower崩溃的类）
其super调用里性能参数**几乎全是0.0，这是假的**：

```java
// SM-3 的CFR输出（假参数！）
super("SM3", 6, 0.0, 0.0, 0.0, 0.0, null, 0.0, 0.0, 0.0, 0, 0, 4092, null);
```

**原因**：Kotlin默认参数编译后有一个 `$default` 合成方法 + 整数位掩码机制。
结尾的 `4092` = 二进制 `111111111100`，标记"除前2个参数外全用默认值"。
CFR不理解此机制，把"使用默认值"的参数错误显示成 `0.0`。

**真实的默认值**要看基类 `LaunchableMissileType` 构造器的默认参数声明：
```kotlin
maxHeight: Double = -1.0
minHeight: Double = 0.0
minFlightLong: Double = -1.0
maxFlightLong: Double = -1.0
effectiveRange = RangesKt.rangeTo(1.0, -1.0)
interceptionStartRadius: Double = 0.0
interceptionStartRadiusOnBMD: Double = interceptionStartRadius
destroySPD: Double = -1.0
launchCoolTimeModule: Int = 20
launchCoolTimeVLS: Int = 10
```
所以掩码4092的型号（SM3/ESSM/SM2Block4）实际用的是这些**默认值**（如maxFlightLong=-1
表示"无限制/由speed模型决定"），而不是0。VLA掩码3964略不同（显式传了
interceptionStartRadius=20000）。

**待办**：要拿到SM3/ESSM等的真实显式参数，需从字节码看 `$default` 调用的实际掩码位，
或找Vineflower原始输出。当前CFR输出的这些型号参数**不可用于分析**。

## 3. 已确认真实参数的型号

### SM-2（memberID=1，Vineflower正常反编译，参数真实）
| 参数 | 值 | 备注 |
|---|---|---|
| maxHeight | 24400 | 最大拦截高度，≈真实SM-2的24km升限 |
| minHeight | 0 | |
| minFlightLong | 2740 | 最小射程 |
| maxFlightLong | 160000 | 最大射程 |
| effectiveRange | 20000..160000 | 有效射程20-160km，≈真实SM-2ER量级 |
| interceptionStartRadius | 30000 | 常规拦截启动半径 |
| interceptionStartRadiusOnBMD | 0 | SM-2不用于BMD |
| destroySPD | 11 | 摧毁所需速度 |
| launchCoolTime | 0/0 | |
| 掩码 | 3336 | |

**结论**：SM-2的性能参数照真实数据设定（24km升限、百km级射程）。

### VLA（memberID=2，CFR，仅interceptionStartRadius=20000可信）
VLA = 反潜火箭助飞鱼雷（Vertical Launch ASROC）。掩码3964显式传了
interceptionStartRadius=20000，其余为默认值。

## 4. 型号ID对照（memberID，来自各super调用，可信）
| 型号 | memberID | 定位 |
|---|---|---|
| SM2 | 1 | 标准区域防空 |
| VLA | 2 | 反潜火箭 |
| ESSM | 4 | 近程点防御 |
| SM3 | 6 | 反弹道导弹拦截 |
| SM2Block4 | 7 | SM-2改进型 |
| TcTM | ? | 待读 |
| SRBOC | ? | 干扰弹(Super Rapid Bloom Offboard Chaff) |

## 5. 待办
- [ ] 从字节码提取 SM3/ESSM/SM2Block4/TcTM/SRBOC 的真实显式参数（CFR输出不可用）
- [ ] 对比各型号 predictedSpeed（SM-3应有更高速度以拦弹道导弹）
- [ ] 确认 TcTM/SRBOC 的 memberID

---

## 6.【字节码确证】各型号完成度判断

用 `javap -c -p` 直接读字节码，绕过了CFR的默认参数陷阱，得到确定性结论。

### SM-3：未完成的占位型号（已确证）

字节码证据（`MissileTypeSM3.<init>`）：
```
ldc "SM3"; bipush 6;           # name, memberID
dconst_0 ×9;                   # 所有double参数压入0.0占位
aconst_null;                   # effectiveRange = null
sipush 4092; aconst_null;      # 默认参数掩码 + DefaultConstructorMarker
invokespecial LaunchableMissileType.<init>(...DefaultConstructorMarker)
```
掩码4092 = 二进制111111111100 = "除name/memberID外全用默认值"。

**真实参数 = 基类默认值**：maxFlightLong=-1(无限制)、destroySPD=-1(无阈值)、
effectiveRange=空区间、launchCoolTime=20/10。即**没有任何物理性能包线**。

**且 SM-3 没有 override predictedSpeed**（javap确认无此方法）→ 用基类默认实现
`return 0.0` → 导弹速度恒为0。

**结论**：SM-3在1.5.7a里是**纯占位型号**——只注册了名字("SM3")和ID(6)和显示名，
核心弹道逻辑（速度模型、性能包线）完全未实现。

### 同类占位型号（字节码特征相同：掩码4092 + 无predictedSpeed）
- **ESSM**（memberID=4）：掩码4092，占位
- **SM2Block4**（memberID=7）：掩码4092，占位
  （这三个恰好是Vineflower Kotlin插件崩溃、需CFR补救的类——CFR崩溃可能与
  default参数+简单类结构有关）

### 对比：SM-2 是唯一完整实现的型号
- 完整物理包线（24400高度/160km射程/30000拦截半径/destroySPD=11）
- 精细的分段多项式 predictedSpeed（真实弹道拟合）

## 7.【重要】完成度结论 —— 对继续开发的意义

**1.5.7a版本的导弹实现完成度：**
| 型号 | 完成度 | 说明 |
|---|---|---|
| SM-2 | ✅ 完整 | 唯一有完整弹道模型+性能包线的主力弹 |
| SM-3 | ❌ 占位 | 仅名字/ID，反导逻辑未实现 |
| ESSM | ❌ 占位 | 仅名字/ID，点防御逻辑未实现 |
| SM2Block4 | ❌ 占位 | 仅名字/ID |
| VLA | ⚠️ 部分 | 仅设了interceptionStartRadius=20000 |
| TcTM/SRBOC | ? | 待确认 |

**若继续开发，明确的"待实现"清单**：SM-3(反导)、ESSM(点防御)、SM2Block4 的
弹道模型和性能包线。可以参照SM-2的实现模式（分段多项式速度 + 完整包线参数）来补全。
原作者理性地先完成了覆盖面最广的主力弹SM-2，把最难的反导弹SM-3留到后期。