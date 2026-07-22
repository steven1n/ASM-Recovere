# 精读材料: OutputFile
> 源文件: asm/toolStruct/OutputFile.kt  总行数: 119

## 类声明
```
public class OutputFile {
private final var file: File? = null as File
private final var pw: PrintWriter? = null as PrintWriter

```

## 算法密集方法（4个，建议逐行精读）

### `public fun open(path: String): Boolean {`  (行 15-31, 17行)
```kotlin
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
```

### `public fun open(outFile: File): Boolean {`  (行 33-49, 17行)
```kotlin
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
```

### `public fun openUTF8(path: String): Boolean {`  (行 51-72, 22行)
```kotlin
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
```

### `public fun openUTF8(outFile: File): Boolean {`  (行 74-95, 22行)
```kotlin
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
```

## 简单方法（2个，getter/setter/短方法，折叠）
- `public fun writeLine(s: String?) {` (行97)
- `public fun close() {` (行107)
