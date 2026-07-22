package com.gitlab.minecraft_defense_force.asm.modelLoader

import cpw.mods.fml.relauncher.Side
import cpw.mods.fml.relauncher.SideOnly
import java.io.BufferedReader
import java.io.IOException
import java.io.InputStream
import java.io.InputStreamReader
import java.util.ArrayList
import java.util.Arrays
import kotlin.jvm.internal.Intrinsics
import net.minecraft.client.Minecraft
import net.minecraft.client.renderer.Tessellator
import net.minecraft.client.resources.IResource
import net.minecraft.util.ResourceLocation
import net.minecraftforge.client.model.ModelFormatException

@SideOnly(Side.CLIENT)
public class MetasequoiaObject : ModelCustom {
   private final var vertices: ArrayList<Vertex>? = ArrayList()
   private final val groupObjects: ArrayList<GroupObject> = ArrayList()
   private final lateinit var fileName: String

   public open var vertexNum: Int
      internal final set

   public open var faceNum: Int
      internal final set

   public override fun containsPart(partName: String): Boolean {
      val var3: java.util.Iterator = this.groupObjects.iterator()

      while (var3.hasNext()) {
         if (StringsKt.equals(partName, var3.next() as GroupObject.getName(), true)) {
            return true
         }
      }

      return false
   }

