package com.gitlab.minecraft_defense_force.asm

import com.gitlab.minecraft_defense_force.asm.machineI.anuyh3.ANUYH3Renderer
import com.gitlab.minecraft_defense_force.asm.machineI.anuyh3.TileANUYH3
import com.gitlab.minecraft_defense_force.asm.machineI.cicClearBoard.ClearBoardRenderer
import com.gitlab.minecraft_defense_force.asm.machineI.cicClearBoard.TileClearBoard
import com.gitlab.minecraft_defense_force.asm.machineI.electric.ElectricRenderer
import com.gitlab.minecraft_defense_force.asm.machineI.electric.TileElectric
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.TileUYK43
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.TileUYK43_SPY1D
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.UYK43Renderer
import com.gitlab.minecraft_defense_force.asm.machineI.uyk44.TileUYK44
import com.gitlab.minecraft_defense_force.asm.machineI.uyk44.UYK44Renderer
import com.gitlab.minecraft_defense_force.asm.machineI.uyq21.TileUYQ21
import com.gitlab.minecraft_defense_force.asm.machineI.uyq21.UYQ21Renderer
import com.gitlab.minecraft_defense_force.asm.machineO.bmdL.BMDLRenderer
import com.gitlab.minecraft_defense_force.asm.machineO.bmdL.TileBMDL
import com.gitlab.minecraft_defense_force.asm.machineO.bmdRUHF.BMDRRenderer
import com.gitlab.minecraft_defense_force.asm.machineO.bmdRUHF.TileBMDR
import com.gitlab.minecraft_defense_force.asm.machineO.fcS2.FCS2Renderer
import com.gitlab.minecraft_defense_force.asm.machineO.fcS2.TileFCS2
import com.gitlab.minecraft_defense_force.asm.machineO.fcS2_31.FCS2_31Renderer
import com.gitlab.minecraft_defense_force.asm.machineO.fcS2_31.TileFCS2_31
import com.gitlab.minecraft_defense_force.asm.machineO.nolQ2.NOLQ2Renderer
import com.gitlab.minecraft_defense_force.asm.machineO.nolQ2.TileNOLQ2
import com.gitlab.minecraft_defense_force.asm.machineO.nora1.NORARenderer
import com.gitlab.minecraft_defense_force.asm.machineO.nora1.TileNORA
import com.gitlab.minecraft_defense_force.asm.machineO.norq1.NORQ1Renderer
import com.gitlab.minecraft_defense_force.asm.machineO.norq1.TileNORQ1
import com.gitlab.minecraft_defense_force.asm.machineO.orq1.ORQ1Renderer
import com.gitlab.minecraft_defense_force.asm.machineO.orq1.TileORQ1
import com.gitlab.minecraft_defense_force.asm.machineO.spg62.SPG62Renderer
import com.gitlab.minecraft_defense_force.asm.machineO.spg62.TileSPG62
import com.gitlab.minecraft_defense_force.asm.machineO.spq_9.SPQ9Renderer
import com.gitlab.minecraft_defense_force.asm.machineO.spq_9.TileSPQ9
import com.gitlab.minecraft_defense_force.asm.machineO.strAntena.STRRenderer
import com.gitlab.minecraft_defense_force.asm.machineO.strAntena.TileSTR
import com.gitlab.minecraft_defense_force.asm.machineO.tacan.TACANRenderer
import com.gitlab.minecraft_defense_force.asm.machineO.tacan.TileTACAN
import com.gitlab.minecraft_defense_force.asm.machineO.usc42.TileUSC42
import com.gitlab.minecraft_defense_force.asm.machineO.usc42.USC42Renderer
import com.gitlab.minecraft_defense_force.asm.missile.client.renderer.RenderSM2
import com.gitlab.minecraft_defense_force.asm.missile.client.renderer.RenderSRBOC
import com.gitlab.minecraft_defense_force.asm.missile.client.renderer.RenderTcTM
import com.gitlab.minecraft_defense_force.asm.missile.entity.EntityMissile
import com.gitlab.minecraft_defense_force.asm.missile.entity.EntitySRBOC
import com.gitlab.minecraft_defense_force.asm.missile.entity.EntityTcTM
import com.gitlab.minecraft_defense_force.asm.modelLoader.CustomModelLoader
import com.gitlab.minecraft_defense_force.asm.radar.lsd.LSDRenderer
import com.gitlab.minecraft_defense_force.asm.radar.lsd.TileLSD
import com.gitlab.minecraft_defense_force.asm.radar.ops20.OPS20Renderer
import com.gitlab.minecraft_defense_force.asm.radar.ops20.TileOPS20
import com.gitlab.minecraft_defense_force.asm.radar.ops24b.OPS24BRenderer
import com.gitlab.minecraft_defense_force.asm.radar.ops24b.TileOPS24B
import com.gitlab.minecraft_defense_force.asm.radar.ops28.OPS28Renderer
import com.gitlab.minecraft_defense_force.asm.radar.ops28.TileOPS28
import com.gitlab.minecraft_defense_force.asm.radar.sps49.SPS49Renderer
import com.gitlab.minecraft_defense_force.asm.radar.sps49.TileSPS49
import com.gitlab.minecraft_defense_force.asm.radar.spy1d_V5.SPY1DV5Renderer
import com.gitlab.minecraft_defense_force.asm.radar.spy1d_V5.TileSPY1DV5
import com.gitlab.minecraft_defense_force.asm.radar.spy1d_V6.SPY1DV6Renderer
import com.gitlab.minecraft_defense_force.asm.radar.spy1d_V6.TileSPY1DV6
import com.gitlab.minecraft_defense_force.asm.toolStruct.IParallelModelLoad
import com.gitlab.minecraft_defense_force.asm.weapon.ciwsBlock1B.CIWSBlock1BRenderer
import com.gitlab.minecraft_defense_force.asm.weapon.ciwsBlock1B.TileCIWSBlock1B
import com.gitlab.minecraft_defense_force.asm.weapon.ciwsBlock1B.bulletCIWS.EntityBulletCIWS
import com.gitlab.minecraft_defense_force.asm.weapon.ciwsBlock1B.bulletCIWS.RenderBulletCIWS
import com.gitlab.minecraft_defense_force.asm.weapon.mk137CHLauncher.CHLauncherRenderer
import com.gitlab.minecraft_defense_force.asm.weapon.mk137CHLauncher.TileCHLauncher
import com.gitlab.minecraft_defense_force.asm.weapon.mk141HMLauncher.HMLauncherRenderer
import com.gitlab.minecraft_defense_force.asm.weapon.mk141HMLauncher.TileHMLauncher
import com.gitlab.minecraft_defense_force.asm.weapon.mk455inchGun.bullet5inch.EntityBullet5inch
import com.gitlab.minecraft_defense_force.asm.weapon.mk455inchGun.bullet5inch.RenderBullet5inch
import com.gitlab.minecraft_defense_force.asm.weapon.mk455inchGun.cartridge5inch.EntityCartridge5inch
import com.gitlab.minecraft_defense_force.asm.weapon.mk455inchGun.cartridge5inch.RenderCartridge5inch
import com.gitlab.minecraft_defense_force.asm.weapon.mk455inchGun.mod2.Mk455inchGunMod2Renderer
import com.gitlab.minecraft_defense_force.asm.weapon.mk455inchGun.mod2.TileMk455inchGunMod2
import com.gitlab.minecraft_defense_force.asm.weapon.mk455inchGun.mod4.Mk455inchGunMod4Renderer
import com.gitlab.minecraft_defense_force.asm.weapon.mk455inchGun.mod4.TileMk455inchGunMod4
import com.gitlab.minecraft_defense_force.asm.weapon.otoM127mm.OtoM127mmRenderer
import com.gitlab.minecraft_defense_force.asm.weapon.otoM127mm.TileOtoM127mm
import com.gitlab.minecraft_defense_force.asm.weapon.otoM127mm.bullet127.EntityBullet127mm
import com.gitlab.minecraft_defense_force.asm.weapon.otoM127mm.bullet127.RenderBullet127mm
import com.gitlab.minecraft_defense_force.asm.weapon.otoM127mm.cartridge127.EntityCartridge127mm
import com.gitlab.minecraft_defense_force.asm.weapon.otoM127mm.cartridge127.RenderCartridge127mm
import com.gitlab.minecraft_defense_force.asm.weapon.vls.mk158.Mk158VLSRenderer
import com.gitlab.minecraft_defense_force.asm.weapon.vls.mk158.TileMk158VLS
import com.gitlab.minecraft_defense_force.asm.weapon.vls.mk159.Mk159VLSRenderer
import com.gitlab.minecraft_defense_force.asm.weapon.vls.mk159.TileMk159VLS
import cpw.mods.fml.client.FMLClientHandler
import cpw.mods.fml.client.registry.ClientRegistry
import cpw.mods.fml.client.registry.RenderingRegistry
import java.util.ArrayList
import kotlin.jvm.internal.Intrinsics
import net.minecraft.client.Minecraft
import net.minecraft.client.gui.GuiIngame
import net.minecraft.client.gui.GuiNewChat
import net.minecraft.client.multiplayer.WorldClient
import net.minecraft.client.renderer.entity.Render
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer
import net.minecraft.entity.Entity
import net.minecraft.entity.player.EntityPlayer
import net.minecraft.tileentity.TileEntity
import net.minecraft.util.ChatComponentText
import net.minecraft.util.IChatComponent
import net.minecraft.world.World

