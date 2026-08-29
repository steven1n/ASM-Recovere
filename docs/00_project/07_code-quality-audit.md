# 2026-08-29 重写工程代码质量审计

> 审计对象：`~/IdeaProjects/Aegis-System-Mod` 当前工作树。
> 本文是审计证据与验收基线；任务优先级以根目录 `TODO.md` 为准，阶段状态以
> `progress.md` 为准。

## 1. 结论

当前工程是**可编译、可打包、基础组件已有测试保护，但尚未形成游戏内运行闭环**
的重写中间态。此前文档中的“radar/UYK43 已完成”应理解为“主要类型与算法骨架
已经迁入”，不能理解为“注册、生命周期、网络、持久化和玩家操作全部可用”。

2026-08-29 最新一轮使用 JDK 8 验证：

- `./gradlew test`：114/114 通过；
- `./gradlew assemble`：compile、reobf、shadow、assemble 通过；
- 主源码200个Kotlin文件、约11052行；测试15个类、约2093行。覆盖已包含
  cable/Tick、序列化、coreMod、observer、radar航迹/编队、火控纯逻辑及UYK43
  模式/坐标/WCS/表面雷达拓扑/LI索引/导弹清理；完整交战状态机仍缺业务覆盖。

P0.1-P0.3修复后重新验证：测试增至103项、测试类增至14个；Forge客户端
成功加载4个Mod并进入集成世界。UYK43/OPS20可在创意模式取得并放置，正常退出
重载后仍能按原坐标找到；早期重写误用的`tile.UYK-43/44`方块和物品注册名可显式
迁移。Tick调度器接入后再次进入同一世界并正常卸载，无新增运行时异常。
P0.2完成后又在真实集成世界放置White/Gray/Black三种Cable，退出保存并重新进入，
三种metadata均按原坐标保留；Packet 96/99的入服请求/响应期间无协议或线程异常。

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

### 2.4 注册、类型切换和GUI未闭环（注册已修，状态机仍阻断）

初始审计时只注册UYK43/UYK44两个Block及部分Tile，六种雷达未进入注册表；
源码同时存在`AegisSystemMod`和占位`ModAegisSystem`，方块引用后者的null creative
tab。P0.1现已删除占位门面、修复creative tab与贴图引用，并注册UYK43/UYK44和
六种雷达及客户端renderer；注册清单有唯一ID、无参Tile构造测试。GUI路由已注册，
但具体GUI尚未迁入。`BlockUYK43`首次放置仍创建`TileUYK43(None)`，随后Packet 73/
NBT模式变化会把它替换成对应的9种真实子类；类型工厂、NBT和线格式已有回归保护。

### 2.5 UYK43 CD业务闭环（🟡 P0.4进行中）

commit `518c5c6`恢复9种真实Tile替换与CD真实坐标绑定；commit `da292ab`接通
WCS→CD、表面雷达→UYK44→CD端口容器和业务阶段，并让本机融合使用真实
`RadarSystemInfo`/已通电物理天线。LaunchingItem已改用真实`MissileId`索引和
dirty队列，缺失/死亡导弹按map中的真实UUID清理，不再生成随机UUID。

仍阻断完整闭环：`TileUYK43_SPY1D.canSeeEntityAt`仍是stub；自动WCS分配、Packet
18/19 LI全量/增量同步、飞行中导弹目标点更新和`GunLIController`尚未恢复。

## 3. 高风险但非首个阻断项

- 服务端网络handler缺玩家距离/权限/GUI会话校验，部分枚举解码无边界保护；
- handler直接修改world/tile，需核实并统一切回Minecraft主线程；
- `ServerEntityRadarAccess`的弱引用列表被后台线程和事件线程共同修改，未同步；
- `TileLSD.erAccess`会在没有CD时反复创建新的ServerEntityRadarAccess；录像回放仍为空；
- ForgeGradle依赖使用动态版本`1.0.+`且`isChanging=true`，构建不可完全复现；
- 发布版本仍为`0.0`，`mcmod.info`仍含TODO，没有lint、覆盖率或游戏集成门槛。

## 4. 当前里程碑：最小可运行闭环

在继续`machineI_other`前，必须完成以下可观察结果：

1. Forge客户端能启动并进入集成世界，无未初始化字段或类加载异常；
2. 创意栏可取得UYK43、UYK44及至少一部雷达；
3. 放置后能生成所选真实Tile类型，NBT重载后类型与状态不丢；
4. cable建立、断开和客户端同步工作；
5. 一部雷达能新增、更新、丢失一个测试实体航迹；
6. 航迹更新能恰好一次发给观察玩家并写入录像器；
7. 退出世界再进入不会残留事件订阅或跨世界状态。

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
4. UYK43真实状态机和导弹/火炮接缝（当前；模式、坐标、表面雷达拓扑已完成）；
5. 网络安全与线程模型；
6. 游戏内最小闭环验收；
7. 恢复`machineI_other`、`machineO`和weapon/missile扩展。
