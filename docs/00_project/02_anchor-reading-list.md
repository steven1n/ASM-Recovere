# 02_anchor-reading-list — 阶段2锚点精读清单

> 本清单基于 `01_module-map.md` 第3节的真实依赖图分析结果生成，不是主观猜测。
> 排序即精读优先级。每完成一项，在对应模块的 `08_KeyClasses.md` 记录笔记，
> 并同步勾掉这里的复选框。

---

## 0. 核心结论先行（不用精读也已确认的架构事实）

1. **UYK-43不是单一类，是"多面体计算机"**：`TileUYK43`(抽象基类) 派生出
   `_CD`(战斗指挥,核心)、`_SPY1D`、`_WCS`、`_GunFCS`、`_BMD`、`_ACTS`、`_LINK`、`_ADS`
   共8个职能变体，配合 `UYK43Type` 枚举标识端口模式。
2. **真正的全项目枢纽是 `TileUYK43_CD`**，不是整个 `machineI.uyk43` 包。它同时实现
   `IChunkLoadHandler`/`IEntityRadarAccess`/`IFriendIdentification`/`ICableUpdateTile`/
   `ILink11Member`，是接口实现数最多的类之一。
3. **`gui.newGui` 已确认是被 `gui` 使用的新一代组件库**（`UYK43GUI` 及其大量内部类都
   继承自 `newGui.GuiController`/`SingleChildGuiElement`/`GuiContainerGuiElement`），
   不是待清理的旧代码，第一版"技术债"假设已排除。
4. **`cable` 相关接口是全项目最大的横切契约**：`ICableConnectableBlock`(34实现)、
   `ICableUpdateTile`(27实现)、`ICableConnectableTile`(13实现)——任何新增的"能通电缆的
   方块"都要接入这三个接口，这是重建/扩展时必须遵守的契约。
5. **`IParallelModelLoad`(35个实现)** 说明模型加载是并行/异步的，很可能是Kotlin协程
   （见 `01_module-map.md` 3.8节）的主要落脚点，精读优先级高。

---

## 1. 第一批精读目标（P0，全部完成后才能理解主干调用链）

| 类 | 包 | 精读理由 |
|---|---|---|
| `@Mod` 主类（modid=AegisSystemMod） | `com.gitlab.minecraft_defense_force.asm`(root，27个class) | 唯一确定的入口点，尚未定位具体文件名，需先找 |
| `ASMFMLLoadingPlugin` | `coreMod` | IFMLLoadingPlugin实现，决定字节码转换器何时注入 |
| `ASMClassTransformer` | `coreMod` | 实际执行字节码转换的类 |
| `EntityAttackEventVisitor` / `HooksKtVisitor` / `PlayerInstanceHookVisitor` / `PlayerManagerHookVisitor` / `TextureMapHookVisitor` | `coreMod` | 5个ASM ClassVisitor，逐个对照 `AegisSystemMod_at.cfg` 确认具体patch了原版的什么 |
| `TileUYK43` | `machineI.uyk43` | 抽象基类，先理解基类契约再看8个子类 |
| `TileUYK43_CD` | `machineI.uyk43` | 全项目逻辑最密集的类，接口实现最多，是核心枢纽 |
| `UYK43Type` | `machineI.uyk43` | 枚举，理解8种端口模式的语义 |
| `ICableConnectableBlock` / `ICableUpdateTile` / `ICableConnectableTile` | `cable` | 全项目最大的横切接口契约，34/27/13个实现类都依赖它 |
| `IParallelModelLoad` | `toolStruct` | 35个实现类共享的契约，疑似协程落脚点 |

---

## 2. 第二批精读目标（P1，理解具体子系统前必读）

| 类/组 | 包 | 精读理由 |
|---|---|---|
| `TileUYK43_SPY1D` + `IRadarAntenna` | `machineI.uyk43` / `radar` | 计算机与雷达的接口耦合点 |
| `TileUYK43_WCS` / `TileUYK43_GunFCS` + `IGunController` | `machineI.uyk43` / `machineI.uyk44` | 火控系统的接口契约（注意`IGunController`定义在`uyk44`包却被`uyk43`的类实现，跨包耦合，需理解原因） |
| `ComplexServerRadarEntityData.kt` (88.5KB) | `radarEntity.server` | 全项目单文件最大，雷达追踪核心算法 |
| `SingleServerRadarEntityData.kt` (36.8KB) | `radarEntity.server` | 同上，配套的单目标追踪版本 |
| `IRadarEntityData` / `ISingleRadarEntityData` | `radarEntity` | 服务端/客户端雷达数据的公共契约 |
| `missile.entity` 包内10个文件（合计580KB，需全部看一遍） | `missile.entity` | 全项目平均文件体积最大的包，制导/弹道逻辑集中地 |
| `Link11` / `ILink11Member` / `Link11Channel` | `datalink` | 与`TileUYK43_CD implements ILink11Member`对应，理解数据链协议实现 |
| `ActsManager.kt` (47KB) / `ActsWorld.kt` (35KB) | `acts` | 世界级战斗系统管理，与`TileUYK43_ACTS`对应 |

---

## 3. 第三批：具体武器系统（P2，横向扫描，模式相同）

武器系统包结构高度模式化（每种武器：`Block*` + `Tile*` + `*Model` + `*Renderer` +
可选的 `bullet*`/`cartridge*` 子包），精读一个吃透模式后，其余可以快速核对：

- [ ] `weapon.vls`（MK41系列VLS，含mk158/mk159/mk41三个变体）—— 建议作为"模式代表"精读
- [ ] `weapon.ciwsBlock1B`（CIWS近防炮）
- [ ] `weapon.otoM127mm`（OTO 127mm炮）
- [ ] `weapon.mk455inchGun`（5寸炮，含mod2/mod4两种改型）
- [ ] `weapon.mk137CHLauncher` / `weapon.mk141HMLauncher`（干扰弹/诱饵发射器）

---

## 4. 待确认的具体疑点清单（精读时顺手核对）

- [ ] `network.li` 与 `network.gunLi` 的准确含义（是否为 Link Interface 缩写）
- [ ] `machineI.uyk44.IGunController` 为什么被 `uyk43` 包的类实现（跨包接口定义是否有历史原因）
- [ ] `IGunController` 与 `IGunNetwork`（在`acts`包）是否是同一层面的两套接口，还是有明确分工
- [ ] `radar.lsd` 的 "LSD" 全称待确认（上下文推测可能是雷达显控台相关缩写，非字面意义）
- [ ] Kotlin协程（`RestrictedSuspendLambda`/`ContinuationImpl`）具体出现在哪几个类——需要在`bytecode_structure.json`里按这两个字符串搜索定位
- [ ] `toolStruct` 61个文件的归属拆分（哪些该留在"基础工具"文档，哪些该挪到具体领域模块文档）

---

## 5. 精读时的记录规范

每精读完一个类，在该模块的 `08_KeyClasses.md` 按以下格式记录（避免笔记体例不一致）：

```markdown
### TileUYK43_CD

**职责**：战斗指挥核心，全项目逻辑最密集的类之一
**实现接口**：IChunkLoadHandler, IEntityRadarAccess, IFriendIdentification, ICableUpdateTile, ILink11Member
**关键字段**：（精读后补充）
**关键方法**：（精读后补充，尤其是 updateEntity 系列，字节码显示有 tried/moreTried 多个重试变体，值得关注重试逻辑设计）
**已重命名**：否（原名即语义化，无需改名）
**疑点**：updateEntity内部大量lambda拆分（tried$1~4, moreTried$1~3），可能是原作者写了显式的多级重试/降级策略，需确认具体重试条件
```