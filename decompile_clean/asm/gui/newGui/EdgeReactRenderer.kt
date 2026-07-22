package com.gitlab.minecraft_defense_force.asm.gui.newGui

import com.gitlab.minecraft_defense_force.asm.toolStruct.GLTool
import com.gitlab.minecraft_defense_force.asm.vector.Vec2D
import kotlin.jvm.internal.Intrinsics
import net.minecraft.client.renderer.texture.TextureManager
import net.minecraft.util.ResourceLocation
import org.lwjgl.opengl.GL11

public class EdgeReactRenderer {
   public final val texture: ResourceLocation
   public final val size: Vec2D

   public final var texTop: Int
      internal set

   public final var texLeft: Int
      internal set

   private final val valuesX: UByteArray
   private final val valuesY: UByteArray

   private fun calcSizes(size: Int, segmentSize: Int): UByteArray {
      val segmentCount: Int = (int)Math.ceil((double)size / (double)segmentSize)
      if (segmentCount <= 2) {
         return byteArrayOf(
            UByte.constructor-impl((byte)((int)Math.ceil((double)size / 2.0) - 1)),
            UByte.constructor-impl((byte)((int)Math.floor((double)size / 2.0) - 1))
         )
      } else {
         val var22: Int = segmentCount / 2
         val var7: ByteArray = ByteArray(segmentCount)

         repeat(segmentCount) { var8 ->
            var7[var8] = UByte.constructor-impl((byte)(segmentSize - 1))
         }

         val sizes: ByteArray = UByteArray.constructor-impl(var7)
         UByteArray.set-VurrAj0(sizes, var22, UByte.constructor-impl((byte)(size - segmentSize * (segmentCount - 1) - 1)))
         return sizes
      }
   }

   private fun calcValues(reactSize: Int, texSize: Int, edgeStart: Int, edgeEnd: Int): UByteArray {
      val sizes: ByteArray = this.calcSizes(reactSize, texSize - edgeStart - edgeEnd)
      val result: ByteArray = UByteArray.constructor-impl(UByteArray.getSize-impl(sizes) * 2)
      val var10000: IntRange = ArraysKt.getIndices(sizes)
      var i: Int = var10000.getFirst()
      val var9: Int = var10000.getLast()
      if (i <= var9) {
         while (true) {
            val var18: Int = (UByteArray.get-impl(sizes, i) and 255) + 1
            var var37: ByteArray = result
            val var10001: Int = i * 2 + 0
            val var10002: Byte
            if (i == 0) {
               var10002 = 0
            } else if (i == ArraysKt.getLastIndex(sizes)) {
               val var34: Byte = UByte.constructor-impl((byte)(texSize - var18))
               var37 = result
               var10002 = var34
            } else {
               val var35: Byte = UByte.constructor-impl((byte)edgeStart)
               var37 = result
               var10002 = var35
            }

            UByteArray.set-VurrAj0(var37, var10001, var10002)
            UByteArray.set-VurrAj0(result, i * 2 + 1, UByte.constructor-impl((byte)(var18 - 1)))
            if (i == var9) {
               break
            }

            i++
         }
      }

      return result
   }

   public fun draw(textureManager: TextureManager) {
      GL11.glColor3d(1.0, 1.0, 1.0)
      textureManager.func_110577_a(this.texture)
      var x: Int = 0
      var xi: Int = 0

      for (var4 in UByteArray.getSize-impl(this.valuesX) / 2..xi) {
         val leftTexOffset: Int = UByteArray.get-impl(this.valuesX, xi * 2 + 0) and 255
         val var14: Int = (UByteArray.get-impl(this.valuesX, xi * 2 + 1) and 255)
            + 1
            var var16: Int = 0
         var var17: Int = 0

         for (var9 in UByteArray.getSize-impl(this.valuesY) / 2..var17) {
            val topTexOffset: Int = UByteArray.get-impl(this.valuesY, var17 * 2 + 0) and 255
            val var18: Int = (
                  UByteArray.get-impl(this.valuesY, var17 * 2 + 1) and 255
               )
               + 1
               GLTool.INSTANCE.drawTexturedModalRect(x, var16, this.texLeft + leftTexOffset, this.texTop + topTexOffset, var14, var18)
            var16 += var18
         }

         x += var14
      }
   }

   public constructor(sizeX: Int,
      sizeY: Int,
      texture: ResourceLocation,
      texTop: Int,
      texLeft: Int,
      texWidth: Int,
      texHeight: Int,
      edgeLeft: Int,
      edgeRight: Int,
      edgeTop: Int,
      edgeBottom: Int
   ) : Intrinsics.checkParameterIsNotNull(texture, "texture") {
      super()
      this.texTop = texTop
      this.texLeft = texLeft
      this.texture = texture
      this.size = Vec2D(sizeX, sizeY)
      this.valuesX = this.calcValues(sizeX, texWidth, edgeLeft, edgeRight)
      this.valuesY = this.calcValues(sizeY, texHeight, edgeTop, edgeBottom)
   }

   public constructor(sizeX: Int, sizeY: Int, texture: ResourceLocation, texTop: Int, texLeft: Int, texWidth: Int, texHeight: Int, edge: Int) : Intrinsics.checkParameterIsNotNull(
         texture, "texture"
      ) {
      this(sizeX, sizeY, texture, texTop, texLeft, texWidth, texHeight, edge, edge, edge, edge)
   }

   public constructor(sizeX: Int, sizeY: Int, texture: ResourceLocation, edge: Int) : Intrinsics.checkParameterIsNotNull(texture, "texture") {
      this(sizeX, sizeY, texture, 0, 0, 256, 256, edge)
   }
}
