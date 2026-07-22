package com.gitlab.minecraft_defense_force.asm.machineO.nolQ2

import com.gitlab.minecraft_defense_force.asm.toolStruct.IParallelModelLoad
import cpw.mods.fml.relauncher.Side
import cpw.mods.fml.relauncher.SideOnly
import kotlin.jvm.internal.Intrinsics
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer
import net.minecraft.tileentity.TileEntity

@SideOnly(Side.CLIENT)
public class NOLQ2Renderer : TileEntitySpecialRenderer, IParallelModelLoad {
   private final val modelNOLQ2: NOLQ2Model = NOLQ2Model()

   fun func_147500_a(tE: TileEntity, x: Double, y: Double, z: Double, tick: Float) {
      this.modelNOLQ2.render(tE as TileNOLQ2, x, y, z)
   }

   public override fun loadModel() {
      this.modelNOLQ2.loadModels_and_setFlag()
   }
}
