package com.gitlab.minecraft_defense_force.asm.machineO.bmdRUHF

import com.gitlab.minecraft_defense_force.asm.toolStruct.IParallelModelLoad
import cpw.mods.fml.relauncher.Side
import cpw.mods.fml.relauncher.SideOnly
import kotlin.jvm.internal.Intrinsics
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer
import net.minecraft.tileentity.TileEntity

@SideOnly(Side.CLIENT)
public class BMDRRenderer : TileEntitySpecialRenderer, IParallelModelLoad {
   private final val model: BMDRModel = BMDRModel()

   fun func_147500_a(tE: TileEntity, x: Double, y: Double, z: Double, tick: Float) {
      this.model.render(tE as TileBMDR, x, y, z)
   }

   public override fun loadModel() {
      this.model.loadModels_and_setFlag()
   }
}
