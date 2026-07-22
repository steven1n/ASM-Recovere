package com.gitlab.minecraft_defense_force.asm.gui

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
import com.gitlab.minecraft_defense_force.asm.gui.toastAlert.ToastContainer
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.TileUYK43_CD
import com.gitlab.minecraft_defense_force.asm.machineI.uyq21.TileUYQ21
import com.gitlab.minecraft_defense_force.asm.network.PacketHandlerASM
import com.gitlab.minecraft_defense_force.asm.network.li.WaypointUpdateMessage
import com.gitlab.minecraft_defense_force.asm.radarEntity.client.ClientRadarEntityData
import com.gitlab.minecraft_defense_force.asm.toolStruct.KotlinUtil
import com.gitlab.minecraft_defense_force.asm.toolStruct.MissileId
import com.gitlab.minecraft_defense_force.asm.toolStruct.MissileLaunchingItem
import com.gitlab.minecraft_defense_force.asm.toolStruct.MissileLaunchingItemTcTM
import com.gitlab.minecraft_defense_force.asm.vector.Vec2D
import com.gitlab.minecraft_defense_force.asm.vector.Vec3D
import kotlin.jvm.internal.Intrinsics
import net.minecraft.client.entity.EntityClientPlayerMP
import net.minecraft.client.multiplayer.WorldClient
import net.minecraft.entity.player.EntityPlayer
import net.minecraft.tileentity.TileEntity
import net.minecraft.world.World

public class WaypointsSetGui(world: World, x: Int, y: Int, z: Int) : EntityRadarBasedGui<TileUYQ21> {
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


   private final val backButton: NGuiButton
   private final val keyboard: NumericKeypadGuiElement
   private final val xyzButtons: RadioButtonController<com.gitlab.minecraft_defense_force.asm.gui.WaypointsSetGui.AxisOrNone>

   private final var targetPos: Vec3D
      private final set(value) {
         this.targetPos = value
         this.targetPosIcon.setPosition(value)
      }


   private final val activeLI: MissileLaunchingItemTcTM
      private final get() {
         var var10000: MissileLaunchingItemTcTM = this.tileCD.getActiveLaunchingItem()
         if (var10000 !is MissileLaunchingItemTcTM) {
            var10000 = null
         }

         var10000 = var10000
         if (var10000 != null) {
            return var10000
         } else {
            throw IllegalStateException(
               StringBuilder().append("activeLaunchingItem is not LaunchingItemTcTM: ").append(MissileId.toString-impl(this.tileCD.getActiveLiMissileId())).toString()
            ) as java.lang.Throwable
         }
      }


   private final val waypoints: MutableList<Vec3D>
      private final get() {
         return this.activeLI.getWaypoints()
      }


   private final val tileCD: TileUYK43_CD
      private final get() {
         val var10000: TileUYK43_CD = this.getTileR() as TileUYQ21.getTileCD()
         if (var10000 == null) {
            Intrinsics.throwNpe()
         }

         return var10000
      }


   private fun onBack() {
      PacketHandlerASM.sendPacketServer(WaypointUpdateMessage.Companion.delete-mqwmfTY(this.tileCD, this.activeLI.getMissileId()))
   }

