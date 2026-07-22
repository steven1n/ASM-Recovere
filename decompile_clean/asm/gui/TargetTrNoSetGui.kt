package com.gitlab.minecraft_defense_force.asm.gui

import com.gitlab.minecraft_defense_force.asm.ASMProxy
import com.gitlab.minecraft_defense_force.asm.ModAegisSystem
import com.gitlab.minecraft_defense_force.asm.gui.newGui.GuiElementGroup
import com.gitlab.minecraft_defense_force.asm.gui.newGui.SimpleContainerGuiElement
import com.gitlab.minecraft_defense_force.asm.gui.newGui.buttons.NGuiButton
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
import com.gitlab.minecraft_defense_force.asm.radarEntity.RadarEntityStatus
import com.gitlab.minecraft_defense_force.asm.radarEntity.client.ClientEntityRadarAccess
import com.gitlab.minecraft_defense_force.asm.radarEntity.client.ClientRadarEntityData
import com.gitlab.minecraft_defense_force.asm.toolStruct.KotlinUtil
import com.gitlab.minecraft_defense_force.asm.vector.Vec2D
import com.gitlab.minecraft_defense_force.asm.vector.Vec3D
import kotlin.jvm.internal.Intrinsics
import net.minecraft.client.entity.EntityClientPlayerMP
import net.minecraft.client.multiplayer.WorldClient
import net.minecraft.entity.player.EntityPlayer
import net.minecraft.tileentity.TileEntity
import net.minecraft.world.World

public class TargetTrNoSetGui(world: World, x: Int, y: Int, z: Int) : EntityRadarBasedGui<TileUYQ21> {
   private final val targetIcon: TargetIconRadarElement
      private final get() {
         return this.targetIcon$delegate.getPropImpl() as TargetIconRadarElement
      }


   private final val addTargetButton: NGuiButton
   private final val closeButton: NGuiButton
   private final val keyboard: NumericKeypadGuiElement
   private final var currentTrNoEntity: ClientRadarEntityData?

   private final val tileCD: TileUYK43_CD
      private final get() {
         val var10000: TileUYK43_CD = this.getTileR() as TileUYQ21.getTileCD()
         if (var10000 == null) {
            Intrinsics.throwNpe()
         }

         return var10000
      }


   private fun onAddTarget() {
      this.select()
      var var10000: ClientRadarEntityData = this.getRadarGui().getClickedTarget()
      if (var10000 == null) {
         var10000 = this.currentTrNoEntity
         if (this.currentTrNoEntity == null) {
            Intrinsics.throwNpe()
         }
      }

      if (!var10000.getStatus().isVisibleFromRadar()) {
         ToastAlert.INSTANCE.addToast(TemplateToasts.ToastTargetIsLost)
      } else {
         PacketHandlerASM.sendPacketServer(AddRequestTargetMessage(
               this.tileCD, var10000.getTrNo()
            ))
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

   private fun searchTrNo(trNo: Int) {
      this.currentTrNoEntity = ModAegisSystem.Companion.getProxy().getRadarData().getEntityDataFromTrack(trNo)
   }

   private fun select() {
      var var10000: ClientRadarEntityData = this.currentTrNoEntity
      if (this.currentTrNoEntity == null) {
         var10000 = this.getRadarGui().getClickedTarget()
      }

      if (var10000 != null) {
         this.tileCD.setTerminalPos(var10000.getEntityPos())
         this.tileCD.setTarget(var10000)
      }
   }

   protected override fun tick() {
      super.tick()
      this.getRadarGui().setStatusMessage("")
      if (this.getRadarGui().getMouseTarget()
         == null) {
         if (this.currentTrNoEntity != null) {
            this.getEntityInfo().setEntityData(this.currentTrNoEntity)
         } else {
            this.getEntityInfo().setTrNo(this.keyboard.getValue())
         }

         this.targetIcon.setTarget(this.currentTrNoEntity)
      } else {
         this.targetIcon.setTarget(null as ClientRadarEntityData)
      }

      var var10000: ClientRadarEntityData = this.getRadarGui().getClickedTarget()
      if (var10000 == null) {
         var10000 = this.currentTrNoEntity
      }

      if (var10000 != null
         && var10000.getEntityPos().minus(KotlinUtil.getVec(this.tileCD)).getNormPow2()
            < this.minimalTargetLengthPow2()) {
         this.getRadarGui().setStatusMessage("Target is Close! select more Distant Target")
      } else {
         this.getRadarGui().setStatusMessage("")
      }

      this.addTargetButton.setEnabled(this.getRadarGui().getClickedTarget()
               != null
            || this.currentTrNoEntity != null)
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
         this.targetIcon$delegate = this.getRadarGui().radarElementProp(TargetIconRadarElement((ClientRadarEntityData)null))
         val `$this$apply`: SimpleContainerGuiElement = this.getContainerImpl()
         val `$this$applyx`: GuiElementGroup = this.getGuiButtons()
         val `$this$applyxx`: NGuiButton = NGuiButton(40, EntityRadarBasedGui.Companion.guiSize.div(2).plus(Vec2D(125, -110)), "Add", null, 8, null)
         `$this$applyxx`.setOnClick(TargetTrNoSetGui$1$1$1$1(this))
         this.addTargetButton = `$this$apply`.unaryPlus(`$this$applyx`.addToGroup(`$this$applyxx`))
         val `$this$applyxxx`: NumericKeypadGuiElement = NumericKeypadGuiElement(null, false, 2, null)
         `$this$applyxxx`.setOffset(EntityRadarBasedGui.Companion.guiSize.div(2).plus(Vec2D(125, -80)))
         `$this$applyxxx`.onChange.subscribe(TargetTrNoSetGui$1$1$2$1(this))
         this.keyboard = `$this$apply`.unaryPlus(`$this$applyx`.addToGroup(`$this$applyxxx`))
         val `$this$applyxxxx`: NGuiButton = NGuiButton(19, EntityRadarBasedGui.Companion.guiSize.div(2).plus(Vec2D(167, -110)), "×", null, 8, null)
         `$this$applyxxxx`.setOnClick(TargetTrNoSetGui$1$2$1(this))
         this.closeButton = `$this$apply`.unaryPlus(`$this$applyxxxx`)
         `$this$apply`.unaryPlus(ToastContainer(`$this$apply`.size, GuiId.TargetEntity))
         this.targetIcon.color = 0
         this.getRadarGui().targetColor = 0
         this.getRadarGui().showNameTrNo = true
         this.getToggleLost().setOffset(this.getToggleTrNo().getOffset())
      }
   }
}
