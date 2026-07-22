package com.gitlab.minecraft_defense_force.asm.cable


private fun <E> MutableList<E>.removeLast(): E {
   return (E)`$this$removeLast`.remove(CollectionsKt.getLastIndex(`$this$removeLast`))
}
