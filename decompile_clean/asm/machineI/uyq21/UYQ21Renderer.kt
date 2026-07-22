package com.gitlab.minecraft_defense_force.asm.machineI.uyq21

import com.gitlab.minecraft_defense_force.asm.toolStruct.IParallelModelLoad
import cpw.mods.fml.relauncher.Side
import cpw.mods.fml.relauncher.SideOnly
import kotlin.jvm.internal.Intrinsics
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer
import net.minecraft.tileentity.TileEntity

@SideOnly(Side.CLIENT)
public class UYQ21Renderer : TileEntitySpecialRenderer, IParallelModelLoad {
   private final val model: UYQ21Model = UYQ21Model()

   fun func_147500_a(tE: TileEntity, x: Double, y: Double, z: Double, tick: Float) {
      this.model.render(tE as TileUYQ21, x, y, z)
   }

   public override fun loadModel() {
      this.model.loadModels_and_setFlag()
   }
}
