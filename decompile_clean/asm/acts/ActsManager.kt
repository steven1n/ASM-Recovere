package com.gitlab.minecraft_defense_force.asm.acts

import com.gitlab.minecraft_defense_force.asm.TickEventManager
import com.gitlab.minecraft_defense_force.asm.block.DemoEntity
import com.gitlab.minecraft_defense_force.asm.enums.ActsMode
import com.gitlab.minecraft_defense_force.asm.enums.LauncherType
import com.gitlab.minecraft_defense_force.asm.enums.RadarType
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.BlockUYK43
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.GunLIController
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.LIContainer
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.TileUYK43_ACTS
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.TileUYK43_CD
import com.gitlab.minecraft_defense_force.asm.machineO.TileGunFCSBase
import com.gitlab.minecraft_defense_force.asm.machineO.fcS2.TileFCS2
import com.gitlab.minecraft_defense_force.asm.machineO.nora1.TileNORA
import com.gitlab.minecraft_defense_force.asm.machineO.spg62.TileSPG62
import com.gitlab.minecraft_defense_force.asm.machineO.spq_9.TileSPQ9
import com.gitlab.minecraft_defense_force.asm.machineO.usc42.TileUSC42
import com.gitlab.minecraft_defense_force.asm.radar.TileSPY1D
import com.gitlab.minecraft_defense_force.asm.radar.TileSurfaceRadarBase
import com.gitlab.minecraft_defense_force.asm.radar.ops20.TileOPS20
import com.gitlab.minecraft_defense_force.asm.radar.ops24b.TileOPS24B
import com.gitlab.minecraft_defense_force.asm.radar.ops28.TileOPS28
import com.gitlab.minecraft_defense_force.asm.radar.sps49.TileSPS49
import com.gitlab.minecraft_defense_force.asm.radar.spy1d_V5.TileSPY1DV5
import com.gitlab.minecraft_defense_force.asm.radar.spy1d_V6.TileSPY1DV6
import com.gitlab.minecraft_defense_force.asm.radarEntity.server.ServerEntityRadarAccess
import com.gitlab.minecraft_defense_force.asm.toolStruct.GunLIId
import com.gitlab.minecraft_defense_force.asm.toolStruct.IASMNetworkData
import com.gitlab.minecraft_defense_force.asm.toolStruct.KotlinUtil
import com.gitlab.minecraft_defense_force.asm.toolStruct.NormalNetworkData
import com.gitlab.minecraft_defense_force.asm.vector.Vec3I
import com.gitlab.minecraft_defense_force.asm.weapon.TileNavalGun
import com.gitlab.minecraft_defense_force.asm.weapon.WeaponType
import com.gitlab.minecraft_defense_force.asm.weapon.ciwsBlock1B.TileCIWSBlock1B
import com.gitlab.minecraft_defense_force.asm.weapon.mk141HMLauncher.TileHMLauncher
import com.gitlab.minecraft_defense_force.asm.weapon.mk455inchGun.mod2.TileMk455inchGunMod2
import com.gitlab.minecraft_defense_force.asm.weapon.mk455inchGun.mod4.TileMk455inchGunMod4
import com.gitlab.minecraft_defense_force.asm.weapon.otoM127mm.TileOtoM127mm
import com.gitlab.minecraft_defense_force.asm.weapon.vls.TileVLS
import com.gitlab.minecraft_defense_force.asm.weapon.vls.mk158.TileMk158VLS
import com.gitlab.minecraft_defense_force.asm.weapon.vls.mk159.TileMk159VLS
import cpw.mods.fml.common.eventhandler.ASMEventHandler
import cpw.mods.fml.common.eventhandler.Event
import cpw.mods.fml.common.eventhandler.IEventListener
import cpw.mods.fml.common.eventhandler.ListenerList
import java.util.ArrayList
import java.util.HashMap
import kotlin.jvm.internal.Intrinsics
import net.minecraft.block.Block
import net.minecraft.client.Minecraft
import net.minecraft.client.multiplayer.WorldClient
import net.minecraft.nbt.NBTTagCompound
import net.minecraft.server.MinecraftServer
import net.minecraft.tileentity.TileEntity
import net.minecraft.util.MathHelper
import net.minecraft.world.World
import net.minecraft.world.WorldServer
import net.minecraft.world.WorldSettings
import net.minecraft.world.storage.ISaveHandler
import net.minecraft.world.storage.WorldInfo
import net.minecraftforge.event.world.WorldEvent.Load

public object ActsManager {
   public final val actsChannels: HashMap<Vec3I, ActsWorld> = HashMap()
   @JvmStatic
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

   private fun registerBlockTile(block: Block, newTile: TileEntity, newWorld: ActsWorld, metadata: Int) {
      newTile.func_145834_a(newWorld)
      val chunk10X: Int = MathHelper.func_76128_c((double)newTile.field_145851_c / 160.0)
      val chunk10Z: Int = MathHelper.func_76128_c((double)newTile.field_145849_e / 160.0)
      newWorld.func_147449_b(newTile.field_145851_c, newTile.field_145848_d, newTile.field_145849_e, block)
      newWorld.func_147455_a(newTile.field_145851_c, newTile.field_145848_d, newTile.field_145849_e, newTile)
      newWorld.func_72921_c(newTile.field_145851_c, newTile.field_145848_d, newTile.field_145849_e, metadata, 0)
   }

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
}
