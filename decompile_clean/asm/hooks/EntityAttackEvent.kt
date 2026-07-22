package com.gitlab.minecraft_defense_force.asm.hooks

import cpw.mods.fml.common.eventhandler.Cancelable
import kotlin.jvm.internal.Intrinsics
import net.minecraft.entity.Entity
import net.minecraft.util.DamageSource
import net.minecraftforge.event.entity.EntityEvent

@Cancelable
public class EntityAttackEvent(entity: Entity, source: DamageSource, amount: Float) : EntityEvent {
   public final val source: DamageSource
   public final val amount: Float

   init {
      Intrinsics.checkParameterIsNotNull(entity, "entity")
      Intrinsics.checkParameterIsNotNull(source, "source")
      super(entity)
      this.source = source
      this.amount = amount
   }
}
