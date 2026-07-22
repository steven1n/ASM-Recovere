package com.gitlab.minecraft_defense_force.asm.gui.radarGui

import com.gitlab.minecraft_defense_force.asm.ASMDebug
import com.gitlab.minecraft_defense_force.asm.ASMProxy
import com.gitlab.minecraft_defense_force.asm.ModAegisSystem
import com.gitlab.minecraft_defense_force.asm.gui.newGui.GuiElement
import com.gitlab.minecraft_defense_force.asm.radarEntity.Ally
import com.gitlab.minecraft_defense_force.asm.radarEntity.IRadarEntityData
import com.gitlab.minecraft_defense_force.asm.radarEntity.RadarEntityStatus
import com.gitlab.minecraft_defense_force.asm.radarEntity.TargetKind
import com.gitlab.minecraft_defense_force.asm.radarEntity.client.ClientEntityRadarAccess
import com.gitlab.minecraft_defense_force.asm.radarEntity.client.ClientRadarEntityData
import com.gitlab.minecraft_defense_force.asm.radarEntity.client.ComplexClientRadarEntityData
import com.gitlab.minecraft_defense_force.asm.radarEntity.client.SingleClientRadarEntityData
import com.gitlab.minecraft_defense_force.asm.radarEntity.debugPoint.DebugPointInfo
import com.gitlab.minecraft_defense_force.asm.toolStruct.GLTool
import com.gitlab.minecraft_defense_force.asm.toolStruct.KotlinUtil
import com.gitlab.minecraft_defense_force.asm.vector.Vec2D
import com.gitlab.minecraft_defense_force.asm.vector.Vec3D
import kotlin.jvm.functions.Function0
import kotlin.jvm.internal.Intrinsics
import kotlin.reflect.KProperty
import net.minecraft.client.Minecraft
import net.minecraft.client.gui.FontRenderer
import net.minecraft.client.renderer.Tessellator
import net.minecraft.client.renderer.texture.TextureManager
import net.minecraft.util.ResourceLocation
import org.lwjgl.opengl.GL11

public class NRadarGuiElement : GuiElement {
   public open val size: Vec2D

   public final var radarEnabled: Boolean
      internal set

   public final var trainingMode: Boolean
      internal set

   public final var power: Boolean
      internal set

   public final var playerPos: Vec2D
      internal set

   public final var radarCircleCenterPos: Vec2D
      internal set

   public final var rGuiViewCenter: Vec2D
      internal set

   public final var radarScale: Int
      public final set(value) {
         this.radarScale = value
         this.magnificationRate = 200.0 / value / 10.0
         this.display2RadarRadio = (double)value / 100
      }


   public final var magnificationRate: Double
      private set

   public final var display2RadarRadio: Double
      private set

   public final var showLost: Boolean
      internal set

   public final var showNameTrNo: Boolean
      internal set

   public final var targetColor: Int
      internal set

   public final var statusMessage: String
      internal set

   private final val radarElements: MutableList<List<IRadarElement>>
   private final var leftTime: Int
   private final var hoveringTarget: ClientRadarEntityData?

   public final var mouseTarget: ClientRadarEntityData?
      private set

   public final var clickedTarget: ClientRadarEntityData?
      private set

   private final var mouseDown: Boolean

   public fun setScale(scaleCenter: Vec2D, scale: Int) {
      val mouseInRadarOld: Vec2D = scaleCenter.minus(rGuiDisplayCenter).times(this.display2RadarRadio)
      this.setRadarScale(scale)
      this.rGuiViewCenter = this.rGuiViewCenter.plus(mouseInRadarOld.minus(scaleCenter.minus(rGuiDisplayCenter).times(this.display2RadarRadio)))
   }

   public fun <T : IRadarElement?> radarElementProp(default: T): com.gitlab.minecraft_defense_force.asm.gui.radarGui.NRadarGuiElement.RadarElementProp<T> {
      return (NRadarGuiElement.RadarElementProp<T>)NRadarGuiElement.RadarElementProp<>(var1)
   }

