package com.gitlab.minecraft_defense_force.asm.modelLoader

import cpw.mods.fml.relauncher.Side
import cpw.mods.fml.relauncher.SideOnly

@SideOnly(Side.CLIENT)
public class TextureCoordinate @JvmOverloads  public constructor(u: Float, v: Float, w: Float = 0.0F) {
   public final val u: Float
   public final val v: Float
   public final val w: Float

   init {
      this.u = u
      this.v = v
      this.w = w
   }

   @JvmOverloads
   fun TextureCoordinate(u: Float, v: Float) {
      this(u, v, 0.0F, 4, null)
   }
}
