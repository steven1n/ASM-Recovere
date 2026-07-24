# debug 模块 — 完整精读（4/4文件）

> 精读来源：ASMDebugType, CommandASMDebug, ItemDebugConnections, ItemDebugGetInfo。
> 这是network.other里DebugShowConnectionsMessage/DebugGetInfoMessage对应的
> 调试工具本体，及三态调试授权(SetASMDebug)背后的ASMDebugType完整清单。

---

## 1. ASMDebugType — 6种调试开关，含保留位设计

```kotlin
enum class ASMDebugType { MissileFlightLog, AddTargetLimitFree, MissileChatLog,
                          ComplexDebugGui, NaNCrash, DebugNewGui }
fun getDebugTypeFromInt(id):
    0->MissileFlightLog, 2->AddTargetLimitFree, 3->MissileChatLog,
    4->ComplexDebugGui, 9->NaNCrash, 11->DebugNewGui
    1,5,6,7,8,10 -> 抛异常("非法参数")
```

**确认了所有调试开关的完整清单**：飞行日志(missile.entity的log()方法用)、
目标限制豁免(network.li的addTargetLimitFreeEnabled)、导弹聊天日志、复杂调试
GUI、**NaN崩溃开关(即NanBlocker的nanCrashEnabled)**、新版调试GUI开关。
**编号1/5/6/7/8/10是保留位，显式抛异常而非静默忽略**——防止未来新增枚举值时
旧序号被误用的谨慎设计。

## 2.【重要发现】CommandASMDebug — 游戏内`/ASMDebug`指令，含确凿的日文证据

```
/ASMDebug ?                                   → 显示帮助
/ASMDebug <flag>                              → 查询某调试开关状态
/ASMDebug <flag> [enable|disable|true|false]  → 设置开关状态
```

**帮助文本是日文**(`"フラグのenable/disableを表示"`)——**这是本次逆向工程
第一次直接看到确凿的日文字符串证据**，而非"UnicodeFontRenderer暗示可能支持
日语"这种推测。基本实锤原作者是日本开发者（或至少面向日语用户群体开发），
与toolStruct发现的Unicode字体渲染能力、以及整个mod对JMSDF装备的详尽建模
这些证据拼在一起，指向同一结论。

支持Tab补全（列出全部ASMDebugType名称+"?"），设置后同步给触发玩家
（SetASMDebug网络包，呼应network.other的"三态Boolean调试授权"设计）。

## 3.【确认】ItemDebugConnections.writeConnections — 反射驱动的端口可视化

```kotlin
fun writeConnections(player, te):
    if te是TileCable: 走writeNetworkToLog(展示电缆网络信号类型分类)
    else:
        用反射扫描te所有字段，按类型分三组:
            MasterPort类型字段 / SlavePort类型字段 / Sequence类型字段(推测对应
            InfinitySlavePorts无限端口容器)
        逐一打印每个端口字段名字+连接状态(accept/连了谁/未接受)
```

**印证了DebugShowConnectionsMessage(网络层)的真正实现**——用Java反射扫描
任意TileEntity子类的字段，自动识别所有MasterPort/SlavePort/Sequence类型
字段，不需为每种设备手写"打印端口状态"代码。**通用的、基于类型反射的调试
可视化工具**，能适配全项目任何实现端口的设备，不用为35+种不同Tile各自写
调试代码。用反射换取"一次实现，处处可用"的调试能力，工程设计聪明。

## 4.【确认】ItemDebugGetInfo — "按类型注册打印器"的可扩展调试框架

```kotlin
class ItemDebugGetInfo : Item {
    infoPrinters: Map<Class<*>, (InfoPrinter, TileEntity) -> Unit>   // 类型→打印函数注册表

    fun printInfo(player, te):
        if te是TileHitBox: 先转成"核心方块"(呼应"大方块"用HitBox指向核心的设计)
        printer = infoPrinters[te的实际类型]
        printer?.invoke(...) ?: "printer not found"

    // 静态初始化注册：
    addPrinter(TileUYK43_CD::class.java) { printer, te ->
        按PowerCategory分组打印te.getListPower()里所有设备的通电状态
    }
}
```

**可扩展的"类型→调试信息打印器"注册框架**——不是为每种TileEntity写死大
`when`分支，用`Map<Class, 打印函数>`可随时给新Tile类型注册专属调试信息展示
逻辑。目前看到的例子是给TileUYK43_CD注册"按PowerCategory分组展示所有下属
设备通电状态"的打印器——**进一步印证PowerCategory系统的实际使用**，是目前
唯一看到的这套"分组打印电源状态"具体实现。

## 5. debug 模块精读 100% 完成总结

**全部4个文件精读完毕**。核心贡献：
1. 确认所有ASMDebugType调试开关清单及其在其他模块中的对应用途
2. **首次获得确凿的日文文本证据**，强化原作者背景的判断
3. 反射驱动的端口可视化工具（ItemDebugConnections）
4. 可扩展的类型化打印器注册框架（ItemDebugGetInfo）
5. PowerCategory系统的实际消费案例得到确认

**与其他模块的呼应**：这两个反射驱动的调试工具设计思路（"一次实现处处可用"）
与modelLoader的IParallelModelLoad并行加载、network的命令模式等，都体现了
原作者偏好"通用抽象优于重复特化代码"的一贯工程风格。