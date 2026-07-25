# resugar 全语料扫描：toolStruct/ + machineI/（javap 逐条核实）

扫描范围：`decompile_clean/asm/toolStruct/`（61 个 .kt 文件）+
`decompile_clean/asm/machineI/`（91 个 .kt 文件），合计 152 个文件。

按任务要求跳过 `toolStruct/Coefficients.kt` 里已知 Vineflower 彻底反编译失败的
`calculateCoefficientsByLeastSquaresMethod` 方法（约 140~230 行，`// $VF: Couldn't
be decompiled` + 原始字节码转储），该方法已另派 `decompile-rescuer` 处理，不在本次
范围内。但该文件里**其他**方法（`calcST` 等）仍在扫描范围内，见下文第一节。

扫描方法：
1. Grep `$VF: Unable to resugar` 注释（过滤掉 `Unable to resugar constructor` ——
   那是构造器解糖失败，不是循环，与本任务无关，全部出现在
   `GLTool.kt`/`GunLaunchingItem.kt`/`MissileLaunchingItemViewOfGunLI.kt`/
   `OutputFile.kt`/`MissileLaunchingItem.kt`/`InputFile.kt`/`TileElectric.kt`/
   `TileUYQ21.kt`，均为 `<init>` 调用的解糖失败，不涉及循环边界，未记入本表）
2. Grep `while (true) {` 及后续 15 行上下文
3. Grep `for (` 中含 `..` 的区间表达式，检查上下界字面量/初值是否反向
4. Grep `repeat(` 后紧跟 `break` 的 lambda
5. Grep `if (x <=/>=/</> y) break` 形态（不依赖 `while (true)` 字面拼写）
6. Grep `downTo`（本次扫描范围内两个包都**没有** `downTo` 用例）
7. Grep 全部 `while (` 非 `while (true)` 的形态，人工核对极性是否正确
   （`hasNext()`、`i >= 0` 等直接写在 `while()` 条件里的，不经过 `while(true)+break`
   中转，本身就是可信的，没有系统性缺陷可乘之机）

