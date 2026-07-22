package com.gitlab.minecraft_defense_force.asm.toolStruct

import com.gitlab.minecraft_defense_force.asm.weapon.vls.Module
import com.gitlab.minecraft_defense_force.asm.weapon.vls.TileVLS
import kotlin.jvm.internal.Intrinsics

public class VlsModuleCell(tileV: TileVLS, module: Module, cellNumber: Int) {
   public final val tileV: TileVLS
   public final val module: Module
   public final val cellNumber: Int

   init {
      Intrinsics.checkParameterIsNotNull(tileV, "tileV")
      Intrinsics.checkParameterIsNotNull(module, "module")
      super()
      this.tileV = tileV
      this.module = module
      this.cellNumber = cellNumber
   }
}
