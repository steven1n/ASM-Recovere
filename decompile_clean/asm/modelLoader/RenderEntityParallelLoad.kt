package com.gitlab.minecraft_defense_force.asm.modelLoader

import com.gitlab.minecraft_defense_force.asm.toolStruct.IParallelModelLoad
import net.minecraft.client.renderer.entity.RenderEntity

public abstract class RenderEntityParallelLoad : RenderEntity, IParallelModelLoad {
   @JvmField
   protected final var flagLoadedModel: Boolean
      private set

   public abstract fun loadModels() {
   }

   public override fun loadModel() {
      if (!this.flagLoadedModel) {
         this.loadModels()
         this.flagLoadedModel = true
      }
   }
}
