# 精读材料: VLSContainerChest
> 源文件: asm/gui/VLSContainerChest.kt  总行数: 214

## 类声明
```
public class VLSContainerChest(iInventory: IInventory, tileVLS: TileVLS, playerInventory: IInventory) : Container {
private final val numRows: Int
private final var offcet: Int
private final val iInventory: IInventory
private final val tileVLS: TileVLS

```

## 算法密集方法（1个，建议逐行精读）

### `public class VLSContainerChest(iInventory: IInventory, tileVLS: TileVLS, playerInventory: IInventory) : Container {`  (行 13-213, 201行)
```kotlin
public class VLSContainerChest(iInventory: IInventory, tileVLS: TileVLS, playerInventory: IInventory) : Container {
   private final val numRows: Int
   private final var offcet: Int
   private final val iInventory: IInventory
   private final val tileVLS: TileVLS

   fun func_75145_c(p_75145_1_: EntityPlayer): Boolean {
      this.iInventory.func_70300_a(p_75145_1_)
   }

   @SideOnly(Side.CLIENT)
   fun func_75131_a(p_75131_1_: Array<ItemStack>) {
      var i: Int = 0

      for (var3 in p_75131_1_.length..i) {
         this.func_75139_a(i).func_75215_d(p_75131_1_[i])
      }
   }

   fun func_82846_b(player: EntityPlayer?, index: Int): ItemStack? {
      var itemstack: ItemStack = null as ItemStack
      val var10000: Any = this.field_75151_b.get(index)
      if (var10000 == null) {
         throw TypeCastException("null cannot be cast to non-null type net.minecraft.inventory.Slot")
      } else {
         val slot: Slot = var10000 as Slot
         if (var10000 as Slot.func_75216_d()) {
            val itemStack1: ItemStack = slot.func_75211_c()
            itemstack = itemStack1.func_77946_l()
            if (index < this.numRows * 8) {
               if (!this.func_75135_a(itemStack1, this.numRows * 8, this.field_75151_b.size(), true)) {
                  null
               }
            } else {
               if (!this.func_75135_a(itemStack1, 0, this.numRows * 8, false)) {
                  null
               }
            }

            if (itemStack1.field_77994_a == 0) {
               slot.func_75215_d(null)
            } else {
               slot.func_75218_e()
            }
         }

         itemstack
      }
   }

   fun func_75135_a(inputItem: ItemStack, toSlotStart: Int, toSlotEnd: Int, fromVLS: Boolean): Boolean {
      var flag1: Boolean = false
      var selectSlot: Int = toSlotStart
      if (fromVLS) {
         selectSlot = toSlotEnd - 1
      }

      if (inputItem.func_77985_e()) {
         while (inputItem.field_77994_a > 0 && (!fromVLS && selectSlot < toSlotEnd || fromVLS && selectSlot >= toSlotStart)) {
            var var24: Slot
            if (!fromVLS) {
               var24 = (Slot)this.field_75151_b.get(this.tileVLS.getDeList()[selectSlot])
               if (var24 == null) {
                  throw TypeCastException("null cannot be cast to non-null type net.minecraft.inventory.Slot")
               }

               var24 = var24
            } else {
               var24 = (Slot)this.field_75151_b.get(selectSlot)
               if (var24 == null) {
                  throw TypeCastException("null cannot be cast to non-null type net.minecraft.inventory.Slot")
               }

               var24 = var24
            }

            val var17: ItemStack = var24.func_75211_c()
            if (var17 != null
               && var17.func_77973_b() === inputItem.func_77973_b()
               && ItemStack.func_77970_a(inputItem, var17)) {
               val inputMax: Int = var17.field_77994_a + inputItem.field_77994_a
               val itemStack: Int = Math.min(inputItem.func_77976_d(), var24.func_75219_a())
               if (inputMax <= itemStack) {
                  inputItem.field_77994_a = 0
                  var17.field_77994_a = inputMax
                  var24.func_75218_e()
                  flag1 = true
               } else if (var17.field_77994_a < itemStack) {
                  inputItem.field_77994_a = inputItem.field_77994_a - (itemStack - var17.field_77994_a)
                  var17.field_77994_a = itemStack
                  var24.func_75218_e()
                  flag1 = true
               }
            }

            if (fromVLS) {
               selectSlot--
            } else {
               selectSlot++
            }
         }
      }

      if (inputItem.field_77994_a > 0) {
         selectSlot = if (fromVLS) toSlotEnd - 1 else toSlotStart

         while (!fromVLS && selectSlot < toSlotEnd || fromVLS && selectSlot >= toSlotStart) {
            var var27: Slot
            if (!fromVLS) {
               var27 = (Slot)this.field_75151_b.get(this.tileVLS.getDeList()[selectSlot])
               if (var27 == null) {
                  throw TypeCastException("null cannot be cast to non-null type net.minecraft.inventory.Slot")
               }

               var27 = var27
            } else {
               var27 = (Slot)this.field_75151_b.get(selectSlot)
               if (var27 == null) {
                  throw TypeCastException("null cannot be cast to non-null type net.minecraft.inventory.Slot")
               }

               var27 = var27
            }

            val var18: ItemStack = var27.func_75211_c()
            val var19: Int = Math.min(inputItem.func_77976_d(), var27.func_75219_a())
            if (var18 == null) {
               val var21: ItemStack = inputItem.func_77946_l()
               if (var21.field_77994_a > var19) {
                  var21.field_77994_a = var19
               }

               if (var27.func_75214_a(var21)) {
                  var27.func_75215_d(var21)
                  var27.func_75218_e()
                  inputItem.field_77994_a = inputItem.field_77994_a - var21.field_77994_a
                  flag1 = true
                  break
               }
            }

            if (fromVLS) {
               selectSlot--
            } else {
               selectSlot++
            }
         }
      }

      flag1
   }

   fun func_75134_a(p_75134_1_: EntityPlayer) {
      super.func_75134_a(p_75134_1_)
      this.iInventory.func_70305_f()
   }

   init {
      Intrinsics.checkParameterIsNotNull(iInventory, "iInventory")
      Intrinsics.checkParameterIsNotNull(tileVLS, "tileVLS")
      Intrinsics.checkParameterIsNotNull(playerInventory, "playerInventory")
      super()
      this.iInventory = iInventory
      this.tileVLS = tileVLS
      if (this.iInventory is InventoryPages) {
         this.offcet = (this.iInventory as InventoryPages).offcet
      }

      this.numRows = 4
      this.tileVLS.func_70295_k_()
      var j: Int = 0
      var xs: Int = 14
      var y: Int = -this.numRows * 9 - 3

      while (j < this.numRows) {
         if (j % 2 == 0) {
            y += 6
         }

         repeat(7) { var11 ->
            this.func_75146_a(
               VLSSlot(this.iInventory, this.tileVLS, this.tileVLS.list[var11 + j * 8], var11 * 18 + (if (var11 < 4) xs else xs + 6), 51 + j * 18 + y)
            )
         }

         j++
      }

      xs = xs - 6

      repeat(2) { var9 ->
         repeat(8) { var12 ->
            this.func_75146_a(Slot(playerInventory, var12 + var9 * 9 + 9, xs + var12 * 18, 118 + var9 * 18))
         }
      }

      repeat(8) { var10 ->
         this.func_75146_a(Slot(playerInventory, var10, xs + var10 * 18, 176))
      }
   }
}
```

## 简单方法（0个，getter/setter/短方法，折叠）
