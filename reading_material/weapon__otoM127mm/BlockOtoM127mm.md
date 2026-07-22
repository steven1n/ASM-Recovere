# 精读材料: BlockOtoM127mm
> 源文件: asm/weapon/otoM127mm/BlockOtoM127mm.kt  总行数: 103

## 算法密集方法（1个，建议逐行精读）

### `public object BlockOtoM127mm : BlockContainer(Material.field_151576_e), ICableConnectableBlock {`  (行 22-102, 81行)
```kotlin
public object BlockOtoM127mm : BlockContainer(Material.field_151576_e), ICableConnectableBlock {
   @JvmStatic
   public BlockOtoM127mm INSTANCE;

   public override fun getInfo(world: IBlockAccess, x: Int, y: Int, z: Int): CableConnectableInfo {
      return CableConnectableInfo(SignalKind.White)
   }

   fun func_149689_a(world: World?, i: Int, j: Int, k: Int, entitylivingbase: EntityLivingBase?, par6ItemStack: ItemStack?) {
      if (entitylivingbase == null) {
         Intrinsics.throwNpe()
      }

      val l: Int = MathHelper.func_76128_c((double)(entitylivingbase.field_70177_z * 4.0F / 360.0F) + 2.5) and 3
      if (world == null) {
         Intrinsics.throwNpe()
      }

      world.func_72921_c(i, j, k, l, 2)
      world.func_147464_a(i, j, k, this as Block, this.func_149738_a(world))
   }

   fun func_149727_a(world: World?, x: Int, y: Int, z: Int, player: EntityPlayer, p_149727_6_: Int, p_149727_7_: Float, p_149727_8_: Float, p_149727_9_: Float): Boolean {
      if (world == null) {
         Intrinsics.throwNpe()
      }

      var var10000: TileOtoM127mm = world.func_147438_o(x, y, z)
      if (var10000 !is TileOtoM127mm) {
         var10000 = null
      }

      var10000 = var10000
      if (var10000 != null) {
         var ret: Boolean = false
         if (player.func_70694_bm() != null) {
            val var10001: ItemStack = player.func_70694_bm()
            ret = var10000.addBullet(var10001)
         }

         if (!world.field_72995_K) {
            player.func_146105_b(ChatComponentText(
                  StringBuilder().append(StatCollector.func_74838_a("Oto127 remaining bullet")).append(" : ").append(var10000.getBulletStack()).toString()
               ) as IChatComponent)
         }

         ret
      } else {
         false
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
      TileOtoM127mm() as TileEntity
   }

   fun func_149645_b(): Int {
      -1
   }

   @JvmStatic
   fun {
      val var0: BlockOtoM127mm = BlockOtoM127mm()
      INSTANCE = var0
      var0.func_149647_a(ModAegisSystem.Companion.ASMTabs)
      var0.func_149663_c("OtoMelara127mmGun")
      var0.func_149658_d("aegissystemmod:oto_melara_127mm_gun")
   }
}
```

## 简单方法（0个，getter/setter/短方法，折叠）
