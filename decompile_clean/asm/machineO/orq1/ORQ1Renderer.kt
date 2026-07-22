package com.gitlab.minecraft_defense_force.asm.machineO.orq1

import com.gitlab.minecraft_defense_force.asm.toolStruct.IParallelModelLoad
import cpw.mods.fml.relauncher.Side
import cpw.mods.fml.relauncher.SideOnly
import kotlin.jvm.internal.Intrinsics
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer
import net.minecraft.tileentity.TileEntity

@SideOnly(Side.CLIENT)
public class ORQ1Renderer : TileEntitySpecialRenderer, IParallelModelLoad {
   private final val modelORQ1: ORQ1Model = ORQ1Model()

   fun func_147500_a(tE: TileEntity, x: Double, y: Double, z: Double, tick: Float) {
      this.modelORQ1.render(tE as TileORQ1, x, y, z)
   }

   public override fun loadModel() {
      this.modelORQ1.loadModels_and_setFlag()
   }
}
