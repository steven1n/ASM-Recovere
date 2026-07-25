# 04_deobfuscation — invokedynamic 混淆的诊断与还原

> 这是阶段2中途插入的"工具链攻坚"记录。解决了阻塞后续所有精读的反编译质量问题。

---

## 1. 问题诊断

原始jar（`ASM-[1.7.10]-1.5.7a-single-obfuscated.jar`）经过了 **invokedynamic 调用混淆**。
所有正常的方法调用
```kotlin
receiver.method(args)
```
在字节码里被改写成通过一个统一的 bootstrap 方法 `CallSite_ASM.m` 动态分发的
invokedynamic 调用。反编译后表现为：
```kotlin
CallSite_ASM.m<"no_mName_method...", FLAG, TargetType, (sig)Ret, "methodName">(receiver, args)
```

**这不是反编译器的问题，任何反编译器都无法直接还原**（换 IDEA/jadx/Procyon 都一样），
因为真实方法名被移出了常量池的常规位置。IDEA反编译器能出正确的签名/结构，
但它默认不输出方法体，对我们精读方法逻辑没用。

**但真实信息没有丢失**：目标类型、方法签名、方法名都保留在 `m<...>` 的参数里，
最后一个字符串参数就是真实方法名。因此可以机械还原。

## 2. 还原方案

自研 `deobf_callsite.py`（在 `tool/` 下）。核心是一个**括号平衡的递归解析器**
（不能用正则，因为调用会任意深度嵌套）。还原规则：

- `FLAG=0`（实例方法）: `m<...,0,T,sig,"method">(receiver, args)` → `receiver.method(args)`
- `FLAG=1`（静态方法）: `m<...,1,T,sig,"method">(args)` → `T.method(args)`
- Kotlin编译器插入的空检查（`Intrinsics.checkParameterIsNotNull` /
  `checkExpressionValueIsNotNull` / `throwUninitializedPropertyAccessException` 等）
  不是原作者代码，直接删除
- 嵌套调用自底向上（从最后一个marker开始）逐层还原，保证正确性

**验证**：在 `ModAegisSystem.kt`（897行，207处混淆调用）上测试，
100%还原、0残留、括号完全平衡（还原前后括号计数一致）。

## 3. 已知残留问题

**匿名类名被数字化**：混淆把匿名类/对象名替换成了数字，如：
```kotlin
ForgeChunkManager.setForcedChunkLoadingCallback(this, 1.INSTANCE as LoadingCallback)
```
这里的 `1.INSTANCE` 原本是某个匿名 `LoadingCallback` 实现。反编译器无法还原名字。
`deobf_callsite.py` 会给这类位置加 `/* FIXME: 匿名类名被混淆成数字 */` 注释，
精读时需人工判断实际类型。这类残留数量少（ModAegisSystem里仅1处）。

## 4. 完整工作流（批量）

用 `batch_deobf.py` 一键完成：
1. 用带正确依赖classpath（kotlin-stdlib + forge）的 Vineflower（`-dcl=1`）反编译整个 `unpacked/`
2. 对所有 .kt 跑 `deobf_callsite.py` 还原
3. 输出到 `decompile_clean/`（不覆盖现有 `decompile/`，便于对比）

**依赖路径**（已确认在gradle缓存中）：
- `kotlin-stdlib-1.7.10.jar`
- `forge-1.7.10-10.13.4.1614-1.7.10-userdev.jar`

## 5.【重建核对表】方块注册ID映射

从 `preInit` 还原后提取的完整方块注册ID。**重建时这些注册名必须逐字保持一致**，
否则会导致老存档里的方块变成"缺失方块"。

