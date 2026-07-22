package com.gitlab.minecraft_defense_force.asm.radar

import com.gitlab.minecraft_defense_force.asm.vector.Vec3D
import net.minecraft.entity.Entity

public interface IRadarAntenna {
   public abstract fun canSeeEntityAt(pos: Vec3D, entity: Entity): Boolean {
   }
}
