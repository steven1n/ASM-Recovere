package com.gitlab.minecraft_defense_force.asm.toolStruct

import com.gitlab.minecraft_defense_force.asm.ASMProxy
import com.gitlab.minecraft_defense_force.asm.ModAegisSystem
import com.gitlab.minecraft_defense_force.asm.enums.GunLaunchItemPhase
import com.gitlab.minecraft_defense_force.asm.enums.LaunchableMissileType
import com.gitlab.minecraft_defense_force.asm.enums.LaunchingItemWeapon
import com.gitlab.minecraft_defense_force.asm.enums.LaunchingItemWeaponType
import com.gitlab.minecraft_defense_force.asm.enums.MissileLaunchItemPhase
import com.gitlab.minecraft_defense_force.asm.enums.MissileTypeKt
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.GunLIController
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.LIContainer
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.TileUYK43_CD
import com.gitlab.minecraft_defense_force.asm.missile.MissileTarget
import com.gitlab.minecraft_defense_force.asm.missile.MissileTargetEntity
import com.gitlab.minecraft_defense_force.asm.missile.MissileTargetEntityClient
import com.gitlab.minecraft_defense_force.asm.missile.MissileTargetEntityServer
import com.gitlab.minecraft_defense_force.asm.missile.MissileTargetPosition
import com.gitlab.minecraft_defense_force.asm.missile.entity.EntityMissile
import com.gitlab.minecraft_defense_force.asm.radarEntity.Ally
import com.gitlab.minecraft_defense_force.asm.radarEntity.IRadarEntityData
import com.gitlab.minecraft_defense_force.asm.radarEntity.client.ClientEntityRadarAccess
import com.gitlab.minecraft_defense_force.asm.radarEntity.client.ClientRadarEntityData
import com.gitlab.minecraft_defense_force.asm.radarEntity.client.ClientRadarEntityDataKt
import com.gitlab.minecraft_defense_force.asm.radarEntity.server.ServerEntityRadarAccess
import com.gitlab.minecraft_defense_force.asm.radarEntity.server.ServerRadarEntityData
import com.gitlab.minecraft_defense_force.asm.weapon.WeaponType
import java.io.DataInput
import java.io.DataOutput
import java.io.ObjectOutputStream
import java.lang.reflect.Field
import java.util.Objects
import kotlin.jvm.internal.Intrinsics

public class MissileLaunchingItemViewOfGunLI : MissileLaunchingItem {
   private final var gunLIId: GunLIId
   internal final var tileCD: TileUYK43_CD?
   protected open val tag: Int = 2
   @JvmStatic
   public MissileLaunchingItemViewOfGunLI.Companion Companion = MissileLaunchingItemViewOfGunLI.Companion(null);

   private fun unsupported(): Nothing {
      throw IllegalStateException(
         "the operation is not supported for view of GunLI".toString()
      ) as java.lang.Throwable
   }

   public open var phase: MissileLaunchItemPhase
      public open get() {
         var var3: GunLaunchItemPhase
         run label40@{
            if (this.tileCD != null) {
               val var10000: GunLIController = this.tileCD.getGunLI()
               if (var10000 != null) {
                  val var1: LIContainer = var10000.getContainer()
                  if (var1 != null) {
                     val var2: GunLaunchingItem = LIContainer.getLaunchingItemByItemId$default(var1, GunLIId.box-impl(this.gunLIId), false, 2, null) as GunLaunchingItem
                     if (var2 != null) {
                        var3 = var2.getPhase()
                        return@label40
                     }
                  }
               }
            }

            var3 = null
         }

         var var4: MissileLaunchItemPhase
         if (var3 == null) {
            var4 = MissileLaunchItemPhase.GunStandBy
         } else {
            when (MissileLaunchingItemViewOfGunLI$WhenMappings.$EnumSwitchMapping$0[var3.ordinal()]) {
               1 -> var4 = MissileLaunchItemPhase.GunStandBy
               2 -> var4 = MissileLaunchItemPhase.GunStandBy
               3 -> var4 = MissileLaunchItemPhase.GunStandBy
               4 -> var4 = MissileLaunchItemPhase.GunFire
               5 -> var4 = MissileLaunchItemPhase.GunHit
               6 -> var4 = MissileLaunchItemPhase.GunHidden
               7 -> var4 = MissileLaunchItemPhase.GunLost
               8 -> var4 = MissileLaunchItemPhase.GunManualFire
               9 -> var4 = MissileLaunchItemPhase.GunManualReady
               else -> throw NoWhenBranchMatchedException()
            }
         }

         return var4
      }

      protected open set(value) {
         this.unsupported()
         throw null
      }


