package com.gitlab.minecraft_defense_force.asm.gui

import java.io.PrintStream
import kotlin.jvm.internal.Intrinsics
import net.minecraft.entity.player.EntityPlayer
import net.minecraft.inventory.Container
import net.minecraft.util.ChatComponentText
import net.minecraft.util.IChatComponent

public open class ContainerASM : Container {
   private final var canOpen: Boolean = true

   open fun func_75145_c(player: EntityPlayer): Boolean {
      this.canOpen
   }


   public constructor(player: EntityPlayer, vararg objects: Any?) : Intrinsics.checkParameterIsNotNull(player, "player") {
      Intrinsics.checkParameterIsNotNull(objects, "objects")
      super()
      this.canOpen = true
      val var5: Array<Any> = objects
      val var6: Int = objects.length

      repeat(var6) { var4 ->
         if (var5[var4] == null) {
            this.canOpen = false
            player.func_145747_a(ChatComponentText("ASM ERROR!! GUI argument have null!") as IChatComponent)
            val var10: Array<StackTraceElement> = java.lang.Throwable().getStackTrace()
            val var11: Int = var10.length

            repeat(var11) { var9 ->
               val trace: StackTraceElement = var10[var9]
               val var10000: PrintStream = System.out
               val var10002: Array<Any> = arrayOfNulls(3)
               Intrinsics.checkExpressionValueIsNotNull(trace, "trace")
               var10002[0] = trace.getClassName()
               var10002[1] = trace.getMethodName()
               var10002[2] = trace.getLineNumber()
               var10000.format("%60s, %30s, %5s\n", var10002)
            }

            player.func_71053_j()
         }
      }
   }
}
