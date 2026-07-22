package com.gitlab.minecraft_defense_force.asm

import com.gitlab.minecraft_defense_force.asm.hooks.EntityAttackEvent
import cpw.mods.fml.common.eventhandler.SubscribeEvent
import java.io.Closeable
import java.util.WeakHashMap
import kotlin.jvm.functions.Function2
import kotlin.jvm.internal.Intrinsics
import net.minecraft.entity.Entity
import net.minecraft.util.DamageSource

public object EntityHitEventHandler {
   private final val eventHandlers: WeakHashMap<Entity, (Closeable, Entity) -> Unit> = WeakHashMap()
   @JvmStatic
   public EntityHitEventHandler INSTANCE = EntityHitEventHandler();

   @SubscribeEvent
   public fun onEntityAttack(event: EntityAttackEvent) {
      if (event.getSource().func_94541_c()) {
         val var10000: Function2 = eventHandlers.get(event.getSource().func_76346_g()) as Function2
         if (var10000 != null) {
            val var10001: Closeable = {
               EntityHitEventHandler.access$getEventHandlers$p(EntityHitEventHandler.INSTANCE).remove(event.getSource().func_76346_g())
            }
            val var10002: Entity = event.entity
            val var2: Unit = var10000.invoke(var10001, var10002) as Unit
         }
      }
   }

   public fun addHandler(source: Entity, event: (Closeable, Entity) -> Unit) {
      Logger.info(StringBuilder().append("add EntityHitEvent Handler for ").append(source).toString())
      eventHandlers.put(source, event)
   }
}