   @Throws(net/minecraftforge/client/model/ModelFormatException::class)
   private fun loadObjModel(inputStream: InputStream) {
      var reader: BufferedReader = null as BufferedReader
      var currentLine: java.lang.String = null as java.lang.String
      var lineCount: Int = 0

      try {
         val var193: Boolean = true
         reader = BufferedReader(InputStreamReader(inputStream))

         // $VF: Unable to resugar Kotlin loop from Java for loop
         currentLine = reader.readLine()
         while (true) {
            if (currentLine != null) break
            lineCount++
            val var40: java.lang.CharSequence = Regex("\\s+").replace(currentLine, " ")
            var shading: Int = 0
            var faceNum: Int = var40.length() - 1
            var s: Boolean = false

            while (shading <= faceNum) {
               val var107: Boolean = var40.charAt(if (!s) shading else faceNum)
                  <= ' '
                  if (!s) {
                  if (!var107) {
                     s = true
                  } else {
                     shading++
                  }
               } else {
                  if (!var107) {
                     break
                  }

                  faceNum--
               }
            }

            currentLine = var40.subSequence(shading, faceNum + 1).toString()
            if (MetasequoiaObject.Companion.access$isValidGroupObjectLine(Companion, currentLine)) {
               val var35: GroupObject = this.parseGroupObject(currentLine, lineCount)
               if (var35 != null) {
                  var35.setGlDrawingMode(4)
                  if (this.vertices == null) {
                     Intrinsics.throwNpe()
                  }

                  this.vertices.clear()
                  var var38: Int = 0
                  var var41: Double = Math.cos(0.785398163375)
                  var var43: Boolean = false

                  // $VF: Unable to resugar Kotlin loop from Java for loop
                  currentLine = reader.readLine()
                  while (true) {
                     if (currentLine != null) break
                     lineCount++
                     val `$this$trim$iv$ivx`: java.lang.CharSequence = Regex("\\s+").replace(currentLine, " ")
                     var `startIndex$iv$ivx`: Int = 0
                     var `endIndex$iv$ivx`: Int = `$this$trim$iv$ivx`.length()
                        - 1
                        var `startFound$iv$ivx`: Boolean = false

                     while (`startIndex$iv$ivx` <= `endIndex$iv$ivx`) {
                        val var181: Boolean = `$this$trim$iv$ivx`.charAt(if (!`startFound$iv$ivx`) `startIndex$iv$ivx` else `endIndex$iv$ivx`)
                           <= ' '
                           if (!`startFound$iv$ivx`) {
                           if (!var181) {
                              `startFound$iv$ivx` = true
                           } else {
                              `startIndex$iv$ivx`++
                           }
                        } else {
                           if (!var181) {
                              break
                           }

                           `endIndex$iv$ivx`--
                        }
                     }

                     currentLine = `$this$trim$iv$ivx`.subSequence(`startIndex$iv$ivx`, `endIndex$iv$ivx` + 1).toString()
                     if (StringsKt.equals(currentLine, "shading 1", true)) {
                        var43 = true
                     }

                     var var196: java.util.List
                     run label789@{
                        val var55: java.util.List = Regex(" ").split(currentLine, 0)
                        if (!var55.isEmpty()) {
                           val var112: java.util.ListIterator = var55.listIterator(var55.size())

                           while (var112.hasPrevious()) {
                              if (var112.previous() as java.lang.String.length()
                                 != 0) {
                                 var196 = CollectionsKt.take(var55, var112.nextIndex() + 1)
                                 return@label789
                              }
                           }
                        }

                        var196 = CollectionsKt.emptyList()
                     }

                     val var197: Array<Any> = var196.toArray(arrayOfNulls(0))
                     if (var197 == null) {
                        throw TypeCastException("null cannot be cast to non-null type kotlin.Array<T>")
                     }

                     val var46: Array<java.lang.String> = var197 as Array<java.lang.String>
                     if ((var197 as Array<java.lang.String>).length == 2
                        && StringsKt.equals((var197 as Array<java.lang.String>)[0], "facet", true)) {
                        var41 = Math.cos(Double.parseDouble(var46[1])
                              * Math.PI
                              / 180.0)
                     }

                     if (MetasequoiaObject.Companion.access$isValidVertexLine(Companion, currentLine)) {
                        run label796@{
                           val var58: java.util.List = Regex(" ").split(currentLine, 0)
                           if (!var58.isEmpty()) {
                              val var116: java.util.ListIterator = var58.listIterator(var58.size())

                              while (var116.hasPrevious()) {
                                 if (var116.previous() as java.lang.String.length()
                                    != 0) {
                                    var196 = CollectionsKt.take(var58, var116.nextIndex() + 1)
                                    return@label796
                                 }
                              }
                           }

                           var196 = CollectionsKt.emptyList()
                        }

                        val var199: Array<Any> = var196.toArray(arrayOfNulls(0))
                        if (var199 == null) {
                           throw TypeCastException("null cannot be cast to non-null type kotlin.Array<T>")
                        }

                        var38 = Integer.parseInt((var199 as Array<java.lang.String>)[1])
                        break
                     }

                     currentLine = reader.readLine()
                  }

                  if (var38 > 0) {
                     // $VF: Unable to resugar Kotlin loop from Java for loop
                     currentLine = reader.readLine()
                     while (true) {
                        if (currentLine != null) break
                        lineCount++
                        val `$this$trim$iv$ivx`: java.lang.CharSequence = Regex("\\s+").replace(currentLine, " ")
                        var `startIndex$iv$ivx`: Int = 0
                        var `endIndex$iv$ivx`: Int = `$this$trim$iv$ivx`.length()
                           - 1
                           var `startFound$iv$ivx`: Boolean = false

                        while (`startIndex$iv$ivx` <= `endIndex$iv$ivx`) {
                           val var183: Boolean = `$this$trim$iv$ivx`.charAt(if (!`startFound$iv$ivx`) `startIndex$iv$ivx` else `endIndex$iv$ivx`)
                              <= ' '
                              if (!`startFound$iv$ivx`) {
                              if (!var183) {
                                 `startFound$iv$ivx` = true
                              } else {
                                 `startIndex$iv$ivx`++
                              }
                           } else {
                              if (!var183) {
                                 break
                              }

                              `endIndex$iv$ivx`--
                           }
                        }

                        var var200: java.util.List
                        run label811@{
                           currentLine = `$this$trim$iv$ivx`.subSequence(`startIndex$iv$ivx`, `endIndex$iv$ivx` + 1).toString()
                           val var64: java.util.List = Regex(" ").split(currentLine, 0)
                           if (!var64.isEmpty()) {
                              val var122: java.util.ListIterator = var64.listIterator(var64.size())

                              while (var122.hasPrevious()) {
                                 if (var122.previous() as java.lang.String.length()
                                    != 0) {
                                    var200 = CollectionsKt.take(var64, var122.nextIndex() + 1)
                                    return@label811
                                 }
                              }
                           }

                           var200 = CollectionsKt.emptyList()
                        }

                        val var201: Array<Any> = var200.toArray(arrayOfNulls(0))
                        if (var201 == null) {
                           throw TypeCastException("null cannot be cast to non-null type kotlin.Array<T>")
                        }

                        val var49: Array<java.lang.String> = var201 as Array<java.lang.String>
                        if ((var201 as Array<java.lang.String>).length == 3) {
                           val var66: Vertex = Vertex(
                              Float.parseFloat(var49[0])
                                 / 100.0F,
                              Float.parseFloat(var49[1])
                                 / 100.0F,
                              Float.parseFloat(var49[2])
                                 / 100.0F
                           )
                           this.checkMinMax(var66)
                           if (this.vertices == null) {
                              Intrinsics.throwNpe()
                           }

                           this.vertices.add(var66)
                           if (--var38 <= 0) {
                              break
                           }
                        } else if (var49.length > 0) {
                           val var202: ModelFormatException = ModelFormatException
                           val var208: StringBuilder = StringBuilder().append("format error : ")
                           var202./* $VF: Unable to resugar constructor */<init>(
                              var208.append(this.fileName).append(" : line=").append(lineCount).toString()
                           )
                           throw var202 as java.lang.Throwable
                        }

                        currentLine = reader.readLine()
                     }

                     faceNum = 0

                     // $VF: Unable to resugar Kotlin loop from Java for loop
                     currentLine = reader.readLine()
                     while (true) {
                        if (currentLine != null) break
                        lineCount++
                        val `$this$trim$iv$ivx`: java.lang.CharSequence = Regex("\\s+").replace(currentLine, " ")
                        var `startIndex$iv$ivx`: Int = 0
                        var `endIndex$iv$ivx`: Int = `$this$trim$iv$ivx`.length()
                           - 1
                           var `startFound$iv$ivx`: Boolean = false

                        while (`startIndex$iv$ivx` <= `endIndex$iv$ivx`) {
                           val var189: Boolean = `$this$trim$iv$ivx`.charAt(if (!`startFound$iv$ivx`) `startIndex$iv$ivx` else `endIndex$iv$ivx`)
                              <= ' '
                              if (!`startFound$iv$ivx`) {
                              if (!var189) {
                                 `startFound$iv$ivx` = true
                              } else {
                                 `startIndex$iv$ivx`++
                              }
                           } else {
                              if (!var189) {
                                 break
                              }

                              `endIndex$iv$ivx`--
                           }
                        }

                        currentLine = `$this$trim$iv$ivx`.subSequence(`startIndex$iv$ivx`, `endIndex$iv$ivx` + 1).toString()
                        if (MetasequoiaObject.Companion.access$isValidFaceLine(Companion, currentLine)) {
                           var var203: java.util.List
                           run label831@{
                              val var70: java.util.List = Regex(" ").split(currentLine, 0)
                              if (!var70.isEmpty()) {
                                 val var129: java.util.ListIterator = var70.listIterator(var70.size())

                                 while (var129.hasPrevious()) {
                                    if (var129.previous() as java.lang.String.length()
                                       != 0) {
                                       var203 = CollectionsKt.take(var70, var129.nextIndex() + 1)
                                       return@label831
                                    }
                                 }
                              }

                              var203 = CollectionsKt.emptyList()
                           }

                           val var204: Array<Any> = var203.toArray(arrayOfNulls(0))
                           if (var204 == null) {
                              throw TypeCastException("null cannot be cast to non-null type kotlin.Array<T>")
                           }

                           faceNum = Integer.parseInt((var204 as Array<java.lang.String>)[1])
                           break
                        }

                        currentLine = reader.readLine()
                     }

                     if (faceNum > 0) {
                        // $VF: Unable to resugar Kotlin loop from Java for loop
                        currentLine = reader.readLine()
                        while (true) {
                           if (currentLine != null) break
                           lineCount++
                           val `$this$trim$iv$ivx`: java.lang.CharSequence = Regex("\\s+").replace(currentLine, " ")
                           var `startIndex$iv$ivx`: Int = 0
                           var `endIndex$iv$ivx`: Int = `$this$trim$iv$ivx`.length()
                              - 1
                              var `startFound$iv$ivx`: Boolean = false

                           while (`startIndex$iv$ivx` <= `endIndex$iv$ivx`) {
                              val var191: Boolean = `$this$trim$iv$ivx`.charAt(if (!`startFound$iv$ivx`) `startIndex$iv$ivx` else `endIndex$iv$ivx`)
                                 <= ' '
                                 if (!`startFound$iv$ivx`) {
                                 if (!var191) {
                                    `startFound$iv$ivx` = true
                                 } else {
                                    `startIndex$iv$ivx`++
                                 }
                              } else {
                                 if (!var191) {
                                    break
                                 }

                                 `endIndex$iv$ivx`--
                              }
                           }

                           var var205: java.util.List
                           run label846@{
                              currentLine = `$this$trim$iv$ivx`.subSequence(`startIndex$iv$ivx`, `endIndex$iv$ivx` + 1).toString()
                              val var104: java.util.List = Regex(" ").split(currentLine, 0)
                              if (!var104.isEmpty()) {
                                 val var154: java.util.ListIterator = var104.listIterator(var104.size())

                                 while (var154.hasPrevious()) {
                                    if (var154.previous() as java.lang.String.length()
                                       != 0) {
                                       var205 = CollectionsKt.take(var104, var154.nextIndex() + 1)
                                       return@label846
                                    }
                                 }
                              }

                              var205 = CollectionsKt.emptyList()
                           }

                           val var206: Array<Any> = var205.toArray(arrayOfNulls(0))
                           if (var206 == null) {
                              throw TypeCastException("null cannot be cast to non-null type kotlin.Array<T>")
                           }

                           val var74: Array<java.lang.String> = var206 as Array<java.lang.String>
                           if ((var206 as Array<java.lang.String>).length > 2) {
                              if (Integer.parseInt(var74[0]) >= 3) {
                                 val var106: Array<Face> = this.parseFace(currentLine)
                                 var35.getFaces().addAll(Arrays.asList(Arrays.copyOf(var106, var106.length) as Array<Face>))
                              }

                              if (--faceNum <= 0) {
                                 break
                              }
                           } else if (Integer.parseInt(var74[0]) != 3
                              )
                            {
                              val var207: ModelFormatException = ModelFormatException
                              val var209: StringBuilder = StringBuilder().append("found face is not triangle : ")
                              var207./* $VF: Unable to resugar constructor */<init>(
                                 var209.append(this.fileName).append(" : line=").append(lineCount).toString()
                              )
                              throw var207 as java.lang.Throwable
                           }

                           currentLine = reader.readLine()
                        }

                        Companion.calcVerticesNormal(var35, var43, var41)
                     }
                  }

                  val var10001: Int = this.getVertexNum()
                  if (this.vertices == null) {
                     Intrinsics.throwNpe()
                  }

                  this.setVertexNum(var10001 + this.vertices.size())
                  this.setFaceNum(this.getFaceNum()
                        + var35.getFaces().size())
                  this.groupObjects.add(var35)
               }
            }

            currentLine = reader.readLine()
         }
      } catch (var32: IOException) {
         val var195: ModelFormatException = ModelFormatException
         val var10002: StringBuilder = StringBuilder().append("IO Exception reading model format : ")
         var195./* $VF: Unable to resugar constructor */<init>(
            var10002.append(this.fileName).append("\n ").append(lineCount).append(": ").append(currentLine).toString(),
            var32
         )
         throw var195 as java.lang.Throwable
      } finally {
         if (var27) {
            this.checkMinMaxFinal()
            this.vertices = null as ArrayList<Vertex>

            try {
               if (reader != null) {
                  reader.close()
               }
            } catch (var29: IOException) {
               var29.printStackTrace()
            }

            try {
               inputStream.close()
            } catch (var28: IOException) {
               var28.printStackTrace()
            }
         }
      }

      this.checkMinMaxFinal()
      this.vertices = null as ArrayList<Vertex>

      try {
         reader.close()
      } catch (var31: IOException) {
         var31.printStackTrace()
      }

      try {
         inputStream.close()
      } catch (var30: IOException) {
         var30.printStackTrace()
      }

      val var27: <unknown>
   }

