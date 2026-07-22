package com.gitlab.minecraft_defense_force.asm.gui.radarGui

import com.gitlab.minecraft_defense_force.asm.radarEntity.client.ClientRadarEntityData
import com.gitlab.minecraft_defense_force.asm.toolStruct.GLTool
import com.gitlab.minecraft_defense_force.asm.vector.Vec3D
import kotlin.jvm.internal.Intrinsics
import org.lwjgl.opengl.GL11

public class CrossIconRadarElement private constructor(target: ClientRadarEntityData?, pos: Vec3D) : IRadarElement {
   public final val color: Int = 16711680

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
      GL11.glDisable(3553)
      GL11.glLineWidth(3.0F)
      GLTool.INSTANCE.glColorARGBWithAutoAlpha(this.color)
      GL11.glBegin(1)
      GL11.glVertex2i(-64 / 2, -64 / 2)
      GL11.glVertex2i(64 / 2, 64 / 2)
      GL11.glVertex2i(64 / 2, -64 / 2)
      GL11.glVertex2i(-64 / 2, 64 / 2)
      GL11.glEnd()
      GL11.glEnable(3553)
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
}
