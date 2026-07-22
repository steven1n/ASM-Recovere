package com.gitlab.minecraft_defense_force.asm.toolStruct

import com.gitlab.minecraft_defense_force.asm.block.seat.EntitySeat
import net.minecraft.tileentity.TileEntity

public interface ISeat {
   public val tileEntity: TileEntity

   public var seat: EntitySeat?
      internal final set

   public val seats: Array<EntitySeat>?

   public abstract fun setSeat(id: Int, seat: EntitySeat) {
   }
}
