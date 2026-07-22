# 精读材料: DirectionModelParallelLoad
> 源文件: asm/modelLoader/DirectionModelParallelLoad.kt  总行数: 49

## 类声明
```
public abstract class DirectionModelParallelLoad<T extends TileEntity> : ModelBase {
@JvmField
protected final var flagLoadedModel: Boolean
private set

```

## 算法密集方法（1个，建议逐行精读）

### `public fun render(tile: Any, x: Double, y: Double, z: Double) {`  (行 13-36, 24行)
```kotlin
   public fun render(tile: Any, x: Double, y: Double, z: Double) {
GL11.glPushMatrix()
GL11.glTranslated(x + 0.5, y, z + 0.5)
val ang: Int = tile.func_145832_p() % 4
val baseAngle: Float = 0.0F
var var10000: Float
      when (ang) {
         0 -> var10000 = 0.0F
         1 -> var10000 = 270.0F
         2 -> var10000 = 180.0F
         3 -> var10000 = 90.0F
         else -> throw IllegalArgumentException(
               StringBuilder().append("Tile Model Render BaseAngMetadata. ").append(ang).append(" is not supported.").toString()
            ) as java.lang.Throwable
      }

      GL11.glRotatef(var10000, 0.0F, 1.0F, 0.0F)
      if (!this.flagLoadedModel) {
         this.loadModels()
      }

      this.render(tile)
      GL11.glPopMatrix()
   }
```

## 简单方法（3个，getter/setter/短方法，折叠）
- `protected abstract fun loadModels() {` (行38)
- `public fun loadModels_and_setFlag() {` (行41)
- `protected abstract fun render(tile: Any) {` (行46)
