package com.gitlab.minecraft_defense_force.asm.weapon

import com.gitlab.minecraft_defense_force.asm.cable.ICableUpdateTile
import com.gitlab.minecraft_defense_force.asm.enums.LauncherType
import com.gitlab.minecraft_defense_force.asm.roateModelBase.RotateModelTile2
import com.gitlab.minecraft_defense_force.asm.toolStruct.IGun
import com.gitlab.minecraft_defense_force.asm.toolStruct.WeaponEntityData
import kotlin.jvm.internal.Intrinsics
import net.minecraft.item.ItemStack
import net.minecraft.util.EnumFacing
import org.jetbrains.annotations.Nullable

public abstract class TileAutoWeapon : RotateModelTile2, ICableUpdateTile, IGun {
   public final var nullTime: Int
      internal set

   protected final var updateCnt: Int = 5
      internal set

   public abstract val launcherType: LauncherType

   public abstract val bulletStack: Int

   public open val bulletStackString: String
      public open get() {
         return String.valueOf(this.getBulletStack())
      }


   protected abstract val targetLongPair: com.gitlab.minecraft_defense_force.asm.weapon.TileAutoWeapon.TargetLongPair<out WeaponEntityData>

   public abstract val gunHeight: Double

   public fun nullTileUP() {
      val var1: Int = this.nullTime++
   }

   public abstract fun addBullet(`is`: ItemStack): Boolean {
   }

   public override fun initEntity() {
      super.initEntity()
      if (!this.field_145850_b.field_72995_K) {
         this.syncDataToClient()
      }
   }

   public abstract fun syncDataToClient() {
   }

   open fun TileAutoWeapon() {
      this.setAngPitch(0.0)
      this.setTangPitch(0.0)
      this.setAngleSPD(5.75F)
   }

   override fun doSomethingPhase() {
      DefaultImpls.doSomethingPhase(this)
   }

   override fun getCableExtendedLong(side: EnumFacing): Double {
      DefaultImpls.getCableExtendedLong(this, side)
   }

   public data class TargetLongPair<Data extends WeaponEntityData> @JvmOverloads  public constructor(target: Any? = ..., Long: Int = ...) {
      @JvmField
      @Nullable
      public final var target: Any?
         private set

      @JvmField
      public final var Long: Int
         private set

      init {
         this.target = (Data)target
         this.Long = Long
      }

      @JvmOverloads
      fun TargetLongPair(target: Data?) {
         this(target, 0, 2, null)
      }

      @JvmOverloads
      fun TargetLongPair() {
         this(null, 0, 3, null)
      }

      public operator fun component1(): Any? {
         return this.target
      }

      public operator fun component2(): Int {
         return this.Long
      }

      public fun copy(target: Any? = ..., Long: Int = ...): com.gitlab.minecraft_defense_force.asm.weapon.TileAutoWeapon.TargetLongPair<Any> {
         return TileAutoWeapon.TargetLongPair<>((Data)target, Long)
      }

      public override fun toString(): String {
         return StringBuilder().append("TargetLongPair(target=").append(this.target).append(", Long=").append(this.Long).append(")").toString()
      }

      public override fun hashCode(): Int {
         return (if (this.target != null) this.target.hashCode() else 0) * 31
            + this.Long
         }

      public override operator fun equals(other: Any?): Boolean {
         label23@
         if (this != var1) {
            return var1 is TileAutoWeapon.TargetLongPair
               && Intrinsics.areEqual(this.target, (var1 as TileAutoWeapon.TargetLongPair).target)
               && this.Long == (var1 as TileAutoWeapon.TargetLongPair).Long
            } else {
            return true
         }
      }
   }
}
