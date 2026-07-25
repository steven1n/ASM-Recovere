# 待办事项清单

> 汇总整个逆向工程+前期重写过程中产生的全部具体行动项，按优先级分类。
> 完成一项请打勾，并在对应的详细文档里同步标记状态。

---

## P0 — 明确的bug修复（成本低，建议最先做）

- [ ] 修复 `vector/Vec3IRange.contains` 逻辑反转（已用javap确认是真实bug，
  越界返回true、范围内返回false）→ 重写代码里已修复，原mod代码若要
  参考需注意这个坑
- [ ] 验证 `weapon.vls/TileVLS.init()` 里 `cellMissileStatus` 被覆盖两次的
  疑似bug（预装弹药的STARE初始状态设计可能从未生效，待javap验证是否
  是真实缺陷还是反编译artifact）

## P1 — 已确认的功能缺陷（玩家可实际触发，优先级高）

- [ ] **ESSM可选但无实体类**——`UYQ21MissileLaunchSetGui.selectableWeaponTypes`
  列表里包含ESSM，但`mqiLaunchSer`没有处理ESSM分支，玩家选择后发射会
  静默失败。重写时至少先从可选列表移除，或尽快实现
- [ ] 检查其余可选武器列表（如果有类似列表）是否也包含了SM-3/SM2Block4/
  SRBOC/VLA这些已知无实体类的型号，一并处理

## P2 — 核心导弹型号补全（影响拦截系统的可玩性核心）

- [ ] **SM-3**（反导拦截弹）：需要
    - [ ] 完整的性能参数（参照`docs/99_rebuild/99_all-needed.md`装备参照表：
      射程/拦截高度按Block IA/IB/IIA分级）
    - [ ] 全新的`EntityXXX`导弹实体类（参照EntitySM2/EntityTcTM模式）
    - [ ] `motion()`所需的m(质量)/Th(推力)/CD0(阻力系数)三元组推进参数——
      可复用通用的跨音速阻力系数曲线，早期助推段可参照SM2Block4曲线，
      后期二三级+LEAP阶段需要全新设计（推力显著更高）
- [ ] **ESSM**（点防御导弹）：同上，参照 `docs/99_rebuild/99_all-needed.md`
  装备参照表的50G机动/短射程特性设计
- [ ] **SM2Block4**：同上，沿用SM-2曲线+Mk72助推器修正的思路
- [ ] **SRBOC**（干扰弹）：确认是否真的需要独立EntityXXX（也可能不需要复杂
  弹道，只需简单抛物线）
- [ ] **VLA**（反潜火箭ASROC）：同上

## P3 — machineO/machineI 空壳设备补全

- [ ] machineO的7个空壳设备（BMD/BMDL/BMDR/FCS2_31/NOLQ2/NORQ1/ORQ1/STR/TACAN）
  —— 参照`TileGunFCSBase`或`TileSPG62`的模式补充真实探测/瞄准逻辑
- [ ] machineI.uyk44的"纯枚举占位"5项（已用户实测确认）：
    - [ ] LAMPS（反潜直升机数据链）
    - [ ] VLA（uyk44语境反潜控制单元）
    - [ ] DataLINK4A（Link 4A协议，需要新的datalink实现，参照Link11模式）
    - [ ] TomahawkMissile（**最大的缺口**，需要设计一整套战斧巡航导弹系统：
      专属UYK44 Tile类override createTE + 发射平台 + 导弹实体 + 制导逻辑）
    - [ ] HarpoonMissile（⚠️代码层面显示"完整实现"，但用户实测不可用——需要
      排查是否是下游EntityHarpoonMissile缺失，参照验证SM-3的方法确认）

## P4 — 架构级优化（重写时的设计改进机会，非bug）

- [ ] `TileVLS.init()`里可以移除对`cellMissileStatus`的多余覆盖（如果P0
  验证后确认是真实bug）
- [ ] mqo模型解析层的预烘焙优化——把canister类重复率高的模型，从运行时
  文本解析改为构建时转换成二进制格式（注意：渲染层已用Display List
  缓存，不需要改动，只需优化解析层）
- [ ] `radarEntity/recording`的录像回放缺少关键帧机制——建议加入周期性
  完整快照（如每500帧一次），把倒退录像的最坏情况从O(录像总长度)
  降到O(关键帧间隔)
- [ ] `missile.item`的15个空壳委托类可合并为参数化实现，减少重复样板代码
- [ ] `Tool.getMSItemStack`的巨型if-else链可改写成`when`表达式或Map查找

## P5 — 设计扩展（你之前提出的新想法，长期规划）

- [ ] IR/热信号导引头机制（SM-3/SM2Block4末端自主寻的，脱离CD指令制导）
- [ ] 按飞行速度+高度计算摩擦热的模型，喂给上面的热信号系统
- [ ] 完善的导弹能量/燃料账本（真正的火箭方程：燃料消耗→质量减少→推重比
  变化），目前只有运动学层面的`predictedSpeed`/`motion()`，没有真正的
  能量学账本

## P6 — 重写代码进度（与精读并行的另一条线，持续推进）

- [x] `vector` — Vec2D/Vec3D/Vec3I/Vec3IRange + 序列化扩展（含bug修复），已提交
- [x] `matrix` — Mat3x3D，已提交
- [x] `enums` — 状态机去反射化 + SM-2完整模型 + WeaponType修正为4种真实类型，已提交
- [ ] `cable` — 端口协议/BFS遍历，设计已讨论但代码未开始
- [ ] `toolStruct` — 核心机制（Coefficients/NanBlocker/LateInitArray/TickRunner等）
- [ ] `radarEntity` — 雷达追踪核心
- [ ] `machineI.uyk43`（核心枢纽CD等）
- [ ] 其余模块 — 待前面模块稳定后陆续推进

## P7 — 低优先级 / 锦上添花

- [ ] 统计模型/贴图/音效资产清单（数量、格式、命名规律）——为重写时的
  资产迁移做准备，非紧急，可以等真正要动手迁移资产时再做
- [ ] 查证`LSD`的全称（代码里查不到，需要外部考据或原作者笔记）
- [ ] 核对`Vec3IRange.contains`修复以外，是否有其他类似的反编译artifact
  误判为bug或反过来的情况（虽然已验证过的几处都已经澄清）

---

## 参考文档索引（做以上任务时对应查阅）

- 完整精读成果：`docs/00_progress.md`（全局导航，正文标题写作"00_总览"）
- 装备考据数据：`docs/99_rebuild/99_all-needed.md`（正文标题"装备参照表"）
- 完成度详情：`docs/99_rebuild/need-to-be-done.md`（正文标题"完成度总清单"，
  本清单的详细版本）
- 精读+重写进度追踪：`progress.md`（根目录）

> 早期文档提到的 `docs/99_rebuild/系统结构图.txt` 从未创建过（git 全历史
> 无该文件），引用已删除。整体架构图见 `AI_ONBOARDING.md` 第4.1节。