package com.gitlab.minecraft_defense_force.asm.machineI.electric

import com.gitlab.minecraft_defense_force.asm.toolStruct.IParallelModelLoad
import cpw.mods.fml.relauncher.Side
import cpw.mods.fml.relauncher.SideOnly
import kotlin.jvm.internal.Intrinsics
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer
import net.minecraft.tileentity.TileEntity

@SideOnly(Side.CLIENT)
public class ElectricRenderer : TileEntitySpecialRenderer, IParallelModelLoad {
   private final val modelElectric: ElectricModel = ElectricModel()

   fun func_147500_a(tE: TileEntity, x: Double, y: Double, z: Double, tick: Float) {
      this.modelElectric.render(tE as TileElectric, x, y, z)
   }

   public override fun loadModel() {
      this.modelElectric.loadModels_and_setFlag()
   }
}
