# 精读材料: LSDRecordedRadarGui
> 源文件: asm/gui/LSDRecordedRadarGui.kt  总行数: 125

## 类声明
```
public class LSDRecordedRadarGui(tileR: TileLSD, x: Int, z: Int) : EntityRadarBasedGui<TileLSD> {
private final val recordingButton: NCustomGuiButtonDrawing
private final val powerButton: NGuiButton
private final val pauseButton: NGuiButton
private final val stopButton: NGuiButton
private final val speedX1Button: NGuiButton
private final val speedX2Button: NGuiButton
private final val speedX4Button: NGuiButton
```

## 算法密集方法（1个，建议逐行精读）

### `public class LSDRecordedRadarGui(tileR: TileLSD, x: Int, z: Int) : EntityRadarBasedGui<TileLSD> {`  (行 18-124, 107行)
```kotlin
public class LSDRecordedRadarGui(tileR: TileLSD, x: Int, z: Int) : EntityRadarBasedGui<TileLSD> {
   private final val recordingButton: NCustomGuiButtonDrawing
   private final val powerButton: NGuiButton
   private final val pauseButton: NGuiButton
   private final val stopButton: NGuiButton
   private final val speedX1Button: NGuiButton
   private final val speedX2Button: NGuiButton
   private final val speedX4Button: NGuiButton
   private final val speedX8Button: NGuiButton
   private final var playing: Boolean

   private fun onPauseButton() {
      if (this.playing) {
         PacketHandlerASM.sendPacketServer(LSDOperationMessage.Companion.pause(this.getTileR() as TileLSD))
      } else {
         PacketHandlerASM.sendPacketServer(LSDOperationMessage.Companion.restart(this.getTileR() as TileLSD))
      }

      this.playing = !this.playing
      if (this.playing) {
         this.pauseButton.setDisplayText("Pause")
      } else {
         this.pauseButton.setDisplayText("Restart")
      }
   }

   private fun onStopButton() {
      PacketHandlerASM.sendPacketServer(LSDOperationMessage.Companion.showRadarOnly(this.getTileR() as TileLSD))
   }

   private fun onChangeSpeedButton(speed: Int) {
      PacketHandlerASM.sendPacketServer(LSDOperationMessage.Companion.speed(this.getTileR() as TileLSD, speed))
   }

   override fun func_146281_b() {
   }

   private fun onPowerButtonClicked() {
      val power: Boolean = !this.getTileR() as TileLSD.getPower()
      PacketHandlerASM.sendPacketServer(PowerMessage(
            this.getTileR() as IPower,
            power
         ))
      if (power) {
         this.powerButton.setDisplayText("Power ON")
      } else {
         this.powerButton.setDisplayText("Power OFF")
      }
   }

   init {
      Intrinsics.checkParameterIsNotNull(tileR, "tileR")
      super(tileR, x, z, ContainerLSDEntityRadar())
      this.playing = true
      val `$this$apply`: SimpleContainerGuiElement = this.getContainerImpl()
      val `$this$applyx`: GuiElementGroup = this.getGuiButtons()
      var `$this$applyxx`: NGuiButton = NGuiButton(40, EntityRadarBasedGui.Companion.guiSize.div(2).plus(Vec2D(145, -90)), "Pause", null, 8, null)
      `$this$applyxx`.setOnClick(LSDRecordedRadarGui$1$1$1$1(this))
      this.pauseButton = `$this$apply`.unaryPlus(`$this$applyx`.addToGroup(`$this$applyxx`))
      `$this$applyxx` = NGuiButton(40, EntityRadarBasedGui.Companion.guiSize.div(2).plus(Vec2D(145, -70)), "Stop", null, 8, null)
      `$this$applyxx`.setOnClick(LSDRecordedRadarGui$1$1$2$1(this))
      this.stopButton = `$this$apply`.unaryPlus(`$this$applyx`.addToGroup(`$this$applyxx`))
      `$this$applyxx` = NGuiButton(40, EntityRadarBasedGui.Companion.guiSize.div(2).plus(Vec2D(145, -50)), "x1", null, 8, null)
      `$this$applyxx`.setOnClick(LSDRecordedRadarGui$$special$$inlined$apply$lambda$9(`$this$apply`, this))
      this.speedX1Button = `$this$apply`.unaryPlus(`$this$applyx`.addToGroup(`$this$applyxx`))
      `$this$applyxx` = NGuiButton(40, EntityRadarBasedGui.Companion.guiSize.div(2).plus(Vec2D(145, -30)), "x2", null, 8, null)
      `$this$applyxx`.setOnClick(LSDRecordedRadarGui$$special$$inlined$apply$lambda$10(`$this$apply`, this))
      this.speedX2Button = `$this$apply`.unaryPlus(`$this$applyx`.addToGroup(`$this$applyxx`))
      `$this$applyxx` = NGuiButton(40, EntityRadarBasedGui.Companion.guiSize.div(2).plus(Vec2D(145, -10)), "x4", null, 8, null)
      `$this$applyxx`.setOnClick(LSDRecordedRadarGui$$special$$inlined$apply$lambda$11(`$this$apply`, this))
      this.speedX4Button = `$this$apply`.unaryPlus(`$this$applyx`.addToGroup(`$this$applyxx`))
      `$this$applyxx` = NGuiButton(40, EntityRadarBasedGui.Companion.guiSize.div(2).plus(Vec2D(145, 10)), "x8", null, 8, null)
      `$this$applyxx`.setOnClick(LSDRecordedRadarGui$$special$$inlined$apply$lambda$12(`$this$apply`, this))
      this.speedX8Button = `$this$apply`.unaryPlus(`$this$applyx`.addToGroup(`$this$applyxx`))
      this.recordingButton = `$this$apply`.unaryPlus(
         `$this$applyx`.addToGroup(
            NCustomGuiButtonDrawing(
               20,
               EntityRadarBasedGui.Companion.guiSize.div(2).plus(Vec2D(125, -110)),
               null,
               { it ->
                  GL11.glDisable(3553)
                  GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F)
                  GL11.glBegin(6)
                  GL11.glVertex2i(5, 5)
                  GL11.glVertex2i(5, 15)
                  GL11.glVertex2i(15, 10)
                  GL11.glEnd()
                  GL11.glEnable(3553)
               },
               4,
               null
            )
         )
      )
      val `$this$applyxxx`: NGuiButton = NGuiButton(40, EntityRadarBasedGui.Companion.guiSize.div(2).plus(Vec2D(145, -110)), "Power OFF", null, 8, null)
      `$this$applyxxx`.setOnClick(LSDRecordedRadarGui$1$2$1(this))
      this.powerButton = `$this$apply`.unaryPlus(`$this$applyxxx`)
      if (this.isPowerOn()) {
         this.powerButton.displayText = "Power ON"
      } else {
         this.getGuiButtons().visible = false
      }

      `$this$apply`.unaryPlus(ToastContainer(EntityRadarBasedGui.Companion.guiSize, GuiId.EntityRadar))
   }
}
```

## 简单方法（0个，getter/setter/短方法，折叠）