`machineI/uyk43/TileUYK43_CD.kt` 特殊说明：该文件顶部注明"本文件由 CFR 反编译
（Vineflower Kotlin 插件对此类崩溃）"，语法是显式 Java（`for (elapsedTime = ...;
elapsedTime <= 1000; elapsedTime += timeStep)` 这种三段式写法），边界在源码里已经
**完全显式**，不存在 Vineflower 那种"隐藏了初值/方向"的 resugar 歧义，因此不属于
本次任务定义的核实对象，未逐条 javap（该文件如需核实应走 `decompile-rescuer`/
`bytecode-verifier` 的常规审阅流程，不是循环边界解糖问题）。

---

## 一、`for (i in 0 until N)` 反向区间 artifact（与 `ServerRadarEntityData.kt` 同源家族）

Vineflower 把 `for (i in 0 until bound)` 渲染成字面写反的 `bound..i`（`i` 是循环变量，
初值恒为 0），但字节码里方向/边界都是正常递增。

| 文件:行 | 类.方法 | 反编译渲染 | javap 摘要 | 判定 | 真实语义 |
|---|---|---|---|---|---|
| `toolStruct/CMath.kt:144` | `CMath`（顶层文件的 `static {}` 初始化块，构建 `sinMap` 查表） | `for (var5 in 3600..i)`（`i` 初值恒为 0，且**反编译文本里连 `i++` 都被漏掉了**——比 GLTool/ASMRandom 那两处更失真） | `static {}`：`100: iconst_0; istore4`(i=0) / `103: sipush 3600; istore5`(bound) / `108: iload4; iload5; if_icmpge 140`(退出：i>=3600) / `130: invokestatic Math.sin` / `134: iinc 4,1` / `137: goto 108` | ARTIFACT | `for (i in 0 until 3600) { sinMap[i] = Math.sin(i / 3600.0 * PI) }` —— 预计算 3600 格正弦查找表。**注意**：反编译文本里循环体只有一条 `sinMap[i]=...` 语句、完全没有自增语句，如果真按字面翻译会是死循环（`3600..0` 空区间实际上一次都不执行，也不是死循环，但结果数组全 0，行为完全错误）——重写时必须补回 `i++`。 |
| `toolStruct/Coefficients.kt:249` | `Coefficients.Companion.calcST`（**不是**跳过范围内的 `calculateCoefficientsByLeastSquaresMethod`，是同一 companion object 里的另一个私有方法，最小二乘法拟合的 S/T 矩阵累加） | `label45@ for (var7 in Math.max(X.length, y.length)..i)`（`i` 初值恒为 0） | `calcST([D[D[D[DI)V`：`0: iconst_0; istore6`(i) / `15~19: iload8,iload9,invokedynamic max → istore7`(bound=max(X.length,y.length)) / `26: iload6; iload7; if_icmpge 139`(退出) / `133: iinc 6,1` / `136: goto 26` | ARTIFACT | `for (i in 0 until Math.max(X.length, y.length)) { s[j] += X[i]^j (j=0..2M); t[j] += X[i]^j * y[i] (j=0..M) }` —— 循环体内两段用 `label45@` 标出的 `continue` 目标其实就是外层这个 `i` 循环的下一轮，`i` 本身没有在反编译文本里显式自增（bytecode 里 `iinc 6,1` 对应源码里完全没写出来的那一步），重写时同样要补回 `i++`。 |
| `toolStruct/MissileLaunchingItemTcTM.kt:118` | `MissileLaunchingItemTcTM.Companion.readDataMain`（网络反序列化，读航点列表） | `for (var15 in `size$iv`..var27)`（`var27` 初值恒为 0） | `readDataMain(...)`：`124: iconst_0; istore14`(idx) / `127~135: iload12→istore15`(bound=size) / `131: iload14; iload15; if_icmpge 185`(退出) / `179: iinc 14,1` / `182: goto 131` | ARTIFACT | `for (i in 0 until size$iv) { waypoints.add(UtilKt.readVec3D(input)) }` —— 按包里声明的 `size` 逐个反序列化 `Vec3D` 航点。这里反编译文本**有**写出循环体（`waypoints.add(...)`），只是区间方向被反了，不像 `CMath`/`Coefficients` 那两处连自增都丢了。 |

**javap 取证命令**（供复核）：
```
SCRATCH=<临时目录>; cd "$SCRATCH"
unzip -oq original/ASM.jar 'com/gitlab/minecraft_defense_force/asm/toolStruct/CMath*' -d .
javap -p -c -classpath . com.gitlab.minecraft_defense_force.asm.toolStruct.CMath | sed -n '/static {}/,/^$/p'

unzip -oq original/ASM.jar 'com/gitlab/minecraft_defense_force/asm/toolStruct/Coefficients*' -d .
javap -p -c -classpath . 'com.gitlab.minecraft_defense_force.asm.toolStruct.Coefficients$Companion' | sed -n '/calcST/,/^$/p'

unzip -oq original/ASM.jar 'com/gitlab/minecraft_defense_force/asm/toolStruct/MissileLaunchingItemTcTM*' -d .
javap -p -c -classpath . 'com.gitlab.minecraft_defense_force.asm.toolStruct.MissileLaunchingItemTcTM$Companion' | sed -n '/readDataMain/,/^$/p'
```

---

## 二、`for (i in 0..N)`（含端点）反向区间 artifact —— `$VF: Unable to resugar` 标记的经典形态

和 README/agent 定义里给的范例（`i=8`, `bound=5`, `if(i>=bound) break`）同一家族，
只是这里是递增版本：`i=0` 起，`if (i <= bound) break`（字面上一上来就 break），
真实是 `0..bound` 闭区间递增。

| 文件:行 | 类.方法 | 反编译渲染 | javap 摘要 | 判定 | 真实语义 |
|---|---|---|---|---|---|
| `toolStruct/GLTool.kt:50-56` | `GLTool.drawCircle(x,y,r,red,green,blue,alpha,filled)` | `// $VF: Unable to resugar...` <br> `val var21: Short = 360` <br> `while (true) { if (i <= var21) break; GL11.glVertex2d(...); i++ }` | `drawCircle(DDDFFFFZ)V`：`114: iconst_0; istore20`(i) / `117: sipush 360; istore21`(bound) / `122: iload20; iload21; if_icmpgt 204`(退出：i>360) / `198: iinc 20,1` / `201: goto 122` | ARTIFACT | `for (i in 0..360) { GL11.glVertex2d(x + sin(i*PI/180)*r, y + cos(i*PI/180)*r) }` —— 画圆用的 361 个顶点（0°~360° 含端点），`filled` 参数只影响 `glBegin` 的图元类型（`GL_TRIANGLE_FAN` vs `GL_LINE_LOOP`），不影响这个循环。 |
| `toolStruct/GLTool.kt:73-79` | `GLTool.drawCircle(x,y,r,filled)`（无颜色参数重载） | 同上结构，变量名 `var9` | `drawCircle(DDDZ)V`：`51: iconst_0; istore8`(i) / `54: sipush 360; istore9`(bound) / `59: iload8; iload9; if_icmpgt 141`(退出) / `135: iinc 8,1` / `138: goto 59` | ARTIFACT | 同上：`for (i in 0..360) { ... }`。两个重载各自独立实现了同一段画圆逻辑，不是共享代码，都需要各自改。 |
| `toolStruct/ASMRandom.kt:29` | `ASMRandom`（顶层类的 `init {}`/伴生对象 `static {}` 初始化块，构建 256 项的随机数查找表 `RAMS`） | `// $VF: Unable to resugar...` <br> `val var2: Short = 255` <br> `while (true) { if (i <= var2) break; RAMS[i] = random.nextDouble(); i++ }` | `static {}`：`28: iconst_0; istore1`(i) / `30: sipush 255; istore2`(bound) / `34: iload1; iload2; if_icmpgt 54`(退出：i>255) / `48: iinc 1,1` / `51: goto 34` | ARTIFACT | `for (i in 0..255) { RAMS[i] = random.nextDouble() }` —— 预生成 256 项（下标 0~255 含端点）的随机数查找表，`getRandomDouble` 用 `nextInt(256)` 取绝对值当下标查表。**这处如果照抄反编译会导致 `RAMS` 全 0**，进而让整个 mod 里所有依赖 `ASMRandom.getRandomDouble` 的散布/随机效果永远返回 `min`（或 `max`，取决于分支），是一个会**静默改变游戏行为**而不是直接崩溃的高风险 artifact，务必在重写时确认这条已改对。 |

**javap 取证命令**：
```
SCRATCH=<临时目录>; cd "$SCRATCH"
unzip -oq original/ASM.jar 'com/gitlab/minecraft_defense_force/asm/toolStruct/GLTool*' -d .
javap -p -c -classpath . com.gitlab.minecraft_defense_force.asm.toolStruct.GLTool > GLTool.javap.txt
sed -n '/public final void drawCircle/,/return/p' GLTool.javap.txt   # 两个重载各看一遍

unzip -oq original/ASM.jar 'com/gitlab/minecraft_defense_force/asm/toolStruct/ASMRandom*' -d .
javap -p -c -classpath . com.gitlab.minecraft_defense_force.asm.toolStruct.ASMRandom | sed -n '/static {}/,/^$/p'
```

---

## 三、`hasNext()` 布尔极性反转 artifact —— 与 `RadarDataRecorder.NextOp.has()` 同类缺陷

`docs/00_project/05_resugar-table.md` 第三节记录过 `NextOp.has()` 的极性被反编译
反了（`if (has()) break`，真实是 `if (!has()) break`）。本次在 `machineI` 里找到
一处**同一家族但更基础**的例子：直接用标准 `Iterator.hasNext()`，同样被反了极性。

| 文件:行 | 类.方法 | 反编译渲染 | javap 摘要 | 判定 | 真实语义 |
|---|---|---|---|---|---|
| `machineI/uyk43/LIContainer.kt:157` | `LIContainer<LaunchingItem, ItemId>.remakeLINumIndexTable`（私有方法，重建"发射物 id → 数组下标"索引表） | `// $VF: Unable to resugar...` <br> `while (true) { if (var3.hasNext()) break; this.liIndexByMissileId.put(this.itemId.invoke(var3.next()), i); i++ }`（**看起来是"还有下一个元素就退出"，一上来就 break，索引表永远建不起来**） | `remakeLINumIndexTable()V`：`9: iconst_0; istore1`(i=0) / `12~23: _listLaunchingItem.iterator() → astore3` / `24: aload3; invokedynamic hasNext()Z` / **`30: ifeq 72`**（栈顶为 **false** 才跳到 72 退出；true 则继续往下跑处理体）/ `66: iinc 1,1` / `69: goto 24` | ARTIFACT | 真实语义是标准 `while (it.hasNext()) { liIndexByMissileId[itemId(it.next())] = i; i++ }`，等价写法 `if (!it.hasNext()) break`。和 `NextOp.has()` 那处一样，Vineflower 把内联后 `while(cond){body}` 该有的取反（`if (!cond) break`）**漏掉了取反号**。**行为后果比 `RadarDataRecorder` 那处更直接**：`liIndexByMissileId` 是 `LIContainer` 用来按 id 快速定位发射物在数组里位置的索引表，`removeLaunchingItemIf`/`clear` 之后都会调这个方法重建索引；如果照抄反编译文本，这张表在任何一次移除操作后就会变成永久空表，后续所有按 id 查找发射物的调用都会失败（找不到/`null`），是会直接影响游戏内导弹管理逻辑正确性的高风险 artifact。 |

**javap 取证命令**：
```
SCRATCH=<临时目录>; cd "$SCRATCH"
unzip -oq original/ASM.jar 'com/gitlab/minecraft_defense_force/asm/machineI/uyk43/LIContainer*' -d .
javap -p -c -classpath . com.gitlab.minecraft_defense_force.asm.machineI.uyk43.LIContainer \
  | sed -n '/remakeLINumIndexTable/,/^$/p'
```

---

## 四、确认无异常，不需要逐条 javap 的模式（已人工核对上下文/极性，均为标准降糖）

以下 `while (true) { ... break ... }` / `while (cond) { ... }` 结构核对后确认极性、
边界、方向三者一致，属于标准 Kotlin 内联函数（`firstOrNull`/`any`/协程 `for`-loop
桥接等）的合法降糖，未见系统性 resugar 缺陷，未逐条 javap：

- `toolStruct/GunLaunchingItem.kt:86`（`firstOrNull { getVec(it) == gunPos }` 标准
  查找降糖：`if (hasNext()) { 处理; 若匹配则 break } else { var10000=null; break }`，
  两个 `break` 的目标一致，极性正确）
- `toolStruct/TickRunnerImpl.kt:115`、`toolStruct/TickRunnerKt.kt:56`
  （`ITickRunner.yieldTicks(count)` 挂起函数版 `for (i in 1..count) { yield() }`
  的协程状态机桥接：`i=1`，`var4=count`，`if (1 > count) return`（空区间保护），
  循环体内 `if (i == var4) return` 才是真正的终止条件，`i++` 显式可见，边界/方向
  与初值三者自洽，不属于本任务定义的"隐藏边界"缺陷）
- `toolStruct/NormalNetworkData.kt:54`（`Iterable<TileSurfaceRadarBase>.any {
  it.power }`：`if (!hasNext()) { false; break }`，极性正确）
- `toolStruct/LateInitArray.kt:44`（`Array<T?>.any { it == null }` 越界检测：
  `if (idx >= size) { false; break }`，边界与自增方向一致）
- `toolStruct/Coefficients.kt:56,113`（直接写在 `while()` 条件里的 `i >= 0`/
  `var18 >= 0` 递减循环，没有经过 `while(true)+break` 中转，极性可信；分别是
  `toString()` 里从最高次项往低次项拼接系数字符串、和
  `calculateByLeastSquaresMethod` 里从 `maxDegree` 往下试算直到拟合成功为止，
  两者语义都要求"从高到低"，与代码字面写法一致）
- `toolStruct/MutableIterableKt.kt:9,18`（`forEach`/`forEachWithOperator` 内联函数
  **定义本身**：`while (iterator.hasNext())` 与 `while (nextOp.has(iterator))`，
  这是被 `RadarDataRecorder`/`ComplexServerRadarEntityData` 调用点弄错极性的
  "源头"，但定义本身极性正确，不是缺陷）
- `machineI/uyk43/TileUYK43_SPY1D.kt`（6 处 `while (x.hasNext())`）、
  `machineI/uyk43/GunLIController.kt`（18 处 `while (x.hasNext())`）、
  `toolStruct/MissileLaunchingItemTcTM.kt:81`、`toolStruct/NormalNetworkData.kt:327,344,361`、
  `toolStruct/NanBlocker.kt:29,43`、`toolStruct/KotlinUtil.kt:264`
  ——均是直接写在 `while()` 条件里的标准 `Iterator.hasNext()` 遍历，未经过
  `while(true)+break` 中转，抽查数处确认极性正确（未逐条 javap，理由同
  `05_resugar-table.md` 第四节"不需要逐条 javap 的模式"）。

以及一处不属于本任务范围、但顺带记录以免被误认为遗漏的：

- `machineI/uyk43/TileUYK43_CD.kt`：CFR 反编译产物（因 Vineflower Kotlin 插件对该
  类崩溃），语法是显式 Java `for(初值; 条件; 步进)` 三段式，边界完全显式可见
  （如 `for (elapsedTime = timeStep + missileAgeOffset; elapsedTime <= 1000;
  elapsedTime += timeStep)`），不存在 Vineflower 那种"边界被隐藏在 while(true)+
  反向条件"里的系统性歧义，不属于本次"循环边界 resugar"核实范畴。该文件本身是
  否需要额外审阅（CFR 产物的可靠性、`(Object)`/`CallSite` 这类奇怪类型标注是否
  影响理解）超出本任务定义，建议按常规反编译审阅流程处理，不在本表记录判定。

---

## 五、`repeat(n) { ... }` 用例排查

`toolStruct/` 内 `repeat(` 用例（`LateInitArray.kt:78`、`ArraysKt.kt:10,23`、
`Tool.kt:208,231`）内部均**没有** `break`，是标准 `for`→`repeat` 合法降糖，未见
异常。`machineI/` 内**没有** `repeat(` 用例。

---

## 六、本次扫描汇总

共排查 152 个文件（`toolStruct/` 61 + `machineI/` 91）。

**javap 逐条核实并给出判定的循环边界共 6 处**，全部为 `ARTIFACT`：

1. `toolStruct/CMath.kt:144`（`CMath` 静态初始化块，正弦查找表 `sinMap`）——
   `for (i in 0 until 3600)`，反编译连自增都漏写。
2. `toolStruct/Coefficients.kt:249`（`Coefficients.Companion.calcST`）——
   `for (i in 0 until Math.max(X.length, y.length))`，同样漏写自增。
3. `toolStruct/MissileLaunchingItemTcTM.kt:118`（`readDataMain`）——
   `for (i in 0 until size$iv)`，反序列化航点列表。
4. `toolStruct/GLTool.kt:50-56` 与 `73-79`（两个 `drawCircle` 重载，各自独立）——
   `for (i in 0..360)`，画圆顶点。
5. `toolStruct/ASMRandom.kt:29`（`RAMS` 查找表初始化）——`for (i in 0..255)`，
   **高风险**：照抄会让随机数查找表全 0，静默改变游戏行为而非崩溃。
6. `machineI/uyk43/LIContainer.kt:157`（`remakeLINumIndexTable`）——
   `hasNext()` 布尔极性反转，`while (it.hasNext()) { ... }`，**高风险**：照抄会让
   发射物 id 索引表在任何一次移除操作后永久清空。

判定分布：**ARTIFACT 6 / FAITHFUL 0（单独立项）/ REAL_BUG 0 / UNCERTAIN 0**。
（第四节列出的十余处"确认无异常"未逐条 javap，按 `05_resugar-table.md` 已确立的
惯例——极性/边界/自增方向在源码里直接可见、未经过 `while(true)+反向条件` 中转的，
不需要重复验证。）

**本次扫描没有发现 `REAL_BUG`**（即"字节码准确、但业务逻辑本身有缺陷"的那一类，
对照 `ServerRadarEntityData.posBuffClear` 那个先例）。6 处全部是 Vineflower 的
resugar 渲染缺陷，字节码本身逻辑是自洽、正确的。

**移交/待办**：
- `ASMRandom.kt:29` 和 `LIContainer.kt:157` 两处标为"高风险"，因为它们不是数值
  边界差一个格子那种小偏差，而是"整个数据结构永远建不起来/永远是初值"这种会
  静默改变游戏行为的量级，重写 `toolStruct`（已完成，需要回头核对）和 `machineI`
  （阶段2下一个大模块）时都应重点复查这两处的重写代码是否真的按本表纠正了。
- `machineI/uyk43/TileUYK43_CD.kt` 是 CFR 产物、语法为显式 Java，不属于本次任务
  范围，但如果之前没有其他 agent 专门审阅过它，建议登记为一条独立的跨 agent 移交
  （不确定是否已有人处理，未在 `06_agent-ledger.md` 之外核实，仅在此提示）。
