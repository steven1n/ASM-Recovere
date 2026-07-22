package com.gitlab.minecraft_defense_force.asm.radarEntity.client

import com.gitlab.minecraft_defense_force.asm.radarEntity.server.ComplexServerRadarEntityData
import com.gitlab.minecraft_defense_force.asm.radarEntity.server.ServerRadarEntityData
import com.gitlab.minecraft_defense_force.asm.radarEntity.server.SingleServerRadarEntityData
import kotlin.jvm.internal.Intrinsics

public fun ClientRadarEntityData(server: ServerRadarEntityData): ClientRadarEntityData {
   val var10000: ClientRadarEntityData
   if (server is ComplexServerRadarEntityData) {
      var10000 = ComplexClientRadarEntityData(server as ComplexServerRadarEntityData)
   } else {
      if (server !is SingleServerRadarEntityData) {
         throw NoWhenBranchMatchedException()
      }

      var10000 = SingleClientRadarEntityData(server as SingleServerRadarEntityData)
   }

   return var10000
}
