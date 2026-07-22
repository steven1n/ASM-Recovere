package com.gitlab.minecraft_defense_force.asm.gui.toastAlert

import com.gitlab.minecraft_defense_force.asm.gui.GuiId
import com.gitlab.minecraft_defense_force.asm.gui.newGui.EdgeReactRenderer
import com.gitlab.minecraft_defense_force.asm.gui.newGui.GuiElement
import com.gitlab.minecraft_defense_force.asm.toolStruct.GLTool
import com.gitlab.minecraft_defense_force.asm.vector.Vec2D
import java.util.ArrayList
import kotlin.jvm.internal.Intrinsics
import net.minecraft.client.Minecraft
import net.minecraft.client.gui.FontRenderer
import net.minecraft.client.renderer.texture.TextureManager
import net.minecraft.util.ResourceLocation
import org.lwjgl.opengl.GL11

public open class ToastItem(mode: GuiId, vTime: Int, withAttention: Boolean, lines: List<String>) : GuiElement {
   public final val guiMode: GuiId

   public final var viewTime: Int
      private set

   private final val backgroundRenderer: EdgeReactRenderer
   public final val size: Vec2D
   private final val withAttention: Boolean
   private final val lines: List<String>
   @JvmStatic
   private ResourceLocation attention = ResourceLocation("aegissystemmod", "textures/gui/attention.png");
   @JvmStatic
   private ResourceLocation background = ResourceLocation("aegissystemmod", "textures/gui/background.png");
   @JvmStatic
   public ToastItem.Companion Companion = ToastItem.Companion(null);

   private fun calcWidth(lines: List<String>): Int {
      val `destination$iv$iv`: java.util.Collection = ArrayList(
         CollectionsKt.collectionSizeOrDefault(lines, 10)
      )
      val var7: java.util.Iterator = lines.iterator()

      while (var7.hasNext()) {
         `destination$iv$iv`.add(Integer.valueOf(this.getFontRenderer().func_78256_a(var7.next() as java.lang.String)))
      }

      val var10000: java.lang.Comparable = CollectionsKt.max(`destination$iv$iv` as java.util.List)
      if (var10000 == null) {
         Intrinsics.throwNpe()
      }

      return var10000 as java.lang.Number.intValue()
   }

   protected override fun drawInternal() {
      val var10000: EdgeReactRenderer = this.backgroundRenderer
      val var10001: TextureManager = this.getMinecraft().func_110434_K()
      var10000.draw(var10001)
      if (this.withAttention) {
         this.getMinecraft().func_110434_K().func_110577_a(attention)
         GL11.glPushMatrix()
         GL11.glTranslated(4.0, (double)((12 + this.lines.size() * 10) / 2) - 7.0, 0.0)
         GL11.glScaled(0.05, 0.05, 1.0)
         GLTool.INSTANCE.drawTexturedModalRect(0, 0, 0, 0, 254, 254)
         GL11.glPopMatrix()
      }

      val x: Int = if (this.withAttention) 20 else 8
      val `$this$forEachIndexed$iv`: java.lang.Iterable = this.lines
      var `index$iv`: Int = 0
      val var5: java.util.Iterator = `$this$forEachIndexed$iv`.iterator()

      while (var5.hasNext()) {
         val `item$iv`: Any = var5.next()
         val var7: Int = `index$iv`++
         if (var7 < 0) {
            CollectionsKt.throwIndexOverflow()
         }

         this.getFontRenderer().func_85187_a(`item$iv` as java.lang.String, x, 6 + 10 * var7, 0, false)
      }
   }

   protected override fun tickInternal(mouseAt: Vec2D?) {
      if (this.viewTime > 0) {
         val var2: Int = this.viewTime
         this.viewTime += -1
      }
   }

   init {
      Intrinsics.checkParameterIsNotNull(mode, "mode")
      Intrinsics.checkParameterIsNotNull(lines, "lines")
      super()
      this.withAttention = withAttention
      this.lines = lines
      this.guiMode = mode
      this.viewTime = vTime
      val width: Int = if (this.withAttention) this.calcWidth(this.lines) + 28 else this.calcWidth(this.lines) + 16
      val height: Int = 12 + this.lines.size() * 10
      this.backgroundRenderer = EdgeReactRenderer(width, height, background, 13)
      this.size = Vec2D(width, height)
   }

   public constructor(mode: GuiId, vTime: Int, withAttention: Boolean, vararg lines: String) : Intrinsics.checkParameterIsNotNull(mode, "mode") {
      Intrinsics.checkParameterIsNotNull(lines, "lines")
      this(mode, vTime, withAttention, ArraysKt.toList(lines))
   }

   public companion object {
      public final val attention: ResourceLocation
   }
}
