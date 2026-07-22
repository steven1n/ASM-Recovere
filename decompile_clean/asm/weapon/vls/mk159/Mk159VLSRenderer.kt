package com.gitlab.minecraft_defense_force.asm.weapon.vls.mk159

import com.gitlab.minecraft_defense_force.asm.toolStruct.IParallelModelLoad
import com.gitlab.minecraft_defense_force.asm.weapon.vls.TileVLS
import cpw.mods.fml.relauncher.Side
import cpw.mods.fml.relauncher.SideOnly
import kotlin.jvm.internal.Intrinsics
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer
import net.minecraft.tileentity.TileEntity

@SideOnly(Side.CLIENT)
public class Mk159VLSRenderer : TileEntitySpecialRenderer, IParallelModelLoad {
   private final val model: Mk159VLSModel = Mk159VLSModel()

   fun func_147500_a(tE: TileEntity, x: Double, y: Double, z: Double, tick: Float) {
      this.model.render(tE as TileVLS, x, y, z)
   }

   public override fun loadModel() {
      this.model.loadModels_and_setFlag()
   }
}
