# gui.radarGui 模块 — 完整精读（6/6文件）

> 精读来源：CrossIconRadarElement, EntityRadarBasedGui, IRadarElement,
> NRadarEntityInfo, NRadarGuiElement(691行,核心), TargetIconRadarElement。
> 这是LSD显控台等雷达画面的真正渲染实现——一套完整的PPI(平面位置显示器)
> 交互式雷达显示系统。

---

## 1.【重大发现】NRadarGuiElement.drawInternal — 模板缓冲区裁剪圆形雷达屏

```kotlin
glStencilMask/glClearStencil/glStencilOp/glStencilFunc 组合:
    先画方形，把"圆形区域"写入模板缓冲区
    再画雷达内容，只有落在圆内的像素才真正显示
```
**是ScrollGuiElement(滚动区域裁剪)同款模板缓冲区技巧的圆形版本应用**——实现
真实雷达屏幕的圆形边界，内容不溢出到方形GUI背景之外，比简单"画圆形贴图盖住"
更精确、能配合动态内容裁剪。

## 2.【重大发现】敌我识别配色 — 精确匹配真实NATO军用符号学标准

```kotlin
when (Ally.ordinal) {
    Friend  -> 蓝色(0,0,1,1)
    Neutral -> 绿色(0.4,1,0)
    Enemy   -> 红色(1,0,0)
    Unknown -> 黄色(1,1,0)
}
```
**精确对应真实NATO军用标志配色标准**——蓝=友军、红=敌方、黄=不明、绿=中立，
真实军事显示系统的标准配色约定，非随手挑选。

## 3. drawRadarBackground — 完整的雷达刻度盘设计

```
固定屏幕半径的"罗盘玫瑰"圆(与缩放无关)
东西南北方位十字线 + 30°/60°斜向方位参考线
按radarScale动态缩放的同心圆距离环，亮度按环级递变(每10环最亮/每5环中等/其余暗淡)
```
真正的"雷达显示屏"视觉设计——固定罗盘参考+动态缩放距离环，与真实军用雷达
PPI显示屏设计逻辑一致。

## 4.【重要发现】完整的交互式目标选择与自动跟随

```kotlin
searchMouseTarget(mouse): 命中测试，找到鼠标附近的雷达目标
tickInternal: 悬停100tick无操作后自动清除高亮
moveWhereTheSelectedEntityIsVisible:
    若选中目标即将移出显示边界，自动平移雷达视角中心跟随目标
```
**不是静态雷达图片，是真正可交互的显示系统**——鼠标点选目标，选中后视角自动
跟随移动目标（保持在显示范围内），相当完整的用户体验设计。

## 5.【巧妙发现】RadarElementProp — Kotlin属性委托的又一次应用

```kotlin
inner class RadarElementProp<T : IRadarElement>(default) {
    operator fun getValue/setValue(...)   // 属性委托协议
}
// 用法类似: var mouseTargetMarker by radarElementProp<CrossIconRadarElement?>(null)
```
与`observer`模块Subject的属性委托是同一设计手法的复用——用委托属性优雅管理
"雷达画面上有哪些可插拔覆盖标记层"（十字光标、目标图标），无需手写独立成员
变量和管理逻辑。

## 6. CrossIconRadarElement / TargetIconRadarElement — 两种覆盖标记

十字光标标记(鼠标悬停指示)和目标图标标记(选中目标指示)都实现`IRadarElement`
接口，都支持"跟随一个移动的雷达目标"或"固定在某坐标点"两种模式(position
getter优先取目标当前位置，目标为空则用固定坐标)。

## 7. EntityRadarBasedGui — 雷达GUI的通用容器基类

```kotlin
abstract class EntityRadarBasedGui<Tile> : GuiContainerGuiElement {
    radarGui: NRadarGuiElement          // 雷达显示核心
    entityInfo: NRadarEntityInfo        // 目标信息面板(TrNo/Name/坐标)
    scaleRadio: RadioButtonController<Int>  // 缩放级别单选组(100/500/5000/50000/500000)
    goSelect / goCurrent: NGuiButton     // 跳转到选中目标/当前视角按钮
    toggleTrNo / toggleLost: 显示航迹号/丢失目标开关
}
```
这是`LSDEntityRadarGui`等具体界面的通用基类，整合了雷达显示+信息面板+缩放
控制+跳转导航等标准雷达操作台功能。tick()方法确认ACTS训练模式会同步显示
"Training Mode"标记（呼应acts模块发现）。

## 8. gui.radarGui 模块精读 100% 完成总结

**全部6个文件精读完毕**。核心贡献：一套完整的、真正可交互的PPI雷达显示系统，
包含模板缓冲区圆形裁剪、NATO标准敌我配色、完整刻度盘设计、鼠标点选+自动
跟随交互、Kotlin属性委托的覆盖标记管理。这是继gui.newGui之后，本次逆向
工程里UI渲染技术含量第二高的发现，进一步印证原作者在图形渲染这个技术
方向上的扎实功底。