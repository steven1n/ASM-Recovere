# 精读材料: SREDUpdateConfig
> 源文件: asm/radarEntity/server/SREDUpdateConfig.kt  总行数: 18

## 类声明
```
public class SREDUpdateConfig(surveillanceMaxHeight: Boolean) {
public final val surveillanceMaxHeight: Boolean
@JvmStatic
private SREDUpdateConfig default = SREDUpdateConfig(false);
@JvmStatic
public SREDUpdateConfig.Companion Companion = SREDUpdateConfig.Companion(null);

```

## 算法密集方法（1个，建议逐行精读）

### `public class SREDUpdateConfig(surveillanceMaxHeight: Boolean) {`  (行 3-17, 15行)
```kotlin
public class SREDUpdateConfig(surveillanceMaxHeight: Boolean) {
   public final val surveillanceMaxHeight: Boolean
   @JvmStatic
   private SREDUpdateConfig default = SREDUpdateConfig(false);
   @JvmStatic
   public SREDUpdateConfig.Companion Companion = SREDUpdateConfig.Companion(null);

   init {
      this.surveillanceMaxHeight = surveillanceMaxHeight
   }

   public companion object {
      public final val default: SREDUpdateConfig
   }
}
```

## 简单方法（0个，getter/setter/短方法，折叠）
