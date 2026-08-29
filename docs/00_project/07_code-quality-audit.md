# 2026-08-29 重写工程代码质量审计

> 审计对象：`~/IdeaProjects/Aegis-System-Mod` 当前工作树。
> 本文是审计证据与验收基线；任务优先级以根目录 `TODO.md` 为准，阶段状态以
> `progress.md` 为准。

## 1. 结论

当前工程已完成**P0最小可运行闭环**。这表示当前迁入的UYK43/UYK44、Cable、
六种雷达、雷达航迹和最小CD/WCS状态机已接通注册、生命周期、网络、持久化和
玩家入口；不表示原mod全部内容已经恢复，weapon/VLS、LSD回放、ACTS和P1以后
的设备/导弹缺口仍按`TODO.md`继续。

2026-08-30 当前一轮使用 JDK 8 验证：

- `./gradlew test`：160/160 通过；
- `./gradlew assemble`：compile、reobf、shadow、assemble 通过；
- 覆盖包含cable/Tick、序列化、coreMod、observer、radar航迹/编队、SPY-1D
  几何、自动WCS、Packet 18/19、导弹制导、网络安全、世界卸载、MQO全量资产、
  P0设备TESR与电源入口；重写工程产出阴影发布Jar。

P0.1-P0.3修复后重新验证：测试增至103项、测试类增至14个；Forge客户端
成功加载4个Mod并进入集成世界。UYK43/OPS20可在创意模式取得并放置，正常退出
重载后仍能按原坐标找到；早期重写误用的`tile.UYK-43/44`方块和物品注册名可显式
迁移。Tick调度器接入后再次进入同一世界并正常卸载，无新增运行时异常。
P0.2完成后又在真实集成世界放置White/Gray/Black三种Cable，退出保存并重新进入，
三种metadata均按原坐标保留；Packet 96/99的入服请求/响应期间无协议或线程异常。
P0最终验收又连续两次进入同一世界并正常保存/停止集成服务器；FML识别4个Mod，
CoreMod三类钩子、双端SimpleImpl握手和Packet 96/99正常，旧的
`Incorrect cable record tag 2`未再出现。

## 2. 阻断级发现

### 2.1 Mod启动链未接通（✅ P0.1首轮已修复）

`AegisSystemMod.preInit/init`尚未调用Logger、配置、PacketHandler、proxy初始化，
也没有注册TickEventManager、配置事件、ServerEntityRadarAccess事件或GUI handler。
`ServerEntityRadarAccess`构造时会读取`ASMConfigCore.rsUptime`，因此正确初始化顺序
不是可选优化，而是运行前提。现已按Logger→config→network→registry顺序接线，
init阶段注册GUI、Tick/config/radar事件并调用proxy renderer/init；集成世界回归通过。

### 2.2 EntityRadar反编译控制流残留（✅ P0.3已修复）

已在重写源码确认：

- `listOf(ERA.entityList)`把整个collection包成单个元素，后续强转航迹对象；
- 事件订阅在`finally`中创建后立即取消，无法收集本轮变更；
- 玩家与录像器循环错误检查已经耗尽的`iterEntries`；
- 两处弹道搜索使用`maxTime..0`式空区间；
- 第二次遮挡射线只更新变量，没有重新调用`rayTraceBlocks`。

commit `f9cb580`已逐段对照javap修复上述问题，并恢复`WeaponEntityData`双适配器、
Single/Complex编队建立与分裂、可见系统合并、编队中心更新和无目标计时。新增11项
测试覆盖航迹生命周期、5格边界、2+2分裂、玩家/录像器单次投递、目标风险选择、
双射线遮挡、俯仰/方位与提前量边界。真实CD驱动的游戏内探测链留在P0.4验收。

### 2.3 cable运行时闭环（✅ P0.2已完成）

commit 576c156已恢复服务端/客户端动作队列、更新合并标记、严格的全局
reset→connect→business阶段屏障、失效Tile裁剪与世界卸载清理；
`PortsContainer.doResetPhase/doConnectPhase`及基于物理`CableNetwork`的邻接解析
核心也已落地。现已补齐真实Cable Block/Tile注册与`WorldCableConnectionResolver`
世界适配器、PacketId 96/99、原版兼容分片和客户端全量恢复路径D1；客户端先应用
所有端口状态，再按坐标建立连接，避免记录顺序竞态。纯逻辑、线格式、主线程入队
与游戏内放置/保存/重载均已验收。完整设备业务连接场景随P0.4真实状态机验收。

### 2.4 注册、类型切换和GUI（✅ P0完成）

