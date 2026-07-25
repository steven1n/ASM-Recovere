# 枚举线格式值总表（javap 从字节码取回）

> **这是全工程枚举线格式值的权威表。重写时直接查表，不要重新验，也不要猜。**
> 改动这些数字会破坏网络协议与存档兼容性。
>
> 由 `enum-arg-extractor` agent 生成（`.claude/agents/`），一律以 `javap -p -c`
> 读取 `original/ASM.jar` 的 `<clinit>`/`<init>`，**不采信伴生对象的反查函数**
> （那里可能有 `else ->` 兜底掩盖真实映射）。
>
> **已由主会话独立抽验通过**（2026-07-25）：`ActsMode` 的偏移、`LauncherType`
> 的"无额外参数"负面断言、`GunLaunchItemPhase` 的默认参数掩码三条均逐条复核，
> 与本表一致。

## 零、`radarEntity` / `toolStruct` 的枚举（先于本表单独核实，已落地到重写代码）

| 枚举 | 值 |
|---|---|
| `radarEntity.Ally` | Friend=2, Neutral=1, **Enemy=-1**, Unknown=0 |
| `radarEntity.TargetKind` | Planes=2, Surface=3, **Submarine=5**（4 是故意留的空档，`getFromId(4)` 抛异常） |
| `radarEntity.RadarEntityStatus` | Found(id=0, 可见), NotFound(1, 不可见), Lost(2, 不可见) |
| `toolStruct.Link11Mode` | Open=1, Join=2, Single=3, NotConnect=4（**0 是保留值，反查直接抛异常**） |

以上四个已写进重写代码并有测试守护（`ToolStructTypesTest` / `RadarEnums.kt`）。

## 一、`enums` 包里真正的 `enum class`（Vineflower 丢失实参，已用 javap 复原，10 个）

### enums.ActsMode

构造签名 `ActsMode(memberID: Int)`。

| 常量 | ordinal | memberID |
|---|---|---|
| Normal | 0 | **1** |
| ACTS | 1 | **2** |

**注意**：memberID = ordinal + 1，两者不相等，是本批唯一出现的"整体偏移"案例。
伴生对象 `getModeFromID` 里 `1 -> Normal, 2 -> ACTS` 与此一致，可交叉印证。

### enums.GunLaunchItemPhase

构造签名 `GunLaunchItemPhase(memberID: Int, color: Int, guiName: String, nextPhasesCreator: () -> Set<GunLaunchItemPhase>, isReAssignable: Boolean = false)`，实现 `IColoredText`。

| 常量 | ordinal | memberID | color (十进制 / 十六进制) | guiName | isReAssignable |
|---|---|---|---|---|---|
| Add | 0 | 0 | 0 / 0x000000（黑） | "Add" | false（默认） |
| StandBy | 1 | 1 | 65280 / 0x00FF00（绿） | "Stand-by" | false（默认） |
| Ready | 2 | 2 | 65280 / 0x00FF00（绿） | "Ready" | false（默认） |
| Fire | 3 | 3 | 65280 / 0x00FF00（绿） | "Fire" | false（默认） |
| Hit | 4 | 4 | 16776960 / 0xFFFF00（黄） | "hit" | false（默认） |
| Hidden | 5 | 5 | 65535 / 0x00FFFF（青） | "Hidden" | **true**（显式传参，走 5-参构造器而非默认参数构造器） |
| Lost | 6 | 6 | 16711680 / 0xFF0000（红） | "Lost" | **true**（显式） |
| ManualFire | 7 | 7 | 8441087 / 0x80xxx | "Manual-Fire" | false（默认） |
| ManualReady | 8 | 8 | 255 / 0x0000FF（蓝） | "Manual-Ready" | false（默认） |

