package com.gitlab.minecraft_defense_force.asm.radar.spy1d_V5

import com.gitlab.minecraft_defense_force.asm.toolStruct.IParallelModelLoad
import cpw.mods.fml.relauncher.Side
import cpw.mods.fml.relauncher.SideOnly
import kotlin.jvm.internal.Intrinsics
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer
import net.minecraft.tileentity.TileEntity

@SideOnly(Side.CLIENT)
public class SPY1DV5Renderer : TileEntitySpecialRenderer, IParallelModelLoad {
   private final val modelSPY1D: SPY1DV5Model = SPY1DV5Model()

   fun func_147500_a(tE: TileEntity, x: Double, y: Double, z: Double, tick: Float) {
      this.modelSPY1D.render(tE as TileSPY1DV5, x, y, z)
   }

   public override fun loadModel() {
      this.modelSPY1D.loadModels_and_setFlag()
   }
}
