package com.gitlab.minecraft_defense_force.asm.gui

import com.gitlab.minecraft_defense_force.asm.Logger
import com.gitlab.minecraft_defense_force.asm.TickEventManager
import com.gitlab.minecraft_defense_force.asm.gui.newGui.GuiContainerGuiElement
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.TileUYK43
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.TileUYK43_CD
import com.gitlab.minecraft_defense_force.asm.machineI.uyk44.TileUYK44
import com.gitlab.minecraft_defense_force.asm.machineI.uyq21.TileUYQ21
import com.gitlab.minecraft_defense_force.asm.machineI.uyq21.UYQ21Mode
import com.gitlab.minecraft_defense_force.asm.network.PacketHandlerASM
import com.gitlab.minecraft_defense_force.asm.network.tileSync.OperatingModeMessage
import com.gitlab.minecraft_defense_force.asm.radar.lsd.LSDMode
import com.gitlab.minecraft_defense_force.asm.radar.lsd.TileLSD
import com.gitlab.minecraft_defense_force.asm.radarEntity.client.ClientEntityRadarAccess
import com.gitlab.minecraft_defense_force.asm.radarEntity.recording.RecordingDataPlayer
import com.gitlab.minecraft_defense_force.asm.radarEntity.server.ServerEntityRadarAccess
import com.gitlab.minecraft_defense_force.asm.toolStruct.RadarViewer
import com.gitlab.minecraft_defense_force.asm.weapon.vls.TileVLS
import cpw.mods.fml.common.network.IGuiHandler
import kotlin.jvm.internal.Intrinsics
import net.minecraft.entity.player.EntityPlayer
import net.minecraft.entity.player.EntityPlayerMP
import net.minecraft.entity.player.InventoryPlayer
import net.minecraft.inventory.IInventory
import net.minecraft.tileentity.TileEntity
import net.minecraft.world.World

public class GuiHandler : IGuiHandler {
   public open fun getServerGuiElement(ID: Int, player: EntityPlayer, world: World, x: Int, y: Int, z: Int): Any? {
      val var10000: GuiId = GuiId.Companion.getById(ID)
      if (var10000 != null) {
         when (GuiHandler$WhenMappings.$EnumSwitchMapping$0[var10000.ordinal()]) {
            1, 2, 3, 4, 5, 6, 7 -> {
               var var18: TileEntity = world.func_147438_o(x, y, z)
               if (var18 !is RadarViewer) {
                  return ContainerRadar()
               }

               val var38: ServerEntityRadarAccess = var18 as RadarViewer.getErAccess()
               if (var38 != null) {
                  var38.radarDataRequestShare(player as EntityPlayerMP)
                  var38.sendRadarDataNewMessageTo(player as EntityPlayerMP)
                  if (var18 is TileUYQ21) {
                     val var23: TileUYK43_CD = var18 as RadarViewer.getTileCD()
                     if (var23 != null) {
                        PacketHandlerASM.sendPacketEPM(OperatingModeMessage(
                              var23,
                              var23.getOperatingMode()
                           ), player as EntityPlayerMP)
                     }

                     TickEventManager.INSTANCE.setUpdateAuto(world.field_72995_K)
                     var18 = var23
                  }

                  if (var18 is TileUYK43_CD) {
                     val var24: TileUYK43_CD = var18 as TileUYK43_CD
                     var18 as TileUYK43_CD.requestShareLIData(player as EntityPlayerMP)
                     return ContainerLaunchingItem(var38, var24)
                  }

                  return ContainerRadar(var38)
               }

               return ContainerRadar()
            }
            8, 9 -> {
               val var17: TileEntity = world.func_147438_o(x, y, z)
               val var21: Int = if (ID == GuiId.VLSPage0.getId()) 0 else 1
               var var35: TileEntity = world.func_147438_o(x, y, z)
               if (var35 !is TileVLS) {
                  var35 = null
               }

               val var36: TileVLS = var35 as TileVLS
               if (var35 as TileVLS != null) {
                  val var37: VLSContainerChest = VLSContainerChest
                  val var10002: IInventory = InventoryPages(var36, var21)
                  val var10003: TileVLS = var17 as TileVLS
                  if (var17 as TileVLS == null) {
                     Intrinsics.throwNpe()
                  }

                  val var10004: InventoryPlayer = player.field_71071_by
                  var37./* $VF: Unable to resugar constructor */<init>(var10002, var10003, var10004 as IInventory)
                  return var37
               }

               return null
            }
            10, 11, 12 -> return ContainerASM()
            13 -> {
               var var33: TileEntity = world.func_147438_o(x, y, z)
               if (var33 !is TileLSD) {
                  var33 = null
               }

               val var34: TileLSD = var33 as TileLSD
               if (var33 as TileLSD != null) {
                  val var20: ServerEntityRadarAccess = var34.getErAccess()
                  var20.radarDataRequestShare(player as EntityPlayerMP)
                  var20.sendRadarDataNewMessageTo(player as EntityPlayerMP)
                  return ContainerLSDEntityRadar(var20, var34)
               }

               return null
            }
            14 -> {
               var var27: TileEntity = world.func_147438_o(x, y, z)
               if (var27 !is TileLSD) {
                  var27 = null
               }

               val var28: TileLSD = var27 as TileLSD
               if (var27 as TileLSD != null) {
                  var var29: LSDMode = var28.getMode()
                  if (var29 !is LSDMode.RecordedRadar) {
                     var29 = null
                  }

                  val var30: LSDMode.RecordedRadar = var29 as LSDMode.RecordedRadar
                  if (var29 as LSDMode.RecordedRadar != null) {
                     val var31: RecordingDataPlayer = var30.getPlayer()
                     if (var31 != null) {
                        val var32: ClientEntityRadarAccess = var31.getRadarData()
                        if (var32 != null) {
                           var32.sendRadarDataNewMessageTo(player as EntityPlayerMP)
                           return ContainerLSDRecordedRadar(var28)
                        }
                     }
                  }

                  return null
               }

               return null
            }
            15 -> {
               var var25: TileEntity = world.func_147438_o(x, y, z)
               if (var25 !is TileLSD) {
                  var25 = null
               }

               val var26: TileLSD = var25 as TileLSD
               if (var25 as TileLSD != null) {
                  val entityRadarAccess: ServerEntityRadarAccess = var26.getErAccess()
                  entityRadarAccess.radarDataRequestShare(player as EntityPlayerMP)
                  entityRadarAccess.sendRadarDataNewMessageTo(player as EntityPlayerMP)
                  return ContainerLSDEntityRadar(entityRadarAccess, var26)
               }

               return null
            }
            16 -> {}
            else -> throw NoWhenBranchMatchedException()
         }
      }

      return null
   }