**memberID 全部等于 ordinal**，本枚举没有偏移/负数/空档。isReAssignable 只有
Hidden 和 Lost 为 true（字节码里这两个常量走的是不含默认参数掩码的
5-参 `invokespecial`，其余 7 个走带 `ILkotlin/jvm/internal/DefaultConstructorMarker;`
掩码的合成构造器，掩码值为 `iconst_0`，说明 isReAssignable 用的是默认值 false）。

### enums.LauncherType

**无额外构造参数**（源码 `enum class LauncherType { ... }`，只有 9 个裸常量，
javap 确认没有非默认 `<init>` 字段）。

常量：CIWS, Mk137, Mk141, Mk45mod2, Mk45mod4, Oto76mm, Oto127mm, Mk158, Mk159（按 ordinal 0-8）。

### enums.MissileLaunchItemPhase

构造签名 `MissileLaunchItemPhase(memberID: Int, guiString: String, color: Color, nexts: () -> Set<MissileLaunchItemPhase>)`，实现 `IColoredText`。

| 常量 | ordinal | memberID | color (十进制) | guiString |
|---|---|---|---|---|
| GunManualReady | 0 | 0 | 255（蓝） | "Manual" |
| GunManualFire | 1 | 1 | 8441087 | "Manual" |
| GunHidden | 2 | 2 | 65535（青） | "Hidden" |
| GunLost | 3 | 3 | 16711680（红） | "Lost" |
| GunHit | 4 | 4 | 16776960（黄） | "hit" |
| GunFire | 5 | 5 | 65280（绿） | "Fire" |
| GunStandBy | 6 | 6 | 65280（绿） | "Stand-by" |
| Lost | 7 | 7 | 16711680（红） | "Lost" |
| Hidden | 8 | 8 | 65535（青） | "Hidden" |
| hit | 9 | 9 | 16776960（黄） | "hit" |
| destroyed | 10 | 10 | 16711680（红） | "destroyed" |
| Flying | 11 | 11 | 65280（绿） | "Flying" |
| Launched | 12 | 12 | 65280（绿） | "Launched" |
| Launching | 13 | 13 | 65280（绿） | "Launching" |
| Standby | 14 | 14 | 65280（绿） | "Stand-by" |
| Add | 15 | 15 | 0（黑） | "Add" |

**memberID 全部等于 ordinal**，没有偏移/负数。

**重要陷阱（不是构造实参，但极易被误当成 memberID）**：伴生对象
`MissileLaunchItemPhase.Companion.getType(ordinal: Int)` 用的是**另一套独立的
线协议编号**，和上面的 java ordinal / memberID 完全不是一回事：

```
0 -> Add(memberID=15)      5 -> destroyed(memberID=10)   10 -> GunStandBy(memberID=6)
1 -> Standby(memberID=14)  6 -> hit(memberID=9)           11 -> GunFire(memberID=5)
2 -> Launching(memberID=13) 7 -> Hidden(memberID=8)       12 -> GunHit(memberID=4)
3 -> Launched(memberID=12)  8 -> Lost(memberID=7)         13 -> GunLost(memberID=3)
4 -> Flying(memberID=11)    9 -> **抛 IllegalArgumentException（空档）**  14 -> GunHidden(memberID=2)
                                                            15 -> GunManualFire(memberID=1)
                                                            16 -> GunManualReady(memberID=0)
```

即：线协议编号基本是 `15 - memberID`，但在编号 9 处故意留空抛异常（源码里
这段 `when` 分支已经完整保留，不是反编译丢失，是直接读代码得到的，不需要
javap）。**重写时如果要按"发射流程阶段"序列化，应该用这套线协议编号，而不是
枚举的 java ordinal 或 memberID**——两者数值关系相反且不连续，容易搞混。

### enums.MissileLaunchSyncAuto

构造签名 `MissileLaunchSyncAuto(memberID: Int)`。

| 常量 | ordinal | memberID |
|---|---|---|
| Add | 0 | 0 |
| Update | 1 | 1 |
| Del | 2 | 2 |

memberID = ordinal，无额外坑。

