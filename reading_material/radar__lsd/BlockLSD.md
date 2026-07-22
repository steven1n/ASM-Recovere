# 精读材料: BlockLSD
> 源文件: asm/radar/lsd/BlockLSD.kt  总行数: 258

## 算法密集方法（7个，建议逐行精读）

### `public override fun getHitBoxes(stack: ItemStack, base: Vec3I, player: EntityLivingBase): Sequence<AxisAlignedBB> {`  (行 46-55, 10行)
```kotlin
   public override fun getHitBoxes(stack: ItemStack, base: Vec3I, player: EntityLivingBase): Sequence<AxisAlignedBB> {
      return SequencesKt.sequenceOf(arrayOf(
            this.getCollisionBoundingBox(
               base.x,
               base.y,
               base.z,
               this.calculateMetaFromPlayer(player)
            )
         ))
   }
```

### `public override fun getHitBoxes(stack: ItemStack, player: EntityLivingBase): Pair<Sequence<AxisAlignedBB>, Vec3I> {`  (行 57-66, 10行)
```kotlin
   public override fun getHitBoxes(stack: ItemStack, player: EntityLivingBase): Pair<Sequence<AxisAlignedBB>, Vec3I> {
      return TuplesKt.to(SequencesKt.sequenceOf(arrayOf(
               this.getCollisionBoundingBox(
                  0,
                  0,
                  0,
                  this.calculateMetaFromPlayer(player)
               )
            )), UtilKt.getOrgin(Vec3I.Companion))
   }
```

### `public override fun getHitBoxes(world: World, base: Vec3I, meta: Int): Sequence<AxisAlignedBB> {`  (行 68-70, 3行)
```kotlin
   public override fun getHitBoxes(world: World, base: Vec3I, meta: Int): Sequence<AxisAlignedBB> {
      return SequencesKt.sequenceOf(arrayOf(this.getCollisionBoundingBox(base.x, base.y, base.z, meta)))
   }
```

### `override fun func_149749_a(world: World, x: Int, y: Int, z: Int, p_149749_5_: Block?, meta: Int) {`  (行 79-102, 24行)
```kotlin
   override fun func_149749_a(world: World, x: Int, y: Int, z: Int, p_149749_5_: Block?, meta: Int) {
      val var10000: TileEntity = world.func_147438_o(x, y, z)
      if (var10000 == null) {
         throw TypeCastException("null cannot be cast to non-null type com.gitlab.minecraft_defense_force.asm.radar.lsd.TileLSD")
      } else {
         val tileR: TileLSD = var10000 as TileLSD
         if (var10000 as TileLSD.getSeats()
            != null) {
            val var12: Array<EntitySeat> = tileR.getSeats()
            if (var12 == null) {
               Intrinsics.throwNpe()
            }

            val var10: Array<EntitySeat> = var12
            val var11: Int = var12.length

            repeat(var11) { var9 ->
               var10[var9].func_70106_y()
            }
         }

         super.func_149749_a(world, x, y, z, p_149749_5_, meta)
      }
   }
```

### `private fun getCollisionBoundingBox(x: Int, y: Int, z: Int, meta: Int): AxisAlignedBB {`  (行 104-119, 16行)
```kotlin
   private fun getCollisionBoundingBox(x: Int, y: Int, z: Int, meta: Int): AxisAlignedBB {
      var var10000: AxisAlignedBB
      when (meta and 3) {
         0 -> var10000 = AxisAlignedBB.func_72330_a((double)x - 3.0, (double)y, (double)z - 1.0, (double)x + 4.0, (double)y + 2.0, (double)z)
         1 -> var10000 = AxisAlignedBB.func_72330_a((double)x + 1.0, (double)y, (double)z - 3.0, (double)x + 2.0, (double)y + 2.0, (double)z + 4.0)
         2 -> var10000 = AxisAlignedBB.func_72330_a((double)x - 3.0, (double)y, (double)z + 1.0, (double)x + 4.0, (double)y + 2.0, (double)z + 2.0)
         3 -> var10000 = AxisAlignedBB.func_72330_a((double)x - 1.0, (double)y, (double)z - 3.0, (double)x, (double)y + 2.0, (double)z + 4.0)
         else -> throw NotImplementedError("there is and 3") as java.lang.Throwable
      }

      if (var10000 == null) {
         Intrinsics.throwNpe()
      }

      return var10000
   }
```