   private fun onNext() {
      this.select()
      PacketHandlerASM.sendPacketServer(WaypointUpdateMessage.Companion.add-UHoltCQ(this.tileCD, this.activeLI.getMissileId(), this.targetPos))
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

   private fun onXYZChanged(axisOrNone: com.gitlab.minecraft_defense_force.asm.gui.WaypointsSetGui.AxisOrNone) {
      when (WaypointsSetGui$WhenMappings.$EnumSwitchMapping$0[axisOrNone.ordinal()]) {
         1 -> {}
         2 -> this.keyboard.setValue((int)this.targetPos.x)
         3 -> this.keyboard.setValue((int)this.targetPos.y)
         4 -> this.keyboard.setValue((int)this.targetPos.z)
         else -> {}
      }

      this.keyboard.setResetOnInput(true)
   }

   private fun onCButton() {
      this.xyzButtons.setValue(WaypointsSetGui.AxisOrNone.None)
   }

   private fun select() {
      this.tileCD.setTerminalPos(this.targetPos)
      this.tileCD.setTarget(null as ClientRadarEntityData)
   }

   protected override fun tick() {
      super.tick()
this.getGuiButtons().setVisible(this.isPowerOn())
this.xyzButtons.setVisible(this.isPowerOn())
this.getRadarGui().setRadarEnabled(true)
this.getRadarGui().setStatusMessage("")
this.backButton.setVisible(this.isPowerOn()
      && !this.waypoints.isEmpty())
      when (WaypointsSetGui$WhenMappings.$EnumSwitchMapping$1[this.xyzButtons.getValue() as WaypointsSetGui.AxisOrNone.ordinal()]) {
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
         val var5: ClientRadarEntityData = this.getRadarGui().getMouseTarget()
         if (var5 == null) {
            Intrinsics.throwNpe()
         }

         this.targetPos = var5.getEntityPos()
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
         var `$this$applyxx`: NGuiButton = NGuiButton(20, EntityRadarBasedGui.Companion.guiSize.div(2).plus(Vec2D(125, -110)), "Back", null, 8, null)
         `$this$applyxx`.setOnClick(WaypointsSetGui$1$1$1$1(this))
         this.backButton = `$this$apply`.unaryPlus(`$this$applyx`.addToGroup(`$this$applyxx`))
         `$this$applyxx` = NGuiButton(20, EntityRadarBasedGui.Companion.guiSize.div(2).plus(Vec2D(145, -110)), "Next", null, 8, null)
         `$this$applyxx`.setOnClick(WaypointsSetGui$1$1$2$1(this))
         `$this$apply`.unaryPlus(`$this$applyx`.addToGroup(`$this$applyxx`))
         val `$this$applyxxx`: NumericKeypadGuiElement = NumericKeypadGuiElement(null, true)
         `$this$applyxxx`.setOffset(EntityRadarBasedGui.Companion.guiSize.div(2).plus(Vec2D(125, -80)))
         this.keyboard = `$this$apply`.unaryPlus(`$this$applyx`.addToGroup(`$this$applyxxx`))
         val `$this$applyxxxx`: RadioButtonController = RadioButtonController(WaypointsSetGui.AxisOrNone.None, false, false, 6, null)
         `$this$applyxxxx`.onChanged.subscribe(WaypointsSetGui$1$1$4$1(this))
         `$this$apply`.unaryPlus(
            `$this$applyxxxx`.addAsRadio(
               NCustomGuiButtonOnOff(16, EntityRadarBasedGui.Companion.guiSize.div(2).plus(Vec2D(125, 3)), "x", null, 8, null), WaypointsSetGui.AxisOrNone.X
            )
         )
         `$this$apply`.unaryPlus(
            `$this$applyxxxx`.addAsRadio(
               NCustomGuiButtonOnOff(16, EntityRadarBasedGui.Companion.guiSize.div(2).plus(Vec2D(141, 3)), "y", null, 8, null), WaypointsSetGui.AxisOrNone.Y
            )
         )
         `$this$apply`.unaryPlus(
            `$this$applyxxxx`.addAsRadio(
               NCustomGuiButtonOnOff(16, EntityRadarBasedGui.Companion.guiSize.div(2).plus(Vec2D(157, 3)), "z", null, 8, null), WaypointsSetGui.AxisOrNone.Z
            )
         )
         `$this$applyxxxx`.value = WaypointsSetGui.AxisOrNone.None
         this.xyzButtons = `$this$applyx`.addToGroup(`$this$applyxxxx`)
         `$this$apply`.unaryPlus(
            `$this$applyx`.addToGroup(
               NCustomGuiButtonOnOff(12, EntityRadarBasedGui.Companion.guiSize.div(2).plus(Vec2D(173, 3)), "C", WaypointsSetGui$1$1$5(this))
            )
         )
         val `$this$applyxxxxx`: NGuiButton = NGuiButton(19, EntityRadarBasedGui.Companion.guiSize.div(2).plus(Vec2D(167, -110)), "×", null, 8, null)
         `$this$applyxxxxx`.setOnClick(WaypointsSetGui$1$2$1(this))
         `$this$apply`.unaryPlus(`$this$applyxxxxx`)
         `$this$apply`.unaryPlus(ToastContainer(`$this$apply`.size, GuiId.WaypointSet))
         var var56: Vec3D = this.tileCD.terminalPos
         if (var56 == null) {
            var56 = Vec3D(x + 50000, 10000.0, z)
         }

         this.targetPos = var56
         var var57: Vec3D = this.tileCD.terminalPos
         if (var57 == null) {
            var57 = Vec3D(x + 50000, 10000.0, z)
         }

         this.targetPos = var57
      }
   }

   private enum class AxisOrNone {
      None,
      X,
      Y,
      Z;
   }
}
