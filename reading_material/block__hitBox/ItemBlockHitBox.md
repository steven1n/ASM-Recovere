# 精读材料: ItemBlockHitBox
> 源文件: asm/block/hitBox/ItemBlockHitBox.kt  总行数: 56

## 算法密集方法（1个，建议逐行精读）

### `public object ItemBlockHitBox : ItemBlock(BlockHitBox.INSTANCE as Block) {`  (行 9-55, 47行)
```kotlin
public object ItemBlockHitBox : ItemBlock(BlockHitBox.INSTANCE as Block) {
   @JvmStatic
   public ItemBlockHitBox INSTANCE = ItemBlockHitBox();

   fun func_77648_a(
      p_77648_1_: ItemStack?,
      p_77648_2_: EntityPlayer?,
      p_77648_3_: World?,
      p_77648_4_: Int,
      p_77648_5_: Int,
      p_77648_6_: Int,
      p_77648_7_: Int,
      p_77648_8_: Float,
      p_77648_9_: Float,
      p_77648_10_: Float
   ): Boolean {
      false
   }

   public open fun func_150936_a(
      p_150936_1_: World?,
      p_150936_2_: Int,
      p_150936_3_: Int,
      p_150936_4_: Int,
      p_150936_5_: Int,
      p_150936_6_: EntityPlayer?,
      p_150936_7_: ItemStack?
   ): Boolean {
      return false
   }

   public open fun placeBlockAt(
      stack: ItemStack?,
      player: EntityPlayer?,
      world: World?,
      x: Int,
      y: Int,
      z: Int,
      side: Int,
      hitX: Float,
      hitY: Float,
      hitZ: Float,
      metadata: Int
   ): Boolean {
      return false
   }
}
```

## 简单方法（0个，getter/setter/短方法，折叠）
