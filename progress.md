# progress.md（根目录）— 精读 + 重写进度打勾清单

> 精读进度 + 重写进度的打勾清单。本文件在本轮长期对话结尾处基于完整对话
> 记录重新生成，反映截至目前的真实状态。请用这份覆盖本地旧版本。

---

## 零、两个工程的关系（新接手必读）

本项目跨两个目录，职责不同：

| 目录 | 角色 | 内容 |
|---|---|---|
| `ASM-Recovere`（**本目录**） | 逆向资料库 + 进度中枢 | `decompile_clean/asm/` 反编译源码、`docs/` 精读成果、`progress.md`/`REBUILD_PLAN.md`/`TODO.md`/`AI_ONBOARDING.md` 全部规划文档。**无 gradle 工程，不编译。** |
| `Aegis-System-Mod`（`~/IdeaProjects/Aegis-System-Mod`） | 真正的重写 gradle 工程 | 重写后的 Kotlin 代码全部落在这里（`src/main/kotlin/mil/usn/asm/`）。vector/matrix/enums/cable/toolStruct/observer/exception 等成果均在此。编译验证用 `./gradlew compileKotlin`。 |

**约定**：所有"精读/规划/进度记录"写在本目录；所有"重写代码"写进 `Aegis-System-Mod`。
提交重写代码时在 `Aegis-System-Mod` 里 commit，本目录只提交文档变更。

---

## 一、逆向工程精读进度

### 已100%完成精读的模块

- [x] `00_project`（4份元信息：module-map/anchor-reading-list/mod-entry/deobfuscation）
- [x] `vector`（8个源文件，Vec2D/Vec3D/Vec3I/Vec3IRange/CastKt/RangeKt/UtilKt）
- [x] `matrix`（Mat3x3D）
- [x] `enums`（33个源文件全部核实，此前"少读3个"的判断已核对反编译目录后
  证实为误判——差异是Kotlin编译器生成的合成类）
- [x] `cable`（24个文件，端口协议+网络同步协议）
- [x] `coreMod`（ASM字节码注入）
- [x] `radarEntity`（核心+server+recording+debugPoint，**28个真实文件4462行**；此前记的"8个文件"只数了顶层包）
- [x] `toolStruct`（61个源文件，接口契约+基础工具+适配器模式全覆盖）
- [x] `network`（8个子包全部精读）
- [x] `acts`（9/9文件，训练沙盒系统）
- [x] `datalink`（5/5文件，Link11协议）
- [x] `machineI.uyk43`（45个源文件，18个主要类精读，CD核心枢纽）
- [x] `machineI.uyk44`（27个源文件，16个真实类，含用户实测确认的6项未完成）
- [x] `machineI_other`（uyq21/anuyh3/cicClearBoard/electric，16/16类）
- [x] `machineO`（52/52类，14个子包，含完成度全景图：9空壳+5完整）
- [x] `radar`（35/35类，8个子包，EntityRadar主引擎+LSD+6个雷达型号）
- [x] `weapon`（35/35类，含TileVLS的CFR技术债修复+深度精读）
- [x] `missile`（entity 8/8 + 核心6类 + item 15类，含motion()跨音速仿真发现）
- [x] `hooks`（7/7文件）
- [x] `debug`（4/4文件，含日文文本确凿证据）
- [x] `recipe`（1/1文件）
- [x] `particle`（12/12类）
- [x] `modelLoader`（11/11类，含Display List渲染修正）
- [x] `block`（13/13类，含cable洪水填充+HitBox透明代理两大补充发现）
- [x] `gui.newGui`（19/19类，9-Slice+模板缓冲区裁剪+DSL发现）
- [x] `gui.toastAlert`（21/21类）
- [x] `gui.radarGui`（6/6类）
- [x] `gui`本体（89个真实顶层类，含UYK43GUI/UYK44GUI/UYQ21*系列）
- [x] `observer`（4/4文件，Subject属性委托发现）
- [x] `exception`（1/1文件）

### 精读阶段遗留的未解问题（非"未读"，是"读了但有矛盾"）

