# 精读材料: BlockOPS24B
> 源文件: asm/radar/ops24b/BlockOPS24B.kt  总行数: 75

## 算法密集方法（1个，建议逐行精读）

### `public object BlockOPS24B : BlockContainer(Material.field_151576_e), ICableConnectableBlock {`  (行 19-74, 56行)
```kotlin
public object BlockOPS24B : BlockContainer(Material.field_151576_e), ICableConnectableBlock {
   @JvmStatic
   public BlockOPS24B INSTANCE;

   public override fun getInfo(world: IBlockAccess, x: Int, y: Int, z: Int): CableConnectableInfo {
      return CableConnectableInfo(SignalKind.White)
   }

   fun func_149689_a(world: World?, x: Int, y: Int, z: Int, entitylivingbase: EntityLivingBase?, par6ItemStack: ItemStack?) {
      if (entitylivingbase == null) {
         Intrinsics.throwNpe()
      }

      val l: Int = MathHelper.func_76128_c((double)(entitylivingbase.field_70177_z * 4.0F / 360.0F) + 2.5) and 3
      if (world == null) {
         Intrinsics.throwNpe()
      }

      world.func_72921_c(x, y, z, l, 2)
      world.func_147464_a(x, y, z, this as Block, this.func_149738_a(world))
   }

   fun func_149749_a(world: World, x: Int, y: Int, z: Int, p_149749_5_: Block?, p_149749_6_: Int) {
      super.func_149749_a(world, x, y, z, p_149749_5_, p_149749_6_)
      TickEventManager.INSTANCE.setUpdateAuto(world.field_72995_K)
   }

   public open fun hasTileEntity(metadata: Int): Boolean {
      return true
   }

   fun func_149686_d(): Boolean {
      false
   }

   fun func_149662_c(): Boolean {
      false
   }

   fun func_149915_a(world: World, metadata: Int): TileEntity {
      TileOPS24B() as TileEntity
   }

   fun func_149645_b(): Int {
      -1
   }

   @JvmStatic
   fun {
      val var0: BlockOPS24B = BlockOPS24B()
      INSTANCE = var0
      var0.func_149647_a(ModAegisSystem.Companion.ASMTabs)
      var0.func_149663_c("OPS24B")
      var0.func_149658_d("aegissystemmod:ops_24b")
   }
}
```

## 简单方法（0个，getter/setter/短方法，折叠）
