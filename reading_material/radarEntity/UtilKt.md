# 精读材料: UtilKt
> 源文件: asm/radarEntity/UtilKt.kt  总行数: 42

## 算法密集方法（1个，建议逐行精读）

### `public fun World.isLiving(entity: ServerRadarEntityData): Boolean {`  (行 9-41, 33行)
```kotlin
public fun World.isLiving(entity: ServerRadarEntityData): Boolean {
   var var10000: Boolean
   if (entity is SingleServerRadarEntityData) {
      var10000 = `$this$isLiving`.func_73045_a(entity as SingleServerRadarEntityData.getEntityID())
         != null
      } else {
      if (entity !is ComplexServerRadarEntityData) {
         throw NoWhenBranchMatchedException()
      }

      val `$this$all$iv`: java.lang.Iterable = entity as ComplexServerRadarEntityData.getEntityList()
      if (`$this$all$iv` is java.util.Collection
         && `$this$all$iv` as java.util.Collection.isEmpty()) {
         var10000 = true
      } else {
         val var5: java.util.Iterator = `$this$all$iv`.iterator()

         while (true) {
            if (!var5.hasNext()) {
               var10000 = true
               break
            }

            if (!UtilKt.isLiving(`$this$isLiving`, var5.next() as SingleServerRadarEntityData)) {
               var10000 = false
               break
            }
         }
      }
   }

   return var10000
}
```

## 简单方法（0个，getter/setter/短方法，折叠）