- [ ] `TileMk158VLS`为何在游戏里是64格——四条排查路径已证伪，诚实记录为
  未解矛盾（详见`docs/99_rebuild/need-to-be-done.md`附录）
- [ ] `HarpoonMissile`为何用户实测不可用——代码层面看是完整实现，矛盾未解

**逆向工程精读阶段：实质性完成。** 剩余的是"已读但有解释不了的矛盾"，
不是"还没读到的内容"。

---

## 二、重写代码进度

### 阶段0：地基（已完成）

- [x] `vector` — 生成器(Vec2D/Vec3D/Vec3I/Vec3IRange) + 序列化扩展 +
  `rotateFromSouthAroundBlockCenter`，已编译验证
- [x] `matrix` — Mat3x3D，已编译验证
- [x] `enums` — 状态机去反射化 + SM-2完整模型 + WeaponType修正为4种真实
  类型 + CanisterType家族 + LauncherType/VLSType/RadarType修正，已编译验证

### 阶段1：横切基础设施（P0范围已闭环，后续消息随业务模块迁入）

- [x] `cable`（端口协议核心）— CableKind/SignalKind/CableConnectableInfo，
  ICableConnectableBlock/Tile/ICableUpdateTile，MasterPort/SlavePort/
  Connection，InfinitySlavePorts，PortsContainer+Walker
  —— **15项端口/拓扑 JUnit 验证通过**；2026-08-29 按 javap 结论修复双向断连、
  `accept=false`自动断连、`tryConnectTo`返回语义和`isValid`端点校验，并补
  reset/connect阶段与基于物理CableNetwork的邻接解析算法
- [x] `cable`（物理电缆网络）— CableNetwork + CableConnectionMaker洪水填充
- [x] `cable.serializer` — CableWireFormat(GZIP+原版分片) + ChunkedPacketAccumulator
  + CableStateCodec + Packet 96/99真实收发与D1恢复——**15项序列化/协议JUnit验证通过**
- [~] `toolStruct` — **⚠️ 此前误标为"全部子部分编写完成"，2026-07-25 写 `radarEntity`
  时发现缺 10 个类**（原 56 个真实顶层文件里）。**已逐个核对依赖后重新分类**——
  其中多数不是"忘了写"，而是**真的被后续阶段的模块阻塞**，只是这个阻塞从未
  被记入欠账：

  | 缺失类 | 行数 | 状态 |
  |---|---|---|
  | `EntityBasicInfo` | 67 | ✅ 已补（commit da7fc0a） |
  | `WeaponEntityData`+`WeaponEntity` | 139 | ✅ 已补（适配器模式之三的基类+真实实体侧） |
  | `Link11Mode` | 37 | ✅ 已补 |
  | `ASMRandom` | 42 | ✅ 已补 |
  | `WeaponRadarEntityData` | 98 | ✅ 已补完（随 radarEntity 模块一并完成） |
  | `Tool` | 247 | ⬜ 阻塞于 `weapon.vls.CellMissileStatus`（阶段4） |
  | `VlsModuleCell` | 20 | ⬜ 阻塞于 `weapon.vls.Module/TileVLS`（阶段4） |
  | `GunLaunchingItem` | 383 | ⬜ 阻塞于 `machineI.uyk43` + `missile` + `gui` |
  | `MissileLaunchingItemViewOfGunLI` | 355 | ⬜ 阻塞于同上（适配器模式之二） |

  **结论修正**：真正"能写却漏写"的是前 4 项 285 行，已补完并通过 12 项测试。
  当时余下 5 项 1103 行转记为跨阶段欠账；其中 `WeaponRadarEntityData` 后来已随
  radarEntity 完成，当前还剩 4 项 1005 行（见下方第三节），不再算作"阶段1 未收尾"。

  **但教训不变**：模块被标为完成时，这些阻塞项一条都没被记下来。
  `AI_ONBOARDING.md` 6.2.1 已补上机械的文件级 diff 复核方法——
  **光靠"编译通过"测不出漏写**，没人引用的类缺了也照样 BUILD SUCCESSFUL。