| Block类 | 注册ID | 备注 |
|---|---|---|
| BlockCable | `CableBlock` | 配 ItemBlockCable |
| BLockANUYH3 | `anuyh3` | 注意原作者Block拼写笔误 |
| BlockClearBoard | `Clearboard` | |
| BlockElectric | `Electric` | |
| BlockUYQ21 | `Control` | UYQ-21显控台，注册名却叫Control |
| BlockUYK43 | `UYK-43` | |
| BlockUYK44 | `UYK-44` | |
| BlockBMDL | `BMDLBlock` | |
| BlockBMDR | `BMDRBlock` | |
| BlockFCS2 | `FCS2Block` | |
| BlockFCS2_31 | `FCS2-31Block` | |
| BlockNOLQ2 | `NOLQ2` | |
| BlockNORA | `NoraBlock` | |
| BlockNORQ1 | `NORQ` | 注意ID是NORQ不是NORQ1 |
| BlockORQ1 | `ORQ1` | |
| BlockSPG62 | `SPG62Block` | |
| BlockSPQ9 | `SPQ9Block` | |
| BlockSTR | `STRBlock` | |
| BlockTACAN | `TACAN` | |
| BlockUSC42 | `USC-42` | |
| BlockOPS20 | `OPS20` | |
| BlockOPS24B | `OPS24B` | |
| BlockOPS28 | `OPS28Block` | |
| BlockSPS49 | `SPS49Block` | |
| BlockLSD | `RadarGuiBlock` | 大方块，配ItemBigBlock；注册名叫RadarGuiBlock |
| BlockSPY1DV6 | `SPY1D_V6` | 大方块，配ItemBigBlock |
| BlockSPY1DV5 | `SPY1D_V5` | 大方块，配ItemBigBlock |
| BlockCIWSBlock1B | `CIWS_Block1B` | |
| BlockCHLauncher | `CHLauncher` | |
| BlockHMLauncher | `HMLauncher` | |
| BlockOtoM127mm | `OtoM127mm` | |
| BlockMk455inchGunMod2 | `Mk455inchGunMod2` | |
| BlockMk455inchGunMod4 | `Mk455inchGunMod4` | |
| BlockMk158VLS | `Mk158VLSBlock` | |
| BlockMk159VLS | `Mk159VLSBlock` | |
| BlockHitBox | `HitBoxBlock` | 大方块，配ItemBlockHitBox |

**注册Item**：ItemDebugConnections→`ItemDebugConnections`，ItemDebugGetInfo→`ItemDebugGetInfo`，
以及各大方块配套的ItemBigBlock/ItemBlockHitBox。导弹/弹药物品在其后用 `itemXXX = XxxItem()` 赋值再注册。

## 6. 新发现的架构事实（从还原后的preInit/init读到）

1. **这是纯客户端mod**：preInit开头有 `if (side == SERVER) throw IllegalStateException("ASM: Can't run on Server!")`，
   明确禁止在专用服务器运行。这解释了为什么 SidedProxy 的 serverSide 用的是
   "CommonProxy"——因为根本不支持独立服务器，Common就够了。
2. **强制区块加载**：用了 `ForgeChunkManager`，`maximumTicketCount` 设为 4000，
   说明战斗系统需要保持大量区块常加载（雷达/导弹跨区块运行）。
3. **启动时初始化链**：`PacketHandlerASM.init()` → `ASMDebug.init()` →（客户端额外）
   `CustomModelLoader.init()` + 注册 `FireParticleIIconManager`。
4. **DummyBlockFire 历史遗留**：missingMap 里专门ignore了 `AegisSystemMod:DummyBlockFire`，
   是被移除的旧方块，配合 assets 里的 fire0~3.png 火焰贴图。
5. **worldLoad/worldUnload**：世界加载/卸载时重置 `TickEventManager`、`DemoEntity`、
   `Link11`、`InitTickWhenStart` 的状态——说明这些是持有世界级状态的单例。

---

## 7. 待办

- [ ] 运行 `batch_deobf.py` 批量重新反编译整个项目到 `decompile_clean/`
- [ ] 抽查几个之前读过的复杂文件（如 `TileUYK43_CD`），确认批量还原质量
- [ ] 统计全项目还原后仍有CallSite残留的文件（脚本会报告），人工处理
- [ ] 确认质量后，用 `decompile_clean/` 作为后续精读和重建的基准源码