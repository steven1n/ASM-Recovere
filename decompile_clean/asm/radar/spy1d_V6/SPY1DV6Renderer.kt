package com.gitlab.minecraft_defense_force.asm.radar.spy1d_V6

import com.gitlab.minecraft_defense_force.asm.toolStruct.IParallelModelLoad
import cpw.mods.fml.relauncher.Side
import cpw.mods.fml.relauncher.SideOnly
import kotlin.jvm.internal.Intrinsics
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer
import net.minecraft.tileentity.TileEntity

@SideOnly(Side.CLIENT)
public class SPY1DV6Renderer : TileEntitySpecialRenderer, IParallelModelLoad {
   private final val modelSPY1D: SPY1DV6Model = SPY1DV6Model()

   fun func_147500_a(tE: TileEntity, x: Double, y: Double, z: Double, tick: Float) {
      this.modelSPY1D.render(tE as TileSPY1DV6, x, y, z)
   }

   public override fun loadModel() {
      this.modelSPY1D.loadModels_and_setFlag()
   }
}