- [~] `network` — **A 层基础设施已完成**（2026-07-25，编译+逻辑验证通过）：
  `ByteBufOutputStream`、`NetworkSerialization`（gzip/gunzip/forData/toData/
  readList/writeList/readCollectionTo/writeCollection/UTF8/outputStream，
  含 Vineflower `for(i in size..0)` resugar artifact 的修正）、`PacketHandlerASM`
  （SimpleNetworkWrapper 封装 + 4 个发送方法 + `PacketId` 完整保留 66 个
  discriminator/Side 分配表作为功能地图）、`TileEntityMessage` 基类（pos/actsPos
  框架 + ACTS 世界套世界寻址，用 `ActsWorldResolver` 接口 seam 占位）。
  P0已注册radar、LI 18/19、Power 69/71和当前tileSync消息；16个现有handler
  显式校验Side并切回主线程，9个C2S注册由安全清单约束距离、权限、GUI能力、
  payload边界和限流。其余B层消息随gunLi/missile/link11/other模块补齐。
- [x] `coreMod` + `hooks` — ASM 字节码注入（8文件）+ 事件消费端（7文件）。
  4 个 Visitor：`EntityAttackEventVisitor`（所有实体受击可取消钩子）/
  `TextureMapHookVisitor`（图标补注册）/`PlayerManagerHookVisitor` +
  `PlayerInstanceHookVisitor`（联手给原版新增"查询区块观察玩家"公开 API）/
  `HooksKtVisitor`（整体替换 `HooksKt._getLoadingPlayersAt` 占位方法体）。
  **22 项逻辑验证通过 + 编译验证通过（2026-07-25）**，其中 4 项把转换结果真正
  `Class.forName` 加载进 JVM，由字节码校验器验证手写的 frame/maxs。
  **已提交（Aegis-System-Mod commit d8f356b）**

  **相对原 mod 的两处有意修正**：
  1. 三个注入型 `MethodVisitor` 覆写 `visitMaxs` 抬高 `maxStack`。原 mod 未覆写，
     等于假定宿主方法栈深天然够用——真实 MC 里恰好成立所以从未暴露，但这让注入
     正确性依赖宿主实现细节。烟雾测试用 `maxStack=1` 的极简实体复现出了
     `VerifyError: Operand stack overflow`
  2. 注入方法的泛型签名原写作 `Set<+EntityPlayerMP>`，与实际 `List` 描述符自相
     矛盾（纯元数据，不影响运行），改正为 `List`

  **已 javap 核实并有意修复**：原`fireLivingAttackEvent`永久集合会污染下一次
  独立攻击；commit `dd1a5e9`改为线程内重入深度，使同一调用链恰好一次、下一次
  相同攻击仍正常触发，入口/返回/异常路径均有字节码回归。
- [x] `observer` — Observer/Observable接口 + Subject（属性委托+并发安全广播）+
  subscribes{}工具函数（4文件+烟雾测试），**当前7项JUnit验证通过 + 编译验证通过（2026-08-29复核）**，
  **已提交（Aegis-System-Mod commit 2e959ec，2026-07-25）**
- [x] `exception` — PowerCantChangeException（1个类），编译验证通过（2026-07-25），
  **已提交（同 commit 2e959ec）**

### 稳定化里程碑：最小可运行闭环（✅ 2026-08-30完成）

> 重写commit `10a1d69`关闭P0：JDK 8下155/155测试及`assemble`全绿；Forge
> 客户端连续两次进入同一集成世界，4个Mod/CoreMod、双端握手、Packet 96/99、
> 保存重载正常。完整证据见`docs/00_project/07_code-quality-audit.md`。

- [x] 接通唯一Mod入口：Logger/config/network/proxy/event bus/GUI路由/renderer
- [x] 注册UYK43、UYK44和六种雷达；注册清单、唯一ID与Tile无参构造有测试保护
- [x] Forge客户端进入集成世界；UYK43/OPS20可取得、放置并在退出重载后保留；
      早期`tile.UYK-43/44`注册名已有显式迁移
