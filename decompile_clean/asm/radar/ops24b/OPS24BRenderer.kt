package com.gitlab.minecraft_defense_force.asm.radar.ops24b

import com.gitlab.minecraft_defense_force.asm.toolStruct.IParallelModelLoad
import cpw.mods.fml.relauncher.Side
import cpw.mods.fml.relauncher.SideOnly
import kotlin.jvm.internal.Intrinsics
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer
import net.minecraft.tileentity.TileEntity

@SideOnly(Side.CLIENT)
public class OPS24BRenderer : TileEntitySpecialRenderer, IParallelModelLoad {
   private final val modelOPS24B: OPS24BModel = OPS24BModel()

   fun func_147500_a(tE: TileEntity, x: Double, y: Double, z: Double, tick: Float) {
      this.modelOPS24B.render(tE as TileOPS24B, x, y, z)
   }

   public override fun loadModel() {
      this.modelOPS24B.loadModels_and_setFlag()
   }
}
