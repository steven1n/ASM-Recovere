# resugar 全语料扫描：radarEntity/ + radar/（javap 逐条核实）

扫描范围：`decompile_clean/asm/radarEntity/`（41 个 .kt 文件）+
`decompile_clean/asm/radar/`（45 个 .kt 文件），合计 86 个文件。

扫描方法：
1. Grep `$VF: Unable to resugar` 注释
2. Grep `while (true) {` 及其后 8~15 行上下文
3. Grep `for (` 中含 `..` 的区间表达式，检查上下界字面量/初值是否反向
4. Grep `repeat(` 后紧跟 `break` 的 lambda（Kotlin 里 `repeat{}` 语法上不能直接
   `break` 出一个"循环"，这种渲染多半是把真实 `for`/`while` 误判为 `repeat`）
5. Grep `downTo`（本次扫描范围内除已核实过的 `ServerRadarEntityData.kt` 外，
   未发现其他 `downTo` 用例）

`decompile_clean/asm/radarEntity/server/ServerRadarEntityData.kt` 按任务要求跳过
重新深挖，仅做交叉核对（见文末"交叉验证"一节）。该文件的权威结论见
`/Users/akiyama/IdeaProjects/ASM-Recovere/wip/radarEntity/server/ServerRadarEntityData.kt`
顶部注释。

---

## 一、`for (x in bound..0)` / `for (x in bound..start)` 反向区间 artifact

这一类和 `ServerRadarEntityData.kt` 里已核实的 5 处同源：Vineflower 把
`for (i in 0 until bound)` 渲染成字面上写反的 `bound..0`（或 `bound..start`，
`start` 是循环变量的初值，恒为 0），但字节码里方向和边界都是正常的
`i=0; if (i>=bound) exit; ...; i++; goto`。

| 文件:行 | 类.方法 | 反编译渲染 | javap 摘要 | 判定 | 真实语义 |
|---|---|---|---|---|---|
| `radarEntity/client/ComplexClientRadarEntityData.kt:143` | `ComplexClientRadarEntityData.Companion.readThisData` | `for (var15 in `size$iv`..var24)`（`var24` 初值恒为 0） | `istore14=0`(idx) / `istore15=size`(bound) / `84: iload14; iload15; if_icmpge 144` / `138: iinc 14,1` / `141: goto 88` | ARTIFACT | `for (i in 0 until size$iv)` —— 从流里读 `size` 个 trackNo 塞进 `LinkedHashSet` |
| `radar/EntityRadar.kt:126` | `EntityRadar.updateRadar` | `for (var66 in ASMConfigCore.INSTANCE.getRsUpdateCount()..var60)`（`var60` 初值恒为 0） | `istore16=0`(idx var60) / `istore17=getRsUpdateCount()`(bound var66) / `629: iload16; iload17; if_icmpge 1470` / `1464: iinc 16,1` / `1467: goto 629` | ARTIFACT | `for (i in 0 until ASMConfigCore.INSTANCE.rsUpdateCount)` —— 每 tick 分批更新未处理完的实体，`i` 只是计数器，循环体里用的是 `ERA.updateI`（独立游标，每轮从数组里取一个未处理实体） |
| `radar/EntityRadar.kt:668`（`autoWeaponRadarForOto`/`autoWeaponRadarInternal` 共用泛型体） | `EntityRadar.autoWeaponRadarInternal` | `for (squareOfLong in maxTime..time)`（`time` 初值恒为 0） | 泛型方法体内第一段弹道时间循环：`istore37=0` / `istore38=maxTime` / `387: if_icmpge 593` / `587: iinc 38,1` / `590: goto 383` | ARTIFACT | `for (time in 0 until maxTime)` —— 逐 tick 前推弹道命中时间，`time` 变量本身在循环体里被用于 `BulletSPD*time*(BulletSPD*time)` 判定命中 |
| `radar/EntityRadar.kt:747` | `EntityRadar.autoWeaponRadarInternal`（同一方法体内的第二段，对应 `autoWeaponRadar` 非泛型入口那条分支） | `for (var64 in maxTime..timex)` | 第二段弹道时间循环：`istore41=0` / `istore42=maxTime` / `1071: if_icmpge 1279` / `1273: iinc 41,1` / `1276: goto 1067` | ARTIFACT | 同上，`for (time in 0 until maxTime)` |

