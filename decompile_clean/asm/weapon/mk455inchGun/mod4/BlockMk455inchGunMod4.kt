package com.gitlab.minecraft_defense_force.asm.weapon.mk455inchGun.mod4

import com.gitlab.minecraft_defense_force.asm.cable.CableConnectableInfo
import com.gitlab.minecraft_defense_force.asm.cable.SignalKind
import com.gitlab.minecraft_defense_force.asm.weapon.mk455inchGun.BlockMk455inchGunBase
import kotlin.jvm.internal.Intrinsics
import net.minecraft.tileentity.TileEntity
import net.minecraft.world.IBlockAccess
import net.minecraft.world.World

public object BlockMk455inchGunMod4 : BlockMk455inchGunBase {
   @JvmStatic
   public BlockMk455inchGunMod4 INSTANCE;

   public override fun getInfo(world: IBlockAccess, x: Int, y: Int, z: Int): CableConnectableInfo {
      return CableConnectableInfo(SignalKind.White)
   }

   fun func_149915_a(world: World, metadata: Int): TileEntity {
      TileMk455inchGunMod4() as TileEntity
   }

   @JvmStatic
   fun {
      val var0: BlockMk455inchGunMod4 = BlockMk455inchGunMod4()
      INSTANCE = var0
      var0.func_149663_c("Mk45_mod4")
      var0.func_149658_d("aegissystemmod:mk45_5inch_gun")
   }
}
