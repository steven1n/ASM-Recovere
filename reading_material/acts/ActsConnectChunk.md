# 精读材料: ActsConnectChunk
> 源文件: asm/acts/ActsConnectChunk.kt  总行数: 24

## 类声明
```
public class ActsConnectChunk(world: ActsWorld, chunkProvider: ActsChunkProvider, chunkX: Int, chunkZ: Int) : Chunk {
private final val chunkProvider: ActsChunkProvider

```

## 算法密集方法（1个，建议逐行精读）

### `public class ActsConnectChunk(world: ActsWorld, chunkProvider: ActsChunkProvider, chunkX: Int, chunkZ: Int) : Chunk {`  (行 7-23, 17行)
```kotlin
public class ActsConnectChunk(world: ActsWorld, chunkProvider: ActsChunkProvider, chunkX: Int, chunkZ: Int) : Chunk {
   private final val chunkProvider: ActsChunkProvider

   fun func_76622_b(entity: Entity) {
      val var10000: ActsChunkProvider.Acts10ChunkData = this.chunkProvider.getChunkFrom10ChunkCoords(entity.field_70176_ah, entity.field_70164_aj)
      if (var10000 != null) {
         var10000.removeEntity(entity)
      }
   }

   init {
      Intrinsics.checkParameterIsNotNull(world, "world")
      Intrinsics.checkParameterIsNotNull(chunkProvider, "chunkProvider")
      super(world, chunkX, chunkZ)
      this.chunkProvider = chunkProvider
   }
}
```

## 简单方法（0个，getter/setter/短方法，折叠）
