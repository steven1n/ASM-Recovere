# 精读材料: InputFile
> 源文件: asm/toolStruct/InputFile.kt  总行数: 81

## 类声明
```
public class InputFile {
private final var file: File? = null as File

public final var br: BufferedReader? = null as BufferedReader
internal set

```

## 算法密集方法（3个，建议逐行精读）

### `public fun openUTF8(path: String): Boolean {`  (行 22-43, 22行)
```kotlin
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
```

### `public fun readLine(): String? {`  (行 45-63, 19行)
```kotlin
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
```

### `public fun close() {`  (行 65-79, 15行)
```kotlin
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
```

## 简单方法（1个，getter/setter/短方法，折叠）
- `public fun openUTF8(oFile: File): Boolean {` (行17)
