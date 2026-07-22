package com.gitlab.minecraft_defense_force.asm.toolStruct

import com.gitlab.minecraft_defense_force.asm.ASMProxy
import com.gitlab.minecraft_defense_force.asm.ModAegisSystem
import com.gitlab.minecraft_defense_force.asm.enums.GunLaunchItemPhase
import com.gitlab.minecraft_defense_force.asm.gui.IColoredText
import com.gitlab.minecraft_defense_force.asm.gui.ILaunchingItemGuiInfo
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.GunLIController
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.LIContainer
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.TileUYK43_CD
import com.gitlab.minecraft_defense_force.asm.missile.MissileTarget
import com.gitlab.minecraft_defense_force.asm.missile.MissileTargetEntity
import com.gitlab.minecraft_defense_force.asm.missile.MissileTargetEntityClient
import com.gitlab.minecraft_defense_force.asm.missile.MissileTargetEntityServer
import com.gitlab.minecraft_defense_force.asm.missile.MissileTargetPosition
import com.gitlab.minecraft_defense_force.asm.radarEntity.IRadarEntityData
import com.gitlab.minecraft_defense_force.asm.radarEntity.RadarEntityStatus
import com.gitlab.minecraft_defense_force.asm.radarEntity.client.ClientEntityRadarAccess
import com.gitlab.minecraft_defense_force.asm.radarEntity.client.ClientRadarEntityData
import com.gitlab.minecraft_defense_force.asm.radarEntity.client.ClientRadarEntityDataKt
import com.gitlab.minecraft_defense_force.asm.radarEntity.server.ServerEntityRadarAccess
import com.gitlab.minecraft_defense_force.asm.radarEntity.server.ServerRadarEntityData
import com.gitlab.minecraft_defense_force.asm.vector.UtilKt
import com.gitlab.minecraft_defense_force.asm.vector.Vec3D
import com.gitlab.minecraft_defense_force.asm.vector.Vec3I
import com.gitlab.minecraft_defense_force.asm.weapon.TileNavalGun
import com.gitlab.minecraft_defense_force.asm.weapon.WeaponType
import java.io.DataInput
import java.io.DataOutput
import java.io.ObjectOutputStream
import java.io.Serializable
import java.lang.reflect.Field
import java.util.Objects
import kotlin.jvm.internal.Intrinsics
import net.minecraft.entity.player.EntityPlayer
import org.apache.logging.log4j.Logger

