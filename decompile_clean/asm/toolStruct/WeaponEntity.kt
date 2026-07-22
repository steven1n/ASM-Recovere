package com.gitlab.minecraft_defense_force.asm.toolStruct

import kotlin.jvm.internal.Intrinsics
import net.minecraft.entity.Entity
import net.minecraft.entity.EntityList

public class WeaponEntity(baseEntity: Entity) : WeaponEntityData {
   public final var baseEntity: Entity
      internal set

   public open val posX: Double
      public open get() {
         return this.baseEntity.field_70165_t
      }


   public open val posY: Double
      public open get() {
         return this.baseEntity.field_70163_u
      }


   public open val posZ: Double
      public open get() {
         return this.baseEntity.field_70161_v
      }


   public open val height: Float
      public open get() {
         return this.baseEntity.field_70131_O
      }


   public open val lastTickPosX: Double
      public open get() {
         return this.baseEntity.field_70142_S
      }


   public open val lastTickPosY: Double
      public open get() {
         return this.baseEntity.field_70137_T
      }


   public open val lastTickPosZ: Double
      public open get() {
         return this.baseEntity.field_70136_U
      }


   public open val prevPosX: Double
      public open get() {
         return this.baseEntity.field_70169_q
      }


   public open val prevPosY: Double
      public open get() {
         return this.baseEntity.field_70167_r
      }


   public open val prevPosZ: Double
      public open get() {
         return this.baseEntity.field_70166_s
      }


   public open val isDead: Boolean
      public open get() {
         return this.baseEntity.field_70128_L
      }


   public open val entityString: String
      public open get() {
         var var10000: java.lang.String = EntityList.func_75621_b(this.baseEntity)
         if (var10000 == null) {
            var10000 = this.baseEntity.func_70005_c_()
         }

         return var10000
      }


   public override fun canAttackWithItem(): Boolean {
      return this.baseEntity.func_70075_an()
   }

   init {
      Intrinsics.checkParameterIsNotNull(baseEntity, "baseEntity")
      super(null)
      this.baseEntity = baseEntity
   }
}