**javap 取证方法**（供复核）：
```
SCRATCH=<临时目录>
cd "$SCRATCH"
unzip -oq original/ASM.jar 'com/gitlab/minecraft_defense_force/asm/radarEntity/client/ComplexClientRadarEntityData*' -d .
javap -p -c -classpath . com.gitlab.minecraft_defense_force.asm.radarEntity.client.ComplexClientRadarEntityData\$Companion \
  | sed -n '/readThisData/,/^$/p'

unzip -oq original/ASM.jar 'com/gitlab/minecraft_defense_force/asm/radar/EntityRadar*' -d .
javap -p -c -classpath . com.gitlab.minecraft_defense_force.asm.radar.EntityRadar > EntityRadar.javap.txt
# updateRadar 的循环在 "if_icmpge 1470" 附近（offset 619~633）
# autoWeaponRadarInternal 的两段弹道循环分别在 offset 374~387 / 1061~1071 附近
```

---

## 二、`repeat(n) { ... break ... }` —— 语法上不该出现 break 的 artifact

| 文件:行 | 类.方法 | 反编译渲染 | javap 摘要 | 判定 | 真实语义 |
|---|---|---|---|---|---|
| `radar/lsd/BlockLSD.kt:154` | `BlockLSD.func_149727_a` | `repeat(var18) { var16 -> if (seats[var16].riddenByEntity === player) { openGui(...); flag = true; break } }` | `219: istore16=0`(idx) / `216: arraylength→istore18`(bound) / `225: if_icmpge 281`(退出) / 命中分支 `270: istore14=true` 紧接 `272: goto 281`（**跳到和越界退出完全相同的目标**）/ 未命中 `275: iinc 16,1; 278: goto 221` | ARTIFACT（构造误判，边界/方向本身没错） | `for (i in seats.indices) { if (seats[i].riddenByEntity === player) { openGui(...); flag = true; break } }` —— 正向遍历 4 个座位找玩家当前坐的那个，找到就开 GUI 并停止；`break` 落到和"越界退出"同一个 goto 目标，证明原本就是带 `break` 的普通 `for` 循环，不是 `repeat{}`（Kotlin 的 `repeat{}` lambda 语法上没有可以直接 `break` 出去的外层循环）。**行为上和反编译文本读起来的意思一致**（找不到就不开枪/不开GUI，找到第一个匹配就停），只是 Vineflower 把"for+break"误判成了"repeat"这个外壳，边界本身是对的。 |

除此之外，本次扫描到的其余 `repeat(n) { ... }` 用例（`EntityRadar.kt:239,304,399,477,522`、
`RecordedVideoSaveController.kt:37`、`ServerRadarEntityData.kt` 内已核实的若干处、
`BlockLSD.kt:95`）内部都**没有** `break`，是标准 `for`→`repeat` 的合法降糖（`repeat`
是 inline 函数，纯粹的计数循环渲染成 `repeat(n){}` 没有语义损失），未见异常，不需要
逐条 javap。

---

## 三、`NextOp.has()` 条件极性反转 —— **新发现，与 downTo 家族不同的 resugar 缺陷**

