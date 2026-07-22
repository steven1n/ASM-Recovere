package com.gitlab.minecraft_defense_force.asm.toolStruct

import com.gitlab.minecraft_defense_force.asm.ASMDebug
import com.gitlab.minecraft_defense_force.asm.ASMProxy
import com.gitlab.minecraft_defense_force.asm.ModAegisSystem
import com.gitlab.minecraft_defense_force.asm.enums.LaunchableMissileType
import com.gitlab.minecraft_defense_force.asm.enums.LaunchingItemWeaponMissile
import com.gitlab.minecraft_defense_force.asm.enums.LaunchingItemWeaponType
import com.gitlab.minecraft_defense_force.asm.enums.MissileLaunchItemPhase
import com.gitlab.minecraft_defense_force.asm.enums.MissileType
import com.gitlab.minecraft_defense_force.asm.enums.MissileTypeKt
import com.gitlab.minecraft_defense_force.asm.gui.IColoredText
import com.gitlab.minecraft_defense_force.asm.gui.ILaunchingItemGuiInfo
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.TileUYK43_CD
import com.gitlab.minecraft_defense_force.asm.missile.MissileTarget
import com.gitlab.minecraft_defense_force.asm.missile.MissileTargetEntity
import com.gitlab.minecraft_defense_force.asm.missile.MissileTargetEntityClient
import com.gitlab.minecraft_defense_force.asm.missile.MissileTargetEntityServer
import com.gitlab.minecraft_defense_force.asm.missile.MissileTargetPosition
import com.gitlab.minecraft_defense_force.asm.missile.entity.EntityMissile
import com.gitlab.minecraft_defense_force.asm.radarEntity.Ally
import com.gitlab.minecraft_defense_force.asm.radarEntity.IRadarEntityData
import com.gitlab.minecraft_defense_force.asm.radarEntity.RadarEntityStatus
import com.gitlab.minecraft_defense_force.asm.radarEntity.client.ClientEntityRadarAccess
import com.gitlab.minecraft_defense_force.asm.radarEntity.client.ClientRadarEntityData
import com.gitlab.minecraft_defense_force.asm.radarEntity.client.ClientRadarEntityDataKt
import com.gitlab.minecraft_defense_force.asm.radarEntity.server.ServerEntityRadarAccess
import com.gitlab.minecraft_defense_force.asm.radarEntity.server.ServerRadarEntityData
import com.gitlab.minecraft_defense_force.asm.radarEntity.server.SingleServerRadarEntityData
import com.gitlab.minecraft_defense_force.asm.vector.Vec3D
import java.io.DataInput
import java.io.DataOutput
import java.io.ObjectOutputStream
import java.io.Serializable
import java.lang.reflect.Field
import java.util.Objects
import kotlin.coroutines.Continuation
import kotlin.jvm.functions.Function2
import kotlin.jvm.internal.Intrinsics
import org.apache.logging.log4j.Logger

public open class MissileLaunchingItem : Serializable, Cloneable, ILaunchingItemGuiInfo<MissileId> {
   public final val missileId: MissileId

   public open var phase: MissileLaunchItemPhase = MissileLaunchItemPhase.Add
      protected open set(value) {
         logger.info(StringBuilder().append(this.idAndHash()).append(" is updating to ").append(value).toString())
         if (value != this.phase) {
            if (!this.isRemote
               && this.phase != MissileLaunchItemPhase.Add
               && !this.phase.getNextPhases().contains(value)) {
               throw IllegalArgumentException(
                  StringBuilder().append("current state is ").append(this.phase).append(" so can't change to ").append(value).toString().toString()
               ) as java.lang.Throwable
            } else {
               this.phase = value
            }
         }
      }


   public final val target: MissileTarget

   public final var targetEntityAllyBuff: Ally?
      protected final set(<set-?>) {
         this.targetEntityAllyBuff = var1
      }


   public open var launchingItemWeaponType: LaunchingItemWeaponType?
      protected open set(<set-?>) {
         this.launchingItemWeaponType = var1
      }


