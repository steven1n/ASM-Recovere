package com.gitlab.minecraft_defense_force.asm.modelLoader

import kotlin.jvm.internal.Intrinsics
import net.minecraft.client.model.ModelBase
import net.minecraft.tileentity.TileEntity
import org.lwjgl.opengl.GL11

public abstract class ModelBaseParallelLoad<T extends TileEntity> : ModelBase {
   @JvmField
   protected final var flagLoadedModel: Boolean
      private set

   public fun render(tile: Any, x: Double, y: Double, z: Double) {
      GL11.glPushMatrix()
      GL11.glTranslated(x + 0.5, y, z + 0.5)
      if (!this.flagLoadedModel) {
         this.loadModels()
         this.flagLoadedModel = true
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
