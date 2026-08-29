# gui.newGui 模块 — 核心框架深度精读（第一批：4个基础类）

> 精读来源：GuiDSLSystem(空)、GuiElement、SingleChildGuiElement、GuiElementGroup。
> 这是被gui本体大量依赖的"新一代GUI组件库"，比预期讲究得多——一套类似
> HTML DOM的层级化GUI框架，含事件冒泡、分组可见性、内置可视化调试工具。

---

## 1.【重大发现】GuiElement.drawDebug — 内置的"检查元素"调试覆盖层

```kotlin
fun drawDebug(visible):
    debugColor = 类名hash值(确定性地按类型生成颜色)
    画出该GUI元素的边界框(用该颜色描边)
    边界框旁标注类名文字(简化显示，去掉"GuiElement"后缀等噪音)
```

**真正的"Inspect Element"式调试工具**——每种GUI元素类型根据类名哈希出确定性
颜色，开发时能直接看到"界面由哪些控件组成、边界在哪"，配合类名标注，类似
浏览器开发者工具的元素高亮。**1.7.10时代Forge GUI开发里相当超前的工程投入**
——那个年代的Forge GUI通常纯手写坐标摆放，很少专门做可视化调试层，说明原
作者真把这套GUI框架当"框架"维护，非一次性代码。

## 2.【架构确认】层级化可见性控制——类似CSS的display:none级联

```kotlin
class GuiElementGroup {
    groups: MutableList<GuiElementGroup>   // 父级分组链
    visible: Boolean get() = 自身visible && 所有父级分组都visible
}
```
**标准的层级化可见性级联**——相关GUI元素归入同一Group，把组的visible设为
false，组内所有元素(含嵌套子组)自动跟着隐藏，无需逐个元素单独控制。

## 3.【架构确认】SingleChildGuiElement — DOM式鼠标事件冒泡/派发

```kotlin
fun mouseMoveInternal(mouseAt, movement):
    if 子元素之前不在hover && 移动后坐标落在子元素范围内: 触发子元素.mouseEnter(...)
    转发mouseMove事件给子元素
    if 子元素之前在hover && 移动后坐标已不在范围内: 触发子元素.mouseLeave(...)
```

**完整的鼠标事件派发系统**，与浏览器DOM事件模型(mouseenter/mousemove/
mouseleave)概念上完全一致——父容器判断"鼠标现在该进入还是离开子元素"，
转发原始事件，子元素不需自己判断悬停状态转换逻辑。

## 4. GuiElement.convertPosFromOutToLocal — 基础坐标转换+命中测试

```kotlin
fun convertPosFromOutToLocal(pos): Vec2D? {
    if (!visible) return null
    localPos = pos - offset
    return if (localPos在[0,size]范围内) localPos else null
}
```
整个事件系统的地基——外部坐标转内部坐标同时做命中测试，不可见元素直接返回
null(不参与交互)。

## 5. 待续（newGui剩余15个类）
- AutoSizeGuiElement, ContainerGuiElement, EdgeReactRenderer,
  GuiContainerGuiElement, GuiController, IconGuiElement, NBackGround,
  OnOffButtonBase, ProgressBar, RadioButtonController, ScrollGuiElement,
  SimpleContainerGuiElement, SimpleSingleChildGuiElement, TextAlign,
  TextGuiElement

---

# newGui 剩余15个控件类精读 — newGui模块100%完成

## 6.【重大发现】EdgeReactRenderer — 真正的"9切片"(9-Slice)纹理拉伸

```kotlin
fun calcSizes(size, segmentSize): 把一段长度切分成若干"段"，用于纹理平铺
fun calcValues(reactSize, texSize, edgeStart, edgeEnd): 计算每段该用纹理哪部分
```

**经典的"9-Slice"(九宫格拉伸)技术**——类似Android的NinePatch图片、CSS的
`border-image`，让背景图四角保持固定大小不变形，只拉伸中间部分适应任意
窗口尺寸。`NBackGround`(用13px角块)是该技术的实际应用——1.7.10时代的Forge
mod里从零实现这个技术是相当专业、罕见的工程投入。

## 7.【重大发现】ScrollGuiElement — OpenGL模板缓冲区实现的真正滚动裁剪

```kotlin
fun drawInternal():
    glStencilMask/glStencilFunc/glStencilOp 组合   // 模板缓冲区裁剪技巧
    先把可视区域形状写入模板缓冲区
    再渲染子内容，只有模板测试通过的像素才真正显示
```

