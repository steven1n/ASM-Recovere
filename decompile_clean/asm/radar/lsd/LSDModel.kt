package com.gitlab.minecraft_defense_force.asm.radar.lsd

import com.gitlab.minecraft_defense_force.asm.modelLoader.DirectionModelParallelLoad
import com.gitlab.minecraft_defense_force.asm.modelLoader.MetasequoiaObject
import cpw.mods.fml.client.FMLClientHandler
import cpw.mods.fml.relauncher.Side
import cpw.mods.fml.relauncher.SideOnly
import kotlin.jvm.internal.Intrinsics
import net.minecraft.client.renderer.texture.TextureManager
import net.minecraft.util.ResourceLocation

@SideOnly(Side.CLIENT)
public class LSDModel : DirectionModelParallelLoad<TileLSD> {
   private final lateinit var resON: ResourceLocation
   private final lateinit var resOFF: ResourceLocation
   private final lateinit var RadarGui: MetasequoiaObject

   public override fun loadModels() {
      if (!this.flagLoadedModel) {
         this.RadarGui = MetasequoiaObject(ResourceLocation("aegissystemmod", "models/lsd.mqo"))
         this.resON = ResourceLocation("aegissystemmod", "textures/models/lsd.png")
         this.resOFF = ResourceLocation("aegissystemmod", "textures/models/lsd_off.png")
         this.flagLoadedModel = true
      }
   }

   protected open fun render(tile: TileLSD) {
      if (tile.getPower()) {
         val var10000: FMLClientHandler = FMLClientHandler.instance()
         var10000.getClient().field_71446_o.func_110577_a(this.resON)
         this.RadarGui.renderOnly(arrayOf("obj1"))
         this.RadarGui.renderPart(200, "obj2")
      } else {
         val var4: FMLClientHandler = FMLClientHandler.instance()
         var4.getClient().field_71446_o.func_110577_a(this.resOFF)
         this.RadarGui.renderAll()
      }
   }
}
