# need-to-be-done— 这个mod到底还缺什么（汇总文档）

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

## 2. machineO 传感器/执行器设备（9/14子模块确认为空壳）

| 设备 | 缺失内容 |
|---|---|
| BMD / BMDL / BMDR | 只有外观模型和碰撞箱，无雷达探测/瞄准逻辑 |
| FCS2_31 | 未继承TileGunFCSBase，无火控瞄准逻辑（FCS2/SPQ9有） |
| NOLQ2(电子对抗干扰) | `enabled`字段硬编码true且从未使用，无干扰逻辑 |
| NORQ1 / ORQ1 / STR(天线) / TACAN | 只有`netChannelNum`字段，无cable端口、无任何业务逻辑 |

## 3. machineI.uyk44 相关 —— 用户实际游戏测试确认的未完成清单（6项）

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
| 2 | `weapon.vls/TileVLS.init()`的`cellMissileStatus`被覆盖两次 | **✅javap确认真实bug**，见下方说明 |
| 3 | `hooks/EntityAttackEventKt.fireLivingAttackEvent`的去重集合从不清空 | **✅javap确认原mod bug；重写commit `dd1a5e9`已修复**，见下方说明 |
| 4 | `coreMod`三个注入型`MethodVisitor`未覆写`visitMaxs` | **重写时已修正**，见下方说明 |
| 5 | `coreMod`注入方法的泛型签名`Set<+EntityPlayerMP>`与`List`描述符矛盾 | 纯元数据不影响运行，**重写时已改正为List** |

### 4.1 `TileVLS.init()`状态覆盖（2026-08-29 javap核实）

原始JAR的`TileVLS.init(IVLSData, int, String)`字节码明确显示：偏移132–220
逐格检查`itemStack`并向现有`cellMissileStatus`写入`NONE`或`STARE`；紧接着
偏移267–325又创建一个长度为`size`、所有元素均为`NONE`的新数组，并覆盖同一
字段。两个赋值阶段都真实存在，不是Vineflower循环解糖造成的假象。

因此预装弹药的`STARE`结果在方法返回前必然丢失。这是原mod真实bug；当前重写的
`weapon.vls`还只是依赖占位，正式迁入时应删除第一次无效计算或把状态计算移到
最终数组创建之后，只保留一次权威初始化。

### 4.2 关于 `fireLivingAttackEvent` 的去重语义（2026-07-25 javap 核实，2026-08-29重写修复）

字节码（`javap -p -c`）确认的真实逻辑：

```
140: Set.add(Float)        → boolean
147: ifeq 152              → add()==false（已存在=重复）才跳去 post 事件
150: iconst_0; ireturn     → add()==true（首次出现）直接返回 false，不发事件
```

即**同一 `(entity, source, amount)` 三元组第一次调用不发事件，第二次才发**。
这是刻意的去重设计：`attackEntityFrom` 在子类→super 调用链上会被注入多次
（每个签名匹配的类都被 patch），"第二次才发"使一次逻辑攻击只产生一个事件。

**缺陷**：`WeakHashMap` 只能在 entity/DamageSource 被 GC 时回收整个条目，但
`Set<Float>` 内部的 amount 集合从不清空。而 `DamageSource` 大量使用静态单例
（`DamageSource.inFire` 等），所以**第二次发生同样参数的攻击时，会在调用链
第一层就触发事件**，去重失效。

重写commit `dd1a5e9`不再用跨调用永久集合，也不采用会误吞同tick合法攻击的
按tick清空方案。coreMod现在在方法入口建立线程内调用链深度：最外层调用立即
post一次事件，子类→super嵌套只增加深度；每条原方法`IRETURN`/显式`ATHROW`
路径注入退出调用，取消事件的早退则在入口立即释放。这样同一次逻辑攻击恰好一次，
而随后参数完全相同的独立攻击仍会正常触发。3项gate测试及JVM字节码校验覆盖
嵌套、重复独立调用和栈深。

### 4.3 关于 coreMod 的 `visitMaxs`（2026-07-25 重写时发现并修正）

原 mod 的 `EntityAttackEventVisitor.InnerMethodVisitor` 等三个注入型
`MethodVisitor` **都没有覆写 `visitMaxs`**。由于 `ASMClassTransformer` 用的是
`ClassWriter(0)`（不自动重算 maxs），宿主方法原本声明的 `maxStack` 会被原样
写出——如果它小于注入代码所需的栈深，JVM 校验器会以
`VerifyError: Operand stack overflow` 拒绝加载该类。