### enums.MissileLaunchSyncManual

构造签名 `MissileLaunchSyncManual(memberID: Int)`。

| 常量 | ordinal | memberID |
|---|---|---|
| Assign | 0 | 0 |
| Cancel | 1 | 1 |
| Destroy | 2 | 2 |
| Clean | 3 | 3 |
| Fire | 4 | 4 |
| FireRecommendingOnly | 5 | 5 |
| Salvo | 6 | 6 |

memberID = ordinal，无额外坑。

### enums.PowerCategory

构造签名 `PowerCategory(memberID: Int)`。

| 常量 | ordinal | memberID |
|---|---|---|
| Radar | 0 | 0 |
| Network | 1 | 1 |
| WeaponMissile | 2 | 2 |
| WeaponGun | 3 | 3 |
| Gui | 4 | 4 |

memberID = ordinal，无额外坑。

### enums.RadarType

**无额外构造参数**。常量：OPS20, OPS24B, OPS28, SPS49（ordinal 0-3）。

### enums.TargetType

构造签名 `TargetType(memberID: Int)`。

| 常量 | ordinal | memberID |
|---|---|---|
| XYZ | 0 | 0 |
| Entity | 1 | 1 |

memberID = ordinal，无额外坑。

### enums.VLSType

**无额外构造参数**。常量：Mk158, Mk159（ordinal 0-1）。

---

## 二、密封类(sealed class) + object 单例层级（非字面 `enum class`，实参未丢失，仅交叉验证）

这些类型的常量不是 Kotlin `enum class` 常量，而是"一个 `sealed class` 基类 +
若干 `object` 子类单例"。字节码层面每个 `object` 是普通类，其构造实参在
`invokespecial 父类<init>` 处以字面量形式出现，Vineflower/CFR 反编译时**没有**
把这些实参丢掉（只有真正的 Kotlin `enum class` 的 `<clinit>` 常量表才会被
Vineflower 丢参）。因此下表数值理论上可以直接从 `decompile_clean/` 源码读到；
本次仍逐个用 `javap -p -c` 核对字节码，全部一致，无出入。

### enums.CanisterType 及其 6 个 object 子类

基类 `CanisterType private constructor(name: String, memberID: Int) : MissileType(name, memberID)`，
自身无常量，只是抽象基类。

| 子类 (object) | memberID |
|---|---|
| CanisterType13 | 11 |
| CanisterType14 | 12 |
| CanisterType15 | 13 |
| CanisterType25 | 14 |
| CanisterType214 | 15 |
| CanisterType21 | 16 |

**注意**：memberID 与类名后缀数字（13/14/15/21/214/25）**不对应**排列顺序——
按 memberID 升序应为 13,14,15,25,214,21（25 排在 15 后面而不是 21 前面，
214 排在 21 前面）。重写时不要假设"数字越大 memberID 越大"。

### enums.MissileType 及其 7 个 `LaunchableMissileType` 子类 object

`MissileType` 是抽象基类（`guiString: String, memberID: Int`），本身无常量。
它的伴生对象里还有两个 **`@Nullable` 且从未被赋值**的静态字段：

- `MissileType.NONE : LaunchableMissileType?` —— 字节码 `<clinit>` 里从头到尾
  没有对它赋值，Java 静态字段默认值即 `null`。代表"没有导弹"。
- `MissileType.NONECanister : CanisterType?` —— 同上，恒为 `null`，代表"没有
  弹匣"。

`LaunchableMissileType` 是它的子密封类（额外带一堆物理参数：maxHeight /
minHeight / minFlightLong / maxFlightLong / effectiveRange /
interceptionStartRadius / interceptionStartRadiusOnBMD / destroySPD /
launchCoolTimeModule / launchCoolTimeVLS），本身也无常量。它的 7 个 object 子类：

