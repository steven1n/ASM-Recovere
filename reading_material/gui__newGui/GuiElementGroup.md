# 精读材料: GuiElementGroup
> 源文件: asm/gui/newGui/GuiElementGroup.kt  总行数: 58

## 类声明
```
public open class GuiElementGroup {
private final val children: MutableList<GuiElement> = ArrayList() as java.util.List
private final val childGroups: MutableList<GuiElementGroup> = ArrayList() as java.util.List
private final val groups: MutableList<GuiElementGroup> = ArrayList() as java.util.List

public final var visible: Boolean = true
```

## 算法密集方法（1个，建议逐行精读）

### `private final val groups: MutableList<GuiElementGroup> = ArrayList() as java.util.List`  (行 9-41, 33行)
```kotlin
   private final val groups: MutableList<GuiElementGroup> = ArrayList() as java.util.List

   public final var visible: Boolean = true
      public final get() {
         if (this.visible) {
            val `$this$all$iv`: java.lang.Iterable = this.groups
            var var10000: Boolean
            if (this.groups is java.util.Collection
               && this.groups.isEmpty()) {
               var10000 = true
            } else {
               val var3: java.util.Iterator = `$this$all$iv`.iterator()

               while (true) {
                  if (!var3.hasNext()) {
                     var10000 = true
                     break
                  }

                  if (!var3.next() as GuiElementGroup.getVisible()) {
                     var10000 = false
                     break
                  }
               }
            }

            if (var10000) {
               return true
            }
         }

         return false
      }
```

## 简单方法（2个，getter/setter/短方法，折叠）
- `public fun <T : GuiElement> T.addToGroup(): T {` (行45)
- `public fun <T : GuiElementGroup> T.addToGroup(): T {` (行52)
