# 精读材料: BlockNOLQ2
> 源文件: asm/machineO/nolQ2/BlockNOLQ2.kt  总行数: 71

## 算法密集方法（1个，建议逐行精读）

### `public object BlockNOLQ2 : BlockContainer(Material.field_151576_e), ICableConnectableBlock {`  (行 19-70, 52行)
```kotlin
public object BlockNOLQ2 : BlockContainer(Material.field_151576_e), ICableConnectableBlock {
   @JvmStatic
   public BlockNOLQ2 INSTANCE;

   public override fun getInfo(world: IBlockAccess, x: Int, y: Int, z: Int): CableConnectableInfo {
      return CableConnectableInfo(SignalKind.White)
   }

   fun func_149689_a(world: World?, i: Int, j: Int, k: Int, entitylivingbase: EntityLivingBase?, itemStack: ItemStack?) {
      if (entitylivingbase == null) {
         Intrinsics.throwNpe()
      }

      val l: Int = MathHelper.func_76128_c((double)(entitylivingbase.field_70177_z * 4.0F / 360.0F) + 2.5) and 3
      if (world == null) {
         Intrinsics.throwNpe()
      }

      world.func_72921_c(i, j, k, l, 2)
      world.func_147464_a(i, j, k, this as Block, this.func_149738_a(world))
      TickEventManager.INSTANCE.setUpdate()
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
      TileNOLQ2() as TileEntity
   }

   fun func_149645_b(): Int {
      -1
   }

   @JvmStatic
   fun {
      val var0: BlockNOLQ2 = BlockNOLQ2()
      INSTANCE = var0
      var0.func_149647_a(ModAegisSystem.Companion.ASMTabs)
      var0.func_149663_c("NOLQ-2,ECM")
      var0.func_149658_d("aegissystemmod:nolq_2")
   }
}
```

## 简单方法（0个，getter/setter/短方法，折叠）