   public open fun renderAll() {
      val var2: java.util.Iterator = this.groupObjects.iterator()

      while (var2.hasNext()) {
         var2.next() as GroupObject.render()
      }
   }

   public fun renderAll(light: Int) {
      val var3: java.util.Iterator = this.groupObjects.iterator()

      while (var3.hasNext()) {
         var3.next() as GroupObject.render(light)
      }
   }

   public open fun renderOnly(vararg groupNames: String) {
      val var3: java.util.Iterator = this.groupObjects.iterator()

      while (var3.hasNext()) {
         val groupObject: GroupObject = var3.next() as GroupObject
         val var6: Array<java.lang.String> = groupNames
         val var7: Int = groupNames.length

         repeat(var7) { var5 ->
            if (StringsKt.equals(var6[var5], groupObject.getName(), true)) {
               groupObject.render()
            }
         }
      }
   }

   public fun renderOnly(light: Int, vararg groupNames: String) {
      val var4: java.util.Iterator = this.groupObjects.iterator()

      while (var4.hasNext()) {
         val groupObject: GroupObject = var4.next() as GroupObject
         val var7: Array<java.lang.String> = groupNames
         val var8: Int = groupNames.length

         repeat(var8) { var6 ->
            if (StringsKt.equals(var7[var6], groupObject.getName(), true)) {
               groupObject.render(light)
            }
         }
      }
   }