初始审计时只注册UYK43/UYK44两个Block及部分Tile，六种雷达未进入注册表；
源码同时存在`AegisSystemMod`和占位`ModAegisSystem`，方块引用后者的null creative
tab。P0.1现已删除占位门面、修复creative tab与贴图引用，并注册UYK43/UYK44和
六种雷达及客户端renderer；注册清单有唯一ID、无参Tile构造测试。现有最小模式
GUI用绑定容器校验world/pos/距离/能力，并接通UYK43/UYK44切换和Power 69/71。
`BlockUYK43`首次放置创建`TileUYK43(None)`，随后Packet 73/
NBT模式变化会把它替换成对应的9种真实子类；类型工厂、NBT和线格式已有回归保护。
P0验收当时MQO模型加载器尚未迁入，8个Block使用标准方块贴图兜底。后续commit
`f3687af`已用安全重写的MQO加载器和专用TESR替换兜底：45个MQO、18张模型贴图
通过自动校验，UYK43/UYK44及六种雷达在Forge世界中完成视觉验收。

### 2.5 UYK43 CD业务闭环（✅ P0.4完成）

commit `518c5c6`恢复9种真实Tile替换与CD真实坐标绑定；commit `da292ab`接通
WCS→CD、表面雷达→UYK44→CD端口容器和业务阶段，并让本机融合使用真实
`RadarSystemInfo`/已通电物理天线。LaunchingItem已改用真实`MissileId`索引和
dirty队列，缺失/死亡导弹按map中的真实UUID清理，不再生成随机UUID。

commit `10a1d69`继续恢复SPY-1D四面阵列、地平线、20格最小距离、450 km上限与
遮挡；自动WCS只对物理WCS连接后的可见敌方航迹去重分配；Packet 18/19提供首次
全量快照与Add/Update/Delete增量；飞行中导弹按目标速度解算前置点、收紧更新周期
并安全清理失效项。GunLI因舰炮运行时未迁入而显式返回Disabled原因，不再假装接受。
CD GUI打开/关闭时同时订阅/退订雷达和LI，全量基线会在首次订阅立即发送。

## 3. 高风险但非首个阻断项

- `TileLSD`尚未注册，录像回放仍为空；它在没有CD时反复创建
  `ServerEntityRadarAccess`的问题留到LSD正式迁入时一并修复；
- ACTS world resolver尚未安装，当前网络安全策略只承诺普通世界路径；
- ForgeGradle依赖使用动态版本`1.0.+`且`isChanging=true`，构建不可完全复现；
- 发布版本仍为`0.0`，`mcmod.info`仍含TODO，没有lint、覆盖率或游戏集成门槛。

## 4. 已完成里程碑：最小可运行闭环

2026-08-30已取得以下可观察结果：

1. Forge客户端能启动并进入集成世界，无未初始化字段或类加载异常；
2. 创意栏可取得UYK43、UYK44及至少一部雷达；
3. 放置后能生成所选真实Tile类型，NBT重载后类型与状态不丢；
4. cable建立、断开和客户端同步工作；
5. 一部雷达能新增、更新、丢失一个测试实体航迹；
6. 航迹更新能恰好一次发给观察玩家并写入录像器；
7. 退出世界再进入不会残留事件订阅或跨世界状态。

其中1–4、7有两轮真实Forge集成世界日志；5–6由真实生产调用链加纯逻辑回归覆盖。
客户端世界卸载会清除Cable分片与雷达航迹/调试点，服务端启停会清Link11全局引用。

## 5. 模块完成定义（Definition of Done）

以后只有同时满足以下条件，模块才能标记为“完成”：

- 原模块文件/类型清单已对齐，业务路径不存在未登记stub；
- Block/Item/Tile/Entity/Renderer及事件入口已注册；
- tick、网络、NBT和失效/卸载生命周期已接通；
- 客户端输入有方向、权限、距离、边界与线程校验；
- 纯逻辑测试覆盖核心状态机，至少有一条游戏内happy path验收；
- JDK 8下`test`和`assemble`同时通过；
- 当前状态与遗留欠账同步写入`progress.md`和`TODO.md`。

## 6. 推荐执行顺序

1. 启动骨架与注册收敛；
2. ~~cable运行时与D1同步~~（已完成）；
3. ~~EntityRadar字节码核实、重写与测试~~（已完成）；
4. ~~UYK43真实状态机和导弹/火炮接缝~~；
5. ~~网络安全与线程模型~~；
6. ~~游戏内最小闭环验收~~；
7. 从`TODO.md` P1开始，再恢复`machineI_other`、`machineO`和weapon/missile扩展。
