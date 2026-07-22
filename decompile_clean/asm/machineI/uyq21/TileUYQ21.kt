package com.gitlab.minecraft_defense_force.asm.machineI.uyq21

import com.gitlab.minecraft_defense_force.asm.TickEventManager
import com.gitlab.minecraft_defense_force.asm.block.seat.EntitySeat
import com.gitlab.minecraft_defense_force.asm.cable.CableConnectableInfo
import com.gitlab.minecraft_defense_force.asm.cable.ICableUpdateTile
import com.gitlab.minecraft_defense_force.asm.cable.MasterPort
import com.gitlab.minecraft_defense_force.asm.cable.PortsContainer
import com.gitlab.minecraft_defense_force.asm.cable.SlavePort
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.TileUYK43_ADS
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.TileUYK43_CD
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.TileUYK43_WCS
import com.gitlab.minecraft_defense_force.asm.network.PacketHandlerASM
import com.gitlab.minecraft_defense_force.asm.network.tileSync.MSetSeat
import com.gitlab.minecraft_defense_force.asm.network.tileSync.PowerMessage
import com.gitlab.minecraft_defense_force.asm.network.tileSync.RPowerMessage
import com.gitlab.minecraft_defense_force.asm.radarEntity.server.ServerEntityRadarAccess
import com.gitlab.minecraft_defense_force.asm.toolStruct.CustomTileEntity
import com.gitlab.minecraft_defense_force.asm.toolStruct.IPower
import com.gitlab.minecraft_defense_force.asm.toolStruct.ISeat
import com.gitlab.minecraft_defense_force.asm.toolStruct.KotlinUtil
import com.gitlab.minecraft_defense_force.asm.toolStruct.RadarViewer
import com.gitlab.minecraft_defense_force.asm.vector.Vec2D
import cpw.mods.fml.relauncher.Side
import cpw.mods.fml.relauncher.SideOnly
import kotlin.jvm.internal.Intrinsics
import net.minecraft.nbt.NBTTagCompound
import net.minecraft.network.NetworkManager
import net.minecraft.network.play.server.S35PacketUpdateTileEntity
import net.minecraft.tileentity.TileEntity
import net.minecraft.util.AxisAlignedBB
import net.minecraft.util.EnumFacing
import net.minecraft.world.World

public class TileUYQ21 : CustomTileEntity, IPower, RadarViewer, ISeat, ICableUpdateTile {
   public open var power: Boolean
      internal final set

   private final var init: Boolean = true

   public open var viewRadarScale: Int = 6000
      internal final set

   public open var viewCenter: Vec2D = Vec2D.Companion.ORIGIN
      internal final set

   internal final var _mode: UYQ21Mode?
   public open val portContainer: PortsContainer = PortsContainer()
   public final val adsPort: MasterPort<TileUYQ21, TileUYK43_ADS>
   public final val wcsPort: MasterPort<TileUYQ21, TileUYK43_WCS>

   public open var seat: EntitySeat?
      public open set(seat) {
         if (this.getSeat()
               != null
            && this.getSeat()
               != seat) {
            val var10000: EntitySeat = this.getSeat()
            if (var10000 == null) {
               Intrinsics.throwNpe()
            }

            var10000.func_70106_y()
         }

         this.seat = seat
      }


   public open val tileCD: TileUYK43_CD?
      public open get() {
         val var10000: UYQ21Mode = this.getMode()
         var var10: TileUYK43_CD
         if (var10000 == null) {
            val var1: TileUYK43_ADS = this.adsPort.getOtherPeer() as TileUYK43_ADS
            if (var1 != null) {
               val var2: SlavePort = var1.getCdPort()
               if (var2 != null) {
                  val var3: TileUYK43_CD = var2.getOtherPeer() as TileUYK43_CD
                  if (var3 != null) {
                     return var3
                  }
               }
            }

            val var4: TileUYK43_WCS = this.wcsPort.getOtherPeer() as TileUYK43_WCS
            if (var4 != null) {
               val var5: MasterPort = var4.getCdPort()
               if (var5 != null) {
                  return var5.getOtherPeer() as TileUYK43_CD
               }
            }

            var10 = null
         } else {
            when (TileUYQ21$WhenMappings.$EnumSwitchMapping$0[var10000.ordinal()]) {
               1 -> {
                  val var8: TileUYK43_ADS = this.adsPort.getOtherPeer() as TileUYK43_ADS
                  if (var8 != null) {
                     val var9: SlavePort = var8.getCdPort()
                     if (var9 != null) {
                        var10 = var9.getOtherPeer() as TileUYK43_CD
                        break
                     }
                  }

                  var10 = null
                  break
               }
               2 -> {
                  val var6: TileUYK43_WCS = this.wcsPort.getOtherPeer() as TileUYK43_WCS
                  if (var6 != null) {
                     val var7: MasterPort = var6.getCdPort()
                     if (var7 != null) {
                        var10 = var7.getOtherPeer() as TileUYK43_CD
                        break
                     }
                  }

                  var10 = null
                  break
               }
               else -> throw NoWhenBranchMatchedException()
            }
         }

         return var10
      }


