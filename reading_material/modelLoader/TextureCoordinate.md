# 精读材料: TextureCoordinate
> 源文件: asm/modelLoader/TextureCoordinate.kt  总行数: 23

## 类声明
```
public class TextureCoordinate @JvmOverloads  public constructor(u: Float, v: Float, w: Float = 0.0F) {
public final val u: Float
public final val v: Float
public final val w: Float

```

## 算法密集方法（1个，建议逐行精读）

### `public class TextureCoordinate @JvmOverloads  public constructor(u: Float, v: Float, w: Float = 0.0F) {`  (行 7-22, 16行)
```kotlin
public class TextureCoordinate @JvmOverloads  public constructor(u: Float, v: Float, w: Float = 0.0F) {
   public final val u: Float
   public final val v: Float
   public final val w: Float

   init {
      this.u = u
      this.v = v
      this.w = w
   }

   @JvmOverloads
   fun TextureCoordinate(u: Float, v: Float) {
      this(u, v, 0.0F, 4, null)
   }
}
```

## 简单方法（0个，getter/setter/短方法，折叠）
