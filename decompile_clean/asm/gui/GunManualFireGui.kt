package com.gitlab.minecraft_defense_force.asm.gui

import com.gitlab.minecraft_defense_force.asm.CommonVars
import com.gitlab.minecraft_defense_force.asm.gui.newGui.GuiElementGroup
import com.gitlab.minecraft_defense_force.asm.gui.newGui.ProgressBar
import com.gitlab.minecraft_defense_force.asm.gui.newGui.SimpleContainerGuiElement
import com.gitlab.minecraft_defense_force.asm.gui.newGui.TextGuiElement
import com.gitlab.minecraft_defense_force.asm.gui.newGui.buttons.NCustomGuiButtonFire
import com.gitlab.minecraft_defense_force.asm.gui.newGui.buttons.NCustomGuiButtonOnOff
import com.gitlab.minecraft_defense_force.asm.gui.newGui.buttons.NGuiButton
import com.gitlab.minecraft_defense_force.asm.gui.radarGui.EntityRadarBasedGui
import com.gitlab.minecraft_defense_force.asm.gui.toastAlert.ToastContainer
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.LIContainer
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.TileUYK43_CD
import com.gitlab.minecraft_defense_force.asm.machineI.uyq21.TileUYQ21
import com.gitlab.minecraft_defense_force.asm.network.PacketHandlerASM
import com.gitlab.minecraft_defense_force.asm.network.gunLi.GunManualFireLaunchMessage
import com.gitlab.minecraft_defense_force.asm.network.gunLi.GunManualFirePermissionMessage
import com.gitlab.minecraft_defense_force.asm.toolStruct.GunLIId
import com.gitlab.minecraft_defense_force.asm.toolStruct.GunLaunchingItem
import com.gitlab.minecraft_defense_force.asm.toolStruct.KotlinUtil
import com.gitlab.minecraft_defense_force.asm.vector.Vec2D
import com.gitlab.minecraft_defense_force.asm.weapon.TileNavalGun
import kotlin.jvm.internal.Intrinsics
import net.minecraft.client.entity.EntityClientPlayerMP
import net.minecraft.client.multiplayer.WorldClient
import net.minecraft.entity.player.EntityPlayer
import net.minecraft.tileentity.TileEntity
import net.minecraft.world.World

public class GunManualFireGui(world: World, x: Int, y: Int, z: Int) : EntityRadarBasedGui<TileUYQ21> {
   private final val launchigItem: GunLaunchingItem?
   private final val buttonFire: NCustomGuiButtonFire
   private final val noBullet: TextGuiElement
   private final val closeButton: NGuiButton

   private final val tileCD: TileUYK43_CD
      private final get() {
         val var10000: TileUYK43_CD = this.getTileR() as TileUYQ21.getTileCD()
         if (var10000 == null) {
            Intrinsics.throwNpe()
         }

         return var10000
      }


   private final val gun: TileNavalGun?
      private final get() {
         return if (this.launchigItem != null)
            this.launchigItem.gun(this.tileCD)
            else
            null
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

   private fun progressBarRadio(): Double {
      val var10000: TileNavalGun = this.gun
      return if (var10000 != null)
         (double)var10000.getFireTime()
            / var10000.getDefaultCoolingTime()
         else
         1.0
      }

   private fun onFire() {
      val var10000: GunLIId = CommonVars.INSTANCE.getGunManualFirePermission()
      if (var10000 != null) {
         PacketHandlerASM.sendPacketServer(GunManualFireLaunchMessage.Companion.launching-MiNWmYc(this.tileCD, var10000.unbox-impl()))
      }
   }

   private fun onUnFire() {
      val var10000: GunLIId = CommonVars.INSTANCE.getGunManualFirePermission()
      if (var10000 != null) {
         PacketHandlerASM.sendPacketServer(GunManualFireLaunchMessage.Companion.ready-MiNWmYc(this.tileCD, var10000.unbox-impl()))
      }
   }

   protected override fun tick() {
      super.tick()
      this.getToggleLost().setVisible(false)
      val var10000: NCustomGuiButtonFire = this.buttonFire
      var var10001: TileNavalGun = this.gun
      var10000.setEnabled((if (var10001 != null) var10001.getBulletStack() else 0) > 0)
      val var1: TextGuiElement = this.noBullet
      var10001 = this.gun
      var1.setVisible((if (var10001 != null) var10001.getBulletStack() else 0) == 0)
   }

   override fun func_146281_b() {
      super.func_146281_b()
      val var10000: GunLIId = CommonVars.INSTANCE.getGunManualFirePermission()
      if (var10000 != null) {
         PacketHandlerASM.sendPacketServer(GunManualFirePermissionMessage(
               this.getTileR() as TileUYQ21,
               var10000.unbox-impl(),
               Boolean.valueOf(false),
               null
            ))
      }
   }

   init {
      Intrinsics.checkParameterIsNotNull(world, "world")
      val var10001: TileEntity = world.func_147438_o(x, y, z)
      if (var10001 == null) {
         throw TypeCastException("null cannot be cast to non-null type com.gitlab.minecraft_defense_force.asm.machineI.uyq21.TileUYQ21")
      } else {
         super(var10001 as TileUYQ21, x, z, ContainerRadar())
         val var46: LIContainer = this.tileCD.gunLI.container
         val var10002: GunLIId = CommonVars.INSTANCE.gunManualFirePermission
         if (var10002 == null) {
            Intrinsics.throwNpe()
         }

         this.launchigItem = LIContainer.getLaunchingItemByItemId$default(var46, var10002, false, 2, null) as GunLaunchingItem
         val `$this$apply`: SimpleContainerGuiElement = this.getContainerImpl()
         val `$this$applyx`: GuiElementGroup = this.getGuiButtons()
         val `$this$applyxx`: NCustomGuiButtonFire = NCustomGuiButtonFire(Vec2D(47, 24), Vec2D(322, 65), "fire!", null, 8, null)
         `$this$applyxx`.setOnClick(GunManualFireGui$1$1$1$1(this))
         `$this$applyxx`.setOnUnClick(GunManualFireGui$1$1$1$2(this))
         this.buttonFire = `$this$apply`.unaryPlus(`$this$applyx`.addToGroup(`$this$applyxx`))
         `$this$apply`.unaryPlus(`$this$applyx`.addToGroup(TextGuiElement("CoolTime", 0, Vec2D(322, 45), null, 8, null)))
         val `$this$applyxxx`: ProgressBar = ProgressBar(Vec2D(40, 7), GunManualFireGui$1$1$2(this), false)
         `$this$applyxxx`.setOffset(Vec2D(322, 54))
         `$this$applyxxx`.zeroFillColor = 65280
         `$this$applyxxx`.progressBarColor = 16711680
         `$this$applyxxx`.borderColor = 0
         `$this$apply`.unaryPlus(`$this$applyx`.addToGroup(`$this$applyxxx`))
         this.noBullet = `$this$apply`.unaryPlus(`$this$applyx`.addToGroup(TextGuiElement("Gun doesn't have bullet", 16711680, Vec2D(297, 95), null, 8, null)))
         val `$this$applyxxxx`: NGuiButton = NGuiButton(19, EntityRadarBasedGui.Companion.guiSize.div(2).plus(Vec2D(167, -110)), "×", null, 8, null)
         `$this$applyxxxx`.setOnClick(GunManualFireGui$1$2$1(this))
         this.closeButton = `$this$apply`.unaryPlus(`$this$applyxxxx`)
         `$this$apply`.unaryPlus(ToastContainer(EntityRadarBasedGui.Companion.guiSize, GuiId.GunManualFire))
      }
   }
}
