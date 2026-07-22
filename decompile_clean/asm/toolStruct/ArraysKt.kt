package com.gitlab.minecraft_defense_force.asm.toolStruct

import kotlin.jvm.functions.Function0
import kotlin.jvm.internal.Intrinsics

public inline fun <T : Any> Array<T?>.checkNoNulls(exception: () -> Exception): Array<T> {
   val var5: Array<Any> = `$this$checkNoNulls`
   val var6: Int = `$this$checkNoNulls`.length

   repeat(var6) { var4 ->
      if (var5[var4] == null) {
         throw exception.invoke() as java.lang.Throwable
      }
   }

   return (T[])`$this$checkNoNulls`
}

public fun <T : Any> Array<T?>.checkNoNulls(message: String): Array<T> {
   val var4: Array<Any> = `$this$checkNoNulls`
   val var5: Int = `$this$checkNoNulls`.length

   repeat(var5) { var6 ->
      if (var4[var6] == null) {
         throw IllegalStateException(message) as java.lang.Throwable
      }
   }

   return (T[])`$this$checkNoNulls`
}
