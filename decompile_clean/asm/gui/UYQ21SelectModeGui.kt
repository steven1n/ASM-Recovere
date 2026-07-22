package com.gitlab.minecraft_defense_force.asm.gui

import com.gitlab.minecraft_defense_force.asm.gui.newGui.GuiContainerGuiElement
import com.gitlab.minecraft_defense_force.asm.gui.newGui.SimpleContainerGuiElement
import com.gitlab.minecraft_defense_force.asm.gui.newGui.buttons.NCustomGuiButtonPower
import com.gitlab.minecraft_defense_force.asm.gui.newGui.buttons.NGuiButton
import com.gitlab.minecraft_defense_force.asm.gui.toastAlert.ToastContainer
import com.gitlab.minecraft_defense_force.asm.machineI.uyq21.TileUYQ21
import com.gitlab.minecraft_defense_force.asm.machineI.uyq21.UYQ21Mode
import com.gitlab.minecraft_defense_force.asm.network.PacketHandlerASM
import com.gitlab.minecraft_defense_force.asm.network.tileSync.PowerMessage
import com.gitlab.minecraft_defense_force.asm.network.tileSync.RequestUYQ21ModeChangeMessage
import com.gitlab.minecraft_defense_force.asm.toolStruct.KotlinUtil
import com.gitlab.minecraft_defense_force.asm.vector.Vec2D
import kotlin.jvm.internal.Intrinsics
import net.minecraft.client.entity.EntityClientPlayerMP
import net.minecraft.client.multiplayer.WorldClient
import net.minecraft.entity.player.EntityPlayer
import net.minecraft.world.World

public class UYQ21SelectModeGui(player: EntityPlayer, theWorld: World, tileF: TileUYQ21) : GuiContainerGuiElement {
   public final val guiSize: Vec2D
   protected open val containerImpl: SimpleContainerGuiElement
   private final val powerButton: NGuiButton
   private final val gunModeButton: NGuiButton
   private final val missileModeButton: NGuiButton
   private final val weaponSystemButton: NCustomGuiButtonPower
   private final val theWorld: World
   private final val tileF: TileUYQ21

   private fun onPowerButton() {
      PacketHandlerASM.sendPacketServer(PowerMessage(this.tileF, true))
   }

   private fun onModeChange(mode: UYQ21Mode) {
      PacketHandlerASM.sendPacketServer(RequestUYQ21ModeChangeMessage(this.tileF, mode))
   }

   private fun onOpenGui(gui: GuiId) {
      val var10000: EntityClientPlayerMP = this.field_146297_k.field_71439_g
      KotlinUtil.openGui(var10000 as EntityPlayer, gui, this.theWorld, this.tileF.field_145851_c, this.tileF.field_145848_d, this.tileF.field_145849_e)
   }

   protected override fun tick() {
      super.tick()
      this.powerButton.setVisible(!this.tileF.getPower())
      this.weaponSystemButton.setVisible(this.tileF.getPower())
      if (this.tileF.getMode()
         != null) {
         val var10000: EntityClientPlayerMP = this.field_146297_k.field_71439_g
         val var1: EntityPlayer = var10000 as EntityPlayer
         val var10001: GuiId = GuiId.UYQ21EntryGui
         val var10002: WorldClient = this.field_146297_k.field_71441_e
         KotlinUtil.openGui(var1, var10001, var10002 as World, this.tileF.field_145851_c, this.tileF.field_145848_d, this.tileF.field_145849_e)
      }
   }

   init {
      Intrinsics.checkParameterIsNotNull(player, "player")
      Intrinsics.checkParameterIsNotNull(theWorld, "theWorld")
      Intrinsics.checkParameterIsNotNull(tileF, "tileF")
      super(ContainerLaunchingItem(player, theWorld, tileF.tileCD))
      this.theWorld = theWorld
      this.tileF = tileF
      this.guiSize = Vec2D(400, 216)
      this.containerImpl = SimpleContainerGuiElement(this.guiSize)
      val `$this$apply`: SimpleContainerGuiElement = this.containerImpl
      `$this$apply`.setBackGroundColor(0)
      var `$this$applyx`: NGuiButton = NGuiButton(40, Vec2D(170, 106), "Power On", null, 8, null)
      `$this$applyx`.setOnClick(UYQ21SelectModeGui$1$1$1(this))
      this.powerButton = `$this$apply`.unaryPlus(`$this$applyx`)
      `$this$applyx` = NGuiButton(80, Vec2D(150, 131), "Gun Mode", null, 8, null)
      `$this$applyx`.setOnClick(UYQ21SelectModeGui$$special$$inlined$apply$lambda$4(this))
      this.gunModeButton = `$this$apply`.unaryPlus(`$this$applyx`)
      `$this$applyx` = NGuiButton(80, Vec2D(150, 156), "Missile Mode", null, 8, null)
      `$this$applyx`.setOnClick(UYQ21SelectModeGui$$special$$inlined$apply$lambda$5(this))
      this.missileModeButton = `$this$apply`.unaryPlus(`$this$applyx`)
      val `$this$applyxx`: NCustomGuiButtonPower = NCustomGuiButtonPower(Vec2D(78, 18), Vec2D(90, 9), "Weapon System", null, 8, null)
      `$this$applyxx`.setOnClick(UYQ21SelectModeGui$$special$$inlined$apply$lambda$6(this))
      this.weaponSystemButton = `$this$apply`.unaryPlus(`$this$applyxx`)
      `$this$apply`.unaryPlus(ToastContainer(`$this$apply`.size, GuiId.UYQ21EntryGui))
   }
}
