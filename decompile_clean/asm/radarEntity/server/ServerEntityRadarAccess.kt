package com.gitlab.minecraft_defense_force.asm.radarEntity.server

import com.gitlab.minecraft_defense_force.asm.ASMConfigCore
import com.gitlab.minecraft_defense_force.asm.CommonVars
import com.gitlab.minecraft_defense_force.asm.Logger
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.TileUYK43_CD
import com.gitlab.minecraft_defense_force.asm.network.PacketHandlerASM
import com.gitlab.minecraft_defense_force.asm.network.radar.RadarDataNewMessage
import com.gitlab.minecraft_defense_force.asm.observer.Observable
import com.gitlab.minecraft_defense_force.asm.observer.Subject
import com.gitlab.minecraft_defense_force.asm.radarEntity.CommonEntityRadarAccess
import com.gitlab.minecraft_defense_force.asm.radarEntity.IEntityRadarAccess
import com.gitlab.minecraft_defense_force.asm.radarEntity.debugPoint.DebugPointData
import com.gitlab.minecraft_defense_force.asm.radarEntity.recording.RadarDataRecorder
import com.gitlab.minecraft_defense_force.asm.toolStruct.EntityBasicInfo
import com.gitlab.minecraft_defense_force.asm.toolStruct.Tool
import com.gitlab.minecraft_defense_force.asm.vector.Vec3I
import cpw.mods.fml.common.eventhandler.SubscribeEvent
import cpw.mods.fml.common.gameevent.PlayerEvent.PlayerLoggedOutEvent
import java.lang.ref.Reference
import java.lang.ref.ReferenceQueue
import java.lang.ref.WeakReference
import java.util.ArrayList
import java.util.HashMap
import java.util.LinkedHashSet
import java.util.Objects
import kotlin.jvm.internal.Intrinsics
import kotlin.jvm.internal.TypeIntrinsics
import net.minecraft.entity.player.EntityPlayerMP

public class ServerEntityRadarAccess : CommonEntityRadarAccess, IEntityRadarAccess<ServerRadarEntityData> {
   public open lateinit var radarSearchPosition: Vec3I
      internal final set

   public open var dataUpdate: Boolean
      internal final set

   internal final var isUpdatedAllEntities: Boolean = true
   internal final var updateI: Int
   internal final var updateAllEntityListCnt: Int = ASMConfigCore.INSTANCE.rsUptime
   internal final val addedEntityList: ArrayList<ServerRadarEntityData> = ArrayList()
   internal final val updateEntityList: ArrayList<ServerRadarEntityData> = ArrayList()
   internal final val delEntityList: ArrayList<ServerRadarEntityData> = ArrayList()

   public final lateinit var tileCD: TileUYK43_CD
      internal set

   public final val shareRequestedPlayers: MutableList<EntityPlayerMP> = ArrayList() as java.util.List
   private final val entityByEntityId: HashMap<Int, SingleServerRadarEntityData> = HashMap(300)
   private final val entityByTrackNo: HashMap<Int, ServerRadarEntityData> = HashMap(300)
   public open val listRMED: MutableSet<ComplexServerRadarEntityData> = LinkedHashSet() as java.util.Set
   private final val _onAddEntity: Subject<ServerRadarEntityData> = Subject()

   public final val onAddEntity: Observable<ServerRadarEntityData> by this._onAddEntity
      public final get() {
         return this.onAddEntity$delegate.getValue(this, $$delegatedProperties[0])
      }


   private final val _onModificationEntity: Subject<ServerRadarEntityData> = Subject()

   public final val onModificationEntity: Observable<ServerRadarEntityData> by this._onModificationEntity
      public final get() {
         return this.onModificationEntity$delegate.getValue(this, $$delegatedProperties[1])
      }


   private final val _onRemoveEntity: Subject<ServerRadarEntityData> = Subject()

   public final val onRemoveEntity: Observable<ServerRadarEntityData> by this._onRemoveEntity
      public final get() {
         return this.onRemoveEntity$delegate.getValue(this, $$delegatedProperties[2])
      }


   private final val entityBasicInfoByEntityId: HashMap<Int, EntityBasicInfo> = HashMap(300)
   private final val _recorders: MutableList<RadarDataRecorder> = ArrayList() as java.util.List

   @JvmStatic
   fun {
      ServerEntityRadarAccess.EventHandler.ReferenceThread.INSTANCE.start()
   }

   public open val entityList: Collection<ServerRadarEntityData>
      public open get() {
         val var10000: java.util.Collection = this.entityByTrackNo.values()
         return var10000
      }


