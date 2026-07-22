package com.gitlab.minecraft_defense_force.asm.radar.lsd

import com.gitlab.minecraft_defense_force.asm.toolStruct.IParallelModelLoad
import cpw.mods.fml.relauncher.Side
import cpw.mods.fml.relauncher.SideOnly
import kotlin.jvm.internal.Intrinsics
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer
import net.minecraft.tileentity.TileEntity

@SideOnly(Side.CLIENT)
public class LSDRenderer : TileEntitySpecialRenderer, IParallelModelLoad {
   private final val modelRadarGui: LSDModel = LSDModel()

   fun func_147500_a(tE: TileEntity, x: Double, y: Double, z: Double, tick: Float) {
      this.modelRadarGui.render(tE as TileLSD, x, y, z)
   }

   public override fun loadModel() {
      this.modelRadarGui.loadModels_and_setFlag()
   }
}
