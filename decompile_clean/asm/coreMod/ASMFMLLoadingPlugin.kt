package com.gitlab.minecraft_defense_force.asm.coreMod

import cpw.mods.fml.relauncher.IFMLLoadingPlugin
import cpw.mods.fml.relauncher.IFMLLoadingPlugin.SortingIndex
import cpw.mods.fml.relauncher.IFMLLoadingPlugin.TransformerExclusions
import kotlin.jvm.internal.Intrinsics

@TransformerExclusions(["kotlin", "com.gitlab.minecraft_defense_force.asm.coreMod", "com.gitlab.minecraft_defense_force.asm.CallSite_ASM"])
@SortingIndex(1100)
public class ASMFMLLoadingPlugin : IFMLLoadingPlugin {
   @JvmStatic
   private boolean isSrgName;
   @JvmStatic
   public ASMFMLLoadingPlugin.Companion Companion = ASMFMLLoadingPlugin.Companion(null);

   public open fun getModContainerClass(): String? {
      return null
   }

   public open fun getASMTransformerClass(): Array<String> {
      return arrayOf("com.gitlab.minecraft_defense_force.asm.coreMod.ASMClassTransformer")
   }

   public open fun getSetupClass(): String? {
      return null
   }

   public open fun injectData(data: MutableMap<String, Any>) {
      val var10000: Any = data.get("runtimeDeobfuscationEnabled")
      if (var10000 == null) {
         throw TypeCastException("null cannot be cast to non-null type kotlin.Boolean")
      } else {
         isSrgName = var10000 as java.lang.Boolean.booleanValue()
      }
   }

   public open fun getAccessTransformerClass(): String? {
      return null
   }

   public companion object {
      public fun getSrgOrMcpName(mcp: String, srg: String): String {
         return if (ASMFMLLoadingPlugin.access$isSrgName$cp()) srg else mcp
      }
   }
}
