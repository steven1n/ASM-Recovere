package com.gitlab.minecraft_defense_force.asm.modelLoader

import cpw.mods.fml.relauncher.Side
import cpw.mods.fml.relauncher.SideOnly
import kotlin.jvm.internal.Intrinsics
import net.minecraft.client.renderer.Tessellator
import net.minecraft.util.Vec3

@SideOnly(Side.CLIENT)
public class Face {
   public final var verticesID: IntArray?
      internal set

   public final var vertices: Array<Vertex>?
      internal set

   public final var vertexNormals: Array<Vertex>?
      internal set

   public final var faceNormal: Vertex?
      internal set

   public final var textureCoordinates: Array<TextureCoordinate>?
      internal set

   public fun addFaceForRender(tessellator: Tessellator) {
      this.addFaceForRender(tessellator, 0.0F)
   }

   private fun addFaceForRender(tessellator: Tessellator, textureOffset: Float) {
      if (this.faceNormal == null) {
         this.faceNormal = this.calculateFaceNormal()
      }

      if (this.faceNormal == null) {
         Intrinsics.throwNpe()
      }

      var var10001: Float = this.faceNormal.getX()
      if (this.faceNormal == null) {
         Intrinsics.throwNpe()
      }

      var var10002: Float = this.faceNormal.getY()
      if (this.faceNormal == null) {
         Intrinsics.throwNpe()
      }

      tessellator.func_78375_b(var10001, var10002, this.faceNormal.getZ())
      var averageU: Float = 0.0F
      var averageV: Float = 0.0F
      if (this.textureCoordinates != null) {
         if (this.textureCoordinates == null) {
            Intrinsics.throwNpe()
         }

         if (this.textureCoordinates.length != 0) {
            if (this.textureCoordinates == null) {
               Intrinsics.throwNpe()
            }

            val var19: Array<TextureCoordinate> = this.textureCoordinates
            val var21: Int = this.textureCoordinates.length

            repeat(var21) { var16 ->
               averageU += var19[var16].getU()
               averageV += var19[var16].getV()
            }

            if (this.textureCoordinates == null) {
               Intrinsics.throwNpe()
            }

            averageU /= this.textureCoordinates.length
            if (this.textureCoordinates == null) {
               Intrinsics.throwNpe()
            }

            averageV /= this.textureCoordinates.length
         }
      }

      var var14: Float = 0.0F
      var var17: Float = 0.0F
      var var20: Int = 0
      if (this.vertices == null) {
         Intrinsics.throwNpe()
      }

      for (var22 in this.vertices.length..var20) {
         if (this.textureCoordinates != null) {
            if (this.textureCoordinates == null) {
               Intrinsics.throwNpe()
            }

            if (this.textureCoordinates.length != 0) {
               var14 = textureOffset
               var17 = textureOffset
               if (this.textureCoordinates == null) {
                  Intrinsics.throwNpe()
               }

               if (this.textureCoordinates[var20].getU() > averageU) {
                  var14 = -textureOffset
               }

               if (this.textureCoordinates == null) {
                  Intrinsics.throwNpe()
               }

               if (this.textureCoordinates[var20].getV() > averageV) {
                  var17 = -textureOffset
               }

               if (this.vertexNormals != null) {
                  if (this.vertexNormals == null) {
                     Intrinsics.throwNpe()
                  }

                  if (var20 < this.vertexNormals.length) {
                     if (this.vertexNormals == null) {
                        Intrinsics.throwNpe()
                     }

                     var10001 = this.vertexNormals[var20].getX()
                     if (this.vertexNormals == null) {
                        Intrinsics.throwNpe()
                     }

                     var10002 = this.vertexNormals[var20].getY()
                     if (this.vertexNormals == null) {
                        Intrinsics.throwNpe()
                     }

                     tessellator.func_78375_b(var10001, var10002, this.vertexNormals[var20].getZ())
                  }
               }

               if (this.vertices == null) {
                  Intrinsics.throwNpe()
               }

               val var25: Double = this.vertices[var20].getX()
               if (this.vertices == null) {
                  Intrinsics.throwNpe()
               }

               val var28: Double = this.vertices[var20].getY()
               if (this.vertices == null) {
                  Intrinsics.throwNpe()
               }

               val var10003: Double = this.vertices[var20].getZ()
               if (this.textureCoordinates == null) {
                  Intrinsics.throwNpe()
               }

               val var10004: Double = this.textureCoordinates[var20].getU()
                  + var14
                  if (this.textureCoordinates == null) {
                  Intrinsics.throwNpe()
               }

               tessellator.func_78374_a(var25, var28, var10003, var10004, (double)(
                     this.textureCoordinates[var20].getV() + var17
                  ))
               continue
            }
         }

         if (this.vertices == null) {
            Intrinsics.throwNpe()
         }

         val var23: Double = this.vertices[var20].getX()
         if (this.vertices == null) {
            Intrinsics.throwNpe()
         }

         val var26: Double = this.vertices[var20].getY()
         if (this.vertices == null) {
            Intrinsics.throwNpe()
         }

         tessellator.func_78377_a(var23, var26, (double)this.vertices[var20].getZ())
      }
   }

   public fun calculateFaceNormal(): Vertex {
      if (this.vertices == null) {
         Intrinsics.throwNpe()
      }

      var var10000: Float = this.vertices[1].getX()
      if (this.vertices == null) {
         Intrinsics.throwNpe()
      }

      val var4: Double = var10000 - this.vertices[0].getX()
      if (this.vertices == null) {
         Intrinsics.throwNpe()
      }

      var var10001: Float = this.vertices[1].getY()
      if (this.vertices == null) {
         Intrinsics.throwNpe()
      }

      val var7: Double = var10001 - this.vertices[0].getY()
      if (this.vertices == null) {
         Intrinsics.throwNpe()
      }

      var var10002: Float = this.vertices[1].getZ()
      if (this.vertices == null) {
         Intrinsics.throwNpe()
      }

      val v1: Vec3 = Vec3.func_72443_a(var4, var7, (double)(var10002 - this.vertices[0].getZ()))
      if (this.vertices == null) {
         Intrinsics.throwNpe()
      }

      var10000 = this.vertices[2].getX()
      if (this.vertices == null) {
         Intrinsics.throwNpe()
      }

      val var6: Double = var10000 - this.vertices[0].getX()
      if (this.vertices == null) {
         Intrinsics.throwNpe()
      }

      var10001 = this.vertices[2].getY()
      if (this.vertices == null) {
         Intrinsics.throwNpe()
      }

      val var9: Double = var10001 - this.vertices[0].getY()
      if (this.vertices == null) {
         Intrinsics.throwNpe()
      }

      var10002 = this.vertices[2].getZ()
      if (this.vertices == null) {
         Intrinsics.throwNpe()
      }

      val normalVector: Vec3 = v1.func_72431_c(Vec3.func_72443_a(var6, var9, (double)(var10002 - this.vertices[0].getZ()))).func_72432_b()
      return Vertex((float)normalVector.field_72450_a, (float)normalVector.field_72448_b, (float)normalVector.field_72449_c)
   }
}