- [x] TickEventManager双端队列/更新标记/卸载清理、PortsContainer reset/connect、
      真实Cable Block/Tile世界resolver、Packet 96/99及D1客户端恢复已完成；
      三种metadata在集成世界放置并通过退出重载持久化
- [x] 按javap重写`EntityRadar`残留控制流并补航迹/同步/录像/火控测试
      （commit `f9cb580`，新增11项回归）
- [x] UYK43真实Tile、CD坐标、WCS/表面雷达拓扑、SPY-1D四面探测、自动分配、
      Packet 18/19、导弹制导和失效UUID清理已完成；GunLI显式安全禁用
- [x] 最小模式GUI、绑定容器、CD观察订阅、物理雷达右键电源、Power 69/71、
      NBT状态、当时的可见贴图兜底及客户端/服务端世界边界清理已完成；兜底已在
      后续commit `f3687af`由真实MQO TESR替代
- [x] 网络方向、主线程、距离、权限、GUI能力、payload/gzip/集合边界和限流完成

### 阶段2：雷达与核心枢纽（P0运行主链完成，扩展内容继续推进）

**规划变更（2026-07-25）**：`radarEntity` 与 `radar` **合并为一个块**一起写。
原因是三方循环依赖——`ServerEntityRadarAccess` 持有 `TileUYK43_CD` 反向引用、
`SingleServerRadarEntityData` 的构造要 `EntityRadar.getEntityNameForAssign`、
而 `EntityRadar` 反过来消费雷达航迹。曾考虑接口 seam 拆开，最终判断两者咬合太紧、
窄接口会切在不自然的地方，合并更诚实。详见 `REBUILD_PLAN.md` 阶段2。

`radar` 的**渲染层 444 行剥离到阶段5**（6型号的 `*Model`/`*Renderer` 共12文件，
依赖 `modelLoader`）。合并块的逻辑部分约 6800 行。

- [x] `radarEntity` 枚举（`Ally`/`TargetKind`/`RadarEntityStatus`）+ 三个接口
      —— 提交 da7fc0a。**枚举构造实参已用 javap 从原 jar `<clinit>` 取回**
      （Vineflower 会把枚举实参全丢掉）：`Ally.Enemy = -1`（负数）、
      `TargetKind.Submarine = 5`（4 是故意留的空档，传 4 抛异常）、
      `RadarEntityStatus.Found(0,可见)/NotFound(1,不可见)/Lost(2,不可见)`
- [x] `radarEntity.debugPoint` + `CommonEntityRadarAccess` —— 提交 7d6007e，
      10 项测试。调试点增量同步：脏标记只在值真变时触发；删除靠哨兵名编码且
      不写坐标
- [x] `Logger`（合并块共同前置）—— 提交 104fb24
- [x] `ServerRadarEntityData`（对数时间轴历史缓冲）—— **已从 wip 迁入重写工程**。
      **5 处 downTo 循环已 javap 逐条核实**（反编译把退出条件整个反了，
      照抄会得到立刻 break 的空壳）；发现 `posBuffClear` 的真实 bug 与
      `underCnt == 10` 死分支，详见 `docs/99_rebuild/need-to-be-done.md`
- [x] `CommonVars` / `ASMConfigCore`（共同前置，291行）
- [x] `ServerEntityRadarAccess`/`Single`/`Complex`服务端主链已稳定化：航迹号、
      可见系统、5格编队建立/分裂、中心更新、成员迁移与生命周期均有测试
- [~] `radarEntity` client/recording已有基础实现；P0全量/增量与世界清理已完成，
      LSD播放界面仍待后续模块
- [x] `radar` 顶层`EntityRadar`控制流与自动武器解算已按javap重写；集合、订阅、
      iterator、反向区间、二次射线和无目标计时残留已清除
- [x] `radar`六型号Block/Tile与真实MQO TESR已注册；方向、OPS-28/SPS-49旋转
      部件、WGB贴图和资源重载均已验收；LSD回放仍待后续