   public open fun renderPart(partName: String) {
      if (partName.charAt(0) == '$') {
               } else {
         val var6: java.util.Iterator = this.groupObjects.iterator()

         while (var6.hasNext()) {
            val var4: GroupObject = var6.next() as GroupObject
            if (StringsKt.equals(partName, var4.getName(), true)) {
               var4.render()
            }
         }
      }
   }

   public fun renderPart(light: Int, partName: String) {
      if (partName.charAt(0) == '$') {
               } else {
         val var7: java.util.Iterator = this.groupObjects.iterator()

         while (var7.hasNext()) {
            val var5: GroupObject = var7.next() as GroupObject
            if (StringsKt.equals(partName, var5.getName(), true)) {
               var5.render(light)
            }
         }
      }
   }

   public open fun renderAllExcept(vararg excludedGroupNames: String) {
      val var3: java.util.Iterator = this.groupObjects.iterator()

      while (var3.hasNext()) {
         val groupObject: GroupObject = var3.next() as GroupObject
         var skipPart: Boolean = false
         val var7: Array<java.lang.String> = excludedGroupNames
         val var8: Int = excludedGroupNames.length

         repeat(var8) { var6 ->
            if (StringsKt.equals(var7[var6], groupObject.getName(), true)) {
               skipPart = true
            }
         }

         if (!skipPart) {
            groupObject.render()
         }
      }
   }

