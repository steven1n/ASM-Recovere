@file:JvmName(name = "EntityAttackEventKt")

package com.gitlab.minecraft_defense_force.asm.hooks

import cpw.mods.fml.common.eventhandler.Event
import cpw.mods.fml.common.eventhandler.EventBus
import java.util.LinkedHashSet
import java.util.WeakHashMap
import kotlin.jvm.internal.Intrinsics
import net.minecraft.entity.Entity
import net.minecraft.util.DamageSource
import net.minecraftforge.common.MinecraftForge

private final val events: WeakHashMap<Entity, WeakHashMap<DamageSource, MutableSet<Float>>> = WeakHashMap()

public fun fireLivingAttackEvent(entity: Entity, source: DamageSource, amount: Float): Boolean {
   var `$this$getOrPut$iv`: java.util.Map = events
   var `value$iv`: Any = events.get(entity)
   var var10000: Any
   if (`value$iv` == null) {
      val var12: Any = WeakHashMap()
      `$this$getOrPut$iv`.put(entity, var12)
      var10000 = var12
   } else {
      var10000 = `value$iv`
   }

   `$this$getOrPut$iv` = var10000 as java.util.Map
   `value$iv` = var10000 as java.util.Map.get(source)
   if (`value$iv` == null) {
      val var14: Any = LinkedHashSet()
      `$this$getOrPut$iv`.put(source, var14)
      var10000 = var14
   } else {
      var10000 = `value$iv`
   }

   return !var10000 as java.util.Set.add(Float.valueOf(amount))
      && MinecraftForge.EVENT_BUS.post(EntityAttackEvent(entity, source, amount) as Event)
   }