public class GunLaunchingItem private constructor(gunLIId: GunLIId,
      phase: GunLaunchItemPhase,
      target: MissileTarget,
      weaponType: WeaponType? = ...,
      manualFiringPlayer: EntityPlayer? = ...,
      gunPos: Vec3I? = ...,
      isRemote: Boolean
   ) :
   Serializable,
   Cloneable,
   ILaunchingItemGuiInfo<GunLIId> {
   public final val gunLIId: GunLIId
   public final val phase: GunLaunchItemPhase
   public open val target: MissileTarget
   public final val weaponType: WeaponType?
   public final val manualFiringPlayer: EntityPlayer?
   public final val gunPos: Vec3I?
   public final val isRemote: Boolean

   public final val posY: Double
      public final get() {
         return this.getTargetSpot()
            .y
      }


   public final val targetSpot: Vec3D
      public final get() {
         val var1: MissileTarget = this.getTarget()
         val var10000: Vec3D
         if (var1 is MissileTargetEntity) {
            var10000 = this.getTarget() as MissileTargetEntity.getTarget().getEntityPos()
         } else {
            if (var1 !is MissileTargetPosition) {
               throw NoWhenBranchMatchedException()
            }

            var10000 = this.getTarget() as MissileTargetPosition.getTarget()
         }

         return var10000
      }


   public fun gun(tileCD: TileUYK43_CD): TileNavalGun? {
      val var4: java.util.Iterator = tileCD.getTileNavGuns().iterator()

      var var10000: Any
      while (true) {
         if (var4.hasNext()) {
            val `element$iv`: Any = var4.next()
            if (!Intrinsics.areEqual(KotlinUtil.getVec(`element$iv` as TileNavalGun), this.gunPos)) {
               continue
            }

            var10000 = `element$iv`
            break
         }

         var10000 = null
         break
      }

      return var10000 as TileNavalGun
   }

   private inline fun printMk() {
      val var10000: Logger = GunLaunchingItem.access$getLogger$cp()
      val var10001: StringBuilder = StringBuilder().append("create ").append(this.idAndHash()).append(" from ")
      val var10002: Thread = Thread.currentThread()
      var10000.trace(var10001.append(var10002.getStackTrace()[3]).toString())
   }

   private fun checkNextPhase(value: GunLaunchItemPhase) {
      logger.info(StringBuilder().append(this.idAndHash()).append(" is updating to ").append(value).toString())
      if (value != this.phase) {
         if (!this.isRemote
            && this.phase != GunLaunchItemPhase.Add
            && !this.phase.getNextPhases().contains(value)) {
            throw IllegalArgumentException(
               StringBuilder().append("current state is ").append(this.phase).append(" so can't change to ").append(value).toString().toString()
            ) as java.lang.Throwable
         }
      }
   }

   public fun setWorldSwap(tileSC: TileUYK43_CD): GunLaunchingItem {
      val newLI: MissileTarget = this.getTarget()
      val var7: MissileTarget
      if (newLI is MissileTargetPosition) {
         var7 = this.getTarget()
      } else {
         if (newLI !is MissileTargetEntity) {
            throw NoWhenBranchMatchedException()
         }

         if (tileSC.func_145831_w().field_72995_K
            )
          {
            val newTargetData: ClientRadarEntityData = ModAegisSystem.Companion.getProxy().getRadarData().getEntityDataFromTrack(this.getTarget() as MissileTargetEntity.getTarget().getTrNo())
            if (newTargetData != null) {
               var7 = MissileTargetEntityClient(newTargetData)
            } else {
               var7 = this.getTarget()
            }
         } else {
            val var10000: MissileTargetEntityServer = MissileTargetEntityServer
            val var10002: ServerRadarEntityData = tileSC.getErAccess().getEntityDataFromTrack(this.getTarget() as MissileTargetEntity.getTarget().getTrNo())
            if (var10002 == null) {
               Intrinsics.throwNpe()
            }

            var10000./* $VF: Unable to resugar constructor */<init>(var10002)
            var7 = var10000
         }
      }

      val var8: GunLaunchingItem = GunLaunchingItem.copy-z9c0goE$default(this, 0, null, var7, null, null, null, tileSC.func_145831_w().field_72995_K, 59, null)
      val var9: MissileTarget = var8.getTarget()
      if (var9 is MissileTargetPosition) {
         if (Intrinsics.areEqual(var8.getTarget(), this.getTarget()) xor true) {
            throw IllegalStateException(
               StringBuilder().append("there is difference between GunLaunchingItem#").append(GunLIId.toString-impl(this.gunLIId)).append(" target on uyk43 C&D and from client.").toString().toString()
            ) as java.lang.Throwable
         }
      } else if (var9 is MissileTargetEntity
         && (
            this.getTarget() !is MissileTargetEntity
               || var8.getTarget() as MissileTargetEntity.getTarget().getTrNo()
                  != this.getTarget() as MissileTargetEntity.getTarget().getTrNo()
         )) {
         throw IllegalStateException(
            StringBuilder().append("there is difference between GunLaunchingItem#").append(GunLIId.toString-impl(this.gunLIId)).append(" target on uyk43 C&D and from client.").toString().toString()
         ) as java.lang.Throwable
      }

      return var8
   }

   private fun copy(
      gunLIId: GunLIId = ...,
      phase: GunLaunchItemPhase = ...,
      target: MissileTarget = ...,
      weaponType: WeaponType? = ...,
      manualFiringPlayer: EntityPlayer? = ...,
      gunPos: Vec3I? = ...,
      isRemote: Boolean = ...
   ): GunLaunchingItem {
      this.checkNextPhase(phase)
      return GunLaunchingItem(gunLIId, phase, target, weaponType, manualFiringPlayer, gunPos, isRemote)
   }

   public fun standByWith(launchingItemWeaponType: WeaponType): GunLaunchingItem {
      return GunLaunchingItem.copy-z9c0goE$default(this, 0, GunLaunchItemPhase.StandBy, null, launchingItemWeaponType, null, null, false, 117, null)
   }

   public fun ready(): GunLaunchingItem {
      return GunLaunchingItem.copy-z9c0goE$default(this, 0, GunLaunchItemPhase.Ready, null, null, null, null, false, 109, null)
   }

   public fun fired(gun: TileNavalGun): GunLaunchingItem {
      return GunLaunchingItem.copy-z9c0goE$default(this, 0, GunLaunchItemPhase.Fire, null, null, null, KotlinUtil.getVec(gun), false, 93, null)
   }

   public fun setPhaseHit(): GunLaunchingItem {
      return if (!GunLaunchItemPhase.Companion.getHiddenStates().contains(this.phase))
         GunLaunchingItem.copy-z9c0goE$default(this, 0, GunLaunchItemPhase.Hit, null, null, null, null, false, 125, null)
         else
         this
      }

   public fun setHidden(): GunLaunchingItem {
      return GunLaunchingItem.copy-z9c0goE$default(this, 0, GunLaunchItemPhase.Hidden, null, null, null, null, false, 125, null)
   }

   public fun setLost(): GunLaunchingItem {
      return GunLaunchingItem.copy-z9c0goE$default(this, 0, GunLaunchItemPhase.Lost, null, null, null, null, false, 125, null)
   }

   public fun manualFire(manualFiringPlayer: EntityPlayer?): GunLaunchingItem {
      return GunLaunchingItem.copy-z9c0goE$default(this, 0, GunLaunchItemPhase.ManualFire, null, null, manualFiringPlayer, null, false, 109, null)
   }

   public fun manualReady(manualFiringPlayer: EntityPlayer?, gun: TileNavalGun): GunLaunchingItem {
      return GunLaunchingItem.copy-z9c0goE$default(this, 0, GunLaunchItemPhase.ManualReady, null, null, manualFiringPlayer, KotlinUtil.getVec(gun), false, 77, null)
   }

   public fun isTracking(): Boolean {
      val var1: MissileTarget = this.getTarget()
      val var10000: Boolean
      if (var1 is MissileTargetEntity) {
         var10000 = this.getTarget() as MissileTargetEntity.getTarget().getStatus().isVisibleFromRadar()
      } else {
         if (var1 !is MissileTargetPosition) {
            throw NoWhenBranchMatchedException()
         }

         var10000 = true
      }

      return var10000
   }

   public override fun hashCode(): Int {
      return Objects.hash(arrayOf(
            this.getTarget(),
            this.weaponType
         ))
   }

   public fun serverTick(cd: TileUYK43_CD) {
      if (!SetsKt.setOf(arrayOf(GunLaunchItemPhase.Ready, GunLaunchItemPhase.Fire, GunLaunchItemPhase.Hidden)).contains(this.phase)
         && this.getTarget() is MissileTargetEntityServer) {
         if (cd.getErAccess().getEntityDataFromTrack(this.getTarget() as MissileTargetEntityServer.getTarget().getTrNo())
            == null) {
            LIContainer.replaseLaunchingItem$default(cd.getGunLI().getContainer(), this.setLost(), false, 2, null)
         } else if (!this.getTarget().asServer().getTarget().getVisibleSystems().contains(KotlinUtil.getVec(cd))) {
            LIContainer.replaseLaunchingItem$default(cd.getGunLI().getContainer(), this.setHidden(), false, 2, null)
         }
      }
   }

   public open val liId: GunLIId
      public open get() {
         return GunLIId.box-impl(this.gunLIId)
      }


   public open val weaponName: IColoredText?
      public open get() {
         return this.weaponType
      }


   public open val statusName: IColoredText
      public open get() {
         return this.phase
      }


   public override operator fun equals(other: Any?): Boolean {
      return this === other
         || other is GunLaunchingItem
            && Intrinsics.areEqual(this.getTarget(), other as GunLaunchingItem.getTarget())
            && GunLIId.equals-impl0(this.gunLIId, (other as GunLaunchingItem).gunLIId)
            && this.weaponType === (other as GunLaunchingItem).weaponType
         }

   public override fun toString(): String {
      return StringBuilder().append("GunLaunchingItem{id=").append(GunLIId.toString-impl(this.gunLIId)).append(", phase=").append(this.phase).append(", target=").append(this.getTarget()).append(", weaponType=").append(String.valueOf(this.weaponType)).append('}').toString()
   }

   @Throws(java/io/IOException::class)
   private fun writeObject(out: ObjectOutputStream) {
      val targetTmp: Field = GunLaunchingItem.class.getDeclaredField("target")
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

   public fun writeData(out: DataOutput) {
      out.writeByte(if (this.weaponType != null) this.weaponType.getMemberID() else 0)
      InlineTypesKt.writeGunLIId-bCaCzwY(out, this.gunLIId)
      out.writeByte(this.phase.getMemberID())
      this.getTarget().writeData(out)
      out.writeBoolean(this.gunPos != null)
      if (this.gunPos != null) {
         UtilKt.writeVec3I(out, this.gunPos)
      }
   }

   public fun toStringWithHash(): String {
      return StringBuilder().append(this).append('(').append(KotlinUtil.shortHashStr(this)).append(')').toString()
   }

   public fun idAndHash(): String {
      return StringBuilder().append("GunLaunchingItem#").append(GunLIId.toString-impl(this.gunLIId)).append('(').append(KotlinUtil.shortHashStr(this)).append(')').toString()
   }

   init {
      this.gunLIId = gunLIId
      this.phase = phase
      this.target = target
      this.weaponType = weaponType
      this.manualFiringPlayer = manualFiringPlayer
      this.gunPos = gunPos
      this.isRemote = isRemote
      val var10000: Logger = access$getLogger$cp()
      val var10001: StringBuilder = StringBuilder().append("create ").append(this.idAndHash()).append(" from ")
      val var10002: Thread = Thread.currentThread()
      Intrinsics.checkExpressionValueIsNotNull(var10002, "Thread.currentThread()")
      var10000.trace(var10001.append(var10002.getStackTrace()[3]).toString())
   }

   fun GunLaunchingItem(targetEntity: ServerRadarEntityData, id: Int) {
      this(MissileTargetEntityServer(targetEntity), id, false, null)
   }

   fun GunLaunchingItem(targetEntity: ClientRadarEntityData, id: Int) {
      this(MissileTargetEntityClient(targetEntity), id, true, null)
   }

   fun GunLaunchingItem(targetPos: Vec3D, id: Int, isRemote: Boolean) {
      this(MissileTargetPosition(targetPos), id, isRemote, null)
   }

   fun GunLaunchingItem(target: MissileTarget, id: Int, isRemote: Boolean) {
      this(id, GunLaunchItemPhase.Add, target, null, null, null, isRemote, 48, null)
   }

   public constructor(launchingItem: GunLaunchingItem) : Intrinsics.checkParameterIsNotNull(launchingItem, "launchingItem") {
      this(launchingItem.gunLIId, launchingItem.phase, launchingItem.target, launchingItem.weaponType, null, null, launchingItem.isRemote, 48, null)
   }

   override fun clone() {
      super.clone()
   }

   public companion object {
      private final val logger: Logger

      public fun readData(input: DataInput): GunLaunchingItem {
         return GunLaunchingItem(
            InlineTypesKt.readGunLIId(input),
            GunLaunchItemPhase.Companion.getType(input.readByte()),
            MissileTarget.Companion.readData(input),
            WeaponType.Companion.getTypeOrNull(input.readByte()),
            null,
            if (input.readBoolean())
               UtilKt.readVec3I(input)
               else
               null,
            true,
            16,
            null
         )
      }
   }
}
