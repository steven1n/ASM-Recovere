package com.gitlab.minecraft_defense_force.asm.machineI.cicClearBoard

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
public class ClearBoardModel : DirectionModelParallelLoad<TileClearBoard> {
   private final var tON: ResourceLocation?
   private final lateinit var control: Array<MetasequoiaObject>

   @Synchronized
   protected override fun loadModels() {
      if (!this.flagLoadedModel) {
         this.control = arrayOf(
            MetasequoiaObject(ResourceLocation("aegissystemmod", "models/cic_clearboard_01.mqo")),
            MetasequoiaObject(ResourceLocation("aegissystemmod", "models/cic_clearboard_02.mqo")),
            MetasequoiaObject(ResourceLocation("aegissystemmod", "models/cic_clearboard_03.mqo"))
         )
         this.tON = ResourceLocation("aegissystemmod", "textures/models/uyq_21_on.png")
         this.flagLoadedModel = true
      }
   }

   protected open fun render(tile: TileClearBoard) {
      val t: Int = tile.func_145832_p() shr 2
      val var10000: FMLClientHandler = FMLClientHandler.instance()
      var10000.getClient().field_71446_o.func_110577_a(this.tON)
      this.control[t].renderOnly(arrayOf("obj1"))
      this.control[t].renderPart(160, "obj3")
      GL11.glMaterial(1032, 5632, BuffersKt.toFloatBuffer(floatArrayOf(0.8F, 0.8F, 0.8F, 1.0F)))
      this.control[t].renderPart(200, "obj2")
      GL11.glMaterial(1032, 5632, BuffersKt.toFloatBuffer(floatArrayOf(0.0F, 0.0F, 0.0F, 1.0F)))
   }
}
