# 精读材料: BlockElectric
> 源文件: asm/machineI/electric/BlockElectric.kt  总行数: 134

## 算法密集方法（1个，建议逐行精读）

### `public object BlockElectric : BlockContainer(Material.field_151573_f), ICableConnectableBlock {`  (行 24-133, 110行)
```kotlin
public object BlockElectric : BlockContainer(Material.field_151573_f), ICableConnectableBlock {
   @JvmStatic
   public BlockElectric INSTANCE;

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
      val var10000: TileEntity = world.func_147438_o(x, y, z)
      if (var10000 == null) {
         throw TypeCastException("null cannot be cast to non-null type com.gitlab.minecraft_defense_force.asm.machineI.electric.TileElectric")
      } else {
         val tileE: TileElectric = var10000 as TileElectric
         if (var10000 as TileElectric.getSeat()
            != null) {
            val var8: EntitySeat = tileE.getSeat()
            if (var8 == null) {
               Intrinsics.throwNpe()
            }

            var8.func_70106_y()
         }

         super.func_149749_a(world, x, y, z, p_149749_5_, p_149749_6_)
         TickEventManager.INSTANCE.setUpdate()
      }
   }

   fun func_149727_a(world: World, x: Int, y: Int, z: Int, player: EntityPlayer?, side: Int, hitX: Float, hitY: Float, hitZ: Float): Boolean {
      val var10000: TileEntity = world.func_147438_o(x, y, z)
      if (var10000 == null) {
         throw TypeCastException("null cannot be cast to non-null type com.gitlab.minecraft_defense_force.asm.machineI.electric.TileElectric")
      } else {
         val tileE: TileElectric = var10000 as TileElectric
         if (player == null) {
            Intrinsics.throwNpe()
         }

         if (this.canLaunch(
            player.func_70694_bm()
         )) {
            val seat: EntitySeat = tileE.getSeat()
            if (seat == null) {
               val var10003: World = tileE.func_145831_w()
               tileE.setSeat(EntitySeat(var10003, tileE))
            }

            if (seat != null) {
               if (seat.field_70153_n == null) {
                  if (!world.field_72995_K) {
                     player.func_70078_a(seat)
                  }
               } else if (seat.field_70153_n === player) {
                  KotlinUtil.openGui(player, GuiId.UYQ21EntryGui, world, x, y, z)
               }
            }

            true
         } else {
            false
         }
      }
   }

   fun func_149915_a(world: World, a: Int): TileEntity {
      TileElectric() as TileEntity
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
      val var0: BlockElectric = BlockElectric()
      INSTANCE = var0
      var0.func_149663_c("electric")
      var0.func_149647_a(ModAegisSystem.Companion.ASMTabs)
      var0.func_149658_d("aegissystemmod:cic_electric_control")
   }
}
```

## 简单方法（0个，getter/setter/短方法，折叠）
