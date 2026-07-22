package com.gitlab.minecraft_defense_force.asm.missile

import com.gitlab.minecraft_defense_force.asm.enums.LaunchableMissileType
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.TileUYK43_CD
import com.gitlab.minecraft_defense_force.asm.toolStruct.MissileId
import com.gitlab.minecraft_defense_force.asm.weapon.vls.TileVLS

public class MissileQueItem(missileID: MissileId, target: MissileTarget, tileCD: TileUYK43_CD, tileV: TileVLS, Cell: Int, type: LaunchableMissileType?) : MissileQueItem(
      missileID, target, tileCD, tileV, Cell, type
   ) {
   private final val cell: Int
   private final var wait: Int
   private final val missileID: MissileId
   private final val target: MissileTarget
   private final val tileCD: TileUYK43_CD
   private final val tileV: TileVLS
   private final val type: LaunchableMissileType?

   public fun tick() {
      val var1: Int = this.wait
      this.wait += -1
      if (this.wait <= 0) {
         if (this.target is MissileTargetEntityServer) {
            this.tileCD.launchSer-z0bKyrA(this.tileV, this.missileID, this.target as MissileTargetEntityServer.getTarget(), this.cell, this.type)
         } else if (this.target is MissileTargetPosition) {
            this.tileCD.launchSer-X-OsdEY(this.tileV, this.missileID, this.target as MissileTargetPosition.getTarget(), this.cell, this.type)
         }

         this.tileCD.removeMQI(this)
      }
   }

   fun MissileQueItem(missileID: Int, target: MissileTarget, tileCD: TileUYK43_CD, tileV: TileVLS, Cell: Int, type: LaunchableMissileType) {
      this.missileID = missileID
      this.target = target
      this.tileCD = tileCD
      this.tileV = tileV
      this.type = type
      this.cell = Cell
      this.wait = 80
   }
}