   public final var missile: EntityMissile?
      private set

   protected open var entityMissileId: Int = -1
      internal final set

   public final val isRemote: Boolean

   public final var isAddedByAuto: Boolean
      internal set

   public final var isRecommendingFire: Boolean
      protected final set(<set-?>) {
         this.isRecommendingFire = var1
      }


   private final val checkRecommendFireTickRunner: ResettableLateinitVariable<ITickRunner> = ResettableLateinitVariable()
   protected open val tag: Int = 0
   @JvmStatic
   private Logger logger = com.gitlab.minecraft_defense_force.asm.Logger.get();
   @JvmStatic
   public int NormalItem = 0;
   @JvmStatic
   public int TcTMItem = 1;
   @JvmStatic
   public int GunLiViewItem = 2;
   @JvmStatic
   public MissileLaunchingItem.Companion Companion = MissileLaunchingItem.Companion(null);

   public final val targetIsEntity: Boolean
      public final get() {
         return this.target is MissileTargetEntity
      }


   private final val targetEntity: IRadarEntityData
      private final get() {
         var var10000: MissileTargetEntity = this.target
         if (this.target !is MissileTargetEntity) {
            var10000 = null
         }

         var10000 = var10000
         if (var10000 != null) {
            return var10000.getTarget()
         } else {
            throw IllegalStateException(
               "target is not entity".toString()
            ) as java.lang.Throwable
         }
      }


   public final val missileType: LaunchableMissileType?
      public final get() {
         val var10000: LaunchingItemWeaponType = this.getLaunchingItemWeaponType()
         if (var10000 != null) {
            val var1: LaunchableMissileType = var10000.getMissileType()
            if (var1 != null) {
               return var1
            }
         }

         return MissileType.NONE
      }


   public fun getMissileTrNo(erAccess: ServerEntityRadarAccess): Int {
      val var10000: SingleServerRadarEntityData = ServerEntityRadarAccess.getEntityDataFromEntity$default(erAccess, this.getEntityMissileId(), false, 2, null)
      return if (var10000 != null)
         var10000.getTrNo()
         else
         -1
      }

   public final val posY: Double
      public final get() {
         return this.targetEntity.getEntityPos()
            .y
      }


   public final val trackNumber: Int
      public final get() {
         return this.targetEntity.getTrNo()
      }


   public final val targetSpot: Vec3D
      public final get() {
         val var10000: Vec3D
         if (this.target is MissileTargetEntity) {
            var10000 = this.target as MissileTargetEntity.getTarget().getEntityPos()
         } else {
            if (this.target !is MissileTargetPosition) {
               throw NoWhenBranchMatchedException()
            }

            var10000 = this.target as MissileTargetPosition.getTarget()
         }

         return var10000
      }


   private inline fun printMk() {
      val var10000: Logger = MissileLaunchingItem.access$getLogger$cp()
      val var10001: StringBuilder = StringBuilder().append("create ").append(this.idAndHash()).append(" from ")
      val var10002: Thread = Thread.currentThread()
      var10000.trace(var10001.append(var10002.getStackTrace()[3]).toString())
   }

