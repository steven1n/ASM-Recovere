package com.gitlab.minecraft_defense_force.asm.toolStruct

import com.gitlab.minecraft_defense_force.asm.enums.PowerCategory
import kotlin.jvm.internal.Intrinsics
import net.minecraft.block.Block
import net.minecraft.tileentity.TileEntity

public interface IPowerControlledByUser : IPower {
   public val powerCategory: PowerCategory

   public open fun canChangePower(): Boolean {
   }

   public open val powerName: String
      public open get() {
      }


   // $VF: Class flags could not be determined
   internal class DefaultImpls {
      @JvmStatic
      fun canChangePower(`$this`: IPowerControlledByUser): Boolean {
         true
      }

      @JvmStatic
      fun getPowerName(`$this`: IPowerControlledByUser): java.lang.String {
         if (`$this` == null) {
            throw TypeCastException("null cannot be cast to non-null type net.minecraft.tileentity.TileEntity")
         } else {
            val var10000: Block = `$this` as TileEntity.func_145838_q()
            val var4: java.lang.String = var10000.func_149739_a()
            if (var4 == null) {
               throw TypeCastException("null cannot be cast to non-null type java.lang.String")
            } else {
               val var5: java.lang.String = var4.substring(5)
               var5
            }
         }
      }
   }
}
