# 精读材料: BlockUYK44
> 源文件: asm/machineI/uyk44/BlockUYK44.kt  总行数: 78

## 算法密集方法（1个，建议逐行精读）

### `public object BlockUYK44 : BlockContainer(Material.field_151573_f), ICableConnectableBlock {`  (行 21-77, 57行)
```kotlin
public object BlockUYK44 : BlockContainer(Material.field_151573_f), ICableConnectableBlock {
   private final val info: CableConnectableInfo = CableConnectableInfo(SignalKind.Gray, SignalKind.White)
   @JvmStatic
   public BlockUYK44 INSTANCE;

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

      KotlinUtil.openGui(player, GuiId.UYK44, world, x, y, z)
      true
   }

   fun func_149915_a(world: World, metadata: Int): TileEntity {
      UYK44Type.None.createTE() as TileEntity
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
      val var0: BlockUYK44 = BlockUYK44()
      INSTANCE = var0
      var0.func_149663_c("UYK-44")
      var0.func_149647_a(ModAegisSystem.Companion.ASMTabs)
      var0.func_149658_d("aegissystemmod:uyk_44")
   }
}
```

## 简单方法（0个，getter/setter/短方法，折叠）