   public open fun setWorldSwap(tileSC: TileUYK43_CD): MissileLaunchingItem {
      val var9: MissileTarget
      if (this.target is MissileTargetPosition) {
         var9 = this.target
      } else {
         if (this.target !is MissileTargetEntity) {
            throw NoWhenBranchMatchedException()
         }

         if (tileSC.func_145831_w().field_72995_K
            )
          {
            val newTargetData: ClientRadarEntityData = ModAegisSystem.Companion.getProxy().getRadarData().getEntityDataFromTrack(this.target as MissileTargetEntity.getTarget().getTrNo())
            if (newTargetData != null) {
               var9 = MissileTargetEntityClient(newTargetData)
            } else {
               var9 = this.target
            }
         } else {
            val var10000: MissileTargetEntityServer = MissileTargetEntityServer
            val var10002: ServerRadarEntityData = tileSC.getErAccess().getEntityDataFromTrack(this.target as MissileTargetEntity.getTarget().getTrNo())
            if (var10002 == null) {
               Intrinsics.throwNpe()
            }

            var10000./* $VF: Unable to resugar constructor */<init>(var10002)
            var9 = var10000
         }
      }

      val var10: MissileLaunchingItem = if (this is MissileLaunchingItemTcTM)
         MissileLaunchingItemTcTM(
            var9,
            this.missileId,
            tileSC.func_145831_w().field_72995_K,
            null
         )
         else
         MissileLaunchingItem(
            var9,
            this.missileId,
            tileSC.func_145831_w().field_72995_K,
            null
         )
         if (var10.target is MissileTargetPosition) {
         if (Intrinsics.areEqual(var10.target, this.target) xor true) {
            throw IllegalStateException(
               StringBuilder().append("there is difference between MissileLaunchingItem#").append(MissileId.toString-impl(this.missileId)).append(" target on uyk43 C&D and from client.").toString().toString()
            ) as java.lang.Throwable
         }
      } else if (var10.target is MissileTargetEntity
         && (
            this.target !is MissileTargetEntity
               || var10.target as MissileTargetEntity.getTarget().getTrNo()
                  != this.target as MissileTargetEntity.getTarget().getTrNo()
         )) {
         throw IllegalStateException(
            StringBuilder().append("there is difference between LaunchingItem#").append(MissileId.toString-impl(this.missileId)).append(" target on uyk43 C&D and from client.").toString().toString()
         ) as java.lang.Throwable
      }

      var10.setPhase(this.getPhase())
      var10.targetEntityAllyBuff = this.targetEntityAllyBuff
      var10.setLaunchingItemWeaponType(this.getLaunchingItemWeaponType())
      var10.setEntityMissileId(this.getEntityMissileId())
      var10.isRecommendingFire = this.isRecommendingFire
      if (var10 is MissileLaunchingItemTcTM) {
         val var17: MissileLaunchingItemTcTM = var10 as MissileLaunchingItemTcTM
         if (this == null) {
            throw TypeCastException("null cannot be cast to non-null type com.gitlab.minecraft_defense_force.asm.toolStruct.MissileLaunchingItemTcTM")
         }

         var17.setWaypoints(this as MissileLaunchingItemTcTM.getWaypoints())
      }

      return var10
   }

   public fun setTab(ally: Ally) {
      this.targetEntityAllyBuff = ally
   }

   public open fun setWeapon(launchingItemWeaponType: LaunchingItemWeaponType) {
      if (Intrinsics.areEqual(this.getLaunchingItemWeaponType(), launchingItemWeaponType) xor true) {
         this.isAddedByAuto = false
      }

      this.setLaunchingItemWeaponType(launchingItemWeaponType)
      this.setPhase(MissileLaunchItemPhase.Standby)
   }

   public open fun setMissile(msType: LaunchableMissileType) {
      this.setWeapon(LaunchingItemWeaponMissile(msType))
   }

   public open fun setMissile(EM1: EntityMissile) {
      this.missile = EM1
   }

   public open fun unsetMissile() {
      this.setLaunchingItemWeaponType(null as LaunchingItemWeaponType)
      this.setPhase(MissileLaunchItemPhase.Add)
   }

   public open fun setLaunching() {
      this.setPhase(MissileLaunchItemPhase.Launching)
   }

   public open fun setLaunched(EM: EntityMissile) {
      this.missile = EM
      if (this.missile == null) {
         Intrinsics.throwNpe()
      }

      this.setEntityMissileId(this.missile.func_145782_y())
      this.setPhase(MissileLaunchItemPhase.Launched)
   }

   public open fun setSTARE() {
      this.setPhase(MissileLaunchItemPhase.Flying)
   }

   public open fun updateToLI(toLI: MissileLaunchingItem): MissileLaunchingItem {
      toLI.setPhase(this.getPhase())
      toLI.setLaunchingItemWeaponType(this.getLaunchingItemWeaponType())
      toLI.isRecommendingFire = this.isRecommendingFire
      return toLI
   }

