package com.gitlab.minecraft_defense_force.asm.machineI.uyk43

import com.gitlab.minecraft_defense_force.asm.toolStruct.IParallelModelLoad
import cpw.mods.fml.relauncher.Side
import cpw.mods.fml.relauncher.SideOnly
import kotlin.jvm.internal.Intrinsics
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer
import net.minecraft.tileentity.TileEntity

@SideOnly(Side.CLIENT)
public class UYK43Renderer : TileEntitySpecialRenderer, IParallelModelLoad {
   private final val model: UYK43Model = UYK43Model()

   fun func_147500_a(tE: TileEntity, x: Double, y: Double, z: Double, tick: Float) {
      if (tE is TileUYK43) {
         this.model.render(tE, x, y, z)
      }
   }

   public override fun loadModel() {
      this.model.loadModels_and_setFlag()
   }
}
