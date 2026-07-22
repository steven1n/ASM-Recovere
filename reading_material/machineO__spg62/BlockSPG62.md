# 精读材料: BlockSPG62
> 源文件: asm/machineO/spg62/BlockSPG62.kt  总行数: 93

## 算法密集方法（1个，建议逐行精读）

### `public object BlockSPG62 : BlockContainer(Material.field_151576_e), ICableConnectableBlock {`  (行 22-92, 71行)
```kotlin
public object BlockSPG62 : BlockContainer(Material.field_151576_e), ICableConnectableBlock {
   internal final var enabled: Boolean
   @JvmStatic
   public BlockSPG62 INSTANCE;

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

   fun func_149727_a(world: World?, x: Int, y: Int, z: Int, player: EntityPlayer, side: Int, hitX: Float, hitY: Float, hitZ: Float): Boolean {
      if (world == null) {
         Intrinsics.throwNpe()
      }

      if (world.field_72995_K) {
         val var10000: TileEntity = world.func_147438_o(x, y, z)
         if (var10000 == null) {
            throw TypeCastException("null cannot be cast to non-null type com.gitlab.minecraft_defense_force.asm.machineO.spg62.TileSPG62")
         }

         player.func_145747_a(ChatComponentText(
               StringBuilder().append("size : ").append(var10000 as TileSPG62.getTargetEL().size()).append("connect:").append(var10000 as TileSPG62.isConnect()).toString()
            ) as IChatComponent)
      }

      true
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
      TileSPG62() as TileEntity
   }

   fun func_149645_b(): Int {
      -1
   }

   @JvmStatic
   fun {
      val var0: BlockSPG62 = BlockSPG62()
      INSTANCE = var0
      var0.func_149647_a(ModAegisSystem.Companion.ASMTabs)
      var0.func_149663_c("SPG-62")
      var0.func_149658_d("aegissystemmod:spg_62")
   }
}
```

## 简单方法（0个，getter/setter/短方法，折叠）