   public open val radarEnabled: Boolean
      public open get() {
         val var1: Boolean
         if (this.getTileCD()
            != null) {
            val var10000: TileUYK43_CD = this.getTileCD()
            if (var10000 == null) {
               Intrinsics.throwNpe()
            }

            var1 = var10000.getRadarEnabled()
         } else {
            var1 = false
         }

         return var1
      }


   public final var mode: UYQ21Mode?
      public final get() {
         return this._mode
      }

      public final set(value) {
         this._mode = value
         if (value == null) {
            this.adsPort.setAccept(true)
            this.wcsPort.setAccept(true)
         } else {
            when (TileUYQ21$WhenMappings.$EnumSwitchMapping$1[value.ordinal()]) {
               1 -> {
                  this.adsPort.setAccept(true)
                  this.wcsPort.setAccept(false)
               }
               2 -> {
                  this.adsPort.setAccept(false)
                  this.wcsPort.setAccept(true)
               }
               else -> {}
            }
         }

         TickEventManager.INSTANCE.setUpdate()
         if (this.field_145850_b != null && !this.field_145850_b.field_72995_K) {
            this.field_145850_b.func_147471_g(this.field_145851_c, this.field_145848_d, this.field_145849_e)
         }
      }


   public open val info: CableConnectableInfo
      public open get() {
         return KotlinUtil.getInfo(BlockUYQ21.INSTANCE, this)
      }


   public override fun initEntity() {
      TickEventManager.INSTANCE.registerCableTickUpdate(this)
      super.initEntity()
   }

   fun func_145843_s() {
      TickEventManager.INSTANCE.unRegisterCableTickUpdate(this)
      super.func_145843_s()
   }

   fun func_145834_a(p_145834_1_: World) {
      this.field_145850_b = p_145834_1_
      if (this.getSeat()
         != null) {
         val var10000: EntitySeat = this.getSeat()
         if (var10000 == null) {
            Intrinsics.throwNpe()
         }

         var10000.func_70029_a(p_145834_1_)
      }
   }

   override fun func_145845_h() {
      super.func_145845_h()
      if (this.getSeat()
            == null
         && !this.field_145850_b.field_72995_K) {
         val var10003: World = this.field_145850_b
this.setSeat(EntitySeat(var10003, this))
         when (this.func_145832_p()) {
            0 -> {
               val var3: EntitySeat = this.getSeat()
               if (var3 == null) {
                  Intrinsics.throwNpe()
               }

               var3.func_70107_b((double)this.field_145851_c + 0.5, (double)this.field_145848_d - 0.25, (double)this.field_145849_e + 0.5 + 0.8)
               break
            }
            1 -> {
               val var2: EntitySeat = this.getSeat()
               if (var2 == null) {
                  Intrinsics.throwNpe()
               }

               var2.func_70107_b((double)this.field_145851_c + 0.5 - 0.8, (double)this.field_145848_d - 0.25, (double)this.field_145849_e + 0.5)
               break
            }
            2 -> {
               val var1: EntitySeat = this.getSeat()
               if (var1 == null) {
                  Intrinsics.throwNpe()
               }

               var1.func_70107_b((double)this.field_145851_c + 0.5, (double)this.field_145848_d - 0.25, (double)this.field_145849_e + 0.5 - 0.8)
               break
            }
            3 -> {
               val var10000: EntitySeat = this.getSeat()
               if (var10000 == null) {
                  Intrinsics.throwNpe()
               }

               var10000.func_70107_b((double)this.field_145851_c + 0.5 + 0.8, (double)this.field_145848_d - 0.25, (double)this.field_145849_e + 0.5)
            }
            else -> {}
         }

         this.field_145850_b.func_72838_d(this.getSeat())
         val var10001: PacketHandlerASM = PacketHandlerASM.INSTANCE
         val var10002: MSetSeat = MSetSeat
         val var10004: ISeat = this
         val var10005: EntitySeat = this.getSeat()
         if (var10005 == null) {
            Intrinsics.throwNpe()
         }

         var10002./* $VF: Unable to resugar constructor */<init>(
            var10004, var10005.func_145782_y()
         )
         this.sendToLoadingPlayers(var10001, var10002)
      }

      if (this.init) {
         if (this.field_145850_b.field_72995_K) {
            PacketHandlerASM.sendPacketServer(RPowerMessage(this))
         }

         this.init = false
      }
   }

