# 精读材料: BlockUYK43
> 源文件: asm/machineI/uyk43/BlockUYK43.kt  总行数: 133

## 算法密集方法（1个，建议逐行精读）

### `public object BlockUYK43 : BlockContainer(Material.field_151573_f), ICableConnectableBlock {`  (行 22-132, 111行)
```kotlin
public object BlockUYK43 : BlockContainer(Material.field_151573_f), ICableConnectableBlock {
   public final val info: CableConnectableInfo = CableConnectableInfo(SignalKind.Gray)
   @JvmStatic
   public BlockUYK43 INSTANCE;

   public override fun getInfo(world: IBlockAccess, x: Int, y: Int, z: Int): CableConnectableInfo {
      return info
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
   }

   fun func_149727_a(world: World, x: Int, y: Int, z: Int, player: EntityPlayer?, side: Int, hitX: Float, hitY: Float, hitZ: Float): Boolean {
      if (player == null) {
         Intrinsics.throwNpe()
      }

      KotlinUtil.openGui(player, GuiId.UYK43, world, x, y, z)
      true
   }

   fun func_149719_a(world: IBlockAccess?, x: Int, y: Int, z: Int) {
      if (world == null) {
         Intrinsics.throwNpe()
      }

      val aabb: AxisAlignedBB = this.getBoundingBoxWithMeta(world.func_72805_g(x, y, z))
      this.func_149676_a((float)aabb.field_72340_a, (float)aabb.field_72338_b, (float)aabb.field_72339_c, (float)aabb.field_72336_d, (float)aabb.field_72337_e, (float)aabb.field_72334_f)
   }

   fun func_149668_a(world: World?, x: Int, y: Int, z: Int): AxisAlignedBB {
      if (world == null) {
         Intrinsics.throwNpe()
      }

      this.getBoundingBoxWithMeta(world.func_72805_g(x, y, z), x, y, z)
   }

   fun func_149633_g(world: World?, x: Int, y: Int, z: Int): AxisAlignedBB {
      if (world == null) {
         Intrinsics.throwNpe()
      }

      this.getBoundingBoxWithMeta(world.func_72805_g(x, y, z), x, y, z)
   }

   public fun getBoundingBoxWithMeta(meta: Int, x: Int, y: Int, z: Int): AxisAlignedBB {
      val ret: AxisAlignedBB = this.getBoundingBoxWithMeta(meta)
      ret.func_72317_d((double)x, (double)y, (double)z)
      return ret
   }

   public fun getBoundingBoxWithMeta(meta: Int): AxisAlignedBB {
      var var10000: AxisAlignedBB
      when (meta) {
         0 -> {
            var10000 = AxisAlignedBB.func_72330_a(0.25, 0.0, 0.3, 0.75, 1.8, 0.9)
         }
         1 -> {
            var10000 = AxisAlignedBB.func_72330_a(0.1, 0.0, 0.25, 0.7, 1.8, 0.75)
         }
         2 -> {
            var10000 = AxisAlignedBB.func_72330_a(0.25, 0.0, 0.1, 0.75, 1.8, 0.7)
         }
         3 -> {
            var10000 = AxisAlignedBB.func_72330_a(0.3, 0.0, 0.25, 0.9, 1.8, 0.75)
         }
         else -> {
            var10000 = AxisAlignedBB.func_72330_a(0.2, 0.0, 0.2, 0.8, 1.8, 0.8)
         }
      }

      return var10000
   }

   fun func_149915_a(world: World, metadata: Int): TileEntity {
      TileUYK43() as TileEntity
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
      val var0: BlockUYK43 = BlockUYK43()
      INSTANCE = var0
      var0.func_149663_c("UYK-43")
      var0.func_149647_a(ModAegisSystem.Companion.ASMTabs)
      var0.func_149658_d("aegissystemmod:uyk_43")
   }
}
```

## 简单方法（0个，getter/setter/短方法，折叠）
