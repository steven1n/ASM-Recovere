# 精读材料: RecordedVideoSaveController
> 源文件: asm/radar/lsd/RecordedVideoSaveController.kt  总行数: 98

## 类声明
```
public class RecordedVideoSaveController {
private final val recordedVideoLocation: File = File(DimensionManager.getCurrentSaveRootDirectory(), "AegisSystemMod/Radar")
@JvmStatic
private Gson gson = Gson();
@JvmStatic
private SimpleDateFormat dateFormat = SimpleDateFormat("yyyy-MM-dd_HH.mm.ss");
@JvmStatic
public RecordedVideoSaveController.Companion Companion = RecordedVideoSaveController.Companion(null);
```

## 算法密集方法（2个，建议逐行精读）

### `public RecordedVideoSaveController.Companion Companion = RecordedVideoSaveController.Companion(null);`  (行 20-57, 38行)
```kotlin
   public RecordedVideoSaveController.Companion Companion = RecordedVideoSaveController.Companion(null);

   public fun getAllRecordedDataNames(): List<String> {
      if (!this.recordedVideoLocation.exists()) {
         return CollectionsKt.emptyList()
      } else if (!this.recordedVideoLocation.isDirectory()) {
         return CollectionsKt.emptyList()
      } else {
         val var10000: Array<Any> = this.recordedVideoLocation.list()
         if (var10000 == null) {
            Intrinsics.throwNpe()
         }

         val `destination$iv$iv`: java.util.Collection = ArrayList()
         val var6: Array<Any> = var10000
         val `item$iv$iv`: Int = var10000.length

         repeat(`item$iv$iv`) {
            val var9: Any = var6[it]
            val itx: java.lang.String = (java.lang.String)var6[it]
            if (StringsKt.endsWith$default(itx, ".json", false, 2, null)) {
               `destination$iv$iv`.add(var9)
            }
         }

         val `destination$iv$ivx`: java.util.Collection = ArrayList(
            CollectionsKt.collectionSizeOrDefault(`destination$iv$iv` as java.util.List, 10)
         )
         val var21: java.util.Iterator = `destination$iv$iv` as java.util.List.iterator()

         while (var21.hasNext()) {
            val var23: java.lang.String = var21.next() as java.lang.String
            `destination$iv$ivx`.add(StringsKt.substringBeforeLast$default(var23, '.', null, 2, null))
         }

         return `destination$iv$ivx` as MutableList<java.lang.String>
      }
   }
```

### `public fun getRecorded(name: String): RecordingData? {`  (行 80-94, 15行)
```kotlin
   public fun getRecorded(name: String): RecordingData? {
      if (!this.recordedVideoLocation.isDirectory()) {
         return null
      } else if (!this.recordedVideoLocation.exists()) {
         return null
      } else {
         val file: File = FilesKt.resolve(this.recordedVideoLocation, StringBuilder().append(name).append(".json").toString())
         if (!file.exists()) {
            return null
         } else {
            Logger.info(StringBuilder().append("loading recording data named ").append(name).toString())
            return gson.fromJson(FilesKt.readText$default(file, null, 1, null), RecordingData.class) as RecordingData
         }
      }
   }
```

## 简单方法（2个，getter/setter/短方法，折叠）
- `public fun saveRecorded(name: String, data: RecordingData) {` (行59)
- `public fun saveRecorded(date: Date, data: RecordingData): String {` (行74)
