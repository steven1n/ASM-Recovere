# 精读材料: ItemBlockCable
> 源文件: asm/block/cable/ItemBlockCable.kt  总行数: 23

## 类声明
```
public class ItemBlockCable(block: Block) : ItemBlock {
```

## 算法密集方法（1个，建议逐行精读）

### `public class ItemBlockCable(block: Block) : ItemBlock {`  (行 8-22, 15行)
```kotlin
public class ItemBlockCable(block: Block) : ItemBlock {
   fun func_77647_b(par1: Int): Int {
      par1
   }

   fun func_77667_c(par1ItemStack: ItemStack): java.lang.String {
      StringBuilder().append(super.func_77658_a()).append(".").append(par1ItemStack.func_77960_j()).toString()
   }

   init {
      Intrinsics.checkParameterIsNotNull(block, "block")
      super(block)
      this.func_77627_a(true)
   }
}
```

## 简单方法（0个，getter/setter/短方法，折叠）