   public override fun renderAllLine(startLine: Int, maxLine: Int) {
      val tessellator: Tessellator = Tessellator.field_78398_a
      Tessellator.field_78398_a.func_78371_b(1)
      this.renderAllLine(tessellator, maxLine)
      tessellator.func_78381_a()
   }

   public fun renderAllLine(tessellator: Tessellator, maxLine: Int) {
      val lineCnt: Int = 0
      val var5: java.util.Iterator = this.groupObjects.iterator()

      while (var5.hasNext()) {
         val groupObject: GroupObject = var5.next() as GroupObject
         if (groupObject.getFaces().size()
            > 0) {
            val var7: java.util.Iterator = groupObject.getFaces().iterator()

            while (var7.hasNext()) {
               val face: Face = var7.next() as Face
               var i: Int = 0
               var var10000: Array<Vertex> = face.getVertices()
               if (var10000 == null) {
                  Intrinsics.throwNpe()
               }

               for (var9 in var10000.length / 3..i) {
                  var10000 = face.getVertices()
                  if (var10000 == null) {
                     Intrinsics.throwNpe()
                  }

                  val v1: Vertex = var10000[i * 3 + 0]
                  var10000 = face.getVertices()
                  if (var10000 == null) {
                     Intrinsics.throwNpe()
                  }

                  val v2: Vertex = var10000[i * 3 + 1]
                  var10000 = face.getVertices()
                  if (var10000 == null) {
                     Intrinsics.throwNpe()
                  }

                  val v3: Vertex = var10000[i * 3 + 2]
                  if (++lineCnt > maxLine) {
                     return
                  }

                  tessellator.func_78377_a((double)v1.getX(), (double)v1.getY(), (double)v1.getZ())
                  tessellator.func_78377_a((double)v2.getX(), (double)v2.getY(), (double)v2.getZ())
                  if (++lineCnt > maxLine) {
                     return
                  }

                  tessellator.func_78377_a((double)v2.getX(), (double)v2.getY(), (double)v2.getZ())
                  tessellator.func_78377_a((double)v3.getX(), (double)v3.getY(), (double)v3.getZ())
                  if (++lineCnt > maxLine) {
                     return
                  }

                  tessellator.func_78377_a((double)v3.getX(), (double)v3.getY(), (double)v3.getZ())
                  tessellator.func_78377_a((double)v1.getX(), (double)v1.getY(), (double)v1.getZ())
               }
            }
         }
      }
   }