真实 MC 的 `attackEntityFrom`/`addPlayer`/`registerIcons` 实现栈深都天然够用，
所以原 mod 从未暴露这个问题。但这让注入的正确性依赖于宿主方法的实现细节，
一旦某个 mod 或某个版本提供了极简实现就会炸。

重写代码已覆写 `visitMaxs` 抬高下限；受击事件增加退出钩子后下限为4，
其余两个注入点仍分别为2/1。
`CoreModSmokeTest` 用 `maxStack=1` 的极简实体和 `maxStack=0` 的极简
`registerIcons` 复现了原始 `VerifyError`，修正后 22 项全通过。

## 5. 精读覆盖率状态

此前记录的 `enums`/`vector`/`gui` 覆盖缺口均已通过真实文件清单复核并补齐；
逆向精读阶段现已实质性完成。剩余的是 Mk158 64格、Harpoon不可用等
“已读但证据互相矛盾”的问题，不是漏读。权威清单见根目录`progress.md`。

## 6. 重写时的优先级建议

如果按"游戏可玩性"排优先级，建议：
1. **先完成重写工程的最小可运行闭环**：Mod启动/注册、cable tick、
   `EntityRadar`、UYK43真实状态机和网络安全；详见
   `docs/00_project/07_code-quality-audit.md`
2. **再修复已知原mod bug**（第4节）
3. **优先补全SM-3(反导)/ESSM(点防御)**——因为它们是"防御能力"的关键缺口，
   直接影响拦截系统能不能应对不同类型的威胁
4. TomahawkMissile/VLA/DataLINK4A/machineO的9个空壳设备——这些是"锦上添花"
   性质的内容扩展，可以按开发精力灵活安排，不是核心可玩性的阻塞项

---

## 附录：一个诚实记录的未解矛盾 —— TileMk158VLS 的真实格子数

> 这一段完整记录了一次深入排查但最终没有得出结论的过程，如实保留，
> 供以后重新审视或有新线索时参考，而不是勉强给出一个缺乏证据的解释。

**用户确认的事实**：游戏里`Mk158`和`Mk159`是两个独立的可放置方块，右键
打开后装载单元数量：`Mk159`=32个，`Mk158`=64个。用户明确排除了"版本不
一致"的可能性（同一个jar，同一次测试）。

**静态代码分析已排查、且全部证伪的假设**：

1. **构造函数覆盖**：`TileMk41VLSBase`（抽象基类）只有一个无参构造函数
   `init(this, 32, "Mk.159 VLS")`，`TileMk158VLS`/`TileMk159VLS`均未覆盖
   构造函数（源码grep确认 + javap字节码确认，`TileMk158VLS`真实只有1个
   无参构造函数、5个方法，没有任何隐藏方法）
2. **方块放置时的动态大方块逻辑**：`BlockMk158VLS.kt`只有23行，是最简单
   的单方块实现（`func_149915_a`直接`TileMk158VLS()`），没有`BigBlock`/
   `IBigBlock`相关的多格拼接逻辑
3. **物品堆叠数量**：`MissileItem`没有覆盖`maxStackSize`/
   `getItemStackLimit`等任何堆叠数量相关方法，排除"32格×2堆叠=64发"的
   猜测

**结论**：静态代码层面（源码 + 字节码双重验证），`TileMk158VLS`和
`TileMk159VLS`的格子数配置逻辑完全相同（都是基类默认的32），找不到任何
让`Mk158`变成64格的机制。但用户确认游戏里`Mk158`确实是64格。

**这是一个目前无法解释的真实矛盾**，已排查的方向全部证伪。可能的方向
（未验证，仅供以后参考，不作为结论）：
- 反编译/反混淆流程中，这部分代码可能存在我们未发现的还原错误
  （`CallSite_ASM`混淆还原涉及17000+处调用，理论上不能100%排除个别
  还原错误的可能，但目前没有具体证据指向哪里）
- 可能存在我们完全没有找到的、真正配置64格的代码路径（比如某个我们
  没有精读过的角落）

**如果以后要重新调查，建议的下一步**（本轮未执行，留给未来）：
- 直接对比`TileMk158VLS.class`的原始字节码指令（不经过Vineflower反编译，
  用`javap -c`看完整的指令级别内容），确认`init`调用点传入的常量到底是
  32还是64，排除反编译工具本身的问题
- 检查是否存在跨版本的资源文件（如`.json`配置）动态控制格子数的可能性
  （本次分析范围仅限`.kt`/`.java`源码，未检查`assets`资源目录）

---

## 重写代码的"欠账清单"（依赖顺序导致的暂时占位，必须回来补）