| 子类 (object) | memberID | guiString |
|---|---|---|
| MissileTypeSM2 | 1 | "SM2" / toStringGUI()="SM-2" |
| MissileTypeVLA | 2 | "VLA" |
| MissileTypeTcTM | 3 | "TcTM" |
| MissileTypeESSM | 4 | "ESSM" |
| MissileTypeSRBOC | 5 | "SRBOC" |
| MissileTypeSM3 | 6 | "SM3" |
| MissileTypeSM2Block4 | 7 | "SM2Block4" |

memberID 均已用 javap 核对（字节码里紧跟 name 字符串常量之后的
`iconst_N`/`bipush N`），与反编译源码一致，无出入。

**已知但未深挖的坑（不影响 memberID，仅影响物理参数）**：`MissileTypeESSM`、
`MissileTypeSRBOC`（编号已单独确认过一次源码字面值 4092 掩码同样存在）、
`MissileTypeSM3`、`MissileTypeSM2Block4`、`MissileTypeVLA` 这 5 个子类调用父类
构造器时用的是 Kotlin 编译器为"默认参数"生成的合成构造器
（`invokespecial ...<init>(...III Lkotlin/jvm/internal/DefaultConstructorMarker;)`），
并携带一个默认参数位掩码（观察到的字面值是 `4092` = `0b111111111100`）。这意味着
**反编译源码里出现的那些 `0.0, 0.0, 0.0, 0.0, null, ...` physics 字面量不一定是
最终生效值**——掩码为 1 的位会被替换成 `LaunchableMissileType` 构造函数签名里
声明的默认值，而不是调用处写的字面量。`MissileTypeSM2` 和 `MissileTypeTcTM`
没有这个掩码（它们走的是不带掩码的普通 12-参构造器，说明源码里的物理参数字面量
是真实生效值，可信）。**如果后续重写要用到 ESSM/SRBOC/SM3/SM2Block4/VLA 的
maxHeight/minHeight/effectiveRange 等物理参数，需要单独把 `LaunchableMissileType`
的默认参数值表和掩码位序对上，本次未做这一步（memberID 本身不受此掩码影响，
因为 memberID 没有默认值、恒为显式传参，是可靠的）。**

### enums.LaunchingItemWeaponType 及其 2 个实现

`LaunchingItemWeaponType` 是密封类（`IColoredText`），`memberID` 是**抽象只读属性
的 getter 计算值，不是构造实参**：

- `LaunchingItemWeapon`（data class，包装 `WeaponType`）：
  `memberID = 200 + weaponType.memberID`（公式，不是存字面量）。
- `LaunchingItemWeaponMissile`（data class，包装 `LaunchableMissileType`）：
  `memberID = 100 + missileType.memberID`（公式，不是存字面量）。
- `NavalGunForSelectLaunchingItemWeaponType`（object，无构造参数）：
  `memberID` 的 getter 直接 `throw IllegalStateException("serialize not implemented")`——
  这个类型故意做成不可序列化，重写时如果尝试给它编码 memberID 会在运行时崩溃，
  这是原版故意的行为，不是遗漏。

伴生对象 `LaunchingItemWeaponType.Companion.getType(memberID: Int)` 的反查规则
（源码本身已保留，不需要 javap）：`memberID / 100` 为 0 时返回 null；为 1 时
去 `LaunchableMissileType` 里查 `memberID % 100`；为 2 时去 `WeaponType` 里查
`memberID % 100`；其余段抛异常。

---

## 三、判定为"非枚举/合成类，已跳过"的文件（10 个）

