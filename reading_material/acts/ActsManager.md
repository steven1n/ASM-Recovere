# 精读材料: ActsManager
> 源文件: asm/acts/ActsManager.kt  总行数: 437

## 算法密集方法（4个，建议逐行精读）

### `public ActsManager INSTANCE = ActsManager();`  (行 67-115, 49行)
```kotlin
   public ActsManager INSTANCE = ActsManager();

   public fun createActsConnectWorld(tileACTS: TileUYK43_ACTS): ActsWorld {
      if (tileACTS.func_145831_w().field_72995_K
         )
       {
         val var4: World = tileACTS.func_145831_w()
         if (var4 == null) {
            throw TypeCastException("null cannot be cast to non-null type net.minecraft.client.multiplayer.WorldClient")
         } else {
            val var3: WorldClient = var4 as WorldClient
            val var5: ISaveHandler = var4 as WorldClient.func_72860_G()
            val var6: StringBuilder = StringBuilder()
            val var7: WorldInfo = var3.func_72912_H()
            return ActsWorld(
               true,
               tileACTS,
               var5,
               var6.append(var7.func_76065_j()).append("(acts)").toString(),
               var3.field_73011_w,
               WorldSettings(
                  var3.func_72912_H()
               ),
               Minecraft.func_71410_x().field_71424_I
            )
         }
      } else {
         val var10000: World = tileACTS.func_145831_w()
         if (var10000 == null) {
            throw TypeCastException("null cannot be cast to non-null type net.minecraft.world.WorldServer")
         } else {
            val oldWorldServer: WorldServer = var10000 as WorldServer
            val var10004: ISaveHandler = var10000 as WorldServer.func_72860_G()
            val var10005: StringBuilder = StringBuilder()
            val var10006: WorldInfo = oldWorldServer.func_72912_H()
            return ActsWorld(
               false,
               tileACTS,
               var10004,
               var10005.append(var10006.func_76065_j()).append("(acts)").toString(),
               oldWorldServer.field_73011_w,
               WorldSettings(
                  oldWorldServer.func_72912_H()
               ),
               MinecraftServer.func_71276_C().field_71304_b
            )
         }
      }
   }
```

### `public fun startActs(tileACTS: TileUYK43_ACTS) {`  (行 117-156, 40行)
```kotlin
   public fun startActs(tileACTS: TileUYK43_ACTS) {
      val tileCD: TileUYK43_CD = tileACTS.getTileCD()
      if ((
         if (tileCD != null)
            tileCD.getAsmNetworkData()
            else
            null
      ) is NormalNetworkData) {
         val newWorld: ActsWorld = this.createActsConnectWorld(tileACTS)
         val newNetworkData: ActsNetworkData = this.setNetwork(tileACTS, newWorld)
         newNetworkData.setRadarAccess(ServerEntityRadarAccess(tileCD))
         tileACTS.setActsNetworkData(newNetworkData)
         val `$this$forEach$iv`: java.util.Iterator = tileCD.getTileNavGuns().iterator()

         while (`$this$forEach$iv`.hasNext()) {
            `$this$forEach$iv`.next() as TileNavalGun.setGunLIId-xJElf_c(null as GunLIId)
         }

         tileCD.setListLunchingItem(ArrayList())
         tileCD.getGunLI().getContainer().clear()
         val var15: ServerEntityRadarAccess = tileCD.getAsmNetworkData().getRadarAccess()
         tileCD.setActsMode(ActsMode.ACTS)
         tileCD.getAsmNetworkData().getRadarAccess().radarDataRequestShare(var15.getShareRequestedPlayers())
         var15.radarDataAllUnRequest()
         actsChannels.put(KotlinUtil.getVec(tileACTS), newWorld)
         tileACTS.setActiveActsWorld(newWorld)
         val var16: Load = Load(newWorld)
         val var10000: Array<Any> = var16.getListenerList().getListeners(0)
         val var19: Array<Any> = var10000
         val var20: Int = var10000.length

         repeat(var20) { var11 ->
            val it: IEventListener = (IEventListener)var19[var11]
            if (var19[var11] is ASMEventHandler
               && StringsKt.startsWith$default(var19[var11].toString(), "ASM: net.minecraftforge.common.ForgeInternalHandler", false, 2, null)) {
               it.invoke(var16 as Event)
            }
         }
      }
   }
```

### `public fun stopActs(tileACTS: TileUYK43_ACTS) {`  (行 158-178, 21行)
```kotlin
   public fun stopActs(tileACTS: TileUYK43_ACTS) {
      if (tileACTS.func_145831_w() !is ActsWorld
         )
       {
         tileACTS.setActsNetworkData(null as ActsNetworkData)
         val tileCD: TileUYK43_CD = tileACTS.getTileCD()
         if (tileCD != null) {
            tileCD.setListLunchingItem(ArrayList())
            tileCD.getGunLI().getContainer().clear()
            val oldRadarAccess: ServerEntityRadarAccess = tileCD.getAsmNetworkData().getRadarAccess()
            tileCD.setActsMode(ActsMode.Normal)
            tileCD.getAsmNetworkData().getRadarAccess().radarDataRequestShare(oldRadarAccess.getShareRequestedPlayers())
            oldRadarAccess.radarDataAllUnRequest()
         }

         actsChannels.remove(KotlinUtil.getVec(tileACTS))
         DemoEntity.Companion.removeAllDemoEntities(KotlinUtil.getVec(tileACTS))
         tileACTS.setActiveActsWorld(null as ActsWorld)
         TickEventManager.INSTANCE.setUpdate()
      }
   }
```

