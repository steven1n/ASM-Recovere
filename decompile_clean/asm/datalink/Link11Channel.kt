package com.gitlab.minecraft_defense_force.asm.datalink

import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.TileUYK43_CD
import com.gitlab.minecraft_defense_force.asm.radarEntity.server.ServerEntityRadarAccess
import com.gitlab.minecraft_defense_force.asm.toolStruct.Link11Mode
import java.util.ArrayList
import kotlin.jvm.internal.Intrinsics

public class Link11Channel(masterCD: TileUYK43_CD) {
   public final val participated: ArrayList<ILink11Member>
   public final val masterCD: TileUYK43_CD

   public final val participatedSize: Int
      public final get() {
         return this.participated.size()
      }


   public fun joinChannel(join: ILink11Member) {
      if (join is TileUYK43_CD
         && !join as TileUYK43_CD.func_145831_w().field_72995_K
         )
       {
         join as TileUYK43_CD.setErAccess(this.masterCD.getErAccess())
      }

      this.participated.add(join)
   }

   public fun withdrawalChannel(withdrawal: ILink11Member) {
      if (withdrawal is TileUYK43_CD) {
         withdrawal as TileUYK43_CD.setErAccess(ServerEntityRadarAccess(withdrawal as TileUYK43_CD))
      }

      this.participated.remove(withdrawal)
   }

   public fun withdrawlAll(masterCD: TileUYK43_CD) {
      if (Intrinsics.areEqual(this.masterCD, masterCD)) {
         val var3: java.util.Iterator = this.participated.iterator()

         while (var3.hasNext()) {
            val menber: ILink11Member = var3.next() as ILink11Member
            if (!Intrinsics.areEqual(menber, masterCD)) {
               menber.setLink11SettingForcibly(Link11Mode.Single, 0)
            }
         }
      }
   }

   init {
      Intrinsics.checkParameterIsNotNull(masterCD, "masterCD")
      super()
      this.masterCD = masterCD
      this.participated = ArrayList<>()
      this.participated.add(this.masterCD)
   }
}