| 文件 | 判定理由 |
|---|---|
| `GunLaunchItemPhase$Companion$nextPhases$1.kt` | Kotlin 编译器为属性引用（`PropertyReference1`）生成的合成类，不含任何枚举常量。 |
| `MissileType$Companion$missilesMinimalFlightLong$2$$special$$inlined$filterIsInstance$1.kt` | Kotlin 内联函数（`filterIsInstance`）展开产生的合成 lambda 类，不含枚举常量。 |
| `MissileTypeKt.kt` | Kotlin 顶层扩展函数/属性的"文件门面类"（file facade class），只包含 `MissileType?.toString()`、`.memberID`（扩展属性）等顶层函数，本身不是类型定义。 |
| `CanisterType.kt` | `sealed class` 抽象基类，自身零常量（常量在其 6 个独立 object 子类文件里，已在第二节列出）。 |
| `LaunchableMissileType.kt` | `sealed class` 抽象基类，自身零常量（常量在其 7 个独立 object 子类文件 + `enums.CanisterType` 分支里）。 |
| `LaunchingItemWeaponType.kt` | `sealed class` 抽象基类，自身零常量。 |
| `MissileType.kt` | `abstract class` 抽象基类，自身零常量，是 CFR（非 Vineflower）反编译的 Java 语法文件。 |
| `LaunchingItemWeapon.kt` | `data class`，包装单个 `WeaponType` 值，不是枚举，`memberID` 是运行时计算属性。 |
| `LaunchingItemWeaponMissile.kt` | `data class`，包装单个 `LaunchableMissileType` 值，同上。 |
| （无第 10 个独立跳过文件——上面 9 个 + 本节未单独列出的 `NavalGunForSelectLaunchingItemWeaponType.kt` 实际保留在第二节表格中，因为它虽非 `enum class` 但作为一个可序列化候选类型有记录价值） | — |

（跳过 9 个 + 保留记录 1 个 `NavalGunForSelectLaunchingItemWeaponType.kt`，
加上第一节 10 个 `enum class` 和第二节 13 个 object 单例 = 9+1+10+13 = 33，
与目录下 `.kt` 文件总数一致，逐个过账无遗漏。）

## 总结

- 目录内 `.kt` 文件共 33 个。
- 真正的 Kotlin `enum class`（存在 Vineflower 实参丢失问题，已用 javap 复原）：
  **10 个**——ActsMode, GunLaunchItemPhase, LauncherType, MissileLaunchItemPhase,
  MissileLaunchSyncAuto, MissileLaunchSyncManual, PowerCategory, RadarType,
  TargetType, VLSType。其中 LauncherType / RadarType / VLSType 无额外构造参数。
- 带额外构造实参的真枚举：7 个（ActsMode 到 TargetType 里除 LauncherType/RadarType/VLSType 外的 7 个）。
- memberID **不等于** ordinal 的情形：只有 **ActsMode**（memberID = ordinal + 1）。
  其余 6 个带 memberID 的真枚举（GunLaunchItemPhase, MissileLaunchItemPhase,
  MissileLaunchSyncAuto, MissileLaunchSyncManual, PowerCategory, TargetType）
  经字节码逐个核对，memberID 均等于 ordinal。
- 未发现负数 memberID。
- 发现一处"看似空档、实为独立线协议编号"的陷阱：`MissileLaunchItemPhase`
  伴生对象的 `getType(ordinal)` 用的是与 java ordinal/memberID 都不同的第三套
  编号（大致是 `15 - memberID`），且在编号 9 处故意留空抛异常——这不是从
  `<clinit>` 读出来的构造实参，是直接读伴生对象源码得到的，已在第一节
  `MissileLaunchItemPhase` 小节里注明，避免与真正的构造实参混淆。
- 另外验证了 13 个非字面枚举但同属"常量单例集合"的 `object`（CanisterType 系列
  6 个 + MissileType 系列 7 个）的 memberID，全部与反编译源码字面量一致，无出入；
  但指出 ESSM/SRBOC/SM3/SM2Block4/VLA 这 5 个的物理参数（非 memberID）因 Kotlin
  默认参数掩码机制，源码字面量不一定是最终生效值，留待后续如果重写需要这些
  物理参数时再单独解掩码。
- 未遇到无法判读的字节码（没有出现 `ldc` 常量池条目找不到、或 `invokespecial`
  描述符与源码字段数对不上的情况）。
