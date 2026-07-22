package com.gitlab.minecraft_defense_force.asm.machineI.uyk44

import com.gitlab.minecraft_defense_force.asm.cable.ICableUpdateTile
import com.gitlab.minecraft_defense_force.asm.cable.SlavePort
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.TileUYK43_CD
import net.minecraft.tileentity.TileEntity

public interface IGunController<Me extends TileEntity & ICableUpdateTile & IGunController<Me>> {
   public val uyk44GunPorts: Sequence<SlavePort<TileUYK44GunFCS, Any>>

   public val uyk43Cd: TileUYK43_CD?
}
