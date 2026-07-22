# 精读材料: BlockSPS49
> 源文件: asm/radar/sps49/BlockSPS49.kt  总行数: 81

## 算法密集方法（1个，建议逐行精读）

### `public object BlockSPS49 : BlockContainer(Material.field_151576_e), ICableConnectableBlock {`  (行 18-80, 63行)
```kotlin
public object BlockSPS49 : BlockContainer(Material.field_151576_e), ICableConnectableBlock {
   @JvmStatic
   public BlockSPS49 INSTANCE;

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
      val tile: TileEntity = world.func_147438_o(x, y, z)
      if (tile is TileSPS49) {
         when (l) {
            0 -> tile as TileSPS49.setAngle(0.0F)
            1 -> tile as TileSPS49.setAngle(270.0F)
            2 -> tile as TileSPS49.setAngle(180.0F)
            3 -> tile as TileSPS49.setAngle(90.0F)
            else -> throw IllegalStateException(
                  StringBuilder().append("BlockSPS49 Metadata ").append(l).append(" in't Supported!").toString()
               ) as java.lang.Throwable
         }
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
      TileSPS49() as TileEntity
   }

   fun func_149645_b(): Int {
      -1
   }

   @JvmStatic
   fun {
      val var0: BlockSPS49 = BlockSPS49()
      INSTANCE = var0
      var0.func_149647_a(ModAegisSystem.Companion.ASMTabs)
      var0.func_149663_c("SPS49")
      var0.func_149658_d("aegissystemmod:an_sps_49")
   }
}
```

## 简单方法（0个，getter/setter/短方法，折叠）
