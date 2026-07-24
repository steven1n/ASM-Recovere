# 完成度总清单 — 这个mod到底还缺什么（汇总文档）

> 这是把分散在各模块文档里的"未完成内容"统一汇总的总清单，性质均为
> "情况A"：有代码骨架（能在GUI里选中/配置、有对应的Block/Tile类存在），
> 但背后缺少真正的业务逻辑实现，是原mod本身没做完的部分，不是我们精读
> 时的遗漏。这份清单是继续开发这个mod时最直接的"待办列表"。

---

## 1. 导弹型号（enums模块 + missile模块，已通过字节码/EntityXXX缺失双重确认）

| 型号 | 缺失内容 |
|---|---|
| SM-3 | 性能参数占位(-1默认值) + **无EntityXXX类**，发射会静默失败 |
| ESSM | 同上 |
| SM2Block4 | 同上 |
| SRBOC | 同上 |
| VLA(反潜火箭ASROC) | 同上 |

**依据**：`weapon.vls/TileVLS.mqiLaunchSer`的`when(type)`分支只处理SM2和
TcTM，其余型号走`else -> Logger.error(...)`，证实这些型号连专属导弹实体类
本身都不存在。

## 2. machineO 传感器/执行器设备（7/14子模块确认为空壳）

| 设备 | 缺失内容 |
|---|---|
| BMD / BMDL / BMDR | 只有外观模型和碰撞箱，无雷达探测/瞄准逻辑 |
| FCS2_31 | 未继承TileGunFCSBase，无火控瞄准逻辑（FCS2/SPQ9有） |
| NOLQ2(电子对抗干扰) | `enabled`字段硬编码true且从未使用，无干扰逻辑 |
| NORQ1 / ORQ1 / STR(天线) / TACAN | 只有`netChannelNum`字段，无cable端口、无任何业务逻辑 |

## 3. machineI.uyk44 相关 —— 用户实际游戏测试确认的未完成清单（5项）

> 用户在实际游戏中测试后确认：LAMPS / VLA / STR(表面天线相关) / DL4A(DataLINK4A)
> / HM(HarpoonMissile) / TM(TomahawkMissile) 这几项均未真正完成可用。
> 以下按验证方式分类记录，因为其中HarpoonMissile与此前纯代码分析的结论有
> 细微出入，需要说明。

| 类型 | 完成度 | 验证方式 |
|---|---|---|
| **LAMPS** | ❌ 未完成 | 反编译确认：`UYK44Type.createTE()`未override，实际生成`TileSimpleUYK44`(空壳) |
| **VLA**(uyk44语境) | ❌ 未完成 | 同上 |
| **DataLINK4A** | ❌ 未完成 | 同上 |
| **TomahawkMissile** | ❌ 未完成 | 同上 |
| **STR**(表面天线) | ❌ 未完成 | 与machineO模块此前确认的`TileSTR`空壳（无cable端口、无业务逻辑）一致 |
| **HarpoonMissile** | ❌ 用户实测未完成，**但与纯代码分析有出入，需要进一步说明** | 见下方说明 |

**关于HarpoonMissile的技术性说明**：反编译`UYK44Type.kt`显示`HarpoonMissile`
**确实override了`createTE()`**（指向`TileUYK44HarpoonMissile()`，属于此前
确认的"完整实现"8种类型之一，不在空壳之列）。但用户在实际游戏测试中确认
这个功能并不能真正使用。**可能的原因**（尚未逐一验证，留待需要时深挖）：
1. `TileUYK44HarpoonMissile`这一层存在且能正常配置，但连接到的下游
   `TileHMLauncher`(weapon.mk141HMLauncher，此前已精读)虽然是真实的
   "迷你VLS"式发射器实现，但**真正的鱼叉反舰导弹实体（EntityHarpoonMissile
   或类似类）可能像SM-3一样，从未被证实存在**——此前精读weapon模块时，
   只确认了`TileHMLauncher.mqiLaunchSer`机制存在，但未验证反舰导弹本身是
   否有独立的EntityXXX飞行/制导实现
2. 或存在其他此前未发现的运行时问题

**这提醒了一个重要方法论点**：`UYK44Type.createTE()`是否override，只能
确认"UYK44这一层的Tile转发是否实现"，**不能代表整条功能链路（一路到最终
的导弹实体/武器效果）都是完整的**——即便中间层看起来"完整"，最终武器效果
仍可能因为链路上更远的某个环节（如导弹实体缺失）而实际不可用。这与SM-3/
ESSM等案例是同一类问题的不同层级体现。

**待办**：若要精确定位HarpoonMissile失败的具体环节，需要检查是否存在
`EntityHarpoonMissile`（或类似命名）的导弹实体类，参照此前对SM-3/ESSM的
验证方式（检查`mqiLaunchSer`的`when(type)`分支是否处理了鱼叉导弹类型）。

## 4. 已知的疑似bug（非"未完成"，是真实/疑似的逻辑缺陷）

| # | 位置 | 状态 |
|---|---|---|
| 1 | `vector/Vec3IRange.contains` | **确认真实bug**，逻辑反转 |
| 2 | `weapon.vls/TileVLS.init()`的`cellMissileStatus`被覆盖两次 | 疑似bug，待javap验证 |

## 5. 关于"精读覆盖率"的诚实说明（与本清单性质不同，另案处理）

在讨论"mod内容缺什么"的过程中，也发现了我们自己精读工作本身存在的覆盖率
问题（与上面"mod本身未完成"是两回事）：
- `enums`模块：33个真实源文件，只精读约30个，缺口待补（如`NoneOrMissileType`
  等此前文档里提到过但未真正读的类）
- `vector`模块：8个真实源文件，只精读7个，缺口未知具体是哪个文件
- `gui`模块：89个真实顶层类（排除Kotlin编译器生成的`$`合成类后），已精读
  40个(newGui19+toastAlert21)，**仍有约49个未精读**，包括`UYK43GUI`/
  `UYK44GUI`/`UYQ21*`系列等重要的实际操作界面

**这部分不算"mod未完成"，是我们精读任务本身还没做完**，记录在
`docs/00_总览.md`的"尚未系统精读"清单里，与本文档的"mod内容缺失清单"
分开管理，避免混淆两种不同性质的"缺口"。

## 6. 重写时的优先级建议

如果按"游戏可玩性"排优先级，建议：
1. **先修复已知bug**（第4节，成本低、风险低）
2. **优先补全SM-3(反导)/ESSM(点防御)**——因为它们是"防御能力"的关键缺口，
   直接影响拦截系统能不能应对不同类型的威胁
3. TomahawkMissile/VLA/DataLINK4A/machineO的7个空壳设备——这些是"锦上添花"
   性质的内容扩展，可以按开发精力灵活安排，不是核心可玩性的阻塞项