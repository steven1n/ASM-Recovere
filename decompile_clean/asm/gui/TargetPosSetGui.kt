package com.gitlab.minecraft_defense_force.asm.gui

import com.gitlab.minecraft_defense_force.asm.enums.MissileType
import com.gitlab.minecraft_defense_force.asm.gui.newGui.GuiElementGroup
import com.gitlab.minecraft_defense_force.asm.gui.newGui.RadioButtonController
import com.gitlab.minecraft_defense_force.asm.gui.newGui.SimpleContainerGuiElement
import com.gitlab.minecraft_defense_force.asm.gui.newGui.buttons.NCustomGuiButtonOnOff
import com.gitlab.minecraft_defense_force.asm.gui.newGui.buttons.NGuiButton
import com.gitlab.minecraft_defense_force.asm.gui.radarGui.CrossIconRadarElement
import com.gitlab.minecraft_defense_force.asm.gui.radarGui.EntityRadarBasedGui
import com.gitlab.minecraft_defense_force.asm.gui.radarGui.NRadarEntityInfo
import com.gitlab.minecraft_defense_force.asm.gui.radarGui.NRadarGuiElement
import com.gitlab.minecraft_defense_force.asm.gui.radarGui.TargetIconRadarElement
import com.gitlab.minecraft_defense_force.asm.gui.toastAlert.TemplateToasts
import com.gitlab.minecraft_defense_force.asm.gui.toastAlert.ToastAlert
import com.gitlab.minecraft_defense_force.asm.gui.toastAlert.ToastContainer
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.TileUYK43_CD
import com.gitlab.minecraft_defense_force.asm.machineI.uyq21.TileUYQ21
import com.gitlab.minecraft_defense_force.asm.network.PacketHandlerASM
import com.gitlab.minecraft_defense_force.asm.network.li.AddRequestTargetMessage
import com.gitlab.minecraft_defense_force.asm.radarEntity.client.ClientRadarEntityData
import com.gitlab.minecraft_defense_force.asm.toolStruct.KotlinUtil
import com.gitlab.minecraft_defense_force.asm.toolStruct.MissileLaunchingItem
import com.gitlab.minecraft_defense_force.asm.vector.Vec2D
import com.gitlab.minecraft_defense_force.asm.vector.Vec3D
import com.gitlab.minecraft_defense_force.asm.vector.Vec3I
import kotlin.jvm.internal.Intrinsics
import net.minecraft.client.entity.EntityClientPlayerMP
import net.minecraft.client.multiplayer.WorldClient
import net.minecraft.entity.player.EntityPlayer
import net.minecraft.tileentity.TileEntity
import net.minecraft.world.World

public class TargetPosSetGui(world: World, x: Int, y: Int, z: Int) : EntityRadarBasedGui<TileUYQ21> {
   private final val targetPosIcon: TargetIconRadarElement
      private final get() {
         return this.targetPosIcon$delegate.getPropImpl() as TargetIconRadarElement
      }


   private final var addedPositions: List<CrossIconRadarElement>
      private final get() {
         return this.addedPositions$delegate.getPropImpl()
      }

      private final set(<set-?>) {
         this.addedPositions$delegate.setPropImpl(var1)
      }


   private final val keyboard: NumericKeypadGuiElement
   private final val xyzButtons: RadioButtonController<com.gitlab.minecraft_defense_force.asm.gui.TargetPosSetGui.AxisOrNone>

   private final var targetPos: Vec3D
      private final set(value) {
         this.targetPos = value
         this.targetPosIcon.setPosition(value)
      }


   private final val tileCD: TileUYK43_CD
      private final get() {
         val var10000: TileUYK43_CD = this.getTileR() as TileUYQ21.getTileCD()
         if (var10000 == null) {
            Intrinsics.throwNpe()
         }

         return var10000
      }


   private fun onAddTarget() {
      if (this.select()) {
         PacketHandlerASM.sendPacketServer(AddRequestTargetMessage(this.tileCD, this.targetPos))
      }
   }

