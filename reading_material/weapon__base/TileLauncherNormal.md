# 精读材料: TileLauncherNormal
> 源文件: asm/weapon/base/TileLauncherNormal.kt  总行数: 138

## 类声明
```
public abstract class TileLauncherNormal : TileLauncherBase {
public final var itemStack: Array<ItemStack?>
```

## 算法密集方法（3个，建议逐行精读）

### `public fun getStackSize(MT: MissileType): Int {`  (行 37-63, 27行)
```kotlin
   public fun getStackSize(MT: MissileType): Int {
      var ret: Int = 0
      val var5: Array<ItemStack> = this.itemStack
      val var6: Int = this.itemStack.length

      repeat(var6) { var4 ->
         var var12: MissileType
         run label31@{
            val chestContent: ItemStack = var5[var4]
            if (var5[var4] != null) {
               val var10000: Item = chestContent.func_77973_b()
               if (var10000 != null) {
                  var12 = MissileType.Companion.getType(var10000)
                  return@label31
               }
            }

            var12 = null
         }

         if (Intrinsics.areEqual(var12, MT)) {
            ret++
         }
      }

      return ret
   }
```

### `open fun func_145841_b(compound: NBTTagCompound) {`  (行 80-95, 16行)
```kotlin
   open fun func_145841_b(compound: NBTTagCompound) {
      super.func_145841_b(compound)
      val intArray: IntArray = IntArray(this.itemStack.length)
      var i: Int = 0

      for (var5 in this.itemStack.length..i) {
         val var6: ItemStack = this.itemStack[i]
         if (this.itemStack[i] == null) {
            intArray[i] = MissileTypeKt.getMemberID(MissileType.NONE)
         } else {
            intArray[i] = MissileTypeKt.getMemberID(MissileItem.Companion.getMSType(var6.func_77973_b()))
         }
      }

      compound.func_74783_a("itemStacks", intArray)
   }
```

### `open fun func_70298_a(p_70298_1_: Int, p_70298_2_: Int): ItemStack? {`  (行 97-129, 33行)
```kotlin
   open fun func_70298_a(p_70298_1_: Int, p_70298_2_: Int): ItemStack? {
      if (this.itemStack[p_70298_1_] != null) {
         var var10000: ItemStack = this.itemStack[p_70298_1_]
         if (this.itemStack[p_70298_1_] == null) {
            Intrinsics.throwNpe()
         }

         if (var10000.field_77994_a <= p_70298_2_) {
            this.itemStack[p_70298_1_] = null as ItemStack
            var10000
         } else {
            var10000 = this.itemStack[p_70298_1_]
            if (this.itemStack[p_70298_1_] == null) {
               Intrinsics.throwNpe()
            }

            val var5: ItemStack = var10000.func_77979_a(p_70298_2_)
            var10000 = this.itemStack[p_70298_1_]
            if (this.itemStack[p_70298_1_] == null) {
               Intrinsics.throwNpe()
            }

            if (var10000.field_77994_a == 0) {
               this.itemStack[p_70298_1_] = null as ItemStack
            }

            this.update()
            var5
         }
      } else {
         null
      }
   }
```

## 简单方法（9个，getter/setter/短方法，折叠）
- `protected final set(<set-?>) {` (行16)
- `protected abstract fun getCellPosWithAng(cell: Int): Vec3D? {` (行21)
- `protected abstract fun getCellPosWorld(cell: Int): Vec3D? {` (行24)
- `public open fun getCellItem(cell: Int): ItemStack? {` (行27)
- `public override fun setCellItem(cell: Int, type: MissileType?) {` (行31)
- `public override fun setCellMissileStatus(cell: Int, status: CellMissileStatus) {` (行65)
- `open fun func_145839_a(compound: NBTTagCompound) {` (行68)
- `protected abstract override fun update() {` (行131)
- `open fun TileLauncherNormal(chestSize: Int) {` (行134)
