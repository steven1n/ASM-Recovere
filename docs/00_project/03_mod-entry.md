# 03_mod-entry — Mod入口点分析

> 数据来源：`ModAegisSystem.kt`（@Mod主类）源码精读 + import清单统计。
> 这是阶段2锚点精读的第一个完成项，对应 `02_anchor-reading-list.md` 的P0首条。

---

## 1. 入口类基本信息

| 项 | 值 |
|---|---|
| 主类 | `com.gitlab.minecraft_defense_force.asm.ModAegisSystem` |
| MOD_ID | `AegisSystemMod` |
| DOMAIN（资源域名） | `aegissystemmod`（对应 assets/aegissystemmod/） |
| `@Instance` | `instance: ModAegisSystem` |
| 创造模式物品栏 | `ASMTabs: CreativeTabs`（自定义标签页） |

## 2. Proxy 架构（已确认完整三层）

```
ASMProxy (基类/接口)
  ├── ASMCommonProxy  ← serverSide，公共逻辑（服务端也是它）
  └── ASMClientProxy  ← clientSide，继承公共逻辑 + 客户端专属渲染器注册
```

`@SidedProxy(clientSide = "...ASMClientProxy", serverSide = "...ASMCommonProxy")`

**注意命名习惯**：服务端用的是 "Common" 而非 "Server"，说明作者遵循的是
"CommonProxy放公共逻辑、ClientProxy继承并追加客户端逻辑"的经典模式。
`ASMProxy.registerRenderer()` 和 `ASMProxy.init()` 是代理的两个关键方法，
从入口类看，`registerRenderer()` 只在 `Side.CLIENT` 时调用。

## 3. 生命周期方法（从可见片段确认）

从文件末尾可见的方法片段，入口类至少包含以下FML生命周期钩子：

- `@EventHandler` 某init方法：注册 `ConnectionHandlerServer`/`ConnectionHandlerClient`
  到 `MinecraftForge.EVENT_BUS` 和 `FMLCommonHandler.bus()`；调用
  `ASMRecipe.Companion.registerRecipe()`；`Side.CLIENT`时注册 `RenderCable`
  （通过 `RenderingRegistry.registerBlockHandler`，并用 `getNextAvailableRenderId()`
  拿到 `CableRenderId`）；最后调用 `proxy.registerRenderer()` 和 `proxy.init()`
- `@EventHandler missingMap(event: FMLMissingMappingsEvent)`：处理缺失映射，
  专门 ignore 了 `"AegisSystemMod:DummyBlockFire"`——**这是一条重要线索**，说明
  历史上存在过一个叫 `DummyBlockFire` 的方块，后来被移除了，作者用 missingMap
  处理器避免老存档加载报错。这解释了 assets 里 `fire0~3.png` 等火焰贴图的存在。

**待补全**：文件中段（136-826行）被截断，`preInit`/`init`/`postInit` 里具体的
`GameRegistry.registerBlock/registerItem/registerTileEntity` 调用序列还没完整看到，
需要补看中段。但import清单已足够列出被注册内容的完整清单（见第4节）。

## 4. 注册的游戏内容清单（据import统计）

入口类直接引用的可注册内容：**36个Block + 52个TileEntity + 21个Item + 9个Entity**。

### 4.1 Block（36个方块）

按模块分组：

- **基础设施**：BlockCable（电缆）、BlockHitBox（碰撞箱）
- **machineI 计算机/操作台**：BlockUYK43、BlockUYK44、BlockUYQ21、BLockANUYH3
  （注意原作者拼写笔误 `BLock`）、BlockClearBoard、BlockElectric
- **machineO 外围电子设备**：BlockBMDL、BlockBMDR、BlockFCS2、BlockFCS2_31、
  BlockNOLQ2、BlockNORA、BlockNORQ1、BlockORQ1、BlockSPG62、BlockSPQ9、
  BlockSTR、BlockTACAN、BlockUSC42
- **radar 雷达**：BlockLSD、BlockOPS20、BlockOPS24B、BlockOPS28、BlockSPS49、
  BlockSPY1DV5、BlockSPY1DV6
- **weapon 武器**：BlockCIWSBlock1B、BlockCHLauncher、BlockHMLauncher、
  BlockOtoM127mm、BlockMk455inchGunMod2、BlockMk455inchGunMod4、
  BlockMk158VLS、BlockMk159VLS

### 4.2 TileEntity（52个方块实体）—— 含两大"多面体计算机"

**UYK-43（战斗系统主计算机，8个职能变体 + 抽象基类）**：
TileUYK43(基类)、TileUYK43_CD(战斗指挥核心)、TileUYK43_SPY1D、TileUYK43_WCS、
TileUYK43_GunFCS、TileUYK43_BMD、TileUYK43_ACTS、TileUYK43_LINK、TileUYK43_ADS

**UYK-44（火控/武器计算机，9个职能变体）**：
TileSimpleUYK44、TileUYK44CIWS、TileUYK44DataLINK11、TileUYK44GunFCS、
TileUYK44HarpoonMissile、TileUYK44MissileFCS、TileUYK44MissileVLS、
TileUYK44SatelliteTR、TileUYK44SurfaceRadar