   private fun parseFace(line: String): Array<Face> {
      var var10000: java.util.List
      run label87@{
         val var10: java.util.List = Regex("[ VU)(M]+").split(line, 0)
         if (!var10.isEmpty()) {
            val var18: java.util.ListIterator = var10.listIterator(var10.size())

            while (var18.hasPrevious()) {
               if (var18.previous() as java.lang.String.length()
                  != 0) {
                  var10000 = CollectionsKt.take(var10, var18.nextIndex() + 1)
                  return@label87
               }
            }
         }

         var10000 = CollectionsKt.emptyList()
      }

      val var27: Array<Any> = var10000.toArray(arrayOfNulls(0))
      if (var27 == null) {
         throw TypeCastException("null cannot be cast to non-null type kotlin.Array<T>")
      } else {
         val s: Array<java.lang.String> = var27 as Array<java.lang.String>
         val var12: Int = Integer.parseInt((var27 as Array<java.lang.String>)[0])
         val var16: Int = if (StringsKt.contains$default(line, "M", false, 2, null))
            1
            else
            0
            val var20: Array<Face> = arrayOfNulls(var12 - 2)
         var var24: Int = 0

         for (var25 in var12 - 2..var24) {
            val var23: Int = var24 * 2 + var12 + var16
            val var26: Face = Face()
            var26.setVerticesID(intArrayOf(
                  Integer.parseInt(s[var24 + 3]),
                  Integer.parseInt(s[var24 + 2]),
                  Integer.parseInt(s[1])
               ))
            val var10001: Array<Vertex> = arrayOfNulls(3)
            val var10004: ArrayList = this.vertices
            if (this.vertices == null) {
               Intrinsics.throwNpe()
            }

            var var10005: IntArray = var26.getVerticesID()
            if (var10005 == null) {
               Intrinsics.throwNpe()
            }

            val var28: Any = var10004.get(var10005[0])
            var10001[0] = var28 as Vertex
            val var29: ArrayList = this.vertices
            if (this.vertices == null) {
               Intrinsics.throwNpe()
            }

            var10005 = var26.getVerticesID()
            if (var10005 == null) {
               Intrinsics.throwNpe()
            }

            val var30: Any = var29.get(var10005[1])
            var10001[1] = var30 as Vertex
            val var31: ArrayList = this.vertices
            if (this.vertices == null) {
               Intrinsics.throwNpe()
            }

            var10005 = var26.getVerticesID()
            if (var10005 == null) {
               Intrinsics.throwNpe()
            }

            val var32: Any = var31.get(var10005[2])
            var10001[2] = var32 as Vertex
            var26.setVertices(var10001)
            if (s.length >= var12 * 3 + 1) {
               var26.setTextureCoordinates(arrayOf(
                     TextureCoordinate(
                        Float.parseFloat(s[var23 + 5]),
                        Float.parseFloat(s[var23 + 6]),
                        0.0F,
                        4,
                        null
                     ),
                     TextureCoordinate(
                        Float.parseFloat(s[var23 + 3]),
                        Float.parseFloat(s[var23 + 4]),
                        0.0F,
                        4,
                        null
                     ),
                     TextureCoordinate(
                        Float.parseFloat(s[var12 + var16 + 1]),
                        Float.parseFloat(s[var12 + var16 + 2]),
                        0.0F,
                        4,
                        null
                     )
                  ))
            } else {
               if (s.length > var12 + 2) {
               }

               var26.setTextureCoordinates(arrayOf(
                     TextureCoordinate(0.0F, 0.0F, 0.0F, 4, null),
                     TextureCoordinate(0.0F, 0.0F, 0.0F, 4, null),
                     TextureCoordinate(0.0F, 0.0F, 0.0F, 4, null)
                  ))
            }

            var26.setFaceNormal(var26.calculateFaceNormal())
            var20[var24] = var26
         }

         return ArraysKt.requireNoNulls(var20) as Array<Face>
      }
   }

   @Throws(net/minecraftforge/client/model/ModelFormatException::class)
   private fun parseGroupObject(line: String, lineCount: Int): GroupObject? {
      var group: GroupObject = null as GroupObject
      if (!MetasequoiaObject.Companion.access$isValidGroupObjectLine(Companion, line)) {
         val var30: ModelFormatException = ModelFormatException
         val var10002: StringBuilder = StringBuilder().append("Error parsing entry ('").append(line).append("', line ").append(lineCount).append(") in file '")
         var30./* $VF: Unable to resugar constructor */<init>(
            var10002.append(this.fileName).append("' - Incorrect format").toString()
         )
         throw var30 as java.lang.Throwable
      } else {
         var var10000: java.util.List
         run label65@{
            val var12: java.util.List = Regex(" ").split(line, 0)
            if (!var12.isEmpty()) {
               val var21: java.util.ListIterator = var12.listIterator(var12.size())

               while (var21.hasPrevious()) {
                  if (var21.previous() as java.lang.String.length()
                     != 0) {
                     var10000 = CollectionsKt.take(var12, var21.nextIndex() + 1)
                     return@label65
                  }
               }
            }

            var10000 = CollectionsKt.emptyList()
         }

         val var28: Array<Any> = var10000.toArray(arrayOfNulls(0))
         if (var28 == null) {
            throw TypeCastException("null cannot be cast to non-null type kotlin.Array<T>")
         } else {
            val var18: java.lang.String = (var28 as Array<java.lang.String>)[1]
            val var26: Int = (var28 as Array<java.lang.String>)[1].length()
               - 1
               if (var18 == null) {
               throw TypeCastException("null cannot be cast to non-null type java.lang.String")
            } else {
               val var29: java.lang.String = var18.substring(1, var26)
               if (var29.length() > 0) {
                  group = GroupObject(var29, 0, 2, null)
               }

               return group
            }
         }
      }
   }