**比vanilla Minecraft自带滚动列表更高级**——原版靠"跳过超出范围的绘制调用"
的软件层裁剪，这里用**GPU模板缓冲区做硬件级像素裁剪**，实现真正"内容超出
边界精确裁掉"，无任何视觉溢出瑕疵。

## 8.【确认】DSL式声明构建语法 — GuiDSLSystem的实际体现

```kotlin
operator fun <E : GuiElement> E.unaryPlus(): E { addElement(this); return this }
```
`AutoSizeGuiElement`/`SimpleContainerGuiElement`/`ScrollGuiElement`都实现了
此`unaryPlus`运算符重载——正是空文件`GuiDSLSystem`暗示的**声明式构建语法**：
`+someButton`前缀`+`语法添加控件，类似Kotlin社区常见的HTML DSL写法。确认
newGui刻意设计成"声明式"框架，非命令式逐行addChild()。

## 9. GuiContainerGuiElement — newGui树与原版Forge GUI系统的桥接层

```kotlin
class GuiContainerGuiElement : GuiContainer {   // 继承原版GuiContainer
    func_146274_d():  // 原版鼠标移动回调
        根据当前hover状态、坐标是否在范围内，判断触发mouseEnter/mouseMove/mouseLeave
}
```
newGui自定义DOM系统真正"挂载"到Forge原版GUI生命周期的桥接点——所有具体界面
最终都继承此类，让newGui树能接收真实玩家输入。

## 10. RadioButtonController<T> — 通用的单选按钮组抽象

```kotlin
class RadioButtonController<T>(noneValue, uncheckable, allowUnknownValue) {
    byValue: BiMap<T, OnOffButtonBase>   // 值和按钮的双向映射
    value setter: 校验值是否有对应按钮注册，否则抛异常(除非允许未知值)
    onButtonClick: 处理"再点已选中按钮"(uncheckable模式取消选中回到noneValue)
}
```
泛型化、可复用的"单选组"控件——类似HTML radio输入组，任意T类型值都能配一组
互斥按钮，推测在雷达/操作模式选择类GUI中被大量复用。

## 11. ProgressBar — 响应式进度条

```kotlin
class ProgressBar(size, radioGetter: () -> Double, fromLeft) {
    drawInternal(): 每帧调用radioGetter()重新计算填充比例
}
```
**"响应式"设计**——传入"获取比例"的lambda每帧自动调用刷新，非外部手动设值，
函数式/响应式UI经典模式（类似React状态驱动重渲染），用于弹药量/电力状态等
实时数值展示。

## 12. IconGuiElement.setHideDebug — 调试覆盖层的精细化控制

图标类元素主动设置"隐藏调试覆盖层"——图标是纯视觉原子元素，给每个图标画
调试边界框会造成视觉噪音，是drawDebug调试系统的精细化选项。

## 13. 其他辅助类
- `AutoSizeGuiElement` — 自动根据子元素范围计算自身尺寸
- `ContainerGuiElement`/`SimpleContainerGuiElement` — 多子元素容器基类/简单实现
- `SingleChildGuiElement`/`SimpleSingleChildGuiElement` — 单子元素容器基类/简单实现
- `OnOffButtonBase.getHoverState` — 4态按钮视觉状态机(禁用/正常/悬停/按下)
- `TextGuiElement` — 多行文本渲染，支持左中右对齐(TextAlign)
- `GuiController` — 简单的抽象控制器模式，与element配对

## 14. gui.newGui 模块精读 100% 完成总结

**全部19个类精读完毕。** 这是本次逆向工程里技术含量最高的UI框架发现——
9-Slice纹理拉伸、模板缓冲区滚动裁剪、DSL声明式构建语法、响应式进度条、
泛型单选按钮组、内置可视化调试覆盖层——**这套自研GUI框架的技术复杂度和
特性完整度，在1.7.10时代的Minecraft mod生态里相当罕见，媲美部分轻量级
现代UI工具包的功能集合**，且完全是在Minecraft原始OpenGL 1.x渲染管线上从
零构建的。

**这是继CD拦截解算、ActsWorld引擎定制、EntitySM2跨音速空气动力学之后，
第四个"超出游戏mod常规水准"的重大技术发现**，进一步印证了原作者的工程
能力横跨多个完全不同的领域（数值计算、物理仿真、引擎底层定制、UI框架
设计），而不是只在某一个技术方向上深入。