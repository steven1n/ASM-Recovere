# 精读材料: TargetType
> 源文件: asm/enums/TargetType.kt  总行数: 21

## 算法密集方法（1个，建议逐行精读）

### `public enum class TargetType(memberID: Int) {`  (行 3-20, 18行)
```kotlin
public enum class TargetType(memberID: Int) {
   XYZ,
   Entity;

   public final val memberID: Int
   @JvmStatic
   public TargetType.Companion Companion = TargetType.Companion(null);

   init {
      this.memberID = memberID
   }

   public companion object {
      public fun getType(ordinal: Int): TargetType {
         return if (ordinal == 1) TargetType.Entity else TargetType.XYZ
      }
   }
}
```

## 简单方法（0个，getter/setter/短方法，折叠）
