# 精读材料: CustomModelLoader
> 源文件: asm/modelLoader/CustomModelLoader.kt  总行数: 43

## 算法密集方法（1个，建议逐行精读）

### `public fun parallelLoadModels(listparallelLoad: ArrayList<IParallelModelLoad>) {`  (行 20-41, 22行)
```kotlin
   public fun parallelLoadModels(listparallelLoad: ArrayList<IParallelModelLoad>) {
      val es: ExecutorService = Executors.newFixedThreadPool(Runtime.getRuntime().availableProcessors())

      try {
         val e: java.util.Iterator = listparallelLoad.iterator()

         while (e.hasNext()) {
            val ex: IParallelModelLoad = e.next() as IParallelModelLoad
            es.execute({
               specialRenderer.loadModel()
            })
         }
      } finally {
         es.shutdown()

         try {
            es.awaitTermination(1L, TimeUnit.MINUTES)
         } catch (var7: InterruptedException) {
            throw RuntimeException("error while loading models", var7) as java.lang.Throwable
         }
      }
   }
```

## 简单方法（1个，getter/setter/短方法，折叠）
- `public CustomModelLoader INSTANCE = CustomModelLoader();` (行13)
