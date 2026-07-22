package com.gitlab.minecraft_defense_force.asm.toolStruct

import java.util.Arrays
import kotlin.jvm.internal.Intrinsics

public value class Coefficients {
   private final val coefficients: DoubleArray
   @JvmStatic
   public Coefficients.Companion Companion = Coefficients.Companion(null);

   override fun toString(): java.lang.String {
      Coefficients.toString-impl(this.coefficients)
   }

   @JvmStatic
   public operator fun get(degree: Int): Double {
      if (degree < 0) {
         throw IndexOutOfBoundsException("degree is negative") as java.lang.Throwable
      } else {
         return if (degree < `$this`.length) `$this`[degree] else 0.0
      }
   }

   public final val minDegree: Int
      public final get() {
         return `$this`.length - 1
      }


   @JvmStatic
   public fun calculate(x: Double): Double {
      var result: Double = 0.0
      var `index$iv`: Int = 0
      val var6: DoubleArray = `$this`
      val var7: Int = `$this`.length

      repeat(var7) { var8 ->
         val `item$iv`: Double = var6[var8]
         val var10000: Int = `index$iv`++
         if (`item$iv` != 0.0) {
            result += Math.pow(x, (double)var10000) * `item$iv`
         }
      }

      return result
   }

   @JvmStatic
   public open fun toString(): String {
      val var2: StringBuilder = StringBuilder()
      val `$this$buildString`: StringBuilder = var2
      var2.append("y = ")
      var i: Int = `$this`.length
      i--

      while (i >= 0) {
         if (i != 0) {
            `$this$buildString`.append(" + ")
         }

         `$this$buildString`.append(`$this`[i])
         `$this$buildString`.append('*')
         `$this$buildString`.append("x^")
         `$this$buildString`.append(i)
         i--
      }

      val var10000: java.lang.String = var2.toString()
      return var10000
   }

   @JvmStatic
   fun `constructor-impl`(coefficients: DoubleArray): DoubleArray {
      coefficients
   }

   @JvmStatic
   fun `hashCode-impl`(var0: DoubleArray): Int {
      if (var0 != null) Arrays.hashCode(var0) else 0
   }

   @JvmStatic
   fun `equals-impl`(var0: DoubleArray, var1: Any?): Boolean {
      var1 is Coefficients
         && Intrinsics.areEqual(var0, var1 as Coefficients.unbox-impl())
      }

   @JvmStatic
   fun `equals-impl0`(p1: DoubleArray, p2: DoubleArray): Boolean {
      Intrinsics.areEqual(p1, p2)
   }

   public override fun hashCode(): Int {
      return Coefficients.hashCode-impl(this.coefficients)
   }

   public override operator fun equals(other: Any?): Boolean {
      return Coefficients.equals-impl(this.coefficients, var1)
   }

   public companion object {
      public fun calculateByLeastSquaresMethod(maxDegree: Int, x: DoubleArray, y: DoubleArray): Coefficients? {
         if (x.length != y.length) {
            throw IllegalArgumentException(
               "x.size must be y.size".toString()
            ) as java.lang.Throwable
         } else if (x.length == 0) {
            return null
         } else {
            var var16: Any = null as Array<DoubleArray>
            var var18: Int = maxDegree

            while (var18 >= 0) {
               var16 = this.calculateCoefficientsByLeastSquaresMethod(var18, x, y)
               if (var16 as Array<DoubleArray> != null) {
                  break
               }

               var18--
            }

            if (var16 as Array<DoubleArray> == null) {
               throw IllegalStateException(
                  StringBuilder().append("can't calculate coefficients: ").append(ArraysKt.zip(x, y)).toString().toString()
               ) as java.lang.Throwable
            } else {
               var18 = ((var16 as Array<DoubleArray>) as Array<Any>).length
               val var25: DoubleArray = DoubleArray(((var16 as Array<DoubleArray>) as Array<Any>).length)

               repeat(var18) { var8 ->
                  var25[var8] = (var16 as Array<DoubleArray>)[var8][var18]
               }

               return Coefficients.constructor-impl(var25)
            }
         }
      }

      private fun calculateCoefficientsByLeastSquaresMethod(M: Int, x: DoubleArray, y: DoubleArray): Array<DoubleArray>? {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         // java.lang.IndexOutOfBoundsException: Index 1 out of bounds for length 1
         //   at java.base/jdk.internal.util.Preconditions.outOfBounds(Preconditions.java:100)
         //   at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Preconditions.java:106)
         //   at java.base/jdk.internal.util.Preconditions.checkIndex(Preconditions.java:302)
         //   at java.base/java.util.Objects.checkIndex(Objects.java:365)
         //   at java.base/java.util.ArrayList.get(ArrayList.java:428)
         //   at org.vineflower.kotlin.expr.KNewExprent.toJava(KNewExprent.java:257)
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1054)
         //   at org.jetbrains.java.decompiler.modules.decompiler.exps.AssignmentExprent.toJava(AssignmentExprent.java:161)
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:925)
         //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:87)
         //
         // Bytecode:
         // 00: iload 1
         // 01: bipush 1
         // 02: iadd
         // 03: aload 2
         // 04: arraylength
         // 05: if_icmple 0a
         // 08: aconst_null
         // 09: areturn
         // 0a: iload 1
         // 0b: bipush 1
         // 0c: iadd
         // 0d: aload 3
         // 0e: arraylength
         // 0f: if_icmple 14
         // 12: aconst_null
         // 13: areturn
         // 14: bipush 2
         // 15: iload 1
         // 16: imul
         // 17: bipush 1
         // 18: iadd
         // 19: newarray 7
         // 1b: astore 4
         // 1d: iload 1
         // 1e: bipush 1
         // 1f: iadd
         // 20: newarray 7
         // 22: astore 5
         // 24: iload 1
         // 25: bipush 1
         // 26: iadd
         // 27: istore 7
         // 29: iload 7
         // 2b: anewarray 80
         // 2e: astore 8
         // 30: bipush 0
         // 31: istore 9
         // 33: iload 9
         // 35: iload 7
         // 37: if_icmpge 5d
         // 3a: aload 8
         // 3c: iload 9
         // 3e: iload 9
         // 40: istore 10
         // 42: istore 13
         // 44: astore 12
         // 46: bipush 0
         // 47: istore 11
         // 49: iload 1
         // 4a: bipush 2
         // 4b: iadd
         // 4c: newarray 7
         // 4e: astore 14
         // 50: aload 12
         // 52: iload 13
         // 54: aload 14
         // 56: aastore
         // 57: iinc 9 1
         // 5a: goto 33
         // 5d: aload 8
         // 5f: checkcast [[D
         // 62: astore 6
         // 64: aload 0
         // 65: checkcast com/gitlab/minecraft_defense_force/asm/toolStruct/Coefficients$Companion
         // 68: aload 4
         // 6a: aload 5
         // 6c: aload 2
         // 6d: aload 3
         // 6e: iload 1
         // 6f: invokespecial com/gitlab/minecraft_defense_force/asm/toolStruct/Coefficients$Companion.calcST ([D[D[D[DI)V
         // 72: aload 0
         // 73: checkcast com/gitlab/minecraft_defense_force/asm/toolStruct/Coefficients$Companion
         // 76: aload 6
         // 78: aload 4
         // 7a: aload 5
         // 7c: iload 1
         // 7d: invokespecial com/gitlab/minecraft_defense_force/asm/toolStruct/Coefficients$Companion.insST ([[D[D[DI)V
         // 80: aload 0
         // 81: checkcast com/gitlab/minecraft_defense_force/asm/toolStruct/Coefficients$Companion
         // 84: aload 6
         // 86: iload 1
         // 87: invokespecial com/gitlab/minecraft_defense_force/asm/toolStruct/Coefficients$Companion.sweepOut ([[DI)Z
         // 8a: istore 7
         // 8c: iload 7
         // 8e: ifne 93
         // 91: aconst_null
         // 92: areturn
         // 93: aload 6
         // 95: areturn
      }

      private fun calcST(s: DoubleArray, t: DoubleArray, X: DoubleArray, y: DoubleArray, M: Int) {
         var i: Int = 0

         label45@ for (var7 in Math.max(X.length, y.length)..i) {
            var var11: Int = 0
            var var13: Int = 2 * M
            if (0 <= 2 * M) {
               while (true) {
                  s[var11] += Math.pow(X[i], (double)var11)
                  if (var11 == var13) {
                     break
                  }

                  var11++
               }
            }

            var11 = 0
            var13 = M
            if (0 <= M) {
               while (true) {
                  t[var11] += Math.pow(X[i], (double)var11) * y[i]
                  if (var11 == var13) {
                     continue@label45
                  }

                  var11++
               }
            }
         }
      }

      private fun insST(a: Array<DoubleArray>, s: DoubleArray, t: DoubleArray, M: Int) {
         var i: Int = 0
         val var6: Int = M
         if (0 <= M) {
            while (true) {
               if (M + 1 >= 0) {
                  System.arraycopy(s, i, a[i], 0, M + 1)
               }

               a[i][M + 1] = t[i]
               if (i == var6) {
                  break
               }

               i++
            }
         }
      }

      private fun sweepOut(a: Array<DoubleArray>, M: Int): Boolean {
         var k: Int = 0
         val var4: Int = M
         if (0 <= M) {
            while (true) {
               val p: Double = a[k][k]
               if (a[k][k] == 0.0) {
                  return false
               }

               var i: Int = k
               var var8: Int = M + 1
               if (k <= M + 1) {
                  while (true) {
                     a[k][i] = a[k][i] / p
                     if (i == var8) {
                        break
                     }

                     i++
                  }
               }

               i = 0
               var8 = M
               if (0 <= M) {
                  while (true) {
                     if (i != k) {
                        val d: Double = a[i][k]
                        var j: Int = k
                        val var12: Int = M + 1
                        if (k <= M + 1) {
                           while (true) {
                              a[i][j] = a[i][j] - d * a[k][j]
                              if (j == var12) {
                                 break
                              }

                              j++
                           }
                        }
                     }

                     if (i == var8) {
                        break
                     }

                     i++
                  }
               }

               if (k == var4) {
                  break
               }

               k++
            }
         }

         return true
      }
   }
}
