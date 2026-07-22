# 精读材料: BLockANUYH3
> 源文件: asm/machineI/anuyh3/BLockANUYH3.kt  总行数: 81

## 算法密集方法（1个，建议逐行精读）

### `public object BLockANUYH3 : BlockContainer(Material.field_151573_f), ICableConnectableBlock {`  (行 20-80, 61行)
```kotlin
public object BLockANUYH3 : BlockContainer(Material.field_151573_f), ICableConnectableBlock {
   @JvmStatic
   public BLockANUYH3 INSTANCE;

   private fun canLaunch(`is`: ItemStack?): Boolean {
      return `is` == null
         || `is`.func_77973_b() !is ItemBlockCable
      }

   public override fun getInfo(world: IBlockAccess, x: Int, y: Int, z: Int): CableConnectableInfo {
      return CableConnectableInfo(SignalKind.Gray)
   }

   fun func_149689_a(world: World?, x: Int, y: Int, z: Int, entitylivingbase: EntityLivingBase?, itemstack: ItemStack?) {
      if (entitylivingbase == null) {
         Intrinsics.throwNpe()
      }

      val l: Int = MathHelper.func_76128_c((double)(entitylivingbase.field_70177_z * 4.0F / 360.0F) + 2.5) and 3
      if (world == null) {
         Intrinsics.throwNpe()
      }

      world.func_72921_c(x, y, z, l, 2)
      world.func_147464_a(x, y, z, this as Block, this.func_149738_a(world))
      TickEventManager.INSTANCE.setUpdate()
   }

   fun func_149749_a(world: World, x: Int, y: Int, z: Int, p_149749_5_: Block?, p_149749_6_: Int) {
      super.func_149749_a(world, x, y, z, p_149749_5_, p_149749_6_)
      TickEventManager.INSTANCE.setUpdate()
   }

   fun func_149727_a(world: World, x: Int, y: Int, z: Int, player: EntityPlayer?, side: Int, hitX: Float, hitY: Float, hitZ: Float): Boolean {
      false
   }

   fun func_149915_a(world: World, a: Int): TileEntity {
      TileANUYH3() as TileEntity
   }

   fun func_149686_d(): Boolean {
      false
   }

   fun func_149662_c(): Boolean {
      false
   }

   fun func_149645_b(): Int {
      -1
   }

   @JvmStatic
   fun {
      val var0: BLockANUYH3 = BLockANUYH3()
      INSTANCE = var0
      var0.func_149663_c("anuyh3")
      var0.func_149658_d("aegissystemmod:anuyh3")
   }
}
```

## 简单方法（0个，getter/setter/短方法，折叠）
