# 精读材料: ASMRecipe
> 源文件: asm/recipe/ASMRecipe.kt  总行数: 29

## 类声明
```
public class ASMRecipe {
@JvmStatic
public ASMRecipe.Companion Companion = ASMRecipe.Companion(null);

```

## 算法密集方法（1个，建议逐行精读）

### `public ASMRecipe.Companion Companion = ASMRecipe.Companion(null);`  (行 11-27, 17行)
```kotlin
   public ASMRecipe.Companion Companion = ASMRecipe.Companion(null);

   public companion object {
      public fun registerRecipe() {
         GameRegistry.addRecipe(ItemStack(BlockCable.INSTANCE as Block, 1, 0), arrayOf(
               "  #",
               " # ",
               "#  ",
               Character.valueOf('#'),
               Items.field_151042_j
            ))
         GameRegistry.addShapelessRecipe(ItemStack(BlockCable.INSTANCE as Block, 1, 1), arrayOf(ItemStack(BlockCable.INSTANCE as Block, 1, 0), ItemStack(Items.field_151100_aR, 1, 8)))
         GameRegistry.addShapelessRecipe(ItemStack(BlockCable.INSTANCE as Block, 1, 2), arrayOf(ItemStack(BlockCable.INSTANCE as Block, 1, 0), ItemStack(Items.field_151100_aR, 1, 0)))
         GameRegistry.addShapelessRecipe(ItemStack(BlockCable.INSTANCE as Block, 1, 0), arrayOf(ItemStack(BlockCable.INSTANCE as Block, 1, 1), ItemStack(Items.field_151100_aR, 1, 15)))
         GameRegistry.addShapelessRecipe(ItemStack(BlockCable.INSTANCE as Block, 1, 0), arrayOf(ItemStack(BlockCable.INSTANCE as Block, 1, 2), ItemStack(Items.field_151100_aR, 1, 15)))
      }
   }
```

## 简单方法（0个，getter/setter/短方法，折叠）
