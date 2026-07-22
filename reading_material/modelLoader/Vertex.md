# 精读材料: Vertex
> 源文件: asm/modelLoader/Vertex.kt  总行数: 42

## 类声明
```
public class Vertex @JvmOverloads  public constructor(x: Float, y: Float, z: Float = 0.0F) {
public final var x: Float
internal set

public final var y: Float
internal set

public final var z: Float
```

## 算法密集方法（1个，建议逐行精读）

### `public class Vertex @JvmOverloads  public constructor(x: Float, y: Float, z: Float = 0.0F) {`  (行 8-41, 34行)
```kotlin
public class Vertex @JvmOverloads  public constructor(x: Float, y: Float, z: Float = 0.0F) {
   public final var x: Float
      internal set

   public final var y: Float
      internal set

   public final var z: Float
      internal set

   public fun normalize() {
      val d: Double = Math.sqrt((double)(this.x * this.x + this.y * this.y + this.z * this.z))
      this.x = (float)(this.x / d)
      this.y = (float)(this.y / d)
      this.z = (float)(this.z / d)
   }

   public fun add(v: Vertex) {
      this.x = this.x + v.x
      this.y = this.y + v.y
      this.z = this.z + v.z
   }

   init {
      this.x = x
      this.y = y
      this.z = z
   }

   @JvmOverloads
   fun Vertex(x: Float, y: Float) {
      this(x, y, 0.0F, 4, null)
   }
}
```

## 简单方法（0个，getter/setter/短方法，折叠）
