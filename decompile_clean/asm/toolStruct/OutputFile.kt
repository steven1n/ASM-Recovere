package com.gitlab.minecraft_defense_force.asm.toolStruct

import java.io.File
import java.io.FileNotFoundException
import java.io.FileOutputStream
import java.io.OutputStreamWriter
import java.io.PrintWriter
import java.nio.charset.StandardCharsets
import kotlin.jvm.internal.Intrinsics

public class OutputFile {
   private final var file: File? = null as File
   private final var pw: PrintWriter? = null as PrintWriter

   public fun open(path: String): Boolean {
      this.close()
      this.file = File(path)

      try {
         val var10001: PrintWriter = PrintWriter
         if (this.file == null) {
            Intrinsics.throwNpe()
         }

         var10001./* $VF: Unable to resugar constructor */<init>(this.file)
         this.pw = var10001
         return true
      } catch (var3: FileNotFoundException) {
         return false
      }
   }

   public fun open(outFile: File): Boolean {
      this.close()
      this.file = outFile

      try {
         val var10001: PrintWriter = PrintWriter
         if (this.file == null) {
            Intrinsics.throwNpe()
         }

         var10001./* $VF: Unable to resugar constructor */<init>(this.file)
         this.pw = var10001
         return true
      } catch (var3: FileNotFoundException) {
         return false
      }
   }

   public fun openUTF8(path: String): Boolean {
      this.close()
      this.file = File(path)

      try {
         val var10001: PrintWriter = PrintWriter
         val var10003: OutputStreamWriter = OutputStreamWriter
         val var10005: FileOutputStream = FileOutputStream
         if (this.file == null) {
            Intrinsics.throwNpe()
         }

         var10005./* $VF: Unable to resugar constructor */<init>(this.file)
         var10003./* $VF: Unable to resugar constructor */<init>(var10005, StandardCharsets.UTF_8)
         var10001./* $VF: Unable to resugar constructor */<init>(var10003)
         this.pw = var10001
         return true
      } catch (var3: Exception) {
         var3.printStackTrace()
         return false
      }
   }

   public fun openUTF8(outFile: File): Boolean {
      this.close()
      this.file = outFile

      try {
         val var10001: PrintWriter = PrintWriter
         val var10003: OutputStreamWriter = OutputStreamWriter
         val var10005: FileOutputStream = FileOutputStream
         if (this.file == null) {
            Intrinsics.throwNpe()
         }

         var10005./* $VF: Unable to resugar constructor */<init>(this.file)
         var10003./* $VF: Unable to resugar constructor */<init>(var10005, StandardCharsets.UTF_8)
         var10001./* $VF: Unable to resugar constructor */<init>(var10003)
         this.pw = var10001
         return true
      } catch (var3: Exception) {
         var3.printStackTrace()
         return false
      }
   }

   public fun writeLine(s: String?) {
      if (this.pw != null && s != null) {
         if (this.pw == null) {
            Intrinsics.throwNpe()
         }

         this.pw.println(s)
      }
   }

   public fun close() {
      if (this.pw != null) {
         if (this.pw == null) {
            Intrinsics.throwNpe()
         }

         this.pw.close()
      }

      this.pw = null as PrintWriter
   }
}
