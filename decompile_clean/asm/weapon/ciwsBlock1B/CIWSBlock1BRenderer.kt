package com.gitlab.minecraft_defense_force.asm.weapon.ciwsBlock1B

import com.gitlab.minecraft_defense_force.asm.toolStruct.IParallelModelLoad
import cpw.mods.fml.relauncher.Side
import cpw.mods.fml.relauncher.SideOnly
import kotlin.jvm.internal.Intrinsics
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer
import net.minecraft.tileentity.TileEntity

@SideOnly(Side.CLIENT)
public class CIWSBlock1BRenderer : TileEntitySpecialRenderer, IParallelModelLoad {
   private final val model: CIWSBlock1BModel = CIWSBlock1BModel()

   fun func_147500_a(tE: TileEntity, x: Double, y: Double, z: Double, tick: Float) {
      this.model.render(tE as TileCIWSBlock1B, x, y, z)
   }

   public override fun loadModel() {
      this.model.loadModels_and_setFlag()
   }
}