   private fun onClose() {
      val var10000: EntityClientPlayerMP = this.field_146297_k.field_71439_g
      val var1: EntityPlayer = var10000 as EntityPlayer
      val var10001: GuiId = GuiId.UYQ21EntryGui
      val var10002: WorldClient = this.field_146297_k.field_71441_e
      KotlinUtil.openGui(var1, var10001, var10002 as World, (this.getTileR() as TileUYQ21)
            .field_145851_c, (this.getTileR() as TileUYQ21)
            .field_145848_d, (this.getTileR() as TileUYQ21)
            .field_145849_e)
   }

   private fun onXYZChanged(axisOrNone: com.gitlab.minecraft_defense_force.asm.gui.TargetPosSetGui.AxisOrNone) {
      when (TargetPosSetGui$WhenMappings.$EnumSwitchMapping$0[axisOrNone.ordinal()]) {
         1 -> {}
         2 -> this.keyboard.setValue((int)this.targetPos.x)
         3 -> this.keyboard.setValue((int)this.targetPos.y)
         4 -> this.keyboard.setValue((int)this.targetPos.z)
         else -> {}
      }

      this.keyboard.setResetOnInput(true)
   }

   private fun onCButton() {
      this.xyzButtons.setValue(TargetPosSetGui.AxisOrNone.None)
   }

   private fun select(): Boolean {
      val long2: Double = KotlinUtil.getVec(this.tileCD).minus(this.targetPos).getNormPow2()
      this.tileCD.setTerminalPos(this.targetPos)
      this.tileCD.setTarget(null as ClientRadarEntityData)
      val var10000: Boolean
      if (this.tileCD.isThereWeapon() && long2 >= 400) {
         var10000 = true
      } else if (long2
         < MissileType.Companion.getMissilesMinimalFlightLongSquared()) {
         ToastAlert.INSTANCE.addToast(TemplateToasts.SELL_LONGER_POS)
         var10000 = false
      } else {
         var10000 = true
      }

      return var10000
   }

   protected override fun tick() {
      super.tick()
this.getGuiButtons().setVisible(this.isPowerOn())
this.xyzButtons.setVisible(this.isPowerOn())
this.getRadarGui().setRadarEnabled(true)
this.getRadarGui().setStatusMessage("")
      when (TargetPosSetGui$WhenMappings.$EnumSwitchMapping$1[this.xyzButtons.getValue() as TargetPosSetGui.AxisOrNone.ordinal()]) {
         1 -> {}
         2 -> {
            if (this.targetPos.x != this.keyboard.getValue()) {
               this.targetPos = Vec3D.copy$default(this.targetPos, this.keyboard.getValue(), 0.0, 0.0, 6, null)
            }
         }
         3 -> {
            if (this.targetPos.y != this.keyboard.getValue()) {
               this.targetPos = Vec3D.copy$default(this.targetPos, 0.0, this.keyboard.getValue(), 0.0, 5, null)
            }
         }
         4 -> {
            if (this.targetPos.z != this.keyboard.getValue()) {
               this.targetPos = Vec3D.copy$default(this.targetPos, 0.0, 0.0, this.keyboard.getValue(), 3, null)
            }
         }
         else -> {}
      }

      if (this.getRadarGui().getMouseTarget()
         == null) {
         this.getEntityInfo().setName("TargetPos")
         this.getEntityInfo().setPosition(this.targetPos)
      } else {
         val var10001: ClientRadarEntityData = this.getRadarGui().getMouseTarget()
         if (var10001 == null) {
            Intrinsics.throwNpe()
         }

         this.targetPos = var10001.getEntityPos()
      }

      if (this.targetPos.minus(KotlinUtil.getVec(this.tileCD)).getNormPow2()
         < this.minimalTargetLengthPow2()) {
         this.getRadarGui().setStatusMessage("Target is Close! select more Distant Target")
      }

      if (this.tileCD.getUpdateLI()) {
         this.addedPositions = SequencesKt.toList(SequencesKt.map(SequencesKt.filter(CollectionsKt.asSequence(this.tileCD.getListLaunchingItem()), { it ->
                     !it.getTargetIsEntity()
                  }),
               { it ->
                  CrossIconRadarElement(
                     it.getTargetSpot()
                  )
               }))
      }
   }

   private fun minimalTargetLengthPow2(): Int {
      return if (this.tileCD.isThereWeapon()) 400 else 7507600
   }

