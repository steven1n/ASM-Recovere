package com.gitlab.minecraft_defense_force.asm.machineI.uyk43

import com.gitlab.minecraft_defense_force.asm.TickEventManager
import com.gitlab.minecraft_defense_force.asm.cable.CableConnectableInfo
import com.gitlab.minecraft_defense_force.asm.cable.ICableConnectableTile
import com.gitlab.minecraft_defense_force.asm.network.PacketHandlerASM
import com.gitlab.minecraft_defense_force.asm.network.tileSync.RUYKMode
import com.gitlab.minecraft_defense_force.asm.network.tileSync.UYKModeSetMessage
import com.gitlab.minecraft_defense_force.asm.toolStruct.CustomTileEntity
import cpw.mods.fml.relauncher.Side
import cpw.mods.fml.relauncher.SideOnly
import kotlin.jvm.internal.Intrinsics
import net.minecraft.nbt.NBTTagCompound
import net.minecraft.tileentity.TileEntity
import net.minecraft.util.AxisAlignedBB
import net.minecraft.util.EnumFacing
import net.minecraft.world.World

public open class TileUYK43 : CustomTileEntity, ICableConnectableTile {
   private final var mode: UYK43Type = UYK43Type.None
   private final var init: Boolean = true
   public open val info: CableConnectableInfo = CableConnectableInfo()

   override fun func_145845_h() {
      super.func_145845_h()
      if (this.init) {
         if (this.field_145850_b.field_72995_K) {
            PacketHandlerASM.sendPacketServer(RUYKMode(this))
         } else {
            this.sendToLoadingPlayers(PacketHandlerASM.INSTANCE, UYKModeSetMessage(this, this.mode))
         }

         this.init = false
      }
   }

   public fun setMode(mode: UYK43Type) {
      if (this.mode != mode) {
         this.mode = mode
         val var10002: World = this.field_145850_b
         this.field_145850_b.func_147455_a(this.field_145851_c, this.field_145848_d, this.field_145849_e, this.createNewTileEntityWithMode(mode, var10002))
         this.field_145850_b.func_147471_g(this.field_145851_c, this.field_145848_d, this.field_145849_e)
         this.field_145850_b.func_147464_a(this.field_145851_c, this.field_145848_d, this.field_145849_e, this.func_145838_q(), 20)
         TickEventManager.INSTANCE.setUpdate()
      }
   }

   public fun getMode(): UYK43Type {
      return this.mode
   }

   @SideOnly(Side.CLIENT)
   public open fun getRenderBoundingBox(): AxisAlignedBB {
      var var10000: AxisAlignedBB
      when (this.func_145832_p() and 3) {
         0 -> {
            var10000 = AxisAlignedBB.func_72330_a((double)this.field_145851_c + 0.25, (double)this.field_145848_d, (double)this.field_145849_e + 0.3, (double)this.field_145851_c + 0.75, (double)this.field_145848_d + 1.8, (double)this.field_145849_e + 0.9)
         }
         1 -> {
            var10000 = AxisAlignedBB.func_72330_a((double)this.field_145851_c + 0.1, (double)this.field_145848_d, (double)this.field_145849_e + 0.25, (double)this.field_145851_c + 0.7, (double)this.field_145848_d + 1.8, (double)this.field_145849_e + 0.75)
         }
         2 -> {
            var10000 = AxisAlignedBB.func_72330_a((double)this.field_145851_c + 0.25, (double)this.field_145848_d, (double)this.field_145849_e + 0.1, (double)this.field_145851_c + 0.75, (double)this.field_145848_d + 1.8, (double)this.field_145849_e + 0.7)
         }
         3 -> {
            var10000 = AxisAlignedBB.func_72330_a((double)this.field_145851_c + 0.3, (double)this.field_145848_d, (double)this.field_145849_e + 0.25, (double)this.field_145851_c + 0.9, (double)this.field_145848_d + 1.8, (double)this.field_145849_e + 0.75)
         }
         else -> throw IllegalStateException(
               "do nothing".toString()
            ) as java.lang.Throwable
      }

      return var10000
   }

   open fun func_145841_b(p_145841_1_: NBTTagCompound) {
      super.func_145841_b(p_145841_1_)
      p_145841_1_.func_74768_a("mode", this.mode.ordinal())
   }

   open fun func_145839_a(p_145839_1_: NBTTagCompound) {
      super.func_145839_a(p_145839_1_)
      if (p_145839_1_.func_74764_b("mode")) {
         val var3: Array<UYK43Type> = UYK43Type.values()
         val var4: Int = p_145839_1_.func_74762_e("mode")
         val newmode: UYK43Type = if (var4 >= 0
               && var4 <= ArraysKt.getLastIndex(var3))
            var3[var4]
            else
            UYK43Type.None
            if (this.mode != newmode) {
            this.setMode(newmode)
            this.sendToLoadingPlayers(PacketHandlerASM.INSTANCE, UYKModeSetMessage(this, newmode))
         }
      }
   }

   public fun createNewTileEntityWithMode(mode: UYK43Type, world: World): TileEntity {
      val ret: TileEntity = mode.createTE()
      ret.func_145834_a(world)
      return ret
   }

   public override fun getCableExtendedLong(side: EnumFacing): Double {
var var10000: Double
      when (TileUYK43$WhenMappings.$EnumSwitchMapping$0[side.ordinal()]) {
         1 -> var10000 = 0.0
         2 -> var10000 = 0.0
         3 -> var10000 = 0.25
         4 -> var10000 = 0.25
         5 -> var10000 = 0.25
         6 -> var10000 = 0.25
         else -> throw NoWhenBranchMatchedException()
      }

      return var10000
   }


   public constructor(mode: UYK43Type) : Intrinsics.checkParameterIsNotNull(mode, "mode") {
      super()
      this.mode = UYK43Type.None
      this.init = true
      this.info = CableConnectableInfo()
      this.mode = mode
   }
}