public class ASMClientProxy : ASMProxy {
   private final var mc: Minecraft?
   private final var listparallelLoad: ArrayList<IParallelModelLoad>?

   public open val player: EntityPlayer?
      public open get() {
         val var10000: FMLClientHandler = FMLClientHandler.instance()
         return var10000.getClientPlayerEntity() as EntityPlayer
      }


   public override fun init() {
      super.init()
      this.mc = Minecraft.func_71410_x()
   }

   public override fun initTheWorld() {
      val var10000: FMLClientHandler = FMLClientHandler.instance()
      if (var10000.getWorldClient()
         != null) {
         val var10001: FMLClientHandler = FMLClientHandler.instance()
         val var1: WorldClient = var10001.getWorldClient()
         this.setTheWorld(var1 as World)
      }
   }

   public override fun setReset() {
      this.resetTheWorld()
   }

   public override fun sendChatMessage(st: String) {
      if (this.mc == null) {
         Intrinsics.throwNpe()
      }

      val var10000: GuiIngame = this.mc.field_71456_v
      var10000.func_146158_b().func_146227_a(ChatComponentText(st) as IChatComponent)
   }

   public override fun sendChatMessage(st: String, EP: EntityPlayer) {
      EP.func_146105_b(ChatComponentText(st) as IChatComponent)
   }

