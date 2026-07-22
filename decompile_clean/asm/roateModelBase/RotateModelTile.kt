package com.gitlab.minecraft_defense_force.asm.roateModelBase

import kotlin.jvm.internal.Intrinsics
import net.minecraft.nbt.NBTTagCompound
import net.minecraft.network.NetworkManager
import net.minecraft.network.Packet
import net.minecraft.network.play.server.S35PacketUpdateTileEntity

public abstract class RotateModelTile : RotateModelTileBase {
   public final var angle: Float
      internal set

   override fun func_145845_h() {
      super.func_145845_h()
      if (this.getRotateONOFF()) {
         this.angle = this.angle - this.getAngleSPD()
         if (this.angle <= 0) {
            this.angle = 360.0F
         }
      }
   }

   open fun func_145839_a(compound: NBTTagCompound) {
      super.func_145839_a(compound)
      this.angle = compound.func_74760_g("angle")
      this.setAngleSPD(compound.func_74760_g("angleSPD"))
      this.setRotateONOFF(compound.func_74767_n("rotateONOFF"))
   }

   open fun func_145841_b(compound: NBTTagCompound) {
      super.func_145841_b(compound)
      compound.func_74776_a("angle", this.angle)
      compound.func_74776_a("angleSPD", this.getAngleSPD())
      compound.func_74757_a("rotateONOFF", this.getRotateONOFF())
   }

   open fun func_145844_m(): Packet {
      val compound: NBTTagCompound = NBTTagCompound()
      this.func_145841_b(compound)
      S35PacketUpdateTileEntity(this.field_145851_c, this.field_145848_d, this.field_145849_e, 1, compound) as Packet
   }

   public open fun onDataPacket(net: NetworkManager?, pkt: S35PacketUpdateTileEntity) {
      val var10001: NBTTagCompound = pkt.func_148857_g()
      this.func_145839_a(var10001)
   }

   open fun RotateModelTile() {
   }
}
