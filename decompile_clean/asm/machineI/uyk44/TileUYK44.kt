package com.gitlab.minecraft_defense_force.asm.machineI.uyk44

import com.gitlab.minecraft_defense_force.asm.TickEventManager
import com.gitlab.minecraft_defense_force.asm.cable.CableConnectableInfo
import com.gitlab.minecraft_defense_force.asm.cable.ICableConnectableTile
import com.gitlab.minecraft_defense_force.asm.network.PacketHandlerASM
import com.gitlab.minecraft_defense_force.asm.network.tileSync.RUYKMode
import com.gitlab.minecraft_defense_force.asm.network.tileSync.UYK44ModeSetMessage
import com.gitlab.minecraft_defense_force.asm.toolStruct.CustomTileEntity
import com.gitlab.minecraft_defense_force.asm.toolStruct.KotlinUtil
import kotlin.jvm.internal.Intrinsics
import net.minecraft.nbt.NBTTagCompound
import net.minecraft.util.EnumFacing
import net.minecraft.world.World

public abstract class TileUYK44 : CustomTileEntity, ICableConnectableTile {
   @Deprecated(message = "", level = DeprecationLevel.ERROR)
   private final var _mode: UYK44Type

   public open val info: CableConnectableInfo
      public open get() {
         return KotlinUtil.getInfo(BlockUYK44.INSTANCE, this)
      }


   public final var mode: UYK44Type
      public final get() {
         return this._mode
      }

      public final set(mode) {
         if (this.getMode()
            != mode) {
            this._mode = mode
            this.field_145850_b.func_147455_a(this.field_145851_c, this.field_145848_d, this.field_145849_e, mode.createTE())
            this.field_145850_b.func_147471_g(this.field_145851_c, this.field_145848_d, this.field_145849_e)
            TickEventManager.INSTANCE.setUpdate()
         }
      }


   public override fun initEntity() {
      if (this.field_145850_b.field_72995_K) {
         PacketHandlerASM.sendPacketServer(RUYKMode(this))
      } else {
         this.sendToLoadingPlayers(PacketHandlerASM.INSTANCE, UYK44ModeSetMessage(
               this,
               this.getMode()
            ))
         this.setMode(this.getMode())
      }
   }

   public override fun getCableExtendedLong(side: EnumFacing): Double {
      return 0.2
   }

   open fun func_145841_b(p_145841_1_: NBTTagCompound) {
      super.func_145841_b(p_145841_1_)
      p_145841_1_.func_74768_a("mode", this.getMode().ordinal())
   }

   open fun func_145839_a(p_145839_1_: NBTTagCompound) {
      super.func_145839_a(p_145839_1_)
      if (p_145839_1_.func_74764_b("mode")) {
         val var3: Array<UYK44Type> = UYK44Type.values()
         val var4: Int = p_145839_1_.func_74762_e("mode")
         val newmode: UYK44Type = if (var4 >= 0
               && var4 <= ArraysKt.getLastIndex(var3))
            var3[var4]
            else
            UYK44Type.None
            if (this.getMode()
            != newmode) {
            this._mode = newmode
         }
      }
   }

   open fun TileUYK44(mode: UYK44Type) {
      Intrinsics.checkParameterIsNotNull(mode, "mode")
      super()
      this._mode = mode
   }
}