### `private fun setNetwork(tileACTS: TileUYK43_ACTS, newWorld: ActsWorld): ActsNetworkData {`  (行 189-435, 247行)
```kotlin
   private fun setNetwork(tileACTS: TileUYK43_ACTS, newWorld: ActsWorld): ActsNetworkData {
      val newNetworkData: ActsNetworkData = ActsNetworkData(tileACTS)
      val var10000: TileUYK43_CD = tileACTS.getTileCD()
      val oldnetworkData: IASMNetworkData = if (var10000 != null)
         var10000.getAsmNetworkData()
         else
         null
         if (oldnetworkData is NormalNetworkData) {
         var newTile: java.util.Iterator = oldnetworkData.getListSurfaceRadar().iterator()

         while (newTile.hasNext()) {
            val gun: TileSurfaceRadarBase = newTile.next() as TileSurfaceRadarBase
val nbtTag: NBTTagCompound = NBTTagCompound()
gun.func_145841_b(nbtTag)
var var42: TileSurfaceRadarBase
            when (ActsManager$WhenMappings.$EnumSwitchMapping$0[gun.getRadarType().ordinal()]) {
               1 -> var42 = TileOPS20()
               2 -> var42 = TileOPS24B()
               3 -> var42 = TileOPS28()
               4 -> var42 = TileSPS49()
               else -> throw NoWhenBranchMatchedException()
            }

            var42.func_145839_a(nbtTag)
            val var10001: Block = gun.func_145838_q()
            this.registerBlockTile(
               var10001, var42, newWorld, gun.func_145832_p()
            )
            newNetworkData.getListSurfaceRadar().add(var42)
         }

         if (oldnetworkData.getTileNora()
            != null) {
            val var11: NBTTagCompound = NBTTagCompound()
            val var43: TileNORA = oldnetworkData.getTileNora()
            if (var43 == null) {
               Intrinsics.throwNpe()
            }

            var43.func_145841_b(var11)
            val var20: TileNORA = TileNORA()
            var20.func_145839_a(var11)
            val var51: TileNORA = oldnetworkData.getTileNora()
            if (var51 == null) {
               Intrinsics.throwNpe()
            }

            val var52: Block = var51.func_145838_q()
            val var10002: TileEntity = var20
            val var10004: TileNORA = oldnetworkData.getTileNora()
            if (var10004 == null) {
               Intrinsics.throwNpe()
            }

            this.registerBlockTile(
               var52, var10002, newWorld, var10004.func_145832_p()
            )
            newNetworkData.setTileNora(var20)
         }

         if (oldnetworkData.getListSPY1D_All() != null) {
            val var44: java.util.List = oldnetworkData.getListSPY1D_All()
            if (var44 == null) {
               Intrinsics.throwNpe()
            }

            newTile = var44.iterator()

            while (newTile.hasNext()) {
               val var12: TileSPY1D = newTile.next() as TileSPY1D
               val var28: NBTTagCompound = NBTTagCompound()
               var12.func_145841_b(var28)
               val var34: TileSPY1D = if (var12 is TileSPY1DV5) TileSPY1DV5() else (TileSPY1DV6() as? TileSPY1D)
               if (var34 != null) {
                  var34.func_145839_a(var28)
                  val var53: Block = var12.func_145838_q()
                  this.registerBlockTile(
                     var53, var34, newWorld, var12.func_145832_p()
                  )
                  newNetworkData.getListSPY1D_All().add(var34)
               }
            }

            if (oldnetworkData.getPosUYK43SPY()
               != null) {
               val var45: ActsUYK43_SPY1D = ActsUYK43_SPY1D
               val var61: World = newWorld
               val var10003: Vec3I = oldnetworkData.getPosUYK43SPY()
               if (var10003 == null) {
                  Intrinsics.throwNpe()
               }

               var45./* $VF: Unable to resugar constructor */<init>(
                  var61,
                  var10003,
                  newNetworkData.getListSPY1D_All()
               )
               newNetworkData.setActsUYK43SPY(var45)
               this.registerBlockTile(BlockUYK43.INSTANCE as Block, var45, newWorld, 0)
            }
         }

         if (oldnetworkData.getTileUSC42()
            != null) {
            val var14: NBTTagCompound = NBTTagCompound()
            val var46: TileUSC42 = oldnetworkData.getTileUSC42()
            if (var46 == null) {
               Intrinsics.throwNpe()
            }

            var46.func_145841_b(var14)
            val var22: TileUSC42 = TileUSC42()
            var22.func_145839_a(var14)
            val var54: TileUSC42 = oldnetworkData.getTileUSC42()
            if (var54 == null) {
               Intrinsics.throwNpe()
            }

            val var55: Block = var54.func_145838_q()
            val var62: TileEntity = var22
            val var63: TileUSC42 = oldnetworkData.getTileUSC42()
            if (var63 == null) {
               Intrinsics.throwNpe()
            }

            this.registerBlockTile(
               var55, var62, newWorld, var63.func_145832_p()
            )
            newNetworkData.setTileUSC42(var22)
         }

         newTile = oldnetworkData.getListVLS().iterator()

         while (newTile.hasNext()) {
            val var15: TileVLS = newTile.next() as TileVLS
val var29: NBTTagCompound = NBTTagCompound()
var15.func_145841_b(var29)
var var47: TileVLS
            when (ActsManager$WhenMappings.$EnumSwitchMapping$1[var15.getLauncherType().ordinal()]) {
               1 -> var47 = TileMk158VLS()
               2 -> var47 = TileMk159VLS()
               else -> var47 = null
            }

            if (var47 != null) {
               var47.func_145839_a(var29)
               val var56: Block = var15.func_145838_q()
               this.registerBlockTile(
                  var56, var47, newWorld, var15.func_145832_p()
               )
               newNetworkData.getListVLS().add(var47)
            }
         }

         newTile = oldnetworkData.getListHML().iterator()

         while (newTile.hasNext()) {
            val var16: TileHMLauncher = newTile.next() as TileHMLauncher
            val var30: NBTTagCompound = NBTTagCompound()
            var16.func_145841_b(var30)
            val var36: TileHMLauncher = TileHMLauncher()
            var36.func_145839_a(var30)
            val var57: Block = var16.func_145838_q()
            this.registerBlockTile(
               var57, var36, newWorld, var16.func_145832_p()
            )
            newNetworkData.getListHML().add(var36)
         }

         newTile = oldnetworkData.getListSPG().iterator()

         while (newTile.hasNext()) {
            val var17: TileSPG62 = newTile.next() as TileSPG62
            val var31: NBTTagCompound = NBTTagCompound()
            var17.func_145841_b(var31)
            val var37: TileSPG62 = TileSPG62()
            var37.func_145839_a(var31)
            val var58: Block = var17.func_145838_q()
            this.registerBlockTile(
               var58, var37, newWorld, var17.func_145832_p()
            )
            newNetworkData.getListSPG().add(var37)
         }

         newTile = oldnetworkData.getListCIWS().iterator()

         while (newTile.hasNext()) {
            val var18: TileCIWSBlock1B = newTile.next() as TileCIWSBlock1B
            val var32: NBTTagCompound = NBTTagCompound()
            var18.func_145841_b(var32)
            val var38: TileCIWSBlock1B = TileCIWSBlock1B()
            var38.func_145839_a(var32)
            val var59: Block = var18.func_145838_q()
            this.registerBlockTile(
               var59, var38, newWorld, var18.func_145832_p()
            )
            newNetworkData.getListCIWS().add(var38)
         }

         newTile = oldnetworkData.getTileNavGuns().iterator()

         while (newTile.hasNext()) {
            val var19: TileNavalGun = newTile.next() as TileNavalGun
val var33: NBTTagCompound = NBTTagCompound()
var19.func_145841_b(var33)
var var48: TileNavalGun
            when (ActsManager$WhenMappings.$EnumSwitchMapping$2[var19.getThisWeaponType().ordinal()]) {
               1 -> throw NotImplementedError(null, 1, null) as java.lang.Throwable
               2 -> var48 = TileOtoM127mm()
               3 -> var48 = TileMk455inchGunMod2()
               4 -> var48 = TileMk455inchGunMod4()
               else -> throw NoWhenBranchMatchedException()
            }

            var48.func_145834_a(newWorld)
            var48.setActsTileUYK43CD(oldnetworkData as NormalNetworkData.getTileCD())
            if (var19.getTileFCSBase()
               != null) {
               val var40: NBTTagCompound = NBTTagCompound()
               val var49: TileGunFCSBase = var19.getTileFCSBase()
               if (var49 == null) {
                  Intrinsics.throwNpe()
               }

               var49.func_145841_b(var40)
var var50: TileGunFCSBase
               when (ActsManager$WhenMappings.$EnumSwitchMapping$3[var19.getFcsType().ordinal()]) {
                  1 -> var50 = TileFCS2()
                  2 -> var50 = TileSPQ9()
                  else -> throw NoWhenBranchMatchedException()
               }

               var50.func_145839_a(var40)
               var48.setGunNetwork(ActsGunNetwork(var50))
            }

            var48.func_145839_a(var33)
            val var60: Block = var19.func_145838_q()
            this.registerBlockTile(
               var60, var48, newWorld, var19.func_145832_p()
            )
            newNetworkData.getTileNavGuns().add(var48)
         }
      }

      return newNetworkData
   }
```

## 简单方法（1个，getter/setter/短方法，折叠）
- `private fun registerBlockTile(block: Block, newTile: TileEntity, newWorld: ActsWorld, metadata: Int) {` (行180)
