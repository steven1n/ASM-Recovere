# 精读材料: ModelCustom
> 源文件: asm/modelLoader/ModelCustom.kt  总行数: 98

## 类声明
```
public abstract class ModelCustom : IModelCustom {
public final var min: Float = 100000.0F
internal set

private final var minX: Float = 100000.0F
private final var minY: Float = 100000.0F
private final var minZ: Float = 100000.0F

```

## 算法密集方法（2个，建议逐行精读）

### `public fun checkMinMax(v: Vertex) {`  (行 32-56, 25行)
```kotlin
   public fun checkMinMax(v: Vertex) {
      if (v.getX() < this.minX) {
         this.minX = v.getX()
      }

      if (v.getY() < this.minY) {
         this.minY = v.getY()
      }

      if (v.getZ() < this.minZ) {
         this.minZ = v.getZ()
      }

      if (v.getX() > this.maxX) {
         this.maxX = v.getX()
      }

      if (v.getY() > this.maxY) {
         this.maxY = v.getY()
      }

      if (v.getZ() > this.maxZ) {
         this.maxZ = v.getZ()
      }
   }
```

### `public fun checkMinMaxFinal() {`  (行 58-87, 30行)
```kotlin
   public fun checkMinMaxFinal() {
      if (this.minX < this.min) {
         this.min = this.minX
      }

      if (this.minY < this.min) {
         this.min = this.minY
      }

      if (this.minZ < this.min) {
         this.min = this.minZ
      }

      if (this.maxX > this.max) {
         this.max = this.maxX
      }

      if (this.maxY > this.max) {
         this.max = this.maxY
      }

      if (this.maxZ > this.max) {
         this.max = this.maxZ
      }

      this.sizeX = this.maxX - this.minX
      this.sizeY = this.maxY - this.minY
      this.sizeZ = this.maxZ - this.minZ
      this.size = this.max - this.min
   }
```

## 简单方法（3个，getter/setter/短方法，折叠）
- `public abstract fun containsPart(paramString: String): Boolean {` (行89)
- `public abstract fun renderAll(paramInt1: Int, paramInt2: Int) {` (行92)
- `public abstract fun renderAllLine(paramInt1: Int, paramInt2: Int) {` (行95)
