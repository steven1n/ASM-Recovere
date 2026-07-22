package com.gitlab.minecraft_defense_force.asm.gui.radarGui

import com.gitlab.minecraft_defense_force.asm.ASMDebug
import com.gitlab.minecraft_defense_force.asm.gui.newGui.GuiElement
import com.gitlab.minecraft_defense_force.asm.radarEntity.client.ClientRadarEntityData
import com.gitlab.minecraft_defense_force.asm.radarEntity.client.ComplexClientRadarEntityData
import com.gitlab.minecraft_defense_force.asm.radarEntity.client.SingleClientRadarEntityData
import com.gitlab.minecraft_defense_force.asm.vector.Vec2D
import com.gitlab.minecraft_defense_force.asm.vector.Vec3D
import java.util.ArrayList
import java.util.Arrays
import kotlin.jvm.internal.Intrinsics
import net.minecraft.client.Minecraft
import net.minecraft.client.gui.FontRenderer
import net.minecraft.client.renderer.texture.TextureManager
import net.minecraft.util.ResourceLocation
import org.lwjgl.opengl.GL11

public class NRadarEntityInfo : GuiElement {
   public open val size: Vec2D = Vec2D(68, 80)

   public final var entityData: ClientRadarEntityData?
      public final set(value) {
         if (!Intrinsics.areEqual(this.entityData, value)
            || value != null
               && !Intrinsics.areEqual(this._position, value.getEntityPos())) {
            this.entityData = value
            if (value != null) {
               this._trNo = value.getTrNo()
               this._name = value.getEntityName()
               this._position = value.getEntityPos()
            } else {
               this._trNo = -1
               this._name = null as java.lang.String
               this._position = null as Vec3D
            }
         }
      }


   private final var _trNo: Int = -1
   private final var _name: String?
   private final var _position: Vec3D?

   public final var trNo: Int
      public final get() {
         return this._trNo
      }

      public final set(value) {
         this.setEntityData(null as ClientRadarEntityData)
         this._trNo = value
      }


   public final var name: String?
      public final get() {
         return this._name
      }

      public final set(value) {
         this.setEntityData(null as ClientRadarEntityData)
         this._name = value
      }


   public final var position: Vec3D?
      public final get() {
         return this._position
      }

      public final set(value) {
         this.setEntityData(null as ClientRadarEntityData)
         this._position = value
      }


   protected override fun drawInternal() {
      GL11.glColor4d(1.0, 1.0, 1.0, 1.0)
      this.getMinecraft().func_110434_K().func_110577_a(ResourceLocation("aegissystemmod", "textures/gui/entity-info-background.png"))
      GL11.glBegin(7)
      GL11.glTexCoord2d(0.0, 0.0)
      GL11.glVertex2d(0.0, 0.0)
      GL11.glTexCoord2d(0.0, 1.0)
      GL11.glVertex2d(0.0, this.getSize()
            .y)
      GL11.glTexCoord2d(1.0, 1.0)
      GL11.glVertex2d(this.getSize()
            .x, this.getSize()
            .y)
      GL11.glTexCoord2d(1.0, 0.0)
      GL11.glVertex2d(this.getSize()
            .x, 0.0)
      GL11.glEnd()
      if (this.getTrNo() != -1) {
         this.drawStringAlignBack(18, 3, 0, false, "TrNo")
         val position: Array<Any> = arrayOf(
            Integer.valueOf(this.getTrNo())
         )
         val var10000: java.lang.String = String.format("%4d", Arrays.copyOf(position, position.length))
         NRadarEntityInfo.drawStringAlignBack$default(this, 64, 3, 0, false, var10000, 12, null)
      }

      val var30: java.lang.String = this.getName()
      if (var30 != null) {
         this.drawStringAlignBack(18, 19, 0, false, "Name")
         NRadarEntityInfo.drawString$default(this, 22, 19, 0, false, var30, 12, null)
      }

      val var31: Vec3D = this.getPosition()
      if (var31 != null) {
         this.drawStringAlignBack(18, 34, 0, false, "x")
         this.drawStringAlignBack(18, 50, 0, false, "y")
         this.drawStringAlignBack(18, 67, 0, false, "z")
         var `$i$f$complexDebugGui`: Array<Any> = arrayOf(
            Double.valueOf(var31.x)
         )
         var var62: java.lang.String = String.format("%.2f", Arrays.copyOf(`$i$f$complexDebugGui`, `$i$f$complexDebugGui`.length))
         NRadarEntityInfo.drawStringAlignBack$default(this, 64, 34, 0, false, var62, 12, null)
         `$i$f$complexDebugGui` = arrayOf(
            Double.valueOf(var31.y)
         )
         var62 = String.format("%.2f", Arrays.copyOf(`$i$f$complexDebugGui`, `$i$f$complexDebugGui`.length))
         NRadarEntityInfo.drawStringAlignBack$default(this, 64, 50, 0, false, var62, 12, null)
         `$i$f$complexDebugGui` = arrayOf(
            Double.valueOf(var31.z)
         )
         var62 = String.format("%.2f", Arrays.copyOf(`$i$f$complexDebugGui`, `$i$f$complexDebugGui`.length))
         NRadarEntityInfo.drawStringAlignBack$default(this, 64, 67, 0, false, var62, 12, null)
      }

      if (ASMDebug.INSTANCE.getComplexDebugGuiEnabled()) {
         if (this.entityData == null) {
            return
         }

         if (this.entityData is SingleClientRadarEntityData) {
            val var65: ComplexClientRadarEntityData = this.entityData as SingleClientRadarEntityData.getRegisterComplex()
            if (var65 == null) {
               return
            }

            this.drawString(
               6,
               -13,
               0,
               false,
               StringBuilder().append("in complex: ").append(var65.getTrNo()).toString()
            )
         } else if (this.entityData is ComplexClientRadarEntityData) {
            val `$this$map$iv`: java.lang.Iterable = this.entityData as ComplexClientRadarEntityData.getEntityList()
            val `destination$iv$iv`: java.util.Collection = ArrayList(
               CollectionsKt.collectionSizeOrDefault(`$this$map$iv`, 10)
            )
            val var18: java.util.Iterator = `$this$map$iv`.iterator()

            while (var18.hasNext()) {
               `destination$iv$iv`.add(Integer.valueOf(var18.next() as SingleClientRadarEntityData.getTrNo()))
            }

            this.drawString(
               6,
               -27,
               16777215,
               false,
               CollectionsKt.joinToString$default(`destination$iv$iv` as java.util.List, null, null, null, 0, null, null, 63, null)
            )
            this.drawString(6, -13, 0, false, "a complex")
         }
      }
   }

   private fun drawString(x: Int, y: Int, color: Int = 14737632, shadow: Boolean = false, str: String) {
      this.getFontRenderer().func_85187_a(str, x, y, color, shadow)
   }

   private fun drawStringAlignBack(x: Int, y: Int, color: Int = 14737632, shadow: Boolean = false, str: String) {
      this.getFontRenderer().func_85187_a(str, x
            - this.getFontRenderer().func_78256_a(str), y, color, shadow)
   }
}