   public open fun destroy() {
      if (this.missile != null) {
         if (ASMDebug.INSTANCE.getMissileChatLogEnabled()) {
            val var10000: Tool = Tool.INSTANCE
            val var10001: StringBuilder = StringBuilder().append("MissileItem")
            if (this.missile == null) {
               Intrinsics.throwNpe()
            }

            var10000.sendChatMessage(var10001.append(MissileId.toString-impl(this.missile.getMissileID())).append(" Manual destroy!").toString())
         }

         if (this.missile == null) {
            Intrinsics.throwNpe()
         }

         this.missile.explodeAndDeadDestroy()
         this.missile = null as EntityMissile
      }
   }

   public open fun setPhaseDestroy() {
      this.setPhase(MissileLaunchItemPhase.destroyed)
   }

   public open fun sePhaseHit() {
      if (!MissileLaunchItemPhase.Companion.getHiddenStates().contains(this.getPhase())) {
         this.setPhase(MissileLaunchItemPhase.hit)
      }
   }

   public open fun setLost() {
      this.setPhase(MissileLaunchItemPhase.Lost)
   }

   public open fun setHidden() {
      this.setPhase(MissileLaunchItemPhase.Hidden)
   }

   public fun isTracking(): Boolean {
      val var10000: Boolean
      if (this.target is MissileTargetEntity) {
         var10000 = this.target as MissileTargetEntity.getTarget().getStatus().isVisibleFromRadar()
      } else {
         if (this.target !is MissileTargetPosition) {
            throw NoWhenBranchMatchedException()
         }

         var10000 = true
      }

      return var10000
   }

   public override fun hashCode(): Int {
      return Objects.hash(arrayOf(
            this.target,
            this.getMissileType()
         ))
   }

   public open fun serverTick(cd: TileUYK43_CD) {
      val isRecommendingFireOld: Boolean = this.isRecommendingFire
      val phaseOld: MissileLaunchItemPhase = this.getPhase()
      if (this.getPhase() === MissileLaunchItemPhase.Standby
         && this.target is MissileTargetEntityServer
         && this.getMissileType() is LaunchableMissileType
         && this.target as MissileTargetEntityServer.getTarget().getAlly() === Ally.Enemy
         && this.target as MissileTargetEntityServer.getTarget().getStatus().isVisibleFromRadar()) {
         val missile: ServerRadarEntityData = this.target as MissileTargetEntityServer.getTarget()
         this.checkRecommendFireTickRunner.getOrInit(TickRunnerKt.TickRunner({
                     return this.create(var1, var2 as Continuation) as <unrepresentable>.invokeSuspend(Unit.INSTANCE)
                  } as Function2)) as ITickRunner.doTick()
      } else {
         this.checkRecommendFireTickRunner.reset()
         this.isRecommendingFire = false
      }

      val var7: EntityMissile = this.missile
      if (SetsKt.setOf(arrayOf(MissileLaunchItemPhase.Flying, MissileLaunchItemPhase.Hidden)).contains(this.getPhase())
         && var7 != null) {
         val var8: SingleServerRadarEntityData = cd.getErAccess().getEntityDataFromEntity(var7.func_145782_y(), false)
         if (var8 == null) {
            this.setLost()
         } else if (!var8.getVisibleSystems().contains(KotlinUtil.getVec(cd))) {
            this.setHidden()
         }
      }

      if (isRecommendingFireOld != this.isRecommendingFire
         || phaseOld
            != this.getPhase()) {
         cd.upLLI(this)
      }
   }

   public override operator fun equals(other: Any?): Boolean {
      return this === other
         || other is MissileLaunchingItem
            && this.target === (other as MissileLaunchingItem).target
            && MissileId.equals-impl0(this.missileId, (other as MissileLaunchingItem).missileId)
            && this.getMissileType() === other as MissileLaunchingItem.getMissileType()
         }

