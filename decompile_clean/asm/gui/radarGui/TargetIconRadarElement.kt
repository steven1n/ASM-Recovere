package com.gitlab.minecraft_defense_force.asm.gui.radarGui

import com.gitlab.minecraft_defense_force.asm.radarEntity.client.ClientRadarEntityData
import com.gitlab.minecraft_defense_force.asm.toolStruct.GLTool
import com.gitlab.minecraft_defense_force.asm.vector.Vec3D
import kotlin.jvm.internal.Intrinsics
import net.minecraft.client.Minecraft
import net.minecraft.client.renderer.texture.TextureManager
import net.minecraft.util.ResourceLocation
import org.lwjgl.opengl.GL11

public class TargetIconRadarElement private constructor(target: ClientRadarEntityData?, pos: Vec3D) : IRadarElement {
   public final var color: Int
      internal set

   public open var position: Vec3D
      public open get() {
         if (this.target != null) {
            val var10000: Vec3D = this.target.getEntityPos()
            if (var10000 != null) {
               return var10000
            }
         }

         return this.position
      }

      public open set(value) {
         this.target = null as ClientRadarEntityData
         this.position = value
      }


   public final var target: ClientRadarEntityData?
      internal set

   public override fun render(on: NRadarGuiElement) {
      GL11.glScaled((double)1 / (on.getMagnificationRate() * (double)120), (double)1 / (on.getMagnificationRate() * (double)120), 1.0)
      val var10000: Minecraft = Minecraft.func_71410_x()
      var10000.func_110434_K().func_110577_a(targetTexture)
      GLTool.INSTANCE.glColorARGBWithAutoAlpha(this.color)
      GLTool.INSTANCE.drawTexturedModalRect(-128, -128, 0, 0, 255, 255)
   }

   init {
      this.target = target
      this.color = 16711680
      this.position = pos
   }

   public constructor(target: ClientRadarEntityData?) : this(target, Vec3D(0, 0, 0))
   public constructor(pos: Vec3D) : Intrinsics.checkParameterIsNotNull(pos, "pos") {
      this(null, pos)
   }

   public companion object {
      private final val targetTexture: ResourceLocation
   }
}