   @Deprecated(message = "don't call this", level = DeprecationLevel.ERROR)
   public fun clearNowRadarData() {
      this.entityByEntityId.clear()
      this.entityByTrackNo.clear()
      this.entityBasicInfoByEntityId.clear()
      this.getListRMED().clear()
      CommonVars.INSTANCE.setTrNoMax(0)
      Tool.INSTANCE.sendChatMessage("ASM EntityRadarData is Reset!")
   }

   public final val shareRequestedEDP: Set<EntityPlayerMP>
      public final get() {
         return CollectionsKt.toSet(this.shareRequestedPlayers)
      }


   public fun radarDataRequestShare(playerMP: EntityPlayerMP) {
      this.shareRequestedPlayers.add(playerMP)
   }

   public fun radarDataRequestShare(playerMPs: Collection<EntityPlayerMP>) {
      val var3: java.util.Iterator = playerMPs.iterator()

      while (var3.hasNext()) {
         val playerMP: EntityPlayerMP = var3.next() as EntityPlayerMP
         this.shareRequestedPlayers.add(playerMP)
         this.sendRadarDataNewMessageTo(playerMP)
      }
   }

   public fun radarDataUnRequest(playerMP: EntityPlayerMP) {
      this.shareRequestedPlayers.remove(playerMP)
   }

   public fun radarDataAllUnRequest() {
      this.shareRequestedPlayers.clear()
   }

   public fun sendRadarDataNewMessageTo(playerMP: EntityPlayerMP) {
      PacketHandlerASM.sendPacketEPM(RadarDataNewMessage(
            this.getEntityList(),
            this.getAllDebugPoint(),
            if (this.radarSearchPosition != null)
               this.getRadarSearchPosition()
               else
               null
         ), playerMP)
   }

   public override fun getUpdateMap(): Map<String, DebugPointData?> {
      return super.getUpdateMap()
   }

   public fun getEntityDataFromEntity(entityId: Int, notFoundError: Boolean = true): SingleServerRadarEntityData? {
      val entity: SingleServerRadarEntityData = this.entityByEntityId.get(Integer.valueOf(entityId)) as SingleServerRadarEntityData
      if (entity != null) {
         return entity
      } else {
         if (notFoundError) {
            Logger.error(StringBuilder().append("entity ").append(entityId).append(" not found in the ServerREA").toString())
         }

         return null
      }
   }

   public open fun getEntityDataFromTrack(trackNo: Int): ServerRadarEntityData? {
      return this.entityByTrackNo.get(Integer.valueOf(trackNo)) as ServerRadarEntityData
   }

   public fun createComplex(entities: Iterable<SingleServerRadarEntityData>): ComplexServerRadarEntityData {
      val complex: ComplexServerRadarEntityData = ComplexServerRadarEntityData(this, entities)
      this.addRadarEntity(complex)
      val var5: java.util.Iterator = entities.iterator()

      while (var5.hasNext()) {
         complex.registerEntity(var5.next() as SingleServerRadarEntityData)
      }

      return complex
   }

   public open fun addRadarEntity(entity: ServerRadarEntityData) {
      this.entityByTrackNo.put(Integer.valueOf(entity.getTrNo()), entity)
      if (entity is SingleServerRadarEntityData) {
         this.entityByEntityId.put(Integer.valueOf(entity as SingleServerRadarEntityData.getEntityID()), entity)
         this.setEntityBasicInfo(entity as SingleServerRadarEntityData.getEntityID(), entity as SingleServerRadarEntityData.getTrAlly())
      } else if (entity is ComplexServerRadarEntityData) {
         this.getListRMED().add(entity)
      }

      this._onAddEntity.invoke(entity)
   }

   public override fun lostRadarEntityByTrack(trackNo: Int) {
      val var10000: ServerRadarEntityData = this.entityByTrackNo.get(Integer.valueOf(trackNo)) as ServerRadarEntityData
      if (var10000 != null) {
         var10000.lost()
         this.entityByTrackNo.remove(Integer.valueOf(trackNo))
         if (var10000 is SingleServerRadarEntityData) {
            this.entityByEntityId.remove(Integer.valueOf(var10000 as SingleServerRadarEntityData.getEntityID()))
         } else if (var10000 is ComplexServerRadarEntityData) {
            this.getListRMED().remove(var10000)
            val var4: java.util.Iterator = var10000 as ComplexServerRadarEntityData.getEntityList().iterator()

            while (var4.hasNext()) {
               this._onModificationEntity.invoke(var4.next() as SingleServerRadarEntityData)
            }
         }

         this._onRemoveEntity.invoke(var10000)
         var10000.onRemove()
      }
   }

   public override fun containsEntityByTrack(trackNo: Int): Boolean {
      return this.entityByTrackNo.containsKey(Integer.valueOf(trackNo))
   }