- [x] 回补了 `MissileTarget.kt` 所需的客户端雷达数据流序列化机制
- [x] P0 radar网络消息已注册，handler方向/主线程/payload边界已接通
- [x] 清除`EntityRadar`残留的反编译临时变量/强转/反向区间并增加业务测试

### 阶段3：其余machineI + machineO（进行中）

- [x] `machineI.uyk43` P0范围完成；完整舰炮/武器内容按阶段4继续
- [~] `machineI.uyk44` 8种已迁变体、模式切换、NBT与端口路由完成；原mod本身
      的6项枚举占位仍属P3内容缺口
- [ ] `machineI_other`（UYQ21/anuyh3/cicClearBoard/electric）：P1后恢复
- [ ] `machineO`（14个子包）：在`machineI_other`后推进

### 阶段4-5：阶段5模型基础设施已提前启动

- [x] `modelLoader`核心职责重写：MQO解析、UV/法线/三角化、双编码、Forge适配、
      CPU缓存、渲染线程Display List与资源重载清理
- [x] UYK43/UYK44及六种雷达真实模型和贴图完成游戏内视觉验收
- [x] OPS-28/SPS-49跨帧旋转插值（commit `aeb28bc`）；物品栏/手持/掉落物继续保留
      原版方块贴图图标
- [ ] 13个OBJ和其余设备/武器/导弹renderer随对应业务模块迁入

详见`REBUILD_PLAN.md`的完整阶段划分。

### 其他任务

- [x] 静态资源资产转移：清点并将 157 个模型、纹理、音效、语言包及 AT 配置文件从原工程完整迁移至重写工程的 `assets/asm` 目录下，并完成 DOMAIN 对齐。

---

## 三、已知技术债/欠账（详见`docs/99_rebuild/need-to-be-done.md`）

- ~~`toolStruct/launchingitem/MissileTarget.kt`占位~~ **✅已随 radarEntity 回补**
- ~~`CustomTileEntity.sendToLoadingPlayers`空函数体~~ **✅已回补**
  （2026-07-25，commit d8f356b）：新增
  `PacketHandlerASM.sendPacketPlayersLoadingTheBlock`，经 coreMod 注入的
  `PlayerManager.getLoadingPlayersAt` 拿到区块观察者后逐个发包
- ~~`cable/serializer/CableWireFormat.kt`真实网络层与D1恢复~~ **✅已回补**：
  Packet 96/99、原版final-id分片、服务端缓存、客户端请求与坐标恢复均已接通
- `network/TileEntityMessage.kt`的`ActsWorldResolver`接口 seam，待`acts`落地后
  安装真实 resolver
- **`toolStruct` 的 4 个跨阶段阻塞类**：
  - `Tool`(247行) / `VlsModuleCell`(20行) → 待阶段4 `weapon.vls`
  - `GunLaunchingItem`(383行) / `MissileLaunchingItemViewOfGunLI`(355行,
    **适配器模式之二**) → 待 `machineI.uyk43` + `missile` + `gui`
- `machineI.uyk43/GunLIController`在weapon落地前已显式禁用并测试；完整实现仍受
  上述发射项与weapon阻塞
- cable端口D3-D6语义缺陷 **✅ 2026-08-29已修复并新增5项回归测试**；
  Tick/PortsContainer阶段与邻接核心 **✅ commit 576c156**；真实Cable Tile、
  Packet 96/99与D1也已于2026-08-29完成

---

## 四、2026-07-25 历史进度快照

> 本节保留当日调查记录，不再代表当前下一步；当前阶段以第二节为准。

### 本日完成

| 提交 | 内容 |
|---|---|
| `d8f356b` | **`coreMod` + `hooks`**：ASM 字节码注入 4 个 Visitor + 事件消费端；回补 `sendToLoadingPlayers` 欠账；jar manifest 补 `FMLCorePlugin` |
| `76816fc` | **测试基础设施正规化**：`src/test/kotlin` + JUnit 5，5 套烟雾测试迁为独立 `@Test`；顺带修掉"测试被打进发布 jar"的实际问题 |
| `da7fc0a` | **补 `toolStruct` 缺口第一批**（4类285行）+ `radarEntity` 地基 |
| `7d6007e` | **`radarEntity.debugPoint`** + `CommonEntityRadarAccess` |
| `104fb24` | **`Logger`** |

**当日测试：40 → 62 个用例，全绿**（后续已增至103个）。

### 本日发现的原 mod 缺陷（均已 javap 核实，非反编译 artifact）

1. `coreMod` 三个注入型 `MethodVisitor` 未覆写 `visitMaxs`，注入正确性依赖宿主
   方法栈深 —— **已修**，烟雾测试用极简桩类复现了原始 `VerifyError`
2. `fireLivingAttackEvent` 去重集合从不清空，第二次同参攻击去重失效 ——
   **照实复现未擅自改**，待定夺（`TODO.md` P0）
3. `ServerRadarEntityData.posBuffClear` 清空循环的下标恒为起点，同槽反复写、
   后面全没清 —— **已修**（行为中性：唯一调用点在死分支里）
4. 上条的调用点 `underCnt == 10` 永不成立（守卫是 `< 9`）—— 照实保留
5. `WeaponRadarEntityData.isDead` 返回 `isVisibleFromRadar`，**逻辑反转** ——
   字节码无取反指令，确认真实 bug。待该类落地时修（与 `Vec3IRange.contains` 同类）

### 本日发现的文档失真（均已修正）

- `toolStruct` 被三份文档标为"✅ 完成"，实际缺 10 个类。核对依赖后：4 类 285 行
  确属漏写（已补完），5 类 1103 行是真实的跨阶段阻塞（已转欠账）。
  **教训：光靠"编译通过"测不出漏写**——没人引用的类缺了也照样 BUILD SUCCESSFUL。
  文件级 diff 复核方法已固化进 `AI_ONBOARDING.md` 6.2.1
- `radarEntity` 规模记录"8个文件"实为 **28个真实文件4462行**
- `machineO` 空壳设备数"7"实为 **9**（5+7=12≠14 是算术破绽）
- `machineI.uyk44` 未完成项"5项"实为 **6项**（漏了 STR）
- `TickRunnerSmokeTest.kt` 被当作既有范例引用，该文件**从未存在**
- 55 处失效的文档交叉引用（`cc01868` 改 kebab-case 时遗留）

### 本日 agent 首次试跑（B 组）

`enum-arg-extractor` 跑完 `decompile_clean/asm/enums/`，产出
`docs/enums/enum-wire-values.md`（308行）：10 个真枚举用 javap 复原实参、
13 个 sealed-object 单例字节码交叉验证、10 个非枚举正确跳过。

**主会话独立抽验三条通过**（`ActsMode` 偏移 / `LauncherType` 负面断言 /
`GunLaunchItemPhase` 默认参数掩码），确认 agent 读懂了 Kotlin 默认参数的字节码
形态而非照抄源码。**B 组模式验证成功，可以铺开。**

新发现的坑（已进 `TODO.md` P3.5）：`LaunchableMissileType` 的 5/7 个 object
用了默认参数位掩码，**反编译源码里的物理参数字面值不保证是生效值**——
阶段4 写 `missile` 前必须逐个核实，这些是直接影响弹道的数。

流程上收紧了两点：产出路径统一到 `docs/enums/enum-wire-values.md`（agent
原本写去了 99_rebuild）；agent 定义里把"自检"从"声明方法相同"改为"必须重新
跑出结果并贴证据"——这次它是声明等价而非演示等价，自检形同虚设。

### 当前下一步（2026-08-30）

P0最小可运行闭环已完成；用户随后把优先级调整为模型/渲染/贴图。第一批表现层
基础设施和8个P0设备由commit `f3687af`完成，雷达跨帧插值由`aeb28bc`补齐，物品
视图保持原版贴图图标。下一步先为控制台补通电/屏幕发光状态和视觉回归场景；随后在
业务设备迁入时扩展OBJ与weapon/missile renderer，再处理P1及恢复`machineI_other`。
完整清单见`TODO.md`和`docs/00_project/07_code-quality-audit.md`。
