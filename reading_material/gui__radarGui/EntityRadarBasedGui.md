# 精读材料: EntityRadarBasedGui
> 源文件: asm/gui/radarGui/EntityRadarBasedGui.kt  总行数: 175

## 类声明
```
public abstract class EntityRadarBasedGui<Tile extends TileEntity & RadarViewer & IPower> : GuiContainerGuiElement {
protected final val containerImpl: SimpleContainerGuiElement
protected final val guiButtons: GuiElementGroup
protected final val radarGui: NRadarGuiElement
protected final val entityInfo: NRadarEntityInfo
protected final val scaleRadio: RadioButtonController<Int>
protected final val goSelect: NGuiButton
protected final val goCurrent: NGuiButton
```

## 算法密集方法（2个，建议逐行精读）

### `protected override fun tick() {`  (行 83-101, 19行)
```kotlin
   protected override fun tick() {
      this.guiButtons.setVisible(this.isPowerOn()
            && this.tileR.getRadarEnabled())
      this.entityInfo.setEntityData(this.radarGui.getMouseTarget())
      this.scaleRadio.setValue(Integer.valueOf(this.radarGui.getRadarScale()))
      this.goSelect.setVisible(this.radarGui.getClickedTarget()
            != null)
      this.radarGui.setRadarEnabled(this.tileR.getRadarEnabled())
      val var10000: NRadarGuiElement = this.radarGui
      val var10001: TileUYK43_CD = this.tileR.getTileCD()
      var10000.setTrainingMode((
            if (var10001 != null)
               var10001.getActsMode()
               else
               null
         ) === ActsMode.ACTS)
      this.radarGui.setPower(this.isPowerOn())
      super.tick()
   }
```

### `open fun EntityRadarBasedGui(tileR: Tile, x: Int, z: Int, container: Container) {`  (行 109-169, 61行)
```kotlin
   open fun EntityRadarBasedGui(tileR: Tile, x: Int, z: Int, container: Container) {
      Intrinsics.checkParameterIsNotNull(tileR, "tileR")
      Intrinsics.checkParameterIsNotNull(container, "container")
      super(container)
      this.tileR = (Tile)tileR
      this.containerImpl = SimpleContainerGuiElement(guiSize)
      this.guiButtons = GuiElementGroup()
      val `$this$apply`: SimpleContainerGuiElement = this.containerImpl
      this.containerImpl.unaryPlus(NBackGround(384, 230))
      val `$this$applyx`: NRadarGuiElement = NRadarGuiElement()
      `$this$applyx`.setOffset(guiSize.div(2).minus(`$this$applyx`.size.div(2)))
      `$this$applyx`.radarEnabled = true
      `$this$applyx`.rGuiViewCenter = (this.tileR as RadarViewer).viewCenter
      `$this$applyx`.playerPos = Vec2D(x, z)
      `$this$applyx`.radarCircleCenterPos = `$this$applyx`.playerPos
      this.radarGui = `$this$apply`.unaryPlus(`$this$applyx`)
      val `$this$applyxx`: NRadarEntityInfo = NRadarEntityInfo()
      `$this$applyxx`.setOffset(guiSize.div(2).plus(Vec2D(115, 30)))
      this.entityInfo = `$this$apply`.unaryPlus(`$this$applyxx`)
      val `$this$applyxxx`: GuiElementGroup = this.guiButtons
      val `$this$applyxxxx`: RadioButtonController = RadioButtonController(null, false, true)
      `$this$applyxxxx`.onChanged.subscribe(EntityRadarBasedGui$1$3$1$1(this))
      `$this$apply`.unaryPlus(
         `$this$applyxxxx`.addToGroup(
            `$this$applyxxxx`.addAsRadio(NCustomGuiButtonOnOff(60, guiSize.div(2).plus(Vec2D(-185, -110)), "100", null, 8, null), 120)
         )
      )
      `$this$apply`.unaryPlus(
         `$this$applyxxxx`.addToGroup(`$this$applyxxxx`.addAsRadio(NCustomGuiButtonOnOff(60, guiSize.div(2).plus(Vec2D(-185, -85)), "500", null, 8, null), 600))
      )
      `$this$apply`.unaryPlus(
         `$this$applyxxxx`.addToGroup(
            `$this$applyxxxx`.addAsRadio(NCustomGuiButtonOnOff(60, guiSize.div(2).plus(Vec2D(-185, -60)), "5000", null, 8, null), 6000)
         )
      )
      `$this$apply`.unaryPlus(
         `$this$applyxxxx`.addToGroup(
            `$this$applyxxxx`.addAsRadio(NCustomGuiButtonOnOff(60, guiSize.div(2).plus(Vec2D(-185, -35)), "50000", null, 8, null), 60000)
         )
      )
      `$this$apply`.unaryPlus(
         `$this$applyxxxx`.addToGroup(
            `$this$applyxxxx`.addAsRadio(NCustomGuiButtonOnOff(60, guiSize.div(2).plus(Vec2D(-185, -10)), "500000", null, 8, null), 600000)
         )
      )
      this.scaleRadio = `$this$applyxxxx`
      val `$this$applyxxxxx`: NGuiButton = NGuiButton(60, guiSize.div(2).plus(Vec2D(-185, 45)), "Go Select", null, 8, null)
      `$this$applyxxxxx`.setOnClick(EntityRadarBasedGui$1$3$2$1(this))
      this.goSelect = `$this$apply`.unaryPlus(`$this$applyxxx`.addToGroup(`$this$applyxxxxx`))
      val `$this$applyxxxxxx`: NGuiButton = NGuiButton(60, guiSize.div(2).plus(Vec2D(-185, 20)), "Go current", null, 8, null)
      `$this$applyxxxxxx`.setOnClick(EntityRadarBasedGui$1$3$3$1(this))
      this.goCurrent = `$this$apply`.unaryPlus(`$this$applyxxx`.addToGroup(`$this$applyxxxxxx`))
      val `$this$applyxxxxxxx`: NCustomGuiButtonOnOff = NCustomGuiButtonOnOff(20, guiSize.div(2).plus(Vec2D(78, -98)), "No.", null, 8, null)
      `$this$applyxxxxxxx`.setOnClick(EntityRadarBasedGui$1$3$4$1(this))
      `$this$applyxxxxxxx`.setPush(this.radarGui.showNameTrNo)
      this.toggleTrNo = `$this$apply`.unaryPlus(`$this$applyxxx`.addToGroup(`$this$applyxxxxxxx`))
      val `$this$applyxxxxxxxx`: NCustomGuiButtonOnOff = NCustomGuiButtonOnOff(20, guiSize.div(2).plus(Vec2D(53, -98)), "Lost", null, 8, null)
      `$this$applyxxxxxxxx`.setOnClick(EntityRadarBasedGui$1$3$5$1(this))
      `$this$applyxxxxxxxx`.setPush(this.radarGui.showLost)
      this.toggleLost = `$this$apply`.unaryPlus(`$this$applyxxx`.addToGroup(`$this$applyxxxxxxxx`))
   }
```

## 简单方法（7个，getter/setter/短方法，折叠）
- `public EntityRadarBasedGui.Companion Companion = EntityRadarBasedGui.Companion(null);` (行39)
- `private fun changeScaleByValue(value: Int) {` (行47)
- `private fun onGoSelect() {` (行51)
- `private fun onGoCurrent() {` (行61)
- `private fun onToggleLost() {` (行73)
- `private fun onToggleTrNo() {` (行78)
- `open fun func_146281_b() {` (行103)
