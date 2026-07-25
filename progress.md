# PROGRESS.md

> 精读进度 + 重写进度的打勾清单。本文件在本轮长期对话结尾处基于完整对话
> 记录重新生成，反映截至目前的真实状态。请用这份覆盖本地旧版本。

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
- [x] `radarEntity`（核心+server+recording+debugPoint，8个文件）
- [x] `toolStruct`（61个源文件，接口契约+基础工具+适配器模式全覆盖）
- [x] `network`（8个子包全部精读）
- [x] `acts`（9/9文件，训练沙盒系统）
- [x] `datalink`（5/5文件，Link11协议）
- [x] `machineI.uyk43`（45个源文件，18个主要类精读，CD核心枢纽）
- [x] `machineI.uyk44`（27个源文件，16个真实类，含用户实测确认的6项未完成）
- [x] `machineI_other`（uyq21/anuyh3/cicClearBoard/electric，16/16类）
- [x] `machineO`（52/52类，14个子包，含完成度全景图：7空壳+5完整）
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
  未解矛盾（详见`docs/99_rebuild/完成度总清单.md`附录）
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

### 阶段1：横切基础设施（进行中）

- [x] `cable`（端口协议核心）— CableKind/SignalKind/CableConnectableInfo，
  ICableConnectableBlock/Tile/ICableUpdateTile，MasterPort/SlavePort/
  Connection，InfinitySlavePorts，PortsContainer+Walker
  —— **17项逻辑验证通过**
- [x] `cable`（物理电缆网络）— CableNetwork + CableConnectionMaker洪水填充
- [x] `cable.serializer` — CableWireFormat(GZIP+分片) + ChunkedPacketAccumulator
  —— **21项逻辑验证通过**（真实网络发送依赖`network`模块，已留占位）
- [x] `toolStruct` — 全部子部分编写完成 + 包结构拆分（9个子包：
  math/diagnostics/container/tick/launchingitem/power/aiming/radar/capability），
  **✅拆分后已重新编译验证通过（2026-07-25 `./gradlew compileKotlin` BUILD SUCCESSFUL）**
- [ ] `network` — 未开始
- [ ] `coreMod` — 未开始
- [x] `observer` — Observer/Observable接口 + Subject（属性委托+并发安全广播）+
  subscribes{}工具函数（4文件），**8项逻辑验证通过 + 编译验证通过（2026-07-25）**
- [x] `exception` — PowerCantChangeException（1个类），编译验证通过（2026-07-25）

### 阶段2-5：未开始

详见`REBUILD_PLAN.md`的完整阶段划分。

---

## 三、已知技术债/欠账（详见`docs/99_rebuild/完成度总清单.md`）

- `toolStruct/launchingitem/MissileTarget.kt`的`MissileTargetEntityServer`/
  `MissileTargetEntityClient`占位，待`radarEntity`模块重写后补
- `CustomTileEntity.sendToLoadingPlayers`空函数体，待`network`+`coreMod`
  模块重写后补
- `cable/serializer/CableWireFormat.kt`的`ChunkedPacketSink`未接入真实
  网络层，待`network`模块重写后补

---

## 四、下一步立即要做的事（优先级最高）

`toolStruct`拆分后的编译验证已完成（BUILD SUCCESSFUL），阶段1剩余模块：

1. **`observer` + `exception`**——体量最小，先做（`exception`仅`PowerCantChangeException`
   一个类；`observer`是`Subject`/`Observable`属性委托）
2. **`network`**——`PacketHandlerASM`+66种Packet+`IMessage`基础设施，写完可
   一次性回补`CableWireFormat`真实发包 + `sendToLoadingPlayers`两项欠账
3. **`coreMod`**——ASM字节码注入（`getLoadingPlayersAt`等），全新技术挑战，
   单独分配时间
4. 阶段1收尾后按`REBUILD_PLAN.md`进入阶段2（radarEntity/radar/CD核心）