   public open var launchingItemWeaponType: LaunchingItemWeaponType?
      public open get() {
         if (this.tileCD != null) {
            val var10000: GunLIController = this.tileCD.getGunLI()
            if (var10000 != null) {
               val var6: LIContainer = var10000.getContainer()
               if (var6 != null) {
                  val var7: GunLaunchingItem = LIContainer.getLaunchingItemByItemId$default(var6, GunLIId.box-impl(this.gunLIId), false, 2, null) as GunLaunchingItem
                  if (var7 != null) {
                     val var8: WeaponType = var7.getWeaponType()
                     if (var8 != null) {
                        return LaunchingItemWeapon(var8)
                     }
                  }
               }
            }
         }

         return null as LaunchingItemWeaponType
      }

      protected open set(value) {
         this.unsupported()
         throw null
      }


   protected open var entityMissileId: Int
      protected open get() {
         return -1
      }

      protected open set(value) {
         this.unsupported()
         throw null
      }


   public override fun setWorldSwap(tileSC: TileUYK43_CD): MissileLaunchingItem {
      val newLI: MissileTarget = this.getTarget()
      val var9: MissileTarget
      if (newLI is MissileTargetPosition) {
         var9 = this.getTarget()
      } else {
         if (newLI !is MissileTargetEntity) {
            throw NoWhenBranchMatchedException()
         }

         if (tileSC.func_145831_w().field_72995_K
            )
          {
            val newTargetData: ClientRadarEntityData = ModAegisSystem.Companion.getProxy().getRadarData().getEntityDataFromTrack(this.getTarget() as MissileTargetEntity.getTarget().getTrNo())
            if (newTargetData != null) {
               var9 = MissileTargetEntityClient(newTargetData)
            } else {
               var9 = this.getTarget()
            }
         } else {
            val var10000: MissileTargetEntityServer = MissileTargetEntityServer
            val var10002: ServerRadarEntityData = tileSC.getErAccess().getEntityDataFromTrack(this.getTarget() as MissileTargetEntity.getTarget().getTrNo())
            if (var10002 == null) {
               Intrinsics.throwNpe()
            }

            var10000./* $VF: Unable to resugar constructor */<init>(var10002)
            var9 = var10000
         }
      }

      val var10: MissileLaunchingItemViewOfGunLI = MissileLaunchingItemViewOfGunLI(
         var9,
         this.getMissileId(),
         tileSC.func_145831_w().field_72995_K,
         this.gunLIId,
         null
      )
      val var11: MissileTarget = var10.getTarget()
      if (var11 is MissileTargetPosition) {
         if (Intrinsics.areEqual(var10.getTarget(), this.getTarget()) xor true) {
            throw IllegalStateException(
               StringBuilder().append("there is difference between MissileLaunchingItem#").append(MissileId.toString-impl(this.getMissileId())).append(" target on uyk43 C&D and from client.").toString().toString()
            ) as java.lang.Throwable
         }
      } else if (var11 is MissileTargetEntity
         && (
            this.getTarget() !is MissileTargetEntity
               || var10.getTarget() as MissileTargetEntity.getTarget().getTrNo()
                  != this.getTarget() as MissileTargetEntity.getTarget().getTrNo()
         )) {
         throw IllegalStateException(
            StringBuilder().append("there is difference between LaunchingItem#").append(MissileId.toString-impl(this.getMissileId())).append(" target on uyk43 C&D and from client.").toString().toString()
         ) as java.lang.Throwable
      }

      var10.setTargetEntityAllyBuff(this.getTargetEntityAllyBuff())
      var10.tileCD = tileSC
      return var10
   }

   public override fun updateToLI(toLI: MissileLaunchingItem): MissileLaunchingItem {
      val var10000: MissileLaunchingItem
      if (toLI is MissileLaunchingItemViewOfGunLI) {
         val it: MissileLaunchingItemViewOfGunLI = toLI as MissileLaunchingItemViewOfGunLI
         (toLI as MissileLaunchingItemViewOfGunLI).gunLIId = this.gunLIId
         it.tileCD = this.tileCD
         var10000 = toLI
      } else {
         val var8: MissileLaunchingItemViewOfGunLI = MissileLaunchingItemViewOfGunLI(toLI, this.gunLIId, null)
         var8.tileCD = this.tileCD
         var10000 = var8
      }

      return var10000
   }

   public open fun setWeapon(launchingItemWeaponType: LaunchingItemWeaponType): Nothing {
      this.unsupported()
      throw null
   }

   public open fun setMissile(msType: LaunchableMissileType): Nothing {
      this.unsupported()
      throw null
   }

   public open fun setMissile(EM1: EntityMissile): Nothing {
      this.unsupported()
      throw null
   }

   public open fun unsetMissile(): Nothing {
      this.unsupported()
      throw null
   }

