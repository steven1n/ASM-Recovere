package com.gitlab.minecraft_defense_force.asm.weapon.vls

import com.gitlab.minecraft_defense_force.asm.vector.Vec3D

public interface IVLSData {
   public abstract fun getCellFlueGasNam(cell: Int): Int {
   }

   public abstract fun getFlueGasPos(cell: Int): Array<Vec3D> {
   }

   public abstract fun getCellPos(cell: Int): Vec3D {
   }
}
