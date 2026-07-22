package com.gitlab.minecraft_defense_force.asm.weapon.mk141HMLauncher

import com.gitlab.minecraft_defense_force.asm.toolStruct.IParallelModelLoad
import cpw.mods.fml.relauncher.Side
import cpw.mods.fml.relauncher.SideOnly
import kotlin.jvm.internal.Intrinsics
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer
import net.minecraft.tileentity.TileEntity

@SideOnly(Side.CLIENT)
public class HMLauncherRenderer : TileEntitySpecialRenderer, IParallelModelLoad {
   private final val modelRadar: HMLauncherModel = HMLauncherModel()

   fun func_147500_a(tE: TileEntity, x: Double, y: Double, z: Double, tick: Float) {
      this.modelRadar.render(tE as TileHMLauncher, x, y, z)
   }

   public override fun loadModel() {
      this.modelRadar.loadModels_and_setFlag()
   }
}