   public fun containsEntityByEntityId(entityId: Int): Boolean {
      return this.entityByEntityId.containsKey(Integer.valueOf(entityId))
   }

   public fun getEntityBasicInfo(entityId: Int): EntityBasicInfo? {
      return this.entityBasicInfoByEntityId.get(Integer.valueOf(entityId)) as EntityBasicInfo
   }

   public fun setEntityBasicInfo(entityId: Int, info: EntityBasicInfo) {
      this.entityBasicInfoByEntityId.put(Integer.valueOf(entityId), info)
   }

   public final val recorders: List<RadarDataRecorder>
      public final get() {
         return this._recorders
      }


   public fun addRecorder(recorder: RadarDataRecorder) {
      this._recorders.add(recorder)
   }

   public fun removeRecorder(recorder: RadarDataRecorder) {
      this._recorders.remove(recorder)
   }

   public override operator fun equals(other: Any?): Boolean {
      return other is ServerEntityRadarAccess
         && Intrinsics.areEqual(other as ServerEntityRadarAccess.getRadarSearchPosition(), this.getRadarSearchPosition())
      }

   public override fun hashCode(): Int {
      return Objects.hash(arrayOf(
            this.getRadarSearchPosition()
         ))
   }

   public constructor() : EventHandler.addInstance(this)
   public constructor(tileCD: TileUYK43_CD) : Intrinsics.checkParameterIsNotNull(tileCD, "tileCD") {
      super()
      this.isUpdatedAllEntities = true
      this.updateAllEntityListCnt = ASMConfigCore.INSTANCE.rsUptime
      this.addedEntityList = ArrayList<>()
      this.updateEntityList = ArrayList<>()
      this.delEntityList = ArrayList<>()
      this.shareRequestedPlayers = ArrayList<>()
      this.entityByEntityId = HashMap<>(300)
      this.entityByTrackNo = HashMap<>(300)
      this.listRMED = LinkedHashSet<>()
      this._onAddEntity = Subject<>()
      this.onAddEntity$delegate = this._onAddEntity
      this._onModificationEntity = Subject<>()
      this.onModificationEntity$delegate = this._onModificationEntity
      this._onRemoveEntity = Subject<>()
      this.onRemoveEntity$delegate = this._onRemoveEntity
      this.entityBasicInfoByEntityId = HashMap<>(300)
      this._recorders = ArrayList<>()
      this.tileCD = tileCD
      this.radarSearchPosition = vec
   }

   fun lostRadarEntity(entity: ServerRadarEntityData) {
      DefaultImpls.lostRadarEntity(this, entity)
   }

   public companion object EventHandler {
      private final val queue: ReferenceQueue<ServerEntityRadarAccess>
      private final val references: MutableList<WeakReference<ServerEntityRadarAccess>>

      @SubscribeEvent
      public fun onPlayerLoggedOut(event: PlayerLoggedOutEvent) {
         val `iterator$iv`: java.util.Iterator = ServerEntityRadarAccess.access$getReferences$cp().iterator()

         while (`iterator$iv`.hasNext()) {
            val var10000: ServerEntityRadarAccess = `iterator$iv`.next() as WeakReference.get() as ServerEntityRadarAccess
            if (var10000 != null) {
               CollectionsKt.removeAll(var10000.getShareRequestedPlayers(), ServerEntityRadarAccess$EventHandler$onPlayerLoggedOut$$inlined$forEachWithRemove$lambda$1(event))
            } else {
               `iterator$iv`.remove()
            }
         }
      }

      private fun addInstance(reference: ServerEntityRadarAccess) {
         ServerEntityRadarAccess.access$getReferences$cp().add(WeakReference<>(
               reference,
               ServerEntityRadarAccess.access$getQueue$cp()
            ))
      }

      private object ReferenceThread : Thread {
         @JvmStatic
         public ServerEntityRadarAccess.EventHandler.ReferenceThread INSTANCE;

         public override fun run() {
            while (true) {
               val var1: java.util.Collection = ServerEntityRadarAccess.access$getReferences$cp()
               val var2: Reference = ServerEntityRadarAccess.access$getQueue$cp().remove()
               if (var1 == null) {
                  throw TypeCastException("null cannot be cast to non-null type kotlin.collections.MutableCollection<T>")
               }

               TypeIntrinsics.asMutableCollection(var1).remove(var2)
            }
         }

         @JvmStatic
         fun {
            val var0: ServerEntityRadarAccess.EventHandler.ReferenceThread = ServerEntityRadarAccess.EventHandler.ReferenceThread()
            INSTANCE = var0
            var0.setDaemon(true)
         }
      }
   }
}
