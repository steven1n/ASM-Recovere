package com.gitlab.minecraft_defense_force.asm.machineI.cicClearBoard

import com.gitlab.minecraft_defense_force.asm.toolStruct.IParallelModelLoad
import cpw.mods.fml.relauncher.Side
import cpw.mods.fml.relauncher.SideOnly
import kotlin.jvm.internal.Intrinsics
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer
import net.minecraft.tileentity.TileEntity

@SideOnly(Side.CLIENT)
public class ClearBoardRenderer : TileEntitySpecialRenderer, IParallelModelLoad {
   private final val modelElClearBoard: ClearBoardModel = ClearBoardModel()

   fun func_147500_a(tE: TileEntity, x: Double, y: Double, z: Double, tick: Float) {
      this.modelElClearBoard.render(tE as TileClearBoard, x, y, z)
   }

   public override fun loadModel() {
      this.modelElClearBoard.loadModels_and_setFlag()
   }
}
