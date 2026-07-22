package com.gitlab.minecraft_defense_force.asm.toolStruct

import com.gitlab.minecraft_defense_force.asm.enums.LaunchingItemWeaponMissile
import com.gitlab.minecraft_defense_force.asm.enums.LaunchingItemWeaponType
import com.gitlab.minecraft_defense_force.asm.enums.MissileLaunchItemPhase
import com.gitlab.minecraft_defense_force.asm.enums.MissileType
import com.gitlab.minecraft_defense_force.asm.missile.MissileTarget
import com.gitlab.minecraft_defense_force.asm.missile.entity.EntityMissile
import com.gitlab.minecraft_defense_force.asm.missile.entity.EntityTcTM
import com.gitlab.minecraft_defense_force.asm.radarEntity.Ally
import com.gitlab.minecraft_defense_force.asm.vector.UtilKt
import com.gitlab.minecraft_defense_force.asm.vector.Vec3D
import java.io.DataInput
import java.io.DataOutput
import java.util.ArrayList
import kotlin.jvm.internal.Intrinsics

public class MissileLaunchingItemTcTM : MissileLaunchingItem {
   public final var waypoints: MutableList<Vec3D> = ArrayList() as java.util.List
      internal set

   public final var nextWaypointIndex: Int
      internal set

   protected open val tag: Int = 1

   public override fun setMissile(EM1: EntityMissile) {
      if (EM1 !is EntityTcTM) {
         throw IllegalArgumentException(
            "missile is not TcTm".toString()
         ) as java.lang.Throwable
      } else {
         super.setMissile(EM1)
         EM1 as EntityTcTM.setWaypoints(this.waypoints)
      }
   }

   public override fun setLaunched(EM: EntityMissile) {
      super.setLaunched(EM)
      this.waypoints.add(this.getTargetSpot())
      EM as EntityTcTM.setWaypoints(this.waypoints)
      val firstWayPoint: Vec3D = CollectionsKt.first(this.waypoints) as Vec3D
      EM.setTargetPos(firstWayPoint.x, firstWayPoint.y, firstWayPoint.z)
   }

   public override fun updateToLI(toLI: MissileLaunchingItem): MissileLaunchingItem {
      val ret: MissileLaunchingItemTcTM = if (toLI is MissileLaunchingItemTcTM) toLI as MissileLaunchingItemTcTM else MissileLaunchingItemTcTM(toLI)
      super.updateToLI(ret)
      ret.waypoints = this.waypoints
      return ret
   }

   public override fun destroy() {
      super.destroy()
      this.waypoints.clear()
   }

   public override fun writeData(out: DataOutput) {
      out.writeByte(1)
      val var10000: LaunchingItemWeaponType = this.getLaunchingItemWeaponType()
      if (!Intrinsics.areEqual(if (var10000 != null)
            var10000.getMissileType()
            else
            null, MissileType.TcTM)) {
         throw IllegalStateException(
            "launchingItemWeaponType for MissileLaunchingItemTcTM must be TcTM".toString()
         ) as java.lang.Throwable
      } else {
         InlineTypesKt.writeMissileId-NIApQ8w(out, this.getMissileId())
         out.writeByte(this.getPhase().getMemberID())
         val var10001: Ally = this.getTargetEntityAllyBuff()
         out.writeByte(if (var10001 != null) var10001.getMemberID() else -2)
         out.writeInt(this.getEntityMissileId())
         out.writeBoolean(this.isRecommendingFire())
         this.getTarget().writeData(out)
         val var10: DataOutput = out
         val var11: java.util.Collection = this.waypoints
         out.writeInt(this.waypoints.size())
         val var5: java.util.Iterator = var11.iterator()

         while (var5.hasNext()) {
            UtilKt.writeVec3D(var10, var5.next() as Vec3D)
         }
      }
   }

   fun MissileLaunchingItemTcTM(target: MissileTarget, missilegId: Int, isRemote: Boolean) {
      super(target, missilegId, isRemote, null)
   }

   public constructor(launchingItem: MissileLaunchingItem) : Intrinsics.checkParameterIsNotNull(launchingItem, "launchingItem") {
      super(launchingItem.target, launchingItem.missileId, launchingItem.isRemote, null)
      this.waypoints = ArrayList<>()
      this.tag = 1
      this.setPhase(launchingItem.phase)
      this.setTargetEntityAllyBuff(launchingItem.targetEntityAllyBuff)
      this.setLaunchingItemWeaponType(launchingItem.launchingItemWeaponType)
      val var10000: EntityMissile = launchingItem.missile
      if (var10000 != null) {
         this.setMissile(var10000)
      }
   }

   public companion object {
      public fun readDataMain(input: DataInput): MissileLaunchingItem {
         val type: LaunchingItemWeaponMissile = LaunchingItemWeaponMissile(MissileType.TcTM)
         val id: Int = InlineTypesKt.readMissileId(input)
         val phase: MissileLaunchItemPhase = MissileLaunchItemPhase.Companion.getType(input.readByte())
         val targetEntityAllyBuff: Ally = Ally.Companion.getFFFromInt(input.readByte())
         val entityMissileId: Int = input.readInt()
         val isRecommendingFire: Boolean = input.readBoolean()
         val target: MissileTarget = MissileTarget.Companion.readData(input)
         val waypoints: java.util.List = ArrayList()
         val var22: DataInput = input
         val `size$iv`: Int = input.readInt()
         var var27: Int = 0

         for (var15 in `size$iv`..var27) {
            waypoints.add(UtilKt.readVec3D(var22))
         }

         val var24: MissileLaunchingItemTcTM = MissileLaunchingItemTcTM(target, id, true, null)
         var24.setPhase(phase)
         var24.setTargetEntityAllyBuff(targetEntityAllyBuff)
         var24.setLaunchingItemWeaponType(type)
         var24.setEntityMissileId(entityMissileId)
         var24.setRecommendingFire(isRecommendingFire)
         var24.setWaypoints(waypoints)
         return var24
      }
   }
}
