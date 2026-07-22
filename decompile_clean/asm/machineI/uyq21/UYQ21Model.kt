package com.gitlab.minecraft_defense_force.asm.machineI.uyq21

import com.gitlab.minecraft_defense_force.asm.modelLoader.DirectionModelParallelLoad
import com.gitlab.minecraft_defense_force.asm.modelLoader.MetasequoiaObject
import com.gitlab.minecraft_defense_force.asm.toolStruct.BuffersKt
import cpw.mods.fml.client.FMLClientHandler
import cpw.mods.fml.relauncher.Side
import cpw.mods.fml.relauncher.SideOnly
import kotlin.jvm.internal.Intrinsics
import net.minecraft.client.renderer.texture.TextureManager
import net.minecraft.util.ResourceLocation
import org.lwjgl.opengl.GL11

@SideOnly(Side.CLIENT)
public class UYQ21Model : DirectionModelParallelLoad<TileUYQ21> {
   private final lateinit var tON: ResourceLocation
   private final lateinit var tOFF: ResourceLocation
   private final lateinit var control: MetasequoiaObject

   @Synchronized
   protected override fun loadModels() {
      if (!this.flagLoadedModel) {
         this.control = MetasequoiaObject(ResourceLocation("aegissystemmod", "models/uyq_21.mqo"))
         this.tON = ResourceLocation("aegissystemmod", "textures/models/uyq_21_on.png")
         this.tOFF = ResourceLocation("aegissystemmod", "textures/models/uyq_21_off.png")
         this.flagLoadedModel = true
      }
   }

   protected open fun render(tile: TileUYQ21) {
      if (tile.getPower()) {
         val var10000: FMLClientHandler = FMLClientHandler.instance()
         var10000.getClient().field_71446_o.func_110577_a(this.tON)
      } else {
         val var3: FMLClientHandler = FMLClientHandler.instance()
         var3.getClient().field_71446_o.func_110577_a(this.tOFF)
      }

      this.control.renderOnly(arrayOf("obj1", "obj2"))
      GL11.glMaterial(1032, 5632, BuffersKt.toFloatBuffer(floatArrayOf(0.0F, 0.6F, 0.9F, 1.0F)))
      this.control.renderPart(200, "obj3")
      GL11.glMaterial(1032, 5632, BuffersKt.toFloatBuffer(floatArrayOf(0.0F, 0.0F, 0.0F, 1.0F)))
   }
}
