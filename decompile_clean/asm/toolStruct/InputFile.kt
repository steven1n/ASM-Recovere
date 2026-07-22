package com.gitlab.minecraft_defense_force.asm.toolStruct

import java.io.BufferedReader
import java.io.File
import java.io.FileInputStream
import java.io.IOException
import java.io.InputStreamReader
import java.nio.charset.StandardCharsets
import kotlin.jvm.internal.Intrinsics

public class InputFile {
   private final var file: File? = null as File

   public final var br: BufferedReader? = null as BufferedReader
      internal set

   public fun openUTF8(oFile: File): Boolean {
      val var10001: java.lang.String = oFile.getPath()
      return this.openUTF8(var10001)
   }

   public fun openUTF8(path: String): Boolean {
      this.close()
      this.file = File(path)

      try {
         val var10001: BufferedReader = BufferedReader
         val var10003: InputStreamReader = InputStreamReader
         val var10005: FileInputStream = FileInputStream
         if (this.file == null) {
            Intrinsics.throwNpe()
         }

         var10005./* $VF: Unable to resugar constructor */<init>(this.file)
         var10003./* $VF: Unable to resugar constructor */<init>(var10005, StandardCharsets.UTF_8)
         var10001./* $VF: Unable to resugar constructor */<init>(var10003)
         this.br = var10001
         return true
      } catch (var3: Exception) {
         var3.printStackTrace()
         return false
      }
   }

   public fun readLine(): String? {
      try {
         val var10000: java.lang.String
         if (this.br != null) {
            if (this.br == null) {
               Intrinsics.throwNpe()
            }

            var10000 = this.br.readLine()
         } else {
            var10000 = null
         }

         return var10000
      } catch (var2: IOException) {
         var2.printStackTrace()
         return null
      }
   }

   public fun close() {
      try {
         if (this.br != null) {
            if (this.br == null) {
               Intrinsics.throwNpe()
            }

            this.br.close()
         }
      } catch (var2: IOException) {
         var2.printStackTrace()
      }

      this.br = null as BufferedReader
   }
}