   public open fun getType(): String {
      return "mqo"
   }

   public override fun renderAll(startFace: Int, maxFace: Int) {
      var startFacex: Int = startFace
      if (startFace < 0) {
         startFacex = 0
      }

      val tessellator: Tessellator = Tessellator.field_78398_a
      Tessellator.field_78398_a.func_78371_b(4)
      this.renderAll(tessellator, startFacex, maxFace)
      tessellator.func_78381_a()
   }

   public fun renderAll(tessellator: Tessellator, startFace: Int, maxLine: Int) {
      val faceCnt: Int = 0
      val var6: java.util.Iterator = this.groupObjects.iterator()

      while (var6.hasNext()) {
         val groupObject: GroupObject = var6.next() as GroupObject
         if (groupObject.getFaces().size()
            > 0) {
            val var8: java.util.Iterator = groupObject.getFaces().iterator()

            while (var8.hasNext()) {
               val face: Face = var8.next() as Face
               if (++faceCnt >= startFace) {
                  if (faceCnt > maxLine) {
                     return
                  }

                  face.addFaceForRender(tessellator)
               }
            }
         }
      }
   }


   public constructor(resource: ResourceLocation) : Intrinsics.checkParameterIsNotNull(resource, "resource") {
      super()
      this.vertices = ArrayList<>()
      this.groupObjects = ArrayList<>()
      val var10001: java.lang.String = resource.toString()
      Intrinsics.checkExpressionValueIsNotNull(var10001, "resource.toString()")
      this.fileName = var10001

      try {
         val var4: Minecraft = Minecraft.func_71410_x()
         Intrinsics.checkExpressionValueIsNotNull(var4, "Minecraft.getMinecraft()")
         val e: IResource = var4.func_110442_L().func_110536_a(resource)
         Intrinsics.checkExpressionValueIsNotNull(e, "res")
         val var5: InputStream = e.func_110527_b()
         Intrinsics.checkExpressionValueIsNotNull(var5, "res.inputStream")
         this.loadObjModel(var5)
      } catch (var3: IOException) {
         val var10000: ModelFormatException = ModelFormatException
         val var10002: StringBuilder = StringBuilder().append("IO Exception reading model format:")
         if (this.fileName == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fileName")
         }

         var10000./* $VF: Unable to resugar constructor */<init>(var10002.append(this.fileName).toString(), var3)
         throw var10000 as java.lang.Throwable
      }
   }

