package com.gitlab.minecraft_defense_force.asm.toolStruct

import kotlin.jvm.functions.Function2
import kotlin.jvm.internal.Intrinsics

public inline fun <T> MutableIterable<T>.forEachWithRemove(block: (MutableIterator<T>, T) -> Unit) {
   val iterator: java.util.Iterator = `$this$forEachWithRemove`.iterator()

   while (iterator.hasNext()) {
      block.invoke(iterator, iterator.next())
   }
}

public inline fun <T> MutableList<T>.forEachWithOperator(index: Int = 0, block: (MutableListIterator<T>, T) -> NextOp) {
   var nextOp: NextOp = NextOp.Next
   val iterator: java.util.ListIterator = `$this$forEachWithOperator`.listIterator(index)

   while (nextOp.has(iterator)) {
      nextOp = block.invoke(iterator, nextOp.get(iterator)) as NextOp
   }
}