   public override fun toString(): String {
      return StringBuilder().append("MissileLaunchingItem{id=").append(MissileId.toString-impl(this.missileId)).append(", phase=").append(this.getPhase()).append(", target=").append(this.target).append(", launchingItemWeaponType=").append(String.valueOf(this.getLaunchingItemWeaponType())).append(", ").append("missileType=").append(MissileTypeKt.toString(this.getMissileType())).append(", missile=").append(this.missile).append(", entityMissileId=").append(this.getEntityMissileId()).append('}').toString()
   }

   @Throws(java/io/IOException::class)
   private fun writeObject(out: ObjectOutputStream) {
      val targetTmp: Field = MissileLaunchingItem.class.getDeclaredField("target")
      targetTmp.setAccessible(true)
      val var8: MissileTarget = this.target
      if (this.target is MissileTargetEntityServer) {
         targetTmp.set(this, MissileTargetEntityClient(
               ClientRadarEntityDataKt.ClientRadarEntityData(this.target as MissileTargetEntityServer.getTarget())
            ))
      }

      out.defaultWriteObject()
      targetTmp.set(this, var8)
   }

   public open fun writeData(out: DataOutput) {
      out.writeByte(0)
      val var10001: LaunchingItemWeaponType = this.getLaunchingItemWeaponType()
      out.writeInt(if (var10001 != null) var10001.getMemberID() else 0)
      InlineTypesKt.writeMissileId-NIApQ8w(out, this.missileId)
      out.writeByte(this.getPhase().getMemberID())
      out.writeByte(if (this.targetEntityAllyBuff != null)
            this.targetEntityAllyBuff.getMemberID()
            else
            -2)
      out.writeInt(this.getEntityMissileId())
      out.writeBoolean(this.isRecommendingFire)
      this.target.writeData(out)
   }

   public open fun toStringWithHash(): String {
      return StringBuilder().append(this).append('(').append(KotlinUtil.shortHashStr(this)).append(')').toString()
   }

   public open fun idAndHash(): String {
      return StringBuilder().append("MissileLaunchingItem#").append(MissileId.toString-impl(this.missileId)).append('(').append(KotlinUtil.shortHashStr(this)).append(')').toString()
   }

   public open fun salvoClone(missileId: MissileId): MissileLaunchingItem {
      val var2: MissileLaunchingItem = MissileLaunchingItem(this.target, missileId, this.isRemote, null)
      var2.isAddedByAuto = this.isAddedByAuto
      var2.setPhase(this.getPhase())
      var2.targetEntityAllyBuff = this.targetEntityAllyBuff
      var2.setLaunchingItemWeaponType(this.getLaunchingItemWeaponType())
      var2.setEntityMissileId(this.getEntityMissileId())
      var2.isRecommendingFire = this.isRecommendingFire
      return var2
   }

   public open val liId: MissileId
      public open get() {
         return MissileId.box-impl(this.missileId)
      }


   public open val weaponName: IColoredText?
      public open get() {
         return this.getLaunchingItemWeaponType()
      }


   public open val statusName: IColoredText
      public open get() {
         return this.getPhase()
      }


   fun MissileLaunchingItem(targetEntity: ServerRadarEntityData, launchingId: Int, isRemote: Boolean) {
      this.missileId = launchingId
      this.target = MissileTargetEntityServer(targetEntity)
      this.targetEntityAllyBuff = targetEntity.ally
      this.isRemote = isRemote
      val var10000: Logger = access$getLogger$cp()
      val var10001: StringBuilder = StringBuilder().append("create ").append(this.idAndHash()).append(" from ")
      val var10002: Thread = Thread.currentThread()
      Intrinsics.checkExpressionValueIsNotNull(var10002, "Thread.currentThread()")
      var10000.trace(var10001.append(var10002.getStackTrace()[3]).toString())
   }

