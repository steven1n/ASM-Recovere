package com.gitlab.minecraft_defense_force.asm.modelLoader

import kotlin.jvm.internal.Intrinsics
import net.minecraft.client.model.ModelBase
import net.minecraft.tileentity.TileEntity
import org.lwjgl.opengl.GL11

public abstract class DirectionModelParallelLoad<T extends TileEntity> : ModelBase {
   @JvmField
   protected final var flagLoadedModel: Boolean
      private set

   public fun render(tile: Any, x: Double, y: Double, z: Double) {
GL11.glPushMatrix()
GL11.glTranslated(x + 0.5, y, z + 0.5)
val ang: Int = tile.func_145832_p() % 4
val baseAngle: Float = 0.0F
var var10000: Float
      when (ang) {
         0 -> var10000 = 0.0F
         1 -> var10000 = 270.0F
         2 -> var10000 = 180.0F
         3 -> var10000 = 90.0F
         else -> throw IllegalArgumentException(
               StringBuilder().append("Tile Model Render BaseAngMetadata. ").append(ang).append(" is not supported.").toString()
            ) as java.lang.Throwable
      }

      GL11.glRotatef(var10000, 0.0F, 1.0F, 0.0F)
      if (!this.flagLoadedModel) {
         this.loadModels()
      }

      this.render(tile)
      GL11.glPopMatrix()
   }

   protected abstract fun loadModels() {
   }

   public fun loadModels_and_setFlag() {
      this.loadModels()
      this.flagLoadedModel = true
   }

   protected abstract fun render(tile: Any) {
   }
}
