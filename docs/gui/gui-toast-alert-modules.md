# gui.toastAlert 模块 — 完整精读（21/21文件）

> 精读来源：InternalErrorToastItem, TargetIsLostToastItem, TemplateToasts,
> ToastAlert, ToastCantPredict, ToastContainer, ToastEndOfRecordHasReached,
> ToastItem, ToastMaximumRecordingTimeHasReached, ToastNoHasBulletVersion,
> ToastPosNotSupported, ToastPowerCantChange, ToastRequestSelectLongerPos,
> ToastSelectLink11ChannelNothing, ToastSelectLink11ChannelTooFar,
> ToastSelectedTargetEntity, ToastSelectedTargetEntityisCantHit,
> ToastSelectedTargetPos, ToastTargetCantHit, ToastUSC42isNotConnected,
> ToastWCSLItemFull。这是network层各种ShowToastXXX消息对应的UI实现。

---

## 1.【核心机制】ToastItem — 提示条渲染基类，复用newGui的9-切片背景

```kotlin
open class ToastItem(mode: GuiId, vTime, withAttention, lines: List<String>) : GuiElement {
    backgroundRenderer = EdgeReactRenderer(width, height, background纹理, 13)   // 复用9-切片渲染！
    fun calcWidth(lines): 按最长一行文字宽度自动计算提示条宽度
    fun drawInternal(): 画9-切片背景 + (可选感叹号警示图标) + 逐行绘制文字
    fun tickInternal(): viewTime每tick递减，减到0消失(呼应ToastContainer的移除判断)
}
```
**印证EdgeReactRenderer(9-切片纹理拉伸)不只用于窗口背景，连提示条弹窗也复用
同一套渲染技术**——良好的代码复用，一套9-切片渲染器服务所有需要"任意尺寸
背景+固定边角"的UI元素。

## 2.【核心机制】ToastContainer — 每tick重新拉取当前活跃提示列表

```kotlin
fun tickInternal():
    清空当前children
    从ToastAlert.getAllToasts(guiModes)重新拉取匹配当前GUI模式的所有提示
    移除viewTime已归零的提示
    从下往上依次排列提示条Y坐标(margin=10像素间距，类似手机通知栏堆叠)
```
**"每tick重新计算"而非"事件驱动增量更新"的简单模式**——直接清空重建子元素
列表，对提示数量通常很少的场景，这种简单方式完全没问题，不需要过度设计
增量更新逻辑。

## 3.【架构确认】ToastAlert — 全局单例提示池，按GuiId过滤

```kotlin
object ToastAlert {
    toastItemList: MutableList<ToastItem>
    fun addToast(type: TemplateToasts) / addToast(ti: ToastItem)
    fun getAllToasts(guiModes): 过滤出guiMode==Any 或 guiMode在当前界面集合里的提示
}
```
`GuiId.Any`是特殊值——标记为Any的提示不管玩家在哪个界面都显示（如
ToastWCSLItemFull/InternalErrorToastItem这类"全局性"警告）。其余提示只在
对应具体GUI打开时显示——解释了network.other里各种ShowToastXXX消息，最终
都是"往全局提示池加一条，由当前打开的GUI自己决定要不要显示"。

## 4.【确认】TemplateToasts — 预定义提示模板的工厂枚举

14种常见提示打包成枚举，每个值配`bodyGenerator: () -> ToastItem`——
`addToast(type: TemplateToasts)`可直接传枚举值，内部调用对应生成器创建
具体ToastItem实例。方便调用方"按名字触发预定义提示"而不用每次手写完整
ToastItem构造参数。

## 5.【风险验证成立】具体Toast子类全部是极简单行委托

```kotlin
class ToastCantPredict : ToastItem(GuiId.TargetEntity, 200, true,
    "Target Entity was not Added! ", "System cannot predict where it will be!")
```
看这批具体子类（ToastCantPredict/ToastTargetCantHit/ToastPowerCantChange等），
**全部只有一行构造函数调用，把固定的GuiId/viewTime/文案传给基类ToastItem**，
无任何自定义逻辑。**这正是此前讨论"过滤简单方法风险"时预期的情况**——这类
"数据配置型"子类被折叠完全没有信息损失，提取材料（仅类声明的构造参数）本身
已是完整信息。

## 6. gui.toastAlert 模块精读 100% 完成总结

**全部21个类精读完毕**。核心贡献：
1. 确认Toast系统复用newGui的9-切片渲染基础设施，代码复用良好
2. 全局提示池+GuiId过滤的简洁架构，"每tick重算"而非增量更新的务实设计
3. TemplateToasts工厂枚举简化调用方代码
4. **验证了此前关于"简单GUI类过滤风险可控"的判断**——这批具体Toast子类
   确实都是无逻辑的数据配置类，提取材料已包含完整信息，不存在遗漏风险