   init {
      Intrinsics.checkParameterIsNotNull(world, "world")
      val var10001: TileEntity = world.func_147438_o(x, y, z)
      if (var10001 == null) {
         throw TypeCastException("null cannot be cast to non-null type com.gitlab.minecraft_defense_force.asm.machineI.uyq21.TileUYQ21")
      } else {
         super(var10001 as TileUYQ21, x, z, ContainerRadar())
         this.targetPosIcon$delegate = this.getRadarGui().radarElementProp(TargetIconRadarElement((ClientRadarEntityData)null))
         this.addedPositions$delegate = this.getRadarGui().radarElementsProp()
         val `$this$apply`: SimpleContainerGuiElement = this.getContainerImpl()
         val `$this$applyx`: GuiElementGroup = this.getGuiButtons()
         val `$this$applyxx`: NGuiButton = NGuiButton(40, EntityRadarBasedGui.Companion.guiSize.div(2).plus(Vec2D(125, -110)), "Add", null, 8, null)
         `$this$applyxx`.setOnClick(TargetPosSetGui$1$1$1$1(this))
         `$this$apply`.unaryPlus(`$this$applyx`.addToGroup(`$this$applyxx`))
         val `$this$applyxxx`: NumericKeypadGuiElement = NumericKeypadGuiElement(null, true)
         `$this$applyxxx`.setOffset(EntityRadarBasedGui.Companion.guiSize.div(2).plus(Vec2D(125, -80)))
         this.keyboard = `$this$apply`.unaryPlus(`$this$applyx`.addToGroup(`$this$applyxxx`))
         val `$this$applyxxxx`: RadioButtonController = RadioButtonController(TargetPosSetGui.AxisOrNone.None, false, false, 6, null)
         `$this$applyxxxx`.onChanged.subscribe(TargetPosSetGui$1$1$3$1(this))
         `$this$apply`.unaryPlus(
            `$this$applyxxxx`.addAsRadio(
               NCustomGuiButtonOnOff(16, EntityRadarBasedGui.Companion.guiSize.div(2).plus(Vec2D(125, 3)), "x", null, 8, null), TargetPosSetGui.AxisOrNone.X
            )
         )
         `$this$apply`.unaryPlus(
            `$this$applyxxxx`.addAsRadio(
               NCustomGuiButtonOnOff(16, EntityRadarBasedGui.Companion.guiSize.div(2).plus(Vec2D(141, 3)), "y", null, 8, null), TargetPosSetGui.AxisOrNone.Y
            )
         )
         `$this$apply`.unaryPlus(
            `$this$applyxxxx`.addAsRadio(
               NCustomGuiButtonOnOff(16, EntityRadarBasedGui.Companion.guiSize.div(2).plus(Vec2D(157, 3)), "z", null, 8, null), TargetPosSetGui.AxisOrNone.Z
            )
         )
         `$this$applyxxxx`.value = TargetPosSetGui.AxisOrNone.None
         this.xyzButtons = `$this$applyx`.addToGroup(`$this$applyxxxx`)
         `$this$apply`.unaryPlus(
            `$this$applyx`.addToGroup(
               NCustomGuiButtonOnOff(12, EntityRadarBasedGui.Companion.guiSize.div(2).plus(Vec2D(173, 3)), "C", TargetPosSetGui$1$1$4(this))
            )
         )
         val `$this$applyxxxxx`: NGuiButton = NGuiButton(19, EntityRadarBasedGui.Companion.guiSize.div(2).plus(Vec2D(167, -110)), "×", null, 8, null)
         `$this$applyxxxxx`.setOnClick(TargetPosSetGui$1$2$1(this))
         `$this$apply`.unaryPlus(`$this$applyxxxxx`)
         `$this$apply`.unaryPlus(ToastContainer(`$this$apply`.size, GuiId.TargetPos))
         this.targetPosIcon.color = 0
         this.getRadarGui().targetColor = 0
         var var47: Vec3D = this.tileCD.terminalPos
         if (var47 == null) {
            var47 = Vec3D(x + 50000, 10000.0, z)
         }

         this.targetPos = var47
         var var48: Vec3D = this.tileCD.terminalPos
         if (var48 == null) {
            var48 = Vec3D(x + 50000, 10000.0, z)
         }

         this.targetPos = var48
      }
   }

   private enum class AxisOrNone {
      None,
      X,
      Y,
      Z;
   }
}