   public companion object {
      public fun calcVerticesNormal(group: GroupObject, shading: Boolean, facet: Double) {
         val var6: java.util.Iterator = group.getFaces().iterator()

         while (var6.hasNext()) {
            val f: Face = var6.next() as Face
            var var10000: IntArray = f.getVerticesID()
            if (var10000 == null) {
               Intrinsics.throwNpe()
            }

            val tmpArray: Array<Vertex> = arrayOfNulls(var10000.length)
            var i: Int = 0
            var10000 = f.getVerticesID()
            if (var10000 == null) {
               Intrinsics.throwNpe()
            }

            for (var9 in var10000.length..i) {
               val var12: MetasequoiaObject.Companion = this
               var var10001: Vertex = f.getFaceNormal()
               val var10002: IntArray = f.getVerticesID()
               if (var10002 == null) {
                  Intrinsics.throwNpe()
               }

               val vn: Vertex = var12.getVerticesNormalFromFace(var10001, var10002[i], group, (float)facet)
               vn.normalize()
               if (shading) {
                  val var13: Vertex = f.getFaceNormal()
                  if (var13 == null) {
                     Intrinsics.throwNpe()
                  }

                  val var14: Float = var13.getX()
                     * vn.getX()
                     var10001 = f.getFaceNormal()
                  if (var10001 == null) {
                     Intrinsics.throwNpe()
                  }

                  val var15: Float = var14
                     + var10001.getY()
                        * vn.getY()
                        var10001 = f.getFaceNormal()
                  if (var10001 == null) {
                     Intrinsics.throwNpe()
                  }

                  if (var15
                        + var10001.getZ()
                           * vn.getZ()
                     >= facet) {
                     tmpArray[i] = vn
                  } else {
                     tmpArray[i] = f.getFaceNormal()
                  }
               } else {
                  tmpArray[i] = f.getFaceNormal()
               }
            }

            f.setVertexNormals(ArraysKt.requireNoNulls(tmpArray) as Array<Vertex>)
         }
      }

      public fun getVerticesNormalFromFace(faceNormal: Vertex?, verticesID: Int, group: GroupObject, facet: Float): Vertex {
         val v: Vertex = Vertex(0.0F, 0.0F, 0.0F)
         val var7: java.util.Iterator = group.getFaces().iterator()

         label72@ while (var7.hasNext()) {
            val f: Face = var7.next() as Face
            val var10000: IntArray = f.getVerticesID()
            if (var10000 == null) {
               Intrinsics.throwNpe()
            }

            val var10: IntArray = var10000
            val var11: Int = var10000.length

            repeat(var11) { var9 ->
               if (var10[var9] == verticesID) {
                  val var12: Vertex = f.getFaceNormal()
                  if (var12 == null) {
                     Intrinsics.throwNpe()
                  }

                  val var13: Float = var12.getX()
                  if (faceNormal == null) {
                     Intrinsics.throwNpe()
                  }

                  val var14: Float = var13 * faceNormal.getX()
                  var var10001: Vertex = f.getFaceNormal()
                  if (var10001 == null) {
                     Intrinsics.throwNpe()
                  }

                  val var15: Float = var14
                     + var10001.getY()
                        * faceNormal.getY()
                        var10001 = f.getFaceNormal()
                  if (var10001 == null) {
                     Intrinsics.throwNpe()
                  }

                  if (!(
                     var15
                           + var10001.getZ()
                              * faceNormal.getZ()
                        < facet
                  )) {
                     var10001 = f.getFaceNormal()
                     if (var10001 == null) {
                        Intrinsics.throwNpe()
                     }

                     v.add(var10001)
                  }
                  continue@label72
               }
            }
         }

         v.normalize()
         return v
      }

      private fun isValidGroupObjectLine(line: String): Boolean {
         var var10000: java.util.List
         run label58@{
            val var10: java.util.List = Regex(" ").split(line, 0)
            if (!var10.isEmpty()) {
               val var16: java.util.ListIterator = var10.listIterator(var10.size())

               while (var16.hasPrevious()) {
                  if (var16.previous() as java.lang.String.length()
                     != 0) {
                     var10000 = CollectionsKt.take(var10, var16.nextIndex() + 1)
                     return@label58
                  }
               }
            }

            var10000 = CollectionsKt.emptyList()
         }

         val var19: Array<Any> = var10000.toArray(arrayOfNulls(0))
         if (var19 == null) {
            throw TypeCastException("null cannot be cast to non-null type kotlin.Array<T>")
         } else {
            return (var19 as Array<java.lang.String>).length >= 2
               && !(
                  Intrinsics.areEqual((var19 as Array<java.lang.String>)[0], "Object") xor true
               )
               && (var19 as Array<java.lang.String>)[1].length() >= 4
               && (var19 as Array<java.lang.String>)[1].charAt(0)
                  == '"'
               }
      }

      private fun isValidVertexLine(line: String): Boolean {
         var var10000: java.util.List
         run label38@{
            val var10: java.util.List = Regex(" ").split(line, 0)
            if (!var10.isEmpty()) {
               val var16: java.util.ListIterator = var10.listIterator(var10.size())

               while (var16.hasPrevious()) {
                  if (var16.previous() as java.lang.String.length()
                     != 0) {
                     var10000 = CollectionsKt.take(var10, var16.nextIndex() + 1)
                     return@label38
                  }
               }
            }

            var10000 = CollectionsKt.emptyList()
         }

         val var19: Array<Any> = var10000.toArray(arrayOfNulls(0))
         if (var19 == null) {
            throw TypeCastException("null cannot be cast to non-null type kotlin.Array<T>")
         } else {
            return Intrinsics.areEqual((var19 as Array<java.lang.String>)[0], "vertex")
         }
      }

      private fun isValidFaceLine(line: String): Boolean {
         var var10000: java.util.List
         run label38@{
            val var10: java.util.List = Regex(" ").split(line, 0)
            if (!var10.isEmpty()) {
               val var16: java.util.ListIterator = var10.listIterator(var10.size())

               while (var16.hasPrevious()) {
                  if (var16.previous() as java.lang.String.length()
                     != 0) {
                     var10000 = CollectionsKt.take(var10, var16.nextIndex() + 1)
                     return@label38
                  }
               }
            }

            var10000 = CollectionsKt.emptyList()
         }

         val var19: Array<Any> = var10000.toArray(arrayOfNulls(0))
         if (var19 == null) {
            throw TypeCastException("null cannot be cast to non-null type kotlin.Array<T>")
         } else {
            return Intrinsics.areEqual((var19 as Array<java.lang.String>)[0], "face")
         }
      }
   }
}