   @SideOnly(Side.CLIENT)
   public open fun getRenderBoundingBox(): AxisAlignedBB {
      val var10000: AxisAlignedBB = AxisAlignedBB.func_72330_a((double)this.field_145851_c - 1.0, (double)this.field_145848_d - 0.5, (double)this.field_145849_e - 1.0, (double)this.field_145851_c + 2.0, (double)this.field_145848_d + 1.05, (double)this.field_145849_e + 2.0)
      return var10000
   }

   public open val erAccess: ServerEntityRadarAccess
      public open get() {
         val var10000: TileUYK43_CD = this.getTileCD()
         if (var10000 == null) {
            Intrinsics.throwNpe()
         }

         return var10000.getErAccess()
      }


   public open val tileEntity: TileEntity
      public open get() {
         return this
      }


   public open val seats: Array<EntitySeat>?
      public open get() {
         return null
      }


   public override fun setSeat(id: Int, seat: EntitySeat) {
      if (this.getSeat()
            != null
         && this.getSeat()
            != seat) {
         val var10000: EntitySeat = this.getSeat()
         if (var10000 == null) {
            Intrinsics.throwNpe()
         }

         var10000.func_70106_y()
      }

      this.setSeat(seat)
   }

   fun func_145839_a(nbt: NBTTagCompound) {
      super.func_145839_a(nbt)
      val p: Boolean = nbt.func_74767_n("power")
      if (this.getPower() != p) {
         this.setPower(p)
         PacketHandlerASM.sendPacketAll(PowerMessage(this, p))
      }

      this.setMode(UYQ21Mode.Companion.fromId(nbt.func_74762_e("mode")))
   }

   fun func_145841_b(nbt: NBTTagCompound) {
      super.func_145841_b(nbt)
      nbt.func_74757_a("power", this.getPower())
      val var10002: UYQ21Mode = this.getMode()
      nbt.func_74768_a("mode", if (var10002 != null) var10002.getId() else 0)
   }

   public open fun getDescriptionPacket(): S35PacketUpdateTileEntity {
      val var10000: Int = this.field_145851_c
      val var10001: Int = this.field_145848_d
      val var10002: Int = this.field_145849_e
      val var1: NBTTagCompound = NBTTagCompound()
      val var18: UYQ21Mode = this.getMode()
      var1.func_74768_a("mode", if (var18 != null) var18.getId() else 0)
      return S35PacketUpdateTileEntity(var10000, var10001, var10002, 0, var1)
   }

   public open fun onDataPacket(net: NetworkManager, pkt: S35PacketUpdateTileEntity) {
      this.setMode(UYQ21Mode.Companion.fromId(pkt.func_148857_g().func_74762_e("mode")))
   }

   public override fun doSomethingPhase() {
      DefaultImpls.doSomethingPhase(this)
      val var10000: UYQ21Mode = this.getMode()
      if (var10000 != null) {
         when (TileUYQ21$WhenMappings.$EnumSwitchMapping$2[var10000.ordinal()]) {
            1 -> {
               if (!this.adsPort.getHasConnection()) {
                  this.setMode(null as UYQ21Mode)
               }
            }
            2 -> {
               if (!this.wcsPort.getHasConnection()) {
                  this.setMode(null as UYQ21Mode)
               }
            }
            else -> {}
         }
      }
   }

   public fun setModeWithConnecting(): Boolean {
      if (this.adsPort.getHasConnection()) {
         if (this.wcsPort.getHasConnection()) {
            return false
         } else {
            this.setMode(UYQ21Mode.Missile)
            return true
         }
      } else if (this.wcsPort.getHasConnection()) {
         this.setMode(UYQ21Mode.Gun)
         return true
      } else {
         return false
      }
   }

   override fun getViewCenterX(): Double {
      DefaultImpls.getViewCenterX(this)
   }

   override fun getViewCenterZ(): Double {
      DefaultImpls.getViewCenterZ(this)
   }

   override fun getCableExtendedLong(side: EnumFacing): Double {
      DefaultImpls.getCableExtendedLong(this, side)
   }
}