   public open fun setLaunching(): Nothing {
      this.unsupported()
      throw null
   }

   public open fun setLaunched(EM: EntityMissile): Nothing {
      this.unsupported()
      throw null
   }

   public open fun setSTARE(): Nothing {
      this.unsupported()
      throw null
   }

   public open fun destroy(): Nothing {
      this.unsupported()
      throw null
   }

   public open fun setPhaseDestroy(): Nothing {
      this.unsupported()
      throw null
   }

   public open fun sePhaseHit(): Nothing {
      this.unsupported()
      throw null
   }

   public open fun setLost(): Nothing {
      this.unsupported()
      throw null
   }

   public open fun setHidden(): Nothing {
      this.unsupported()
      throw null
   }

   public override fun hashCode(): Int {
      return Objects.hash(arrayOf(
            this.getTarget(),
            this.getMissileType()
         ))
   }

   public override fun serverTick(cd: TileUYK43_CD) {
      this.tileCD = cd
   }

   public override operator fun equals(other: Any?): Boolean {
      return this === other
         || other is MissileLaunchingItemViewOfGunLI
            && this.getTarget() === other as MissileLaunchingItemViewOfGunLI.getTarget()
            && MissileId.equals-impl0(this.getMissileId(), other as MissileLaunchingItemViewOfGunLI.getMissileId())
            && this.getMissileType() === other as MissileLaunchingItemViewOfGunLI.getMissileType()
         }

   public override fun toString(): String {
      return StringBuilder().append("MissileLaunchingItemViewOfGunLI{id=").append(MissileId.toString-impl(this.getMissileId())).append(", phase=").append(this.getPhase()).append(", target=").append(this.getTarget()).append(", launchingItemWeaponType=").append(String.valueOf(this.getLaunchingItemWeaponType())).append(", ").append("missileType=").append(MissileTypeKt.toString(this.getMissileType())).append(", missile=").append(this.getMissile()).append(", entityMissileId=").append(this.getEntityMissileId()).append('}').toString()
   }

   @Throws(java/io/IOException::class)
   private fun writeObject(out: ObjectOutputStream) {
      val targetTmp: Field = MissileLaunchingItemViewOfGunLI.class.getDeclaredField("target")
      targetTmp.setAccessible(true)
      val var8: MissileTarget = this.getTarget()
      if (this.getTarget() is MissileTargetEntityServer) {
         targetTmp.set(this, MissileTargetEntityClient(
               ClientRadarEntityDataKt.ClientRadarEntityData(this.getTarget() as MissileTargetEntityServer.getTarget())
            ))
      }

      out.defaultWriteObject()
      targetTmp.set(this, var8)
   }

   public override fun writeData(out: DataOutput) {
      out.writeByte(2)
      InlineTypesKt.writeMissileId-NIApQ8w(out, this.getMissileId())
      InlineTypesKt.writeGunLIId-bCaCzwY(out, this.gunLIId)
      val var10001: Ally = this.getTargetEntityAllyBuff()
      out.writeByte(if (var10001 != null) var10001.getMemberID() else -2)
      this.getTarget().writeData(out)
   }

   public override fun toStringWithHash(): String {
      return StringBuilder().append(this).append('(').append(KotlinUtil.shortHashStr(this)).append(')').toString()
   }

   public override fun idAndHash(): String {
      return StringBuilder().append("MissileLaunchingItemViewOfGunLI#").append(MissileId.toString-impl(this.getMissileId())).append('(').append(KotlinUtil.shortHashStr(this)).append(')').toString()
   }

   public open fun salvoClone(missileId: MissileId): MissileLaunchingItemViewOfGunLI {
      throw IllegalStateException(
         "not supported for View of Gun LI".toString()
      ) as java.lang.Throwable
   }

   fun MissileLaunchingItemViewOfGunLI(target: MissileTarget, launchingId: Int, isRemote: Boolean, gunLIId: Int) {
      super(target, launchingId, isRemote, null)
      this.gunLIId = gunLIId
   }

   fun MissileLaunchingItemViewOfGunLI(base: MissileLaunchingItem, gunLIId: Int) {
      this(base.target, base.missileId, base.isRemote, gunLIId, null)
   }

   public companion object {
      public fun readDataMain(input: DataInput): MissileLaunchingItemViewOfGunLI {
         val targetEntityAllyBuff: Ally = Ally.Companion.getFFFromInt(input.readByte())
         val var6: MissileLaunchingItemViewOfGunLI = MissileLaunchingItemViewOfGunLI(
            MissileTarget.Companion.readData(input),
            InlineTypesKt.readMissileId(input),
            true,
            InlineTypesKt.readGunLIId(input),
            null
         )
         var6.setTargetEntityAllyBuff(targetEntityAllyBuff)
         return var6
      }
   }
}
