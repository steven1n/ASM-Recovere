package com.gitlab.minecraft_defense_force.asm.machineI.electric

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
public class ElectricModel : DirectionModelParallelLoad<TileElectric> {
   private final lateinit var tON: ResourceLocation
   private final lateinit var tOFF: ResourceLocation
   private final lateinit var control: MetasequoiaObject

   @Synchronized
   protected override fun loadModels() {
      if (!this.flagLoadedModel) {
         this.control = MetasequoiaObject(ResourceLocation("aegissystemmod", "models/cic_electric_control.mqo"))
         this.tON = ResourceLocation("aegissystemmod", "textures/models/monitor01_on.png")
         this.tOFF = ResourceLocation("aegissystemmod", "textures/models/monitor01_off.png")
         this.flagLoadedModel = true
      }
   }

   protected open fun render(tile: TileElectric) {
      if (tile.getTileUYK43CD()
         != null) {
         val var10000: FMLClientHandler = FMLClientHandler.instance()
         var10000.getClient().field_71446_o.func_110577_a(this.tON)
      } else {
         val var3: FMLClientHandler = FMLClientHandler.instance()
         var3.getClient().field_71446_o.func_110577_a(this.tOFF)
      }

      this.control.renderOnly(arrayOf("obj1", "obj3"))
      this.control.renderPart(160, "obj4")
      GL11.glMaterial(1032, 5632, BuffersKt.toFloatBuffer(floatArrayOf(0.0F, 0.6F, 0.9F, 1.0F)))
      this.control.renderPart(200, "obj2")
      this.control.renderPart("obj5")
      GL11.glMaterial(1032, 5632, BuffersKt.toFloatBuffer(floatArrayOf(0.0F, 0.0F, 0.0F, 1.0F)))
   }
}
