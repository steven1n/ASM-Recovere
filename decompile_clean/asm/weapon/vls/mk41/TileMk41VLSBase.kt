package com.gitlab.minecraft_defense_force.asm.weapon.vls.mk41

import com.gitlab.minecraft_defense_force.asm.vector.Vec3D
import com.gitlab.minecraft_defense_force.asm.weapon.vls.IVLSData
import com.gitlab.minecraft_defense_force.asm.weapon.vls.TileVLS
import kotlin.jvm.internal.Ref.DoubleRef

public abstract class TileMk41VLSBase : TileVLS, IVLSData {
   public abstract override fun getCellFlueGasNam(cell: Int): Int {
   }

   protected abstract fun getXZFromAngAndCellForAngZero(hCell: Int): Vec3D {
   }

   protected fun getFlueGasDiffForAngZero(cell: Int): Array<Vec3D> {
      val flueX: Double = 0.0
val flueZ: Double = 0.0
val vec3D: Vec3D = this.getXZFromAngAndCellForAngZero(this.getCellFlueGasNam(cell))
var var16: Double
      when (cell % 4) {
         0 -> var16 = vec3D.x - 1.125
         1 -> var16 = vec3D.x - 0.375
         2 -> var16 = vec3D.x + 0.375
         3 -> var16 = vec3D.x + 1.125
         else -> throw IllegalArgumentException("cell") as java.lang.Throwable
      }

      val var18: Double
      if (7 < cell % 16) {
         var18 = vec3D.z + 0.6
      } else {
         var18 = vec3D.z - 0.6
      }

      return arrayOf(Vec3D(vec3D.x, 7.5, vec3D.z), Vec3D(var16, 7.5, var18))
   }

   protected fun getCellDiffForAngZero(cell: Int): Vec3D {
      return this.getFlueGasDiffForAngZero(cell)[1]
   }

   public override fun getFlueGasPos(inCell: Int): Array<Vec3D> {
      val var22: Int = this.getDeList()[inCell]
val bAng: Int = this.func_145832_p()
val var4: DoubleRef = DoubleRef()
var flueY: Double = 0.0
val var7: DoubleRef = DoubleRef()
val var8: DoubleRef = DoubleRef()
var cellY: Double = 0.0
val var11: DoubleRef = DoubleRef()
val tmp: Array<Vec3D> = this.getFlueGasDiffForAngZero(var22)
var4.element = tmp[0].x
flueY = tmp[0].y
var7.element = tmp[0].z
var8.element = tmp[1].x
cellY = tmp[1].y
var11.element = tmp[1].z
var var25: Double = 0.0
      when (bAng) {
         0 -> {
            var4.element = var4.element
            var7.element = var7.element
            var8.element = var8.element
            var11.element = var11.element
         }
         1 -> {
            var25 = var4.element
            var4.element = -var7.element
            var7.element = var25
            var25 = var8.element
            var8.element = -var11.element
            var11.element = var25
         }
         2 -> {
            var4.element = -var4.element
            var7.element = -var7.element
            var8.element = -var8.element
            var11.element = -var11.element
         }
         3 -> {
            var25 = -var4.element
            var4.element = var7.element
            var7.element = var25
            var25 = -var8.element
            var8.element = var11.element
            var11.element = var25
         }
         else -> throw IllegalStateException("metadata(bAng)") as java.lang.Throwable
      }

      return arrayOf(
         Vec3D(var4.element + this.field_145851_c + 0.5, flueY + this.field_145848_d, var7.element + this.field_145849_e + 0.5),
         Vec3D(var8.element + this.field_145851_c + 0.5, cellY + this.field_145848_d, var11.element + this.field_145849_e + 0.5)
      )
   }

   public override fun getCellPos(inCell: Int): Vec3D {
      val var15: Int = this.getDeList()[inCell]
val bAng: Int = this.func_145832_p()
var cellX: Double = 0.0
var cellZ: Double = 0.0
val var14: Vec3D = this.getCellDiffForAngZero(var15)
val X: Double = var14.component1()
val Y: Double = var14.component2()
val Z: Double = var14.component3()
      when (bAng) {
         0 -> {
            cellX = X
            cellZ = Z
         }
         1 -> {
            cellX = -Z
            cellZ = X
         }
         2 -> {
            cellX = -X
            cellZ = -Z
         }
         3 -> {
            cellX = Z
            cellZ = -X
         }
         else -> throw IllegalStateException("metadata(bAng)") as java.lang.Throwable
      }

      return Vec3D(cellX + this.field_145851_c + 0.5, Y + this.field_145848_d, cellZ + this.field_145849_e + 0.5)
   }

   open fun TileMk41VLSBase() {
      this.init(this, 32, "Mk.159 VLS")
      this.setList(intArrayOf(7, 6, 5, 4, 11, 10, 9, 8, 0, 1, 2, 3, 12, 13, 14, 15, 23, 22, 21, 20, 27, 26, 25, 24, 16, 17, 18, 19, 28, 29, 30, 31))
      this.setDeList(intArrayOf(8, 9, 10, 11, 3, 2, 1, 0, 7, 6, 5, 4, 12, 13, 14, 15, 24, 25, 26, 27, 19, 18, 17, 16, 23, 22, 21, 20, 28, 29, 30, 31))
   }
}