   public fun <T : IRadarElement> radarElementsProp(): com.gitlab.minecraft_defense_force.asm.gui.radarGui.NRadarGuiElement.RadarElementsProp<T> {
      return NRadarGuiElement.RadarElementsProp()
   }

   protected override fun drawInternal() {
      GL11.glTranslated(106.0, 106.0, 0.0)
      GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F)
      this.drawRadarDisplayBackground()
      if (this.power) {
         if (this.radarEnabled) {
            GL11.glDisable(3553)
            GL11.glStencilMask(255)
            GL11.glEnable(2960)
            GL11.glClearStencil(0)
            GL11.glClear(1024)
            GL11.glStencilOp(7680, 7681, 7681)
            GL11.glColorMask(false, false, false, false)
            GL11.glDepthMask(false)
            GL11.glStencilFunc(519, 1, 255)
            GL11.glBegin(7)
            GLTool.INSTANCE.squareVertex(radarBodyAreaLU, radarBodyAreaRD)
            GL11.glEnd()
            GL11.glStencilMask(0)
            GL11.glColorMask(true, true, true, true)
            GL11.glDepthMask(true)
            GL11.glStencilOp(7680, 7680, 7680)
            GL11.glStencilFunc(514, 1, 255)
            GL11.glEnable(3553)
            this.drawRadarDisplayBody()
            GL11.glDisable(2960)
            KotlinUtil.drawCenteredString(this.getFontRenderer(), this.statusMessage, 0.0, 70.0, 0, false)
            if (this.trainingMode) {
               this.drawString("Training Mode", -110, 92, 16744704, false)
            }

            this.drawDirectionAndRadarInfo()
         } else {
            GL11.glScaled(1.3, 1.3, 1.3)
            this.drawString("Connect RadarSystem by Cable!!", -55, 0, 0, false)
         }
      }
   }

   private fun drawRadarDisplayBackground() {
      this.getMinecraft().func_110434_K().func_110577_a(radarBackgroundTexture)
      val tessellator: Tessellator = Tessellator.field_78398_a
      Tessellator.field_78398_a.func_78382_b()
      tessellator.func_78374_a(-106.0, 106.0, 0.0, 0.0, 1.0)
      tessellator.func_78374_a(106.0, 106.0, 0.0, 1.0, 1.0)
      tessellator.func_78374_a(106.0, -106.0, 0.0, 1.0, 0.0)
      tessellator.func_78374_a(-106.0, -106.0, 0.0, 0.0, 0.0)
      tessellator.func_78381_a()
   }

   private fun drawRadarDisplayBody() {
      GL11.glPushMatrix()
      GL11.glScaled((double)100 / (double)this.radarScale, (double)100 / (double)this.radarScale, 1.0)
      GL11.glTranslated(-this.rGuiViewCenter.x, -this.rGuiViewCenter.y, 0.0)
      GL11.glPushMatrix()
      GL11.glTranslated(this.radarCircleCenterPos.x, this.radarCircleCenterPos.y, 0.0)
      GL11.glLineWidth(2.0F)
      this.drawRadarBackground()
      GL11.glPopMatrix()
      GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F)
      val `$this$run`: NRadarGuiElement = this
      GL11.glPushMatrix()
      `$this$run`.drawEntityIcons()
      GL11.glPopMatrix()
      GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F)
      if (this.mouseTarget != null) {
         if (this.mouseTarget == null) {
            Intrinsics.throwNpe()
         }

         this.drawMarkAtEntity(this.mouseTarget, this.targetColor)
      }

      val var12: java.util.Iterator = this.radarElements.iterator()

      while (var12.hasNext()) {
         val var15: java.util.Iterator = var12.next() as java.util.List.iterator()

         while (var15.hasNext()) {
            val var14: IRadarElement = var15.next() as IRadarElement
            val var10000: Vec3D = var14.getPosition()
            if (var10000 != null) {
               GL11.glPushMatrix()
               GL11.glTranslated(var10000.x, var10000.z, 0.0)
               var14.render(this)
               GL11.glPopMatrix()
            }
         }
      }

      this.drawRadarPlayerTriangle()
      GL11.glPopMatrix()
   }

   private fun drawEntityIcons() {
      if (ASMDebug.INSTANCE.getComplexDebugGuiEnabled()) {
         val var4: java.util.Iterator = ModAegisSystem.Companion.getProxy().getRadarData().getEntityList().iterator()

         while (var4.hasNext()) {
            val drawEntityData: ClientRadarEntityData = var4.next() as ClientRadarEntityData
            if (drawEntityData is ComplexClientRadarEntityData) {
               this.drawComplex(drawEntityData as ComplexClientRadarEntityData)
            }
         }
      }

      var var9: java.util.Iterator = ModAegisSystem.Companion.getProxy().getRadarData().getEntityList().iterator()

      while (var9.hasNext()) {
         val var6: ClientRadarEntityData = var9.next() as ClientRadarEntityData
         if (ASMDebug.INSTANCE.getComplexDebugGuiEnabled()
            || var6 !is SingleClientRadarEntityData
            || var6 as SingleClientRadarEntityData.getRegisterComplex()
               == null) {
            this.drawEntityIcon(var6)
         }
      }

      if (this.showNameTrNo) {
         var9 = ModAegisSystem.Companion.getProxy().getRadarData().getEntityList().iterator()

         while (var9.hasNext()) {
            val var7: ClientRadarEntityData = var9.next() as ClientRadarEntityData
            if ((
                  ASMDebug.INSTANCE.getComplexDebugGuiEnabled()
                     || var7 !is SingleClientRadarEntityData
                     || var7 as SingleClientRadarEntityData.getRegisterComplex()
                        == null
               )
               && (
                  var7.getStatus().isVisibleFromRadar()
                     || this.showLost
               )) {
               this.drawTrackNumber(var7)
            }
         }
      }

      val var12: java.util.Iterator = ModAegisSystem.Companion.getProxy().getRadarData().getAllDebugPoint().iterator()

      while (var12.hasNext()) {
         this.drawDebugPoint(
            var12.next() as DebugPointInfo
         )
      }
   }

   private inline fun drawRadarElement(pos: Vec3D, draw: () -> Unit) {
      GL11.glPushMatrix()
      GL11.glTranslated(pos.x, pos.z, 0.0)
      draw.invoke()
      GL11.glPopMatrix()
   }

   private fun drawEntityIcon(drawEntityData: ClientRadarEntityData) {
      GL11.glPushMatrix()
      val `pos$iv`: Vec3D = drawEntityData.getEntityPos()
      GL11.glPushMatrix()
      GL11.glTranslated(`pos$iv`.x, `pos$iv`.z, 0.0)
      if (drawEntityData.getStatus().isVisibleFromRadar()) {
         GL11.glDisable(3553)
GL11.glLineWidth(2.5F)
         when (NRadarGuiElement$WhenMappings.$EnumSwitchMapping$0[drawEntityData.getAlly().ordinal()]) {
            1 -> GL11.glColor4f(0.0F, 0.0F, 1.0F, 1.0F)
            2 -> GL11.glColor4f(0.4F, 1.0F, 0.0F, 1.0F)
            3 -> GL11.glColor4f(1.0F, 0.0F, 0.0F, 1.0F)
            4 -> GL11.glColor4f(1.0F, 1.0F, 0.0F, 1.0F)
            else -> {}
         }

         GL11.glBegin(1)
         GL11.glVertex2d(drawEntityData.getMotionX() * 150.0, drawEntityData.getMotionZ() * 150.0)
         GL11.glVertex2d(0.0, 0.0)
         GL11.glEnd()
         GL11.glEnable(3553)
      }

      GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F)
      GL11.glScaled((double)1 / (this.magnificationRate * (double)120), (double)1 / (this.magnificationRate * (double)120), 1.0)
      if (drawEntityData.getStatus().isVisibleFromRadar()) {
         this.getMinecraft().func_110434_K().func_110577_a(Companion.getRadarIcon(drawEntityData))
         GLTool.INSTANCE.drawTexturedModalRect(-128, -128, 0, 0, 255, 255)
      } else if (this.showLost) {
         GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F)
         this.drawCross()
         GL11.glTranslated(-128.0, 128.0, 0.0)
         GL11.glScaled(36.0, 36.0, 1.0)
         this.drawString("Lost", 0, 0, 16777215, false)
      }

      GL11.glPopMatrix()
      GL11.glPopMatrix()
   }

   private fun drawTrackNumber(drawEntityData: ClientRadarEntityData) {
      val `pos$iv`: Vec3D = drawEntityData.getEntityPos()
      GL11.glPushMatrix()
      GL11.glTranslated(`pos$iv`.x, `pos$iv`.z, 0.0)
      GL11.glScaled(this.display2RadarRadio, this.display2RadarRadio, 1.0)
      val str: java.lang.String = String.valueOf(drawEntityData.getTrNo())
      this.drawString(
         str,
         -this.getMinecraft().field_71466_p.func_78256_a(str)
            / 2,
         -this.getMinecraft()
               .field_71466_p
               .field_78288_b
            - 2,
         0,
         false
      )
      GL11.glPopMatrix()
   }

   private fun drawComplex(complexEntityData: ComplexClientRadarEntityData) {
      GL11.glDisable(3553)
      GL11.glLineWidth(2.5F)
      GL11.glColor4f(1.0F, 0.0F, 1.0F, 1.0F)
      GL11.glBegin(1)
      val var3: java.util.Iterator = complexEntityData.getEntityList().iterator()

      while (var3.hasNext()) {
         val elementEntityData: SingleClientRadarEntityData = var3.next() as SingleClientRadarEntityData
         GL11.glVertex2d(complexEntityData.getEntityX(), complexEntityData.getEntityZ())
         GL11.glVertex2d(elementEntityData.getEntityX(), elementEntityData.getEntityZ())
      }

      GL11.glEnd()
      GL11.glEnable(3553)
   }

   private fun drawDebugPoint(debugPointInfo: DebugPointInfo) {
      val pos: Vec3D = debugPointInfo.component2()
      val name: java.lang.String = debugPointInfo.component3()
      GL11.glPushMatrix()
      GL11.glTranslated(pos.x, pos.z, 0.0)
      GL11.glColor4f(1.0F, 0.5F, 0.5F, 1.0F)
      this.drawCross()
      GL11.glTranslated(128.0, 0.0, 0.0)
      GL11.glScaled(25.0, 25.0, 1.0)
      this.drawString(name, 0, 0, 16711680, false)
      GL11.glPopMatrix()
   }

   private fun drawCross() {
      GL11.glLineWidth(2.5F)
      GL11.glDisable(3553)
      GL11.glBegin(1)
      GL11.glVertex2i(-128 / 2, -128 / 2)
      GL11.glVertex2i(128 / 2, 128 / 2)
      GL11.glVertex2i(128 / 2, -128 / 2)
      GL11.glVertex2i(-128 / 2, 128 / 2)
      GL11.glEnd()
      GL11.glEnable(3553)
   }

   private fun drawRadarBackground() {
      if (this.radarScale < 50000) {
         GLTool.INSTANCE.drawCircle(0.0, 0.0, 2740.0, 255.0F, 150.0F, 100.0F, 80.0F, true)
      }

      GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F)
      var radarSize: Double = 5.0

      while (radarSize < this.radarScale / 3) {
         radarSize *= 10.0
      }

      val d: Double = this.radarScale * 1.6970562748
      val dPosX: Double = Math.abs(this.rGuiViewCenter.x - this.playerPos.x)
      val var19: Double = Math.abs(this.rGuiViewCenter.y - this.playerPos.y)
      var var21: Double = Math.sqrt(dPosX * dPosX + var19 * var19)
      val var24: Double = var21 - d
      var21 = var21 + d
      GL11.glLineWidth(2.0F)
      GL11.glDisable(3553)
      GL11.glBegin(1)
      GL11.glVertex2d(0.0, -var21)
      GL11.glVertex2d(0.0, var21)
      GL11.glVertex2d(-var21, 0.0)
      GL11.glVertex2d(var21, 0.0)
      val var25: Double = var21 * A_30
      val sinR2: Double = var21 * A_60
      GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F)
      GL11.glVertex2d(-sinR2, -var25)
      GL11.glVertex2d(sinR2, var25)
      GL11.glVertex2d(-sinR2, var25)
      GL11.glVertex2d(sinR2, -var25)
      GL11.glVertex2d(-var25, -sinR2)
      GL11.glVertex2d(var25, sinR2)
      GL11.glVertex2d(-var25, sinR2)
      GL11.glVertex2d(var25, -sinR2)
      GL11.glEnd()
      GL11.glEnable(3553)
      var i: Int = (int)(var24 * 5 / radarSize)

      // $VF: Unable to resugar Kotlin loop from Java for loop
      val m: Int = (int)(var21 * 5 / radarSize) + 15
      while (true) {
         if (i <= m) break
         GL11.glLineWidth(if (i % 10 == 0) 3.0F else 2.0F)
         GLTool.INSTANCE.drawCircle(0.0, 0.0, radarSize * (double)i * 0.2, 255.0F, 255.0F, 255.0F, if (i % 10 == 0) 255.0F else (if (i % 5 == 0) 150.0F else 50.0F), false)

         i++
      }
   }

   private fun drawMarkAtEntity(markAt: ClientRadarEntityData, color: Int) {
      this.getMinecraft().func_110434_K().func_110577_a(GUI_TARGET)
      GLTool.INSTANCE.glColorARGBWithAutoAlpha(color)
      val `pos$iv`: Vec3D = markAt.getEntityPos()
      GL11.glPushMatrix()
      GL11.glTranslated(`pos$iv`.x, `pos$iv`.z, 0.0)
      GL11.glScaled((double)1 / (this.magnificationRate * (double)120), (double)1 / (this.magnificationRate * (double)120), 1.0)
      GLTool.INSTANCE.drawTexturedModalRect(-128, -128, 0, 0, 255, 255)
      GL11.glPopMatrix()
   }

   private fun drawRadarPlayerTriangle() {
      val yaw: Float = Minecraft.func_71410_x()
         .field_71439_g
         .field_70177_z
      GL11.glPushMatrix()
      GL11.glTranslated(this.playerPos.x, this.playerPos.y, 0.0)
      GL11.glRotatef(yaw, 0.0F, 0.0F, 1.0F)
      GL11.glScaled((double)1 / this.magnificationRate, (double)1 / this.magnificationRate, 1.0)
      GL11.glColor4f(255.0F, 0.0F, 0.0F, 255.0F)
      GL11.glEnable(3042)
      GL11.glDisable(3553)
      GL11.glEnable(2848)
      GL11.glBlendFunc(770, 771)
      GL11.glBegin(4)
      GL11.glVertex2d(0.0, 1.0)
      GL11.glVertex2d(0.6, -0.8)
      GL11.glVertex2d(-0.6, -0.8)
      GL11.glEnd()
      GL11.glDisable(2848)
      GL11.glEnable(3553)
      GL11.glDisable(3042)
      GL11.glPopMatrix()
   }

   private fun drawDirectionAndRadarInfo() {
      this.drawString("z-/N", -6, -100, 16777215, false)
      this.drawString("z+/S", -6, 90, 16777215, false)
      this.drawString("x-/W", -97, -4, 16777215, false)
      this.drawString("x+/E", 84, -4, 16777215, false)
      this.drawString(
         -98,
         -100,
         16777215,
         false,
         StringBuilder().append("PlayerPos:[").append(this.playerPos.x).append(',').append(this.playerPos.y).append(']').toString()
      )
      this.drawString(
         -98,
         -92,
         16777215,
         false,
         StringBuilder().append("ViewCenter:[").append((int)this.rGuiViewCenter.x).append(',').append((int)this.rGuiViewCenter.y).append(']').toString()
      )
      this.drawString(
         -98,
         -84,
         16777215,
         false,
         StringBuilder().append("Scale:").append((double)this.radarScale * 0.8333333333333334).toString()
      )
   }

   protected override fun mouseScrollInternal(mouseAt: Vec2D, length: Double) {
      var dw: Int = (int)(this.radarScale * length * 0.001)
      if (length > 0 && (int)(this.radarScale * length * 0.001) == 0) {
         dw = 2
      } else if (length < 0 && dw == 0) {
         dw = -1
      }

      this.setScale(mouseAt, RangesKt.coerceIn(this.radarScale + dw, 6, 600000))
   }

   protected override fun mouseDownInternal(mouseAt: Vec2D, button: Int) {
      if (button == 0) {
         this.mouseDown = true
         if (this.hoveringTarget != null) {
            this.clickedTarget = this.hoveringTarget
            this.mouseTarget = this.clickedTarget
            this.leftTime = 0
         } else if (this.clickedTarget != null) {
            this.clickedTarget = null as ClientRadarEntityData
         }
      }
   }

   protected override fun mouseUpAnywhereInternal(mouseAt: Vec2D, button: Int): Boolean {
      if (button != 0) {
         return super.mouseUpAnywhereInternal(mouseAt, button)
      } else if (!this.mouseDown) {
         return super.mouseUpAnywhereInternal(mouseAt, button)
      } else {
         this.mouseDown = false
         return true
      }
   }

   protected override fun mouseMoveAnywhereInternal(mouseAt: Vec2D, movement: Vec2D): Boolean {
      if (!this.mouseDown) {
         return super.mouseMoveAnywhereInternal(mouseAt, movement)
      } else {
         this.rGuiViewCenter = this.rGuiViewCenter.plus(movement.times(-this.display2RadarRadio))
         return true
      }
   }

   protected override fun tickInternal(mouseAt: Vec2D?) {
      this.moveWhereTheSelectedEntityIsVisible()
      val var10000: ClientRadarEntityData = this.hoveringTarget = if (mouseAt != null) this.searchMouseTarget(mouseAt) else null
      if (var10000 != null) {
         if (this.clickedTarget != null) {
            if (Intrinsics.areEqual(this.clickedTarget, var10000)) {
               this.leftTime = 0
            }
         } else {
            this.mouseTarget = var10000
            this.leftTime = 0
         }
      } else {
         val var8: Int = this.leftTime++
         if (this.leftTime >= 100 && this.clickedTarget == null) {
            this.mouseTarget = null as ClientRadarEntityData
         }
      }
   }

   private fun searchMouseTarget(mouse: Vec2D): ClientRadarEntityData? {
      val d: Double = 1 / this.magnificationRate / 2
      val pos: Vec2D = mouse.minus(rGuiDisplayCenter)
      if (Math.abs(pos.x) <= 100
         && Math.abs(pos.y) <= 100) {
         val var13: Vec2D = pos.times(this.display2RadarRadio).plus(this.rGuiViewCenter)
         val var15: java.util.Iterator = ModAegisSystem.Companion.getProxy().getRadarData().getEntityList().iterator()

         while (var15.hasNext()) {
            val entityData: ClientRadarEntityData = var15.next() as ClientRadarEntityData
            if ((
                  ASMDebug.INSTANCE.getComplexDebugGuiEnabled()
                     || entityData !is SingleClientRadarEntityData
                     || entityData as SingleClientRadarEntityData.getRegisterComplex()
                        == null
               )
               && (
                  this.showLost
                     || entityData.getStatus().isVisibleFromRadar()
               )) {
               val lp: Vec2D = this.xzVec.minus(var13)
               if (Math.abs(lp.x) <= d
                  && Math.abs(lp.y) <= d) {
                  return entityData
               }
            }
         }
      }

      return null
   }

   private fun moveWhereTheSelectedEntityIsVisible() {
      val clickedTarget: ClientRadarEntityData = this.clickedTarget
      if (this.clickedTarget != null) {
         val dPos: Vec2D = this.rGuiViewCenter.minus(this.xzVec)
         var centerX: Double = this.rGuiViewCenter.x
         var centerY: Double = this.rGuiViewCenter.y
         val acceptRange: Double = this.radarScale * 0.8333333333333334 - 1
         if (dPos.x > this.radarScale * 0.8333333333333334 - 1) {
            centerX = this.xzVec.x + acceptRange
         } else if (-dPos.x > acceptRange) {
            centerX = this.xzVec.x - acceptRange
         }

         if (dPos.y > acceptRange) {
            centerY = this.xzVec.y + acceptRange
         } else if (-dPos.y > acceptRange) {
            centerY = this.xzVec.y - acceptRange
         }

         this.rGuiViewCenter = Vec2D(centerX, centerY)
      }
   }

   private fun drawString(st: String, x: Int, z: Int, color: Int = 14737632, shadow: Boolean = false) {
      this.getFontRenderer().func_85187_a(st, x, z, color, shadow)
   }

   private fun drawString(x: Int, z: Int, color: Int = 14737632, shadow: Boolean = false, str: String) {
      this.getFontRenderer().func_85187_a(str, x, z, color, shadow)
   }

   private final val xzVec: Vec2D
      private final get() {
         return Vec2D(
            `$this$xzVec`.getEntityPos()
               .x,
            `$this$xzVec`.getEntityPos()
               .z
         )
      }


   public companion object {
      private final val A_30: Double
      private final val A_60: Double
      public const val D_5_6: Double = 0.8333333333333334
      private final val GUI_TARGET: ResourceLocation
      private const val NULL_TIME_MAX: Int = 100
      private const val RADAR_GUI_SIZE: Int = 100
      internal final val allyDirectoryNames: Map<Ally, String>
      private const val guiCenterXZ: Int = 106
      private const val guiCenterXZD: Double = 106.0
      private final val guiSize: Vec2D
      private const val guiWidth: Int = 212

      public final var rGuiDisplayCenter: Vec2D
         internal set

      private final val radarBackgroundTexture: ResourceLocation
      private final val radarBodyAreaLU: Vec2D
      private final val radarBodyAreaRD: Vec2D
      internal final val targetKindFileNames: Map<TargetKind, String>
      private final var targetTextures: Map<Pair<Ally, TargetKind>, ResourceLocation>

      public fun getRadarIcon(target: ClientRadarEntityData): ResourceLocation {
         return MapsKt.getValue(NRadarGuiElement.access$getTargetTextures$cp(), TuplesKt.to(target.getAlly(), target.getKind())) as ResourceLocation
      }
   }

   public inner class RadarElementProp<T extends IRadarElement>(default: Any) {
      private final val index: Int = NRadarGuiElement.this.radarElements.size()

      public final var propImpl: Any
         public final get() {
            return (T)CollectionsKt.singleOrNull(NRadarGuiElement.access$getRadarElements$p(NRadarGuiElement.this).get(this.index) as java.util.List)
         }

         public final set(value) {
            NRadarGuiElement.access$getRadarElements$p(NRadarGuiElement.this).set(this.index, CollectionsKt.listOfNotNull(value))
         }


      public inline operator fun <A> getValue(thisRef: A, property: KProperty<*>): Any {
         return (T)this.getPropImpl()
      }

      public inline operator fun <A> setValue(thisRef: A, property: KProperty<*>, value: Any) {
         this.setPropImpl(value)
      }

      init {
         NRadarGuiElement.this.radarElements.add(CollectionsKt.listOfNotNull(var2))
      }
   }

   public inner class RadarElementsProp<T extends IRadarElement> {
      private final val index: Int = NRadarGuiElement.this.radarElements.size()

      public final var propImpl: List<Any>
         public final get() {
            val var10000: Any = NRadarGuiElement.access$getRadarElements$p(NRadarGuiElement.this).get(this.index)
            if (var10000 == null) {
               throw TypeCastException("null cannot be cast to non-null type kotlin.collections.List<T>")
            } else {
               return var10000 as MutableList<T>
            }
         }

         public final set(value) {
            NRadarGuiElement.access$getRadarElements$p(NRadarGuiElement.this).set(this.index, value)
         }


      public inline operator fun <A> getValue(thisRef: A, property: KProperty<*>): List<Any> {
         return this.getPropImpl()
      }

      public inline operator fun <A> setValue(thisRef: A, property: KProperty<*>, value: List<Any>) {
         this.setPropImpl(value)
      }
   }
}
