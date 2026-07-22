package com.gitlab.minecraft_defense_force.asm.gui

import com.gitlab.minecraft_defense_force.asm.gui.newGui.SimpleContainerGuiElement
import com.gitlab.minecraft_defense_force.asm.gui.newGui.buttons.NGuiButton
import com.gitlab.minecraft_defense_force.asm.gui.radarGui.EntityRadarBasedGui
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

public class TargetEntitySetGui(world: World, x: Int, y: Int, z: Int) : EntityRadarBasedGui<TileUYQ21> {
   public final val targetIcon: TargetIconRadarElement
      public final get() {
         return this.targetIcon$delegate.getPropImpl() as TargetIconRadarElement
      }


   private final val addTargetButton: NGuiButton
   private final val closeButton: NGuiButton

   private final val tileCD: TileUYK43_CD
      private final get() {
         val var10000: TileUYK43_CD = this.getTileR() as TileUYQ21.getTileCD()
         if (var10000 == null) {
            Intrinsics.throwNpe()
         }

         return var10000
      }


   private fun onAddTarget() {
      val var10000: ClientRadarEntityData = this.getRadarGui().getClickedTarget()
      if (var10000 == null) {
         Intrinsics.throwNpe()
      }

      this.select(var10000)
      if (!var10000.getStatus().isVisibleFromRadar()) {
         ToastAlert.INSTANCE.addToast(TemplateToasts.ToastTargetIsLost)
      } else {
         PacketHandlerASM.sendPacketServer(AddRequestTargetMessage(
               this.tileCD, var10000.getTrNo()
            ))
      }
   }

   private fun select(target: ClientRadarEntityData) {
      this.tileCD.setTarget(target)
      this.getTargetIcon().setTarget(target)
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

   protected override fun tick() {
      super.tick()
      this.getRadarGui().setStatusMessage("")
      if (this.isPowerOn()) {
         val clickedTarget: ClientRadarEntityData = this.getRadarGui().getClickedTarget()
         if (clickedTarget != null) {
            this.addTargetButton.setTextColour(0)
            this.addTargetButton.setVisible(true)
            if (clickedTarget.getEntityPos().minus(KotlinUtil.getVec(this.tileCD)).getNormPow2()
               > this.minimalTargetLengthPow2()) {
               this.addTargetButton.setEnabled(true)
            } else {
               this.addTargetButton.setEnabled(false)
               this.getRadarGui().setStatusMessage("Target is Close! select more Distant Target")
            }
         } else {
            this.addTargetButton.setVisible(false)
         }
      } else {
         this.addTargetButton.setVisible(false)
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
         this.targetIcon$delegate = this.getRadarGui().radarElementProp(TargetIconRadarElement((ClientRadarEntityData)null))
         val `$this$apply`: SimpleContainerGuiElement = this.getContainerImpl()
         var `$this$applyx`: NGuiButton = NGuiButton(60, EntityRadarBasedGui.Companion.guiSize.div(2).plus(Vec2D(125, -85)), "Add Target", null, 8, null)
         `$this$applyx`.setOnClick(TargetEntitySetGui$1$1$1(this))
         this.addTargetButton = `$this$apply`.unaryPlus(`$this$applyx`)
         `$this$applyx` = NGuiButton(20, EntityRadarBasedGui.Companion.guiSize.div(2).plus(Vec2D(165, -110)), "×", null, 8, null)
         `$this$applyx`.setOnClick(TargetEntitySetGui$1$2$1(this))
         this.closeButton = `$this$apply`.unaryPlus(`$this$applyx`)
         `$this$apply`.unaryPlus(ToastContainer(`$this$apply`.size, GuiId.TargetEntity))
         this.getRadarGui().targetColor = 0
         this.targetIcon.target = this.tileCD.target
      }
   }
}
