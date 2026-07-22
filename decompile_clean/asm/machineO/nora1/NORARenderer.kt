package com.gitlab.minecraft_defense_force.asm.machineO.nora1

import com.gitlab.minecraft_defense_force.asm.toolStruct.IParallelModelLoad
import cpw.mods.fml.relauncher.Side
import cpw.mods.fml.relauncher.SideOnly
import kotlin.jvm.internal.Intrinsics
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer
import net.minecraft.tileentity.TileEntity

@SideOnly(Side.CLIENT)
public class NORARenderer : TileEntitySpecialRenderer, IParallelModelLoad {
   private final val modelNORA: NORAModel = NORAModel()

   fun func_147500_a(tE: TileEntity, x: Double, y: Double, z: Double, tick: Float) {
      this.modelNORA.render(tE as TileNORA, x, y, z)
   }

   public override fun loadModel() {
      this.modelNORA.loadModels_and_setFlag()
   }
}