| 文件:行 | 类.方法 | 反编译渲染 | javap 摘要 | 判定 | 真实语义 |
|---|---|---|---|---|---|
| `radarEntity/recording/RadarDataRecorder.kt:207-224` | `RadarDataRecorder.removeDuplicates` | ```var var23: NextOp = NextOp.Next``` <br> `// $VF: Unable to resugar Kotlin loop from Java for loop` <br> `val var25 = this.addEntities.listIterator(0)` <br> `while (true) {` <br> `   if (var23.has(var25)) break` ← **看起来是"还有下一个元素就退出"，语义完全反了** <br> `   val var27 = var23.get(var25) as RecordingRadarEntity` <br> `   ...` <br> `   var23 = NextOp.Next` <br> `}` | 方法体 offset 309~421：`309: getstatic NextOp.Next; astore5` / `314: listIterator(0) → astore6` / `323: aload5(nextOp); aload6(iter); invokedynamic "has" → Z` / **`332: ifeq 421`**（栈顶为 **false** 才跳到 421 退出；为 true 则继续往下跑 335 开始的处理体）/ 处理体末尾 `412: getstatic NextOp.Next; astore5` / `418: goto 323` | ARTIFACT | 真实语义就是 `toolStruct/MutableIterableKt.kt` 里定义的 `forEachWithOperator` 内联函数本身：`while (nextOp.has(iterator)) { nextOp = block(iterator, nextOp.get(iterator)) }` —— **继续条件是 `has()==true`，`has()==false` 才退出**。等价写法：`if (!var23.has(var25)) break`。Vineflower 把内联后的 `while(cond){body}` 该有的取反（`if (!cond) break`）**漏掉了取反号**，渲染成了 `if (cond) break`，和条件极性完全相反。 |

**这一条和 `ServerRadarEntityData.kt` 里那 5 处 `downTo` 边界颠倒不是同一种缺陷**：
那边是"循环边界的方向/初值"被搞反，这里是"循环继续/退出的**布尔极性**"被搞反
（丢了一个 `!`）。两者都出现在 `// $VF: Unable to resugar Kotlin loop from Java for
loop` 标记下，说明这条注释背后其实盖住了不止一种 resugar bug，重写时看到这个注释
不能只按"downTo 颠倒"这一种模式脑补，必须每次都拉字节码看 `if_icmpge`/`ifeq`/`ifne`
具体是哪个分支跳到退出。

**交叉验证证据**：`radarEntity/server/ComplexServerRadarEntityData.kt` 里 Vineflower
对 `checkIsSpited` 方法**完全反编译失败**，整段以原始字节码注释形式落在源码里
（约 210~360+ 行，`// 0ab: ifeq 19b` 等），其中同样用到了
`NextOp.has()`/`NextOp.get()`（`toolStruct/NextOp.kt`）这一对内联抽象，字节码写的
是 `0ab: ifeq 19b`（`has()==false` 才退出）——和上面 `RadarDataRecorder` 里正确的
字节码语义完全一致，进一步印证了 `forEachWithOperator` 的真实极性就是
"continue while has()"，`RadarDataRecorder.kt:212` 那处 `if (var23.has(var25))
break` 确实是渲染缺陷，不是这个抽象本身的问题。

`ComplexServerRadarEntityData.kt` 的 `checkIsSpited` 整体反编译失败（源码里全是
`// 0xx: <opcode>` 形式的原始字节码转储，不是合法 Kotlin）是一个**独立的、更严重**
的问题——不是"循环边界解糖错误"，而是"整个方法体都没能重建成源码"。这超出本次
"循环边界"扫描的任务范围，但因为直接相关（同一个 `NextOp` 惯用法），这里一并记录，
建议单独立项处理（javap 全量反汇编 + 手动重建该方法的控制流），不要在本表里当作
已解决。

---

## 四、确认无异常，不需要逐条 javap 的模式（已人工核对上下文，均为标准 Kotlin 降糖）

以下 `while (true) { if (x >= bound) { ...; break }; ...; x++ }` 都是标准
`Iterable<T>.any {}` / `Array<T>.any {}` 内联降糖：起始值、比较方向、自增方向三者
一致，且自增语句在源码里是可见的（不像 downTo 那 5 处，自增/自减发生在循环体里但
比较方向被反编译反了），没有必要单独验证：

- `radarEntity/UtilKt.kt:26`（`Iterable<SingleServerRadarEntityData>.all { isLiving(it) }`）
- `radar/EntityRadar.kt:180`（数组 `.any { it.iff.isFriend(entity) }`）
- `radar/EntityRadar.kt:349`（`makeSREDUpdateConfigFromRadarSystemInfos` 里的数组 `.any { it.surveillanceMaxHeight }`）
- `radar/EntityRadar.kt:498`、`radar/EntityRadar.kt:543`（`List<IRadarAntenna>.any { it.canSeeEntityAt(...) }`）
- `radar/lsd/TileLSD.kt:791`（`seatsBacked` 数组 `.any { it == null }`）