   private fun registerTileEntityRendererAndModel(tileEntityClass: Class<out TileEntity>, specialRenderer: TileEntitySpecialRenderer) {
      if (this.listparallelLoad == null) {
         Intrinsics.throwNpe()
      }

      if (specialRenderer == null) {
         throw TypeCastException("null cannot be cast to non-null type com.gitlab.minecraft_defense_force.asm.toolStruct.IParallelModelLoad")
      } else {
         this.listparallelLoad.add(specialRenderer as IParallelModelLoad)
         ClientRegistry.bindTileEntitySpecialRenderer(tileEntityClass, specialRenderer)
      }
   }

   private fun registerEntityRendererAndModel(entityClass: Class<out Entity>, renderer: Render) {
      if (this.listparallelLoad == null) {
         Intrinsics.throwNpe()
      }

      if (renderer == null) {
         throw TypeCastException("null cannot be cast to non-null type com.gitlab.minecraft_defense_force.asm.toolStruct.IParallelModelLoad")
      } else {
         this.listparallelLoad.add(renderer as IParallelModelLoad)
         RenderingRegistry.registerEntityRenderingHandler(entityClass, renderer)
      }
   }

   public override fun registerRenderer() {
      this.listparallelLoad = ArrayList<>()
      this.registerTileEntityRendererAndModel(TileANUYH3::class.java, ANUYH3Renderer())
      this.registerTileEntityRendererAndModel(TileClearBoard::class.java, ClearBoardRenderer())
      this.registerTileEntityRendererAndModel(TileElectric::class.java, ElectricRenderer())
      this.registerTileEntityRendererAndModel(TileUYK43::class.java, UYK43Renderer())
      this.registerTileEntityRendererAndModel(TileUYK43_SPY1D::class.java, UYK43Renderer())
      this.registerTileEntityRendererAndModel(TileUYK44::class.java, UYK44Renderer())
      this.registerTileEntityRendererAndModel(TileUYQ21::class.java, UYQ21Renderer())
      this.registerTileEntityRendererAndModel(TileBMDL::class.java, BMDLRenderer())
      this.registerTileEntityRendererAndModel(TileBMDR::class.java, BMDRRenderer())
      this.registerTileEntityRendererAndModel(TileFCS2::class.java, FCS2Renderer())
      this.registerTileEntityRendererAndModel(TileFCS2_31::class.java, FCS2_31Renderer())
      this.registerTileEntityRendererAndModel(TileNORA::class.java, NORARenderer())
      this.registerTileEntityRendererAndModel(TileNORQ1::class.java, NORQ1Renderer())
      this.registerTileEntityRendererAndModel(TileNOLQ2::class.java, NOLQ2Renderer())
      this.registerTileEntityRendererAndModel(TileORQ1::class.java, ORQ1Renderer())
      this.registerTileEntityRendererAndModel(TileSPG62::class.java, SPG62Renderer())
      this.registerTileEntityRendererAndModel(TileSPQ9::class.java, SPQ9Renderer())
      this.registerTileEntityRendererAndModel(TileSTR::class.java, STRRenderer())
      this.registerTileEntityRendererAndModel(TileTACAN::class.java, TACANRenderer())
      this.registerTileEntityRendererAndModel(TileUSC42::class.java, USC42Renderer())
      this.registerTileEntityRendererAndModel(TileOPS20::class.java, OPS20Renderer())
      this.registerTileEntityRendererAndModel(TileOPS24B::class.java, OPS24BRenderer())
      this.registerTileEntityRendererAndModel(TileOPS28::class.java, OPS28Renderer())
      this.registerTileEntityRendererAndModel(TileSPS49::class.java, SPS49Renderer())
      this.registerTileEntityRendererAndModel(TileLSD::class.java, LSDRenderer())
      this.registerTileEntityRendererAndModel(TileSPY1DV6::class.java, SPY1DV6Renderer())
      this.registerTileEntityRendererAndModel(TileSPY1DV5::class.java, SPY1DV5Renderer())
      this.registerTileEntityRendererAndModel(TileCIWSBlock1B::class.java, CIWSBlock1BRenderer())
      this.registerTileEntityRendererAndModel(TileCHLauncher::class.java, CHLauncherRenderer())
      this.registerTileEntityRendererAndModel(TileHMLauncher::class.java, HMLauncherRenderer())
      this.registerTileEntityRendererAndModel(TileOtoM127mm::class.java, OtoM127mmRenderer())
      this.registerTileEntityRendererAndModel(TileMk455inchGunMod2::class.java, Mk455inchGunMod2Renderer())
      this.registerTileEntityRendererAndModel(TileMk455inchGunMod4::class.java, Mk455inchGunMod4Renderer())
      this.registerTileEntityRendererAndModel(TileMk158VLS::class.java, Mk158VLSRenderer())
      this.registerTileEntityRendererAndModel(TileMk159VLS::class.java, Mk159VLSRenderer())
      this.registerEntityRendererAndModel(EntityMissile::class.java, RenderSM2() as Render)
      this.registerEntityRendererAndModel(EntitySRBOC::class.java, RenderSRBOC() as Render)
      this.registerEntityRendererAndModel(EntityTcTM::class.java, RenderTcTM() as Render)
      this.registerEntityRendererAndModel(EntityBulletCIWS::class.java, RenderBulletCIWS() as Render)
      this.registerEntityRendererAndModel(EntityBullet127mm::class.java, RenderBullet127mm() as Render)
      this.registerEntityRendererAndModel(EntityCartridge127mm::class.java, RenderCartridge127mm() as Render)
      this.registerEntityRendererAndModel(EntityBullet5inch::class.java, RenderBullet5inch() as Render)
      this.registerEntityRendererAndModel(EntityCartridge5inch::class.java, RenderCartridge5inch() as Render)
      if (this.listparallelLoad == null) {
         Intrinsics.throwNpe()
      }

      CustomModelLoader.parallelLoadModels(this.listparallelLoad)
      this.listparallelLoad = null as ArrayList<IParallelModelLoad>
   }

   public override fun setUpdate() {
      TickEventManager.INSTANCE.getServerParts().setUpdate()
      TickEventManager.INSTANCE.getClientParts().setUpdate()
   }
}