   public open fun getClientGuiElement(ID: Int, player: EntityPlayer, world: World, x: Int, y: Int, z: Int): Any? {
      val var10000: GuiId = GuiId.Companion.getById(ID)
      if (var10000 != null) {
         when (GuiHandler$WhenMappings.$EnumSwitchMapping$2[var10000.ordinal()]) {
            1 -> {
               val var14: TileEntity = world.func_147438_o(x, y, z)
               if (var14 is TileLSD) {
                  return LSDEntityRadarGui(var14 as TileLSD, x, z)
               }

               return null
            }
            2 -> {
               val var13: TileEntity = world.func_147438_o(x, y, z)
               if (var13 is TileUYQ21) {
                  val var21: UYQ21Mode = var13 as TileUYQ21.getMode()
                  var var22: GuiContainerGuiElement
                  if (var21 == null) {
                     var22 = UYQ21SelectModeGui(player, world, var13 as TileUYQ21)
                  } else {
                     when (GuiHandler$WhenMappings.$EnumSwitchMapping$1[var21.ordinal()]) {
                        1 -> var22 = UYQ21GunLaunchSetGui(player, world, var13 as TileUYQ21)
                        2 -> var22 = UYQ21MissileLaunchSetGui(player, world, var13 as TileUYQ21)
                        else -> throw NoWhenBranchMatchedException()
                     }
                  }

                  return var22
               }

               Logger.error("GuiHandler VLS LS TileEntity == null!")
               return null
            }
            3 -> return TargetEntitySetGui(world, x, y, z)
            4 -> return TargetPosSetGui(world, x, y, z)
            5 -> return TargetTrNoSetGui(world, x, y, z)
            6 -> return WaypointsSetGui(world, x, y, z)
            7, 8 -> {
               val page: Int = if (ID == GuiId.VLSPage0.getId()) 0 else 1
               var var19: TileEntity = world.func_147438_o(x, y, z)
               if (var19 !is TileVLS) {
                  var19 = null
               }

               val var20: TileVLS = var19 as TileVLS
               if (var19 as TileVLS != null) {
                  val var24: InventoryPlayer = player.field_71071_by
                  return VLSGuiChest(var20, var24 as IInventory, page)
               }

               return null
            }
            9 -> {
               val var18: UYQ21PowerGui = UYQ21PowerGui
               var var28: TileEntity = world.func_147438_o(x, y, z)
               if (var28 !is TileUYQ21) {
                  var28 = null
               }

               val var29: TileUYQ21 = var28 as TileUYQ21
               if (var28 as TileUYQ21 != null) {
                  var18./* $VF: Unable to resugar constructor */<init>(player, world, var29)
                  return var18
               }

               return null
            }
            10 -> {
               val var17: UYK43GUI = UYK43GUI
               var var26: TileUYK43 = world.func_147438_o(x, y, z)
               if (var26 !is TileUYK43) {
                  var26 = null
               }

               var26 = var26
               if (var26 != null) {
                  var17./* $VF: Unable to resugar constructor */<init>(player, world, var26)
                  return var17
               }

               return null
            }
            11 -> {
               val var16: UYK44GUI = UYK44GUI
               var var10004: TileUYK44 = world.func_147438_o(x, y, z)
               if (var10004 !is TileUYK44) {
                  var10004 = null
               }

               var10004 = var10004
               if (var10004 != null) {
                  var16./* $VF: Unable to resugar constructor */<init>(player, world, var10004)
                  return var16
               }

               return null
            }
            12 -> {
               val var15: RadarCommandGui = RadarCommandGui
               var var10003: TileLSD = world.func_147438_o(x, y, z)
               if (var10003 !is TileLSD) {
                  var10003 = null
               }

               var10003 = var10003
               if (var10003 != null) {
                  var15./* $VF: Unable to resugar constructor */<init>(player, var10003)
                  return var15
               }

               return null
            }
            13 -> {
               val var12: TileEntity = world.func_147438_o(x, y, z)
               if (var12 is TileLSD) {
                  return LSDRecordedRadarGui(var12 as TileLSD, x, z)
               }

               return null
            }
            14 -> {
               val var11: TileEntity = world.func_147438_o(x, y, z)
               if (var11 is TileLSD) {
                  return LSDRecordingRadarGui(var11 as TileLSD, x, z)
               }

               return null
            }
            15 -> {
               val var10: TileEntity = world.func_147438_o(x, y, z)
               if (var10 is TileUYQ21) {
                  val var10002: World = var10 as TileUYQ21.func_145831_w()
                  return GunManualFireGui(var10002, x, y, z)
               }

               return null
            }
            16 -> {}
            else -> throw NoWhenBranchMatchedException()
         }
      }

      return null
   }
}
