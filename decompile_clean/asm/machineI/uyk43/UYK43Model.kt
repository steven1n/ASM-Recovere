package com.gitlab.minecraft_defense_force.asm.machineI.uyk43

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
public class UYK43Model : DirectionModelParallelLoad<TileUYK43> {
   private final lateinit var texture: ResourceLocation
   private final lateinit var model: MetasequoiaObject

   @Synchronized
   protected override fun loadModels() {
      if (!this.flagLoadedModel) {
         this.model = MetasequoiaObject(ResourceLocation("aegissystemmod", "models/uyk_43.mqo"))
         this.texture = ResourceLocation("aegissystemmod", "textures/models/uyk4443.png")
         this.flagLoadedModel = true
      }
   }

   protected open fun render(tile: TileUYK43) {
      val var10000: FMLClientHandler = FMLClientHandler.instance()
      var10000.getClient().field_71446_o.func_110577_a(this.texture)
      this.model.renderOnly(arrayOf("obj1"))
var var4: Boolean
      when (UYK43Model$WhenMappings.$EnumSwitchMapping$0[tile.getMode().ordinal()]) {
         1 -> var4 = false
         2 -> var4 = tile is TileUYK43_SPY1D
               && tile as TileUYK43_SPY1D.getPower()
            else -> var4 = true
      }

      if (var4) {
         GL11.glMaterial(1032, 5632, BuffersKt.toFloatBuffer(floatArrayOf(0.5F, 0.5F, 0.5F, 1.0F)))
         this.model.renderPart(200, "obj2")
         GL11.glMaterial(1032, 5632, BuffersKt.toFloatBuffer(floatArrayOf(0.0F, 0.0F, 0.0F, 1.0F)))
      } else {
         this.model.renderPart("obj2")
      }
   }
}
