package com.gitlab.minecraft_defense_force.asm.cable

import kotlin.jvm.internal.Intrinsics
import net.minecraft.tileentity.TileEntity

@PublishedApi
internal final var _nullSetReset: ThreadLocal<Boolean> = ThreadLocal()

public fun <Master, Slave> Slave.SlavePort(): SlavePort<Master, Slave>
   where Master : TileEntity
   
   Master : ICableUpdateTile
   
   Slave : TileEntity
   
   Slave : ICableUpdateTile
{
   return SlavePort(`$this$SlavePort`, false, 2, null)
}

public fun <Master, Slave> Slave.InfinitySlavePorts(): InfinitySlavePorts<Master, Slave>
   where Master : TileEntity
   
   Master : ICableUpdateTile
   
   Slave : TileEntity
   
   Slave : ICableUpdateTile
{
   return InfinitySlavePorts(`$this$InfinitySlavePorts`)
}

private fun nullSetReset(): Boolean {
   val var10000: java.lang.Boolean = _nullSetReset.get() as java.lang.Boolean
   return var10000 != null && var10000.booleanValue()
}
