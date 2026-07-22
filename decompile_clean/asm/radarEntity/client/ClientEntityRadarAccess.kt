package com.gitlab.minecraft_defense_force.asm.radarEntity.client

import com.gitlab.minecraft_defense_force.asm.ModAegisSystem
import com.gitlab.minecraft_defense_force.asm.network.PacketHandlerASM
import com.gitlab.minecraft_defense_force.asm.network.radar.RadarDataNewMessage
import com.gitlab.minecraft_defense_force.asm.radarEntity.CommonEntityRadarAccess
import com.gitlab.minecraft_defense_force.asm.radarEntity.IEntityRadarAccess
import com.gitlab.minecraft_defense_force.asm.radarEntity.debugPoint.DebugPointData
import com.gitlab.minecraft_defense_force.asm.vector.Vec3I
import java.util.HashMap
import java.util.LinkedHashSet
import java.util.Objects
import kotlin.jvm.internal.Intrinsics
import net.minecraft.entity.player.EntityPlayerMP

public class ClientEntityRadarAccess : CommonEntityRadarAccess, IEntityRadarAccess<ClientRadarEntityData> {
   public open lateinit var radarSearchPosition: Vec3I
      internal final set

   public open var dataUpdate: Boolean
      internal final set

   private final val entityByTrackNo: HashMap<Int, ClientRadarEntityData> = HashMap(300)
   public open val listRMED: MutableSet<ComplexClientRadarEntityData> = LinkedHashSet() as java.util.Set

   public open val entityList: Collection<ClientRadarEntityData>
      public open get() {
         val var10000: java.util.Collection = this.entityByTrackNo.values()
         return var10000
      }


   public open fun getEntityDataFromTrack(trackNo: Int): ClientRadarEntityData? {
      return this.entityByTrackNo.get(Integer.valueOf(trackNo)) as ClientRadarEntityData
   }

   public open fun addRadarEntity(entity: ClientRadarEntityData) {
      this.entityByTrackNo.put(Integer.valueOf(entity.getTrNo()), entity)
      entity.bindFor(this)
      if (entity is ComplexClientRadarEntityData) {
         this.getListRMED().add(entity)
      }
   }

   public override fun lostRadarEntityByTrack(trackNo: Int) {
      val var10000: ClientRadarEntityData = this.entityByTrackNo.get(Integer.valueOf(trackNo)) as ClientRadarEntityData
      if (var10000 != null) {
         this.entityByTrackNo.remove(Integer.valueOf(trackNo))
         if (var10000 is ComplexClientRadarEntityData) {
            this.getListRMED().remove(var10000)
         }
      }
   }

   public override fun containsEntityByTrack(trackNo: Int): Boolean {
      return this.entityByTrackNo.containsKey(Integer.valueOf(trackNo))
   }

   public fun onRadarDataNewMessage(entityList: List<ClientRadarEntityData>, debugPoints: List<DebugPointData>, radarSearchPosition: Vec3I?) {
      this.clearRadarData()
      if (radarSearchPosition != null) {
         this.setRadarSearchPosition(radarSearchPosition)
      }

      var var6: java.util.Iterator = entityList.iterator()

      while (var6.hasNext()) {
         var6.next() as ClientRadarEntityData.bindFor(this)
      }

      var6 = entityList.iterator()

      while (var6.hasNext()) {
         this.addRadarEntity(var6.next() as ClientRadarEntityData)
      }

      var6 = entityList.iterator()

      while (var6.hasNext()) {
         val var19: ClientRadarEntityData = var6.next() as ClientRadarEntityData
         var19.update(var19)
      }

      ModAegisSystem.Companion.getProxy()
         .dateInit = true
      super.setDebugPoints(debugPoints)
   }

   private fun clearRadarData() {
      this.entityByTrackNo.clear()
      this.getListRMED().clear()
   }

   public override operator fun equals(other: Any?): Boolean {
      return other is ClientEntityRadarAccess
         && Intrinsics.areEqual(other as ClientEntityRadarAccess.getRadarSearchPosition(), this.getRadarSearchPosition())
      }

   public override fun hashCode(): Int {
      return Objects.hash(arrayOf(
            this.getRadarSearchPosition()
         ))
   }

   public fun sendRadarDataNewMessageTo(playerMP: EntityPlayerMP) {
      PacketHandlerASM.sendPacketEPM(RadarDataNewMessage(
            this.getEntityList(),
            this.getAllDebugPoint(),
            if (this.radarSearchPosition != null)
               this.getRadarSearchPosition()
               else
               null,
            0,
            8,
            null
         ), playerMP)
   }

   fun lostRadarEntity(entity: ClientRadarEntityData) {
      DefaultImpls.lostRadarEntity(this, entity)
   }
}
