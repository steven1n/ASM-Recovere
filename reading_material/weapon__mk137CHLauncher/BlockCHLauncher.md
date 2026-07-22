# 精读材料: BlockCHLauncher
> 源文件: asm/weapon/mk137CHLauncher/BlockCHLauncher.kt  总行数: 89

## 算法密集方法（1个，建议逐行精读）

### `public object BlockCHLauncher : BlockContainer(Material.field_151576_e), ICableConnectableBlock {`  (行 22-88, 67行)
```kotlin
public object BlockCHLauncher : BlockContainer(Material.field_151576_e), ICableConnectableBlock {
   internal final var rand: ASMRandom = ASMRandom()
   @JvmStatic
   public BlockCHLauncher INSTANCE;

   public override fun getInfo(world: IBlockAccess, x: Int, y: Int, z: Int): CableConnectableInfo {
      return CableConnectableInfo(SignalKind.White)
   }

   fun func_149689_a(world: World, i: Int, j: Int, k: Int, entitylivingbase: EntityLivingBase, par6ItemStack: ItemStack?) {
      Tool.INSTANCE.setBlockAngMetaData(world, entitylivingbase, i, j, k, this as Block, -45.0)
   }

   fun func_149727_a(
      world: World?, x: Int, y: Int, z: Int, p_149727_5_: EntityPlayer?, p_149727_6_: Int, p_149727_7_: Float, p_149727_8_: Float, p_149727_9_: Float
   ): Boolean {
      if (world == null) {
         Intrinsics.throwNpe()
      }

      if (!world.field_72995_K) {
         var var10000: TileCHLauncher = world.func_147438_o(x, y, z)
         if (var10000 !is TileCHLauncher) {
            var10000 = null
         }

         var10000 = var10000
         if (var10000 != null) {
            var10000.mqiLaunchSer-ovdkYLU(TileUYK43_CD(world), MissileId.constructor-impl(1), rand.nextInt(5) + 1)
            true
         } else {
            true
         }
      } else {
         true
      }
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
      TileCHLauncher() as TileEntity
   }

   fun func_149645_b(): Int {
      -1
   }

   @JvmStatic
   fun {
      val var0: BlockCHLauncher = BlockCHLauncher()
      INSTANCE = var0
      var0.func_149647_a(ModAegisSystem.Companion.ASMTabs)
      var0.func_149663_c("Mk.137 ChaffLauncher")
      var0.func_149658_d("aegissystemmod:chaff")
   }
}
```

## 简单方法（0个，getter/setter/短方法，折叠）
