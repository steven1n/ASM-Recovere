package com.gitlab.minecraft_defense_force.asm.weapon.mk455inchGun.mod4

import com.gitlab.minecraft_defense_force.asm.toolStruct.IParallelModelLoad
import com.gitlab.minecraft_defense_force.asm.weapon.mk455inchGun.TileMk455inchGunBase
import cpw.mods.fml.relauncher.Side
import cpw.mods.fml.relauncher.SideOnly
import kotlin.jvm.internal.Intrinsics
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer
import net.minecraft.tileentity.TileEntity

@SideOnly(Side.CLIENT)
public class Mk455inchGunMod4Renderer : TileEntitySpecialRenderer, IParallelModelLoad {
   private final val model: Mk455inchGunMod4Model = Mk455inchGunMod4Model()

   fun func_147500_a(tE: TileEntity, x: Double, y: Double, z: Double, tick: Float) {
      this.model.render(tE as TileMk455inchGunBase, x, y, z)
   }

   public override fun loadModel() {
      this.model.loadModels_and_setFlag()
   }
}
