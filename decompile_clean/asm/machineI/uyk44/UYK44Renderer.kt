package com.gitlab.minecraft_defense_force.asm.machineI.uyk44

import com.gitlab.minecraft_defense_force.asm.toolStruct.IParallelModelLoad
import cpw.mods.fml.relauncher.Side
import cpw.mods.fml.relauncher.SideOnly
import kotlin.jvm.internal.Intrinsics
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer
import net.minecraft.tileentity.TileEntity

@SideOnly(Side.CLIENT)
public class UYK44Renderer : TileEntitySpecialRenderer, IParallelModelLoad {
   private final val model: UYK44Model = UYK44Model()

   fun func_147500_a(tE: TileEntity, x: Double, y: Double, z: Double, tick: Float) {
      if (tE is TileUYK44) {
         this.model.render(tE, x, y, z)
      }
   }

   public override fun loadModel() {
      this.model.loadModels_and_setFlag()
   }
}
