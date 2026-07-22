package com.gitlab.minecraft_defense_force.asm.modelLoader

import kotlin.jvm.internal.Intrinsics
import net.minecraft.util.ResourceLocation
import net.minecraftforge.client.model.IModelCustom
import net.minecraftforge.client.model.IModelCustomLoader

public class MqoModelLoader : IModelCustomLoader {
   public open fun getType(): String {
      return "Metasequoia model"
   }

   public open fun getSuffixes(): Array<String> {
      return types
   }

   @Throws(net/minecraftforge/client/model/ModelFormatException::class)
   public open fun loadInstance(resource: ResourceLocation): IModelCustom {
      return MetasequoiaObject(resource)
   }

   public companion object {
      private final val types: Array<String>
   }
}