> 按"一个模块写完才能下一个"的规则，以下是因为依赖的模块还没写到，
> 暂时用占位/TODO处理的地方。每写完对应的依赖模块后，必须回来逐项补上。

### 1. ~~`toolStruct/MissileTarget.kt` — 依赖 `radarEntity` 模块~~ **✅ 已回补**

(2026-08-29状态核对：已随`radarEntity`/`radar`阶段全面对接真实实体流并
清除了Placeholder与`@Deprecated`。)

### 2. ~~`toolStruct/CustomTileEntity.kt` + `cable/WorldAccess.kt` — 依赖 `network`/`coreMod` 模块~~ **✅ 已回补**

（2026-07-25，commit d8f356b：新增 `PacketHandlerASM.sendPacketPlayersLoadingTheBlock`，经 coreMod 注入的 `PlayerManager.getLoadingPlayersAt` 拿到区块观察者后逐个发包。）

### 3. ~~`cable/serializer/CableWireFormat.kt` — 依赖 `network` 模块~~ **✅ 已回补**

2026-08-29已接通Packet 96/99：保留原版“普通packetId + 最后一片按位取反”线格式、
200字节GZIP分片、服务端快照缓存与客户端入世界主动请求。handler仅入Tick队列，
世界/Tile修改在主线程执行。

### 4. `enums/VLSType.kt` 附近 — Mk158的64格之谜（悬而未决，非依赖阻塞）

不属于"依赖顺序"欠账，是一个我们排查了四条路径仍未解开的真实矛盾（详见
本文档"附录"章节），留待以后有新线索时重新调查。

### 5. `machineI.uyk43/GunLIController.kt` — weapon落地前已显式禁用

`GunLIController`深度依赖尚未实现的舰炮运行时。P0不再保留“看似接受、实际丢弃”
的空壳：`submit()`现在返回带稳定原因的`Disabled`结果，入口不会入队或修改状态，
并有回归测试。**待相关武器模块与弹药结构实现后**再启用完整的`update`、
`requestShare`、`serverTick`与Packet 112–116。

### 6. ~~`cable` 客户端连接恢复路径 — 依赖B层消息~~ **✅ 已回补**

2026-08-29已修复D3-D6：双向断连、`accept=false`自动释放、`tryConnectTo`
返回语义及`isValid`端点校验。commit 576c156又补上Tick双端队列、更新标记、
卸载清理、`PortsContainer.doResetPhase/doConnectPhase`和基于物理
`CableNetwork`的邻接算法。本轮已补真实Cable Block/Tile注册与世界resolver、
Packet 96/99及D1：先全量断开，再应用所有accept状态，最后按服务端坐标恢复连接，
不复用服务端拓扑搜索，也不依赖Tile记录顺序。

### 7. 运行闭环稳定化 — ✅ P0已完成

2026-08-29审计确认以下问题必须先处理：

- ✅ `AegisSystemMod`已接Logger/config/network/proxy/event/GUI初始化；
- ✅ `TickEventManager`、真实Cable Tile世界适配器、Packet 96/99和D1均已恢复，
  三种Cable在集成世界放置并通过退出重载持久化验证；
- ✅ `EntityRadar`集合包裹、订阅作用域、错误iterator、反向区间、二次射线及
  编队占位逻辑已按javap恢复，并由11项radar/formation回归覆盖；
- ✅ P0.1已删除`ModAegisSystem`占位门面，接通当前Block/Tile/renderer注册，
  并通过集成世界取得、放置、退出重载及旧ID迁移验收；
- ✅ UYK43模式真实子类、CD坐标、WCS/表面雷达拓扑、SPY-1D四面探测、自动
  WCS/LI、Packet 18/19和飞行中制导已接通；失效导弹按真实map UUID移除；
- ✅ GunLI在weapon落地前显式禁用并测试；
- ✅ 当前16个handler校验方向并封送主线程；9个C2S注册覆盖距离、编辑权限、
  绑定GUI能力、payload/gzip/集合边界和Packet 99限流；
- ✅ 客户端Cable/雷达状态、服务端Link11全局引用在世界/服务器边界清理；
- ✅ commit `10a1d69`后JDK 8下155/155测试和`assemble`通过；Forge连续两次
  进入同一集成世界并完成握手、Packet 96/99、保存与重载。

P0不再阻塞后续开发。用户已把下一优先级调整为模型/渲染/贴图；第一批MQO基础
设施与8个P0设备renderer由commit `f3687af`完成，后续顺序以根目录`TODO.md`为准。