以及两处语义上就是"故意死循环"、不是 resugar 问题的：

- `radarEntity/server/ServerEntityRadarAccess.kt:305`（`ReferenceQueue.remove()` 阻塞式清理线程，`while (true)` 是设计如此，不是 for 循环降糖）
- `radar/EntityRadar.kt:137`、`radar/EntityRadar.kt:262`（`while (entity.riddenByEntity != null)` 沿骑乘链上溯，不涉及计数边界）

---

## 交叉验证：`ServerRadarEntityData.kt`（跳过重新深挖，仅比对）

按任务要求跳过重新用 javap 核实，仅确认权威结论文件的存在与内容自洽：
`wip/radarEntity/server/ServerRadarEntityData.kt` 顶部/内联注释记录了：

- 5 处 `for (i in N downTo M)` 边界颠倒 artifact（`update` 方法内的历史缓冲位移，
  8 downTo 5 / 9 downTo 1 / 4 downTo 1 三组）
- 1 处 `pointCount..1` → 真实是 `for (i in 1 until pointCount)`（`speedAverage`，
  已用 javap 验证，见 `AI_ONBOARDING.md` 4.2 节第 3 条）
- **1 处 REAL_BUG**：`posBuffClear(clearTime: Int)` 清空历史缓冲的循环，数组下标
  用的始终是循环起点 `i`（自增的是别的计数器，下标没跟着变），导致同一个槽被反复
  写、`i` 之后的槽一个都没清干净。javap 逐条确认过是真 bug，不是反编译 artifact。
  影响范围有限：该方法唯一调用点在 `update()` 里 `underCnt == 10` 分支，而
  `underCnt` 自增到 9 后就不再增长（见 `wip` 文件 161 行注释），所以这个分支**永远
  进不去**，`posBuffClear` 实际上从未在原 mod 里被真正执行过——是一个"死代码里的
  真 bug"，不是"正在跑的真 bug"。

本次扫描在 `radarEntity/`、`radar/` 的其余 84 个文件中没有发现与这 6 处重复或矛盾
的内容，交叉验证通过。

---

## 五、本次新发现的问题汇总（供录入 TODO.md）

1. **`RadarDataRecorder.removeDuplicates` 的 `NextOp.has()` 条件极性 artifact**
   （`decompile_clean/asm/radarEntity/recording/RadarDataRecorder.kt:212`）——
   重写这个方法时**不能照抄** `if (var23.has(var25)) break`，必须写成
   `forEachWithOperator` 惯用法或等价的
   `while (iterator.hasNext()) { ... }`（该场景 `nextOp` 全程恒为 `NextOp.Next`，
   没用到 `Previous` 分支，等价于普通正向 `ListIterator` 遍历，把 `addEntities`
   里和 `updateEntities` 按 `trackNo` 匹配的项原地替换掉，并从 `updateEntities`
   映射里摘除）。已用 javap 核实为 ARTIFACT，见本文第三节。

2. **`ComplexServerRadarEntityData.checkIsSpited` 整体反编译失败**
   （`decompile_clean/asm/radarEntity/server/ComplexServerRadarEntityData.kt`
   约 210~360+ 行，源码里是裸字节码注释而非合法 Kotlin）——不是循环边界问题，
   是更严重的"方法体完全没能重建"。建议后续单独排期，用 javap 全量反汇编该方法
   （类名 `com.gitlab.minecraft_defense_force.asm.radarEntity.server.
   ComplexServerRadarEntityData`）手动重建控制流，不要依赖
   `decompile_clean` 里现有的注释文本。

本次扫描**没有**发现第二个 `posBuffClear` 那样的"边界/极性都对、但业务逻辑本身
有缺陷"的真 bug；已确认的唯一 REAL_BUG 仍是 `ServerRadarEntityData.posBuffClear`
（本次只做了交叉验证，未重新计入本次新发现）。
