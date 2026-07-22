package com.gitlab.minecraft_defense_force.asm.gui.radarGui

import com.gitlab.minecraft_defense_force.asm.enums.ActsMode
import com.gitlab.minecraft_defense_force.asm.gui.newGui.GuiContainerGuiElement
import com.gitlab.minecraft_defense_force.asm.gui.newGui.GuiElementGroup
import com.gitlab.minecraft_defense_force.asm.gui.newGui.NBackGround
import com.gitlab.minecraft_defense_force.asm.gui.newGui.RadioButtonController
import com.gitlab.minecraft_defense_force.asm.gui.newGui.SimpleContainerGuiElement
import com.gitlab.minecraft_defense_force.asm.gui.newGui.buttons.NCustomGuiButtonOnOff
import com.gitlab.minecraft_defense_force.asm.gui.newGui.buttons.NGuiButton
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.TileUYK43_CD
import com.gitlab.minecraft_defense_force.asm.radarEntity.client.ClientRadarEntityData
import com.gitlab.minecraft_defense_force.asm.toolStruct.IPower
import com.gitlab.minecraft_defense_force.asm.toolStruct.RadarViewer
import com.gitlab.minecraft_defense_force.asm.vector.UtilKt
import com.gitlab.minecraft_defense_force.asm.vector.Vec2D
import kotlin.jvm.internal.Intrinsics
import net.minecraft.inventory.Container
import net.minecraft.tileentity.TileEntity

public abstract class EntityRadarBasedGui<Tile extends TileEntity & RadarViewer & IPower> : GuiContainerGuiElement {
   protected final val containerImpl: SimpleContainerGuiElement
   protected final val guiButtons: GuiElementGroup
   protected final val radarGui: NRadarGuiElement
   protected final val entityInfo: NRadarEntityInfo
   protected final val scaleRadio: RadioButtonController<Int>
   protected final val goSelect: NGuiButton
   protected final val goCurrent: NGuiButton
   protected final val toggleTrNo: NCustomGuiButtonOnOff
   protected final val toggleLost: NCustomGuiButtonOnOff
   public final val tileR: Any
   @JvmStatic
   public int guiWidth = 384;
   @JvmStatic
   public int guiHeight = 230;
   @JvmStatic
   private Vec2D guiSize = Vec2D(384, 230);
   @JvmStatic
   public EntityRadarBasedGui.Companion Companion = EntityRadarBasedGui.Companion(null);

   protected final val isPowerOn: Boolean
      protected final get() {
         return this.tileR.getPower()
      }


   private fun changeScaleByValue(value: Int) {
      this.radarGui.setScale(this.radarGui.getSize().div(2), value)
   }

   private fun onGoSelect() {
      val var10000: NRadarGuiElement = this.radarGui
      val var10001: ClientRadarEntityData = this.radarGui.getClickedTarget()
      if (var10001 == null) {
         Intrinsics.throwNpe()
      }

      var10000.setRGuiViewCenter(UtilKt.getXzVec(var10001.getEntityPos()))
   }

   private fun onGoCurrent() {
      this.radarGui.setRGuiViewCenter(this.radarGui.getPlayerPos())
      val var10000: ClientRadarEntityData = this.radarGui.getClickedTarget()
      if (var10000 != null) {
         this.radarGui.setRadarScale((int)(
               UtilKt.getXzVec(var10000.getEntityPos()).minus(this.radarGui.getRGuiViewCenter()).getNorm()
                  / 5.0
                  * 6.0
            ))
      }
   }

   private fun onToggleLost() {
      this.radarGui.setShowLost(!this.radarGui.getShowLost())
      this.toggleLost.setPush(this.radarGui.getShowLost())
   }

   private fun onToggleTrNo() {
      this.radarGui.setShowNameTrNo(!this.radarGui.getShowNameTrNo())
      this.toggleTrNo.setPush(this.radarGui.getShowNameTrNo())
   }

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

   open fun func_146281_b() {
      super.func_146281_b()
      this.tileR.setViewRadarScale(this.radarGui.getRadarScale())
      this.tileR.setViewCenter(this.radarGui.getRGuiViewCenter())
   }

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

   public companion object {
      public final val guiSize: Vec2D
   }
}
