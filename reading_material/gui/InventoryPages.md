# 精读材料: InventoryPages
> 源文件: asm/gui/InventoryPages.kt  总行数: 75

## 类声明
```
public class InventoryPages(chest: TileVLS, page: Int) : IInventory {
public final val offcet: Int
public final val chest: TileVLS
public final val page: Int

```

## 算法密集方法（1个，建议逐行精读）

### `public class InventoryPages(chest: TileVLS, page: Int) : IInventory {`  (行 9-74, 66行)
```kotlin
public class InventoryPages(chest: TileVLS, page: Int) : IInventory {
   public final val offcet: Int
   public final val chest: TileVLS
   public final val page: Int

   fun func_70296_d() {
      this.chest.func_70296_d()
   }

   fun func_70298_a(slot: Int, amount: Int): ItemStack? {
      this.chest.func_70298_a(this.offcet + slot, amount)
   }

   fun func_70302_i_(): Int {
      this.func_70302_i_()
   }

   fun func_70304_b(slot: Int): ItemStack? {
      this.chest.func_70304_b(this.offcet + slot)
   }

   fun func_145818_k_(): Boolean {
      this.chest.func_145818_k_()
   }

   fun func_94041_b(p_94041_1_: Int, p_94041_2_: ItemStack?): Boolean {
      p_94041_2_ == null
         || this.chest.func_94041_b(p_94041_1_, p_94041_2_)
      }

   fun func_145825_b(): java.lang.String {
      this.chest.func_145825_b()
   }

   fun func_70297_j_(): Int {
      this.chest.func_70297_j_()
   }

   fun func_70300_a(player: EntityPlayer): Boolean {
      this.chest.func_70300_a(player)
   }

   fun func_70295_k_() {
      this.chest.func_70295_k_()
   }

   fun func_70305_f() {
      this.chest.func_70305_f()
   }

   fun func_70299_a(slot: Int, stack: ItemStack?) {
      this.chest.func_70299_a(this.offcet + slot, stack)
   }

   fun func_70301_a(slot: Int): ItemStack? {
      this.chest.func_70301_a(this.offcet + slot)
   }

   init {
      Intrinsics.checkParameterIsNotNull(chest, "chest")
      super()
      this.chest = chest
      this.page = page
      this.offcet = this.page * 32
   }
}
```

## 简单方法（0个，getter/setter/短方法，折叠）