### `fun func_149727_a(world: World, x: Int, y: Int, z: Int, player: EntityPlayer, side: Int, hitX: Float, hitY: Float, hitZ: Float): Boolean {`  (行 121-186, 66行)
```kotlin
   fun func_149727_a(world: World, x: Int, y: Int, z: Int, player: EntityPlayer, side: Int, hitX: Float, hitY: Float, hitZ: Float): Boolean {
      if (world.field_72995_K) {
         true
      } else {
         var var10000: TileEntity = world.func_147438_o(x, y, z)
         if (var10000 !is TileLSD) {
            var10000 = null
         }

         val tile: TileLSD = var10000 as TileLSD
         val yaw: Byte = (byte)world.func_72805_g(x, y, z)
         if (tile != null) {
            var canOpenGui: Boolean = false
            if (side == 2 && yaw == 2) {
               canOpenGui = true
            } else if (side == 3 && yaw == 0) {
               canOpenGui = true
            } else if (side == 4 && yaw == 1) {
               canOpenGui = true
            } else if (side == 5 && yaw == 3) {
               canOpenGui = true
            }

            if (canOpenGui) {
               if ((hitX < -2.35 || hitX > 2.75) && hitY < 0.4) {
                  KotlinUtil.openGui(player, GuiId.RadarCommand, world, x, y, z)
               } else {
                  val seats: Array<EntitySeat> = tile.getSeats()
                  if (seats != null) {
                     var flag: Boolean = false
                     val var17: Array<EntitySeat> = seats
                     val var18: Int = seats.length

                     repeat(var18) { var16 ->
                        if (var17[var16].field_70153_n === player) {
                           KotlinUtil.openGui(player, tile.getMode().getGuiId(), world, x, y, z)
                           flag = true
                           break
                        }
                     }

                     if (!flag && !world.field_72995_K) {
                        if (seats[2].field_70153_n == null) {
                           player.func_70078_a(seats[2])
                        } else if (seats[1].field_70153_n == null) {
                           player.func_70078_a(seats[1])
                        } else if (seats[3].field_70153_n == null) {
                           player.func_70078_a(seats[3])
                        } else if (seats[0].field_70153_n == null) {
                           player.func_70078_a(seats[0])
                        } else if (seats[4].field_70153_n == null) {
                           player.func_70078_a(seats[4])
                        }
                     }
                  }
               }
            } else if (world.field_72995_K) {
               player.func_145747_a(ChatComponentText(
                     StringBuilder().append("Channel:").append(tile.getNetChannelNum()).append("  OPSEnabled:").append(tile.getRadarEnabled()).append(" NORAEnabled:").append(tile.getNoraEnabled()).toString()
                  ) as IChatComponent)
            }
         }

         true
      }
   }
```

### `fun func_149633_g(world: World?, x: Int, y: Int, z: Int): AxisAlignedBB {`  (行 196-221, 26行)
```kotlin
   fun func_149633_g(world: World?, x: Int, y: Int, z: Int): AxisAlignedBB {
      if (world == null) {
         Intrinsics.throwNpe()
      }

      var var10000: AxisAlignedBB
      when (world.func_72805_g(x, y, z)) {
         0 -> {
            var10000 = AxisAlignedBB.func_72330_a((double)(x - 3), (double)y, (double)(z - 1), (double)(x + 4), (double)y + 2.5, (double)z)
         }
         1 -> {
            var10000 = AxisAlignedBB.func_72330_a((double)(x + 1), (double)y, (double)(z - 3), (double)(x + 2), (double)y + 2.5, (double)(z + 4))
         }
         2 -> {
            var10000 = AxisAlignedBB.func_72330_a((double)(x - 3), (double)y, (double)(z + 1), (double)(x + 4), (double)y + 2.5, (double)(z + 2))
         }
         3 -> {
            var10000 = AxisAlignedBB.func_72330_a((double)(x - 1), (double)y, (double)(z - 3), (double)x, (double)y + 2.5, (double)(z + 4))
         }
         else -> {
            var10000 = AxisAlignedBB.func_72330_a((double)x, (double)y, (double)z, (double)x + 1.0, (double)y + 1.0, (double)z + 1.0)
         }
      }

      var10000
   }
```

## 简单方法（11个，getter/setter/短方法，折叠）
- `public override fun getInfo(world: IBlockAccess, x: Int, y: Int, z: Int): CableConnectableInfo {` (行34)
- `fun func_149742_c(world: World, x: Int, y: Int, z: Int): Boolean {` (行38)
- `public fun calculateMetaFromPlayer(player: EntityLivingBase): Int {` (行42)
- `override fun func_149689_a(world: World, x: Int, y: Int, z: Int, player: EntityLivingBase, stack: ItemStack) {` (行72)
- `fun func_149668_a(world: World?, x: Int, y: Int, z: Int): AxisAlignedBB {` (行188)
- `public open fun hasTileEntity(metadata: Int): Boolean {` (行223)
- `fun func_149686_d(): Boolean {` (行227)
- `fun func_149662_c(): Boolean {` (行231)
- `fun func_149915_a(world: World, a: Int): TileEntity {` (行235)
- `fun func_149645_b(): Int {` (行239)
- `fun {` (行250)