   fun MissileLaunchingItem(targetEntity: ClientRadarEntityData, launchingId: Int, isRemote: Boolean) {
      this.missileId = launchingId
      this.target = MissileTargetEntityClient(targetEntity)
      this.targetEntityAllyBuff = targetEntity.ally
      this.isRemote = isRemote
      val var10000: Logger = access$getLogger$cp()
      val var10001: StringBuilder = StringBuilder().append("create ").append(this.idAndHash()).append(" from ")
      val var10002: Thread = Thread.currentThread()
      Intrinsics.checkExpressionValueIsNotNull(var10002, "Thread.currentThread()")
      var10000.trace(var10001.append(var10002.getStackTrace()[3]).toString())
   }

   fun MissileLaunchingItem(target: MissileTarget, missileId: Int, isRemote: Boolean) {
      this.missileId = missileId
      this.target = target
      this.isRemote = isRemote
      val var10000: Logger = access$getLogger$cp()
      val var10001: StringBuilder = StringBuilder().append("create ").append(this.idAndHash()).append(" from ")
      val var10002: Thread = Thread.currentThread()
      Intrinsics.checkExpressionValueIsNotNull(var10002, "Thread.currentThread()")
      var10000.trace(var10001.append(var10002.getStackTrace()[3]).toString())
   }

   fun MissileLaunchingItem(TargetPos: Vec3D, missileId: Int, isRemote: Boolean) {
      this.missileId = missileId
      this.target = MissileTargetPosition(TargetPos)
      this.isRemote = isRemote
      val var10000: Logger = access$getLogger$cp()
      val var10001: StringBuilder = StringBuilder().append("create ").append(this.idAndHash()).append(" from ")
      val var10002: Thread = Thread.currentThread()
      Intrinsics.checkExpressionValueIsNotNull(var10002, "Thread.currentThread()")
      var10000.trace(var10001.append(var10002.getStackTrace()[3]).toString())
   }

   public constructor(launchingItem: MissileLaunchingItem) : Intrinsics.checkParameterIsNotNull(launchingItem, "launchingItem") {
      this(launchingItem.target, launchingItem.missileId, launchingItem.isRemote, null)
      this.phase = launchingItem.phase
      this.targetEntityAllyBuff = launchingItem.targetEntityAllyBuff
      this.launchingItemWeaponType = launchingItem.launchingItemWeaponType
      if (launchingItem.missile != null) {
         this.setMissile(launchingItem.missile)
      }

      this.isAddedByAuto = launchingItem.isAddedByAuto
   }

   override fun clone() {
      super.clone()
   }

   public companion object {
      public fun readData(input: DataInput): MissileLaunchingItem {
         val tag: Int = input.readByte()
         val var10000: MissileLaunchingItem
         if (tag == 0) {
            var10000 = MissileLaunchingItem.Companion.readDataMain(input)
         } else if (tag == 1) {
            var10000 = MissileLaunchingItemTcTM.Companion.readDataMain(input)
         } else {
            if (tag != 2) {
               throw IllegalStateException(
                  StringBuilder().append("invalid tag: ").append(tag).toString().toString()
               ) as java.lang.Throwable
            }

            var10000 = MissileLaunchingItemViewOfGunLI.Companion.readDataMain(input)
         }

         return var10000
      }

      public fun readDataMain(input: DataInput): MissileLaunchingItem {
         val type: LaunchingItemWeaponType = LaunchingItemWeaponType.Companion.getType(input.readInt())
         val id: Int = InlineTypesKt.readMissileId(input)
         val phase: MissileLaunchItemPhase = MissileLaunchItemPhase.Companion.getType(input.readByte())
         val targetEntityAllyBuff: Ally = Ally.Companion.getFFFromInt(input.readByte())
         val entityMissileId: Int = input.readInt()
         val isRecommendingFire: Boolean = input.readBoolean()
         val var9: MissileLaunchingItem = MissileLaunchingItem(
            MissileTarget.Companion.readData(input),
            id,
            true,
            null
         )
         var9.setPhase(phase)
         var9.setTargetEntityAllyBuff(targetEntityAllyBuff)
         var9.setLaunchingItemWeaponType(type)
         var9.setEntityMissileId(entityMissileId)
         var9.setRecommendingFire(isRecommendingFire)
         return var9
      }
   }
}
