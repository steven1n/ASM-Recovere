package com.gitlab.minecraft_defense_force.asm.cable

import net.minecraft.world.IBlockAccess

public interface ICableConnectableBlock {
   public abstract fun getInfo(world: IBlockAccess, x: Int, y: Int, z: Int): CableConnectableInfo {
   }
}
