# 精读进度清单

> 用于追踪 docs/ 目录下各模块的精读完成状态。✅=完成 ⚠️=部分完成 ⬜=未开始。
> 完成一个模块后请在此打勾，并同步更新 `docs/00_总览.md` 的对应章节。

---

## 已完成

- [x] `docs/00_总览.md` — 全局导航索引
- [x] `docs/00_Project/01_ModuleMap.md` — 91个包依赖图分析
- [x] `docs/00_Project/02_AnchorReadingList.md` — 精读优先级清单
- [x] `docs/00_Project/03_ModEntry.md` — Mod入口分析+内容清单
- [x] `docs/00_Project/04_Deobfuscation.md` — 反混淆记录+方块注册核对表
- [x] `docs/01_vector/Vector模块.md`
- [x] `docs/02_matrix/Matrix模块.md`
- [x] `docs/03_coreMod/CoreMod模块.md`
- [x] `docs/04_enums/`（Enums模块_第一批, LaunchableMissileType, MissileType_ParameterTable）
- [x] `docs/05_cable/Cable模块.md`
- [x] `docs/08_network/Network模块_核心.md`（8个子包全部）
- [x] `docs/09_acts/Acts模块_骨架.md`（9/9文件）
- [x] `docs/11_datalink/Datalink模块.md`（5/5文件）
- [x] `docs/99_Rebuild/装备参照表.md`

## 部分完成（需要补齐才算数）

- [x] `docs/06_radarEntity/` — 核心+server已完成，**缺**：recording子包、debugPoint子包
- [x] `docs/07_toolStruct/` — 核心机制（Coefficients/NanBlocker/LateInitArray/
  TickRunner/发射管理三层数据结构）已完成，**缺**：剩余约55个文件
  （NormalNetworkData, KotlinUtil, MissileLaunchingItemViewOfGunLI 等）
- [ ] `docs/10_machineI_uyk43/` — 仅TileUYK43_CD一个类完成，**缺**：
  TileUYK43(抽象基类), TileUYK43_SPY1D, TileUYK43_WCS, TileUYK43_GunFCS,
  TileUYK43_BMD, TileUYK43_ACTS, TileUYK43_LINK, TileUYK43_ADS, UYK43Type

## 未开始

- [ ] `docs/12_machineI_uyk44/` — TileUYK44系列(9个职能变体)：
  TileSimpleUYK44, TileUYK44CIWS, DataLINK11, GunFCS, HarpoonMissile,
  MissileFCS, MissileVLS, SatelliteTR, SurfaceRadar
- [ ] `docs/13_machineI_other/` — uyq21, anuyh3, cicClearBoard, electric
- [ ] `docs/14_machineO/` — 14个子包(spg62/usc42/nora1/norq1/orq1/strAntena/
  tacan/fcS2/fcS2_31/nolQ2/spq_9/bmdL/bmdRUHF等)
- [ ] `docs/15_radar/` — radar核心 + lsd(13文件) + spy1d_V5/V6 + sps49/ops28/ops24b/ops20
- [ ] `docs/16_weapon/` — weapon核心+base + vls(mk158/159/41) + ciwsBlock1B
  (bulletCIWS) + mk137CHLauncher + mk141HMLauncher + mk455inchGun(mod2/4)
  + otoM127mm(bullet127/cartridge127)
- [ ] `docs/17_missile/` — missile核心 + entity(580KB全项目最大) + item(15文件)
  + client.renderer
- [ ] `docs/18_gui/` — gui主体(128文件) + newGui(+buttons) + toastAlert + radarGui
- [ ] `docs/19_block/` — block核心 + cable + hitBox + seat
- [ ] `docs/20_recipe/` — recipe(1文件)
- [ ] `docs/21_particle/` — particle(13文件)
- [ ] `docs/22_modelLoader/` — modelLoader(11文件)
- [ ] `docs/23_debug/` — debug(4文件)
- [ ] `docs/24_hooks/` — hooks(7文件，CoreMod事件处理的"消费端")

---

## 已知的疑似bug/崩溃缺口汇总（跨模块，持续更新）

| # | 类型 | 位置 | 状态 |
|---|---|---|---|
| 1 | 真实bug | `vector/Vec3IRange.contains` 逻辑反转 | 已用javap确认，待重写时修复 |
| 2 | 假警报 | `matrix/Mat3x3D.pow()` | 已用javap确认非bug |
| 3 | 假警报 | `radarEntity/ServerRadarEntityData.getXSpeedAverage/getZSpeedAverage` | 已用javap确认非bug |
| 4 | 非bug | `acts/ActsManager.stopActs`判断条件 | 已用javap确认是合理设计 |
| 5 | 运行时崩溃缺口 | `network.other/AddRequestTargetResultMessage` 两个CDResult分支 NotImplementedError | 待重写时修复 |
| 6 | 运行时崩溃缺口 | `acts/ActsManager.setNetwork` 某火炮类型克隆 NotImplementedError | 待重写时修复 |

## 已知的占位/未完成型号（enums模块，装备考据方向）

| 型号 | 状态 |
|---|---|
| SM-2 | ✅ 完整实现（唯一） |
| TcTM | ⚠️ 训练靶弹，简化但可用 |
| SM-3 / ESSM / SM2Block4 / SRBOC | ❌ 原mod占位；重写时已用装备参照表数据做SIMPLIFIED级别实现 |
| VLA | ⚠️ 部分实现 |

## 重写代码进度（与精读并行的另一条线）

- [x] `vector` — Vec2D/Vec3D/Vec3I/Vec3IRange + 序列化扩展（含bug修复），已提交并可编译
- [x] `matrix` — Mat3x3D，已提交并可编译
- [x] `enums` — 状态机去反射化 + SM-2完整模型 + 其余型号SIMPLIFIED实现，已提交并可编译
- [ ] `cable` — 待写（端口协议/BFS遍历，设计已讨论但代码未开始）
- [ ] 其余模块 — 待精读完成后陆续开始