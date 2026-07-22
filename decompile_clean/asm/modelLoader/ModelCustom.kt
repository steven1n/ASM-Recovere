package com.gitlab.minecraft_defense_force.asm.modelLoader

import kotlin.jvm.internal.Intrinsics
import net.minecraftforge.client.model.IModelCustom

public abstract class ModelCustom : IModelCustom {
   public final var min: Float = 100000.0F
      internal set

   private final var minX: Float = 100000.0F
   private final var minY: Float = 100000.0F
   private final var minZ: Float = 100000.0F

   public final var max: Float = -100000.0F
      internal set

   private final var maxX: Float = -100000.0F
   private final var maxY: Float = -100000.0F
   private final var maxZ: Float = -100000.0F

   public final var size: Float
      internal set

   private final var sizeX: Float
   private final var sizeY: Float
   private final var sizeZ: Float

   public abstract val vertexNum: Int

   public abstract val faceNum: Int

   public fun checkMinMax(v: Vertex) {
      if (v.getX() < this.minX) {
         this.minX = v.getX()
      }

      if (v.getY() < this.minY) {
         this.minY = v.getY()
      }

      if (v.getZ() < this.minZ) {
         this.minZ = v.getZ()
      }

      if (v.getX() > this.maxX) {
         this.maxX = v.getX()
      }

      if (v.getY() > this.maxY) {
         this.maxY = v.getY()
      }

      if (v.getZ() > this.maxZ) {
         this.maxZ = v.getZ()
      }
   }

   public fun checkMinMaxFinal() {
      if (this.minX < this.min) {
         this.min = this.minX
      }

      if (this.minY < this.min) {
         this.min = this.minY
      }

      if (this.minZ < this.min) {
         this.min = this.minZ
      }

      if (this.maxX > this.max) {
         this.max = this.maxX
      }

      if (this.maxY > this.max) {
         this.max = this.maxY
      }

      if (this.maxZ > this.max) {
         this.max = this.maxZ
      }

      this.sizeX = this.maxX - this.minX
      this.sizeY = this.maxY - this.minY
      this.sizeZ = this.maxZ - this.minZ
      this.size = this.max - this.min
   }

   public abstract fun containsPart(paramString: String): Boolean {
   }

   public abstract fun renderAll(paramInt1: Int, paramInt2: Int) {
   }

   public abstract fun renderAllLine(paramInt1: Int, paramInt2: Int) {
   }
}