**架构洞察**：UYK-43 和 UYK-44 都是"一个方块 + 多个Tile职能变体"的设计。
对比二者的变体命名，可以推断分工：**UYK-43 偏"系统级指挥"（CD战斗指挥、
BMD弹道导弹防御、ACTS战场、LINK数据链、ADS防空），UYK-44 偏"具体武器火控"
（CIWS近防、GunFCS炮火控、MissileFCS导弹火控、MissileVLS垂发、HarpoonMissile
反舰导弹、SurfaceRadar对海雷达、SatelliteTR卫星收发）**。即 UYK-43 是"大脑/
决策层"，UYK-44 是"武器控制层"，这与真实海军宙斯盾系统里 UYK-43（主计算机）
和 UYK-44（较小的分布式计算机）的分工关系高度吻合，说明作者是照着真实装备
体系建模的。

其余TileEntity：各雷达/machineO设备各对应一个Tile（TileLSD、TileOPS28、
TileSPY1DV5/V6、TileSPG62 等），武器各对应一个Tile（TileCIWSBlock1B、
TileOtoM127mm、TileMk158VLS 等）。

### 4.3 Item（21个物品）

- **导弹/诱饵物品**（放入VLS/发射器的"弹药"）：MissileSM2Item、MissileSM2Block4Item、
  MissileSM3Item、MissileESSMItem、MissileTcTMItem、MissileVLAItem、MissileSRBOCItem
- **发射罐/储运箱物品**：MissileCanister13/14/15/21/25/214Item（对应真实的
  MK13/MK14/MK15/MK21/MK25/MK214 发射罐/储运发射箱）
- **弹药物品**：ItemBullet127mm、ItemBullet5inch、ItemBulletCIWS
- **方块物品**：ItemBlockCable、ItemBigBlock、ItemBlockHitBox
- **调试物品**：ItemDebugConnections、ItemDebugGetInfo

companion里对应的字段：itemSM2/itemSM2Block4/itemSM3/itemESSM/itemTcTM/itemVLA/
itemSRBOC/itemCan13/itemCan14/itemCan15/itemCan21/itemCan25/itemCan214/
itemBullet127Mm/itemBulletCIWS —— 全部以 `lateinit var` 声明，在注册时赋值。

### 4.4 Entity（9个实体）

- **导弹实体**：EntitySM2（SM-2防空导弹）、EntityTcTM、EntitySRBOC（干扰弹）
- **炮弹实体**：EntityBullet127mm、EntityBullet5inch、EntityBulletCIWS
- **弹壳实体**（射击后抛出的空弹壳）：EntityCartridge127mm、EntityCartridge5inch
- **载具/座位实体**：EntitySeat（可坐实体，玩家操作台就坐用）

## 5. 关键辅助系统（入口类引用但非"内容"）

- `PacketHandlerASM` —— 网络通道注册中心（已确认调用 NetworkRegistry.newSimpleChannel）
- `CustomModelLoader` —— 自定义 .mqo/.obj 模型加载器
- `GuiHandler` —— GUI处理器（Forge的IGuiHandler实现）
- `ServerEntityRadarAccess` —— 服务端雷达访问入口
- `ConnectionHandlerClient` / `ConnectionHandlerServer` —— 电缆连接的事件处理器
- `FireParticleIIconManager` —— 火焰粒子图标管理
- `ASMRecipe` —— 合成配方注册
- `Link11` —— 数据链
- `CommandASMDebug` —— 调试命令

## 6.【重要】反编译质量问题及建议

`ModAegisSystem.kt` 是用 **Vineflower** 反编译的（文件里有 `$VF was:` 标记），
但**没有正确关联 Kotlin 元数据**，导致所有方法调用被还原成
`CallSite_ASM.m<"no_mName_method", ...>` 这种 invokedynamic 占位符形式，几乎不可读。

**根因**：Kotlin 1.1.x 用 `invokedynamic` 实现函数引用（`::foo`）和部分lambda，
Vineflower 在缺少 Kotlin 元数据时无法把这些 indy 调用点还原成正常的方法调用语法。

**对逆向工作的影响**：如果全项目的 `.kt` 都是这种质量，精读会非常痛苦。建议：

1. **优先尝试用 IntelliJ IDEA 的 Kotlin 反编译**（Fernflower + Kotlin插件），
   或用 **jadx** / **Procyon** 对比，看哪个对 Kotlin indy 的还原更好
2. 或者在 Vineflower 反编译时**开启保留Kotlin元数据的选项**（如果jar里
   `.kotlin_module` 和 `@Metadata` 注解还在的话，反编译器应该能利用）
3. **对于协程相关类**（见 `01_module-map.md` 3.8节）和这种 indy 密集的入口类，
   最可靠的还是**对照字节码**（我们已有的 `bytecode_structure.json`）来核对，
   不要完全信任反编译源码的控制流

这是一个需要在继续精读前先解决的**工具链问题**，否则后面每个文件都会踩同样的坑。

---

## 7. 本文档产出的待办

- [ ] 补看 `ModAegisSystem.kt` 中段（136-826行），提取完整的 GameRegistry 注册调用序列，
  确认注册顺序和 preInit/init/postInit 的分工
- [ ] 精读 `ASMProxy` / `ASMCommonProxy` / `ASMClientProxy` 三个代理类
- [ ] 解决第6节的反编译质量问题（换反编译器或调参），再继续后续精读
- [ ] 把本文档的"内容清单"（36 Block + 52 Tile + 21 Item + 9 Entity）作为
  重建时的"内容注册核对表"，确保重建后每一项都能正确注册