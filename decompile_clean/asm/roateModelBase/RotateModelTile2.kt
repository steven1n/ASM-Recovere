package com.gitlab.minecraft_defense_force.asm.roateModelBase

import com.gitlab.minecraft_defense_force.asm.network.PacketHandlerASM
import com.gitlab.minecraft_defense_force.asm.network.tileSync.AngPitchYawMessage
import com.gitlab.minecraft_defense_force.asm.toolStruct.CMath
import com.gitlab.minecraft_defense_force.asm.toolStruct.IPitchRange
import com.gitlab.minecraft_defense_force.asm.toolStruct.IYawRange
import com.gitlab.minecraft_defense_force.asm.toolStruct.Tool
import kotlin.jvm.internal.Intrinsics
import net.minecraft.nbt.NBTTagCompound

public abstract class RotateModelTile2 : RotateModelTileBase {
   public final var angYaw: Double
      protected final set(<set-?>) {
         this.angYaw = var1
      }


   public final var angPitch: Double
      protected final set(<set-?>) {
         this.angPitch = var1
      }


   protected final var tangYaw: Double
      internal set

   protected final var tangPitch: Double
      internal set

   protected final var isUpdate: Boolean = true
      internal set

   private final var fY: Boolean
   private final var fP: Boolean

   protected final val isAngOK: Boolean
      protected final get() {
         return this.fY && this.fP
      }


   public final val baseAng: Float
      public final get() {
         var var10000: Float
         when (this.func_145832_p()) {
            0 -> var10000 = 0.0F
            1 -> var10000 = 270.0F
            2 -> var10000 = 180.0F
            3 -> var10000 = 90.0F
            else -> throw IllegalStateException(
                  StringBuilder().append("RotateModelTile2 Metadata ").append(this.func_145832_p()).append(" in't Supported!").toString()
               ) as java.lang.Throwable
         }

         return var10000
      }


   public open val canPass180Degrees: Boolean
      public open get() {
         return true
      }


   public fun setTYP(yaw: Double, pitch: Double): Boolean {
      this.tangYaw = yaw
      this.tangPitch = pitch
      this.fP = Math.abs(this.tangPitch - this.angPitch) < 0.001
      this.fY = Math.abs(this.tangYaw - this.angYaw) < 0.001
      if (this.fP) {
         this.angPitch = this.tangPitch
      }

      if (this.fY) {
         this.angYaw = this.tangYaw
      }

      this.sendSyncMsg()
      return this.isAngOK()
   }

   override fun func_145845_h() {
      this.tryInitEntity()
      if (this.getRotateONOFF()) {
         val diffTo0Direction: Double = Tool.INSTANCE.getAngFromMeta_Math(this.func_145832_p())
         val tangYaw: Double = CMath.wrapAngleTo360180Double(this.tangYaw - diffTo0Direction)
         var angYaw: Double = CMath.wrapAngleTo360180Double(this.angYaw - diffTo0Direction)
         val spdYaw: Double = 0.0
         val var10000: Double
         if (this.getCanPass180Degrees()) {
            val spdPitch: Double = tangYaw - angYaw
            val angleSpeed: Double = tangYaw - angYaw + 360
            val d2: Double = tangYaw - angYaw - 360.0
            val ad1: Double = Math.abs(angleSpeed)
            val var25: Double = Math.abs(spdPitch)
            val var26: Double = Math.abs(d2)
            var10000 = if (var25 < ad1) (if (var25 < var26) spdPitch else d2) else (if (ad1 < var26) angleSpeed else d2)
         } else {
            var10000 = tangYaw - angYaw
         }

         val var23: Double = this.tangPitch - this.angPitch
         val var24: Double = this.getAngleSPD()
         if (var10000 < 0) {
            if (var10000 < -var24) {
               angYaw = if (this is IYawRange)
                  CMath.wrapAngleToAngleRange(angYaw, -var24, this as IYawRange.getYawRangeStandard())
                  else
                  angYaw - var24
                  this.fY = false
            } else {
               angYaw = if (this is IYawRange)
                  CMath.wrapAngleToAngleRange(angYaw, var10000, this as IYawRange.getYawRangeStandard())
                  else
                  angYaw + var10000
                  this.fY = true
            }
         } else if (var10000 > 0) {
            if (var10000 > var24) {
               angYaw = if (this is IYawRange)
                  CMath.wrapAngleToAngleRange(angYaw, var24, this as IYawRange.getYawRangeStandard())
                  else
                  angYaw + var24
                  this.fY = false
            } else {
               angYaw = if (this is IYawRange)
                  CMath.wrapAngleToAngleRange(angYaw, var10000, this as IYawRange.getYawRangeStandard())
                  else
                  angYaw + var10000
                  this.fY = true
            }
         }

         if (var23 < 0) {
            if (var23 < -var24) {
               this.angPitch = if (this is IPitchRange)
                  CMath.wrapAngleToAngleRange(this.angPitch, -var24, this as IPitchRange.getPitchRange())
                  else
                  this.angPitch - var24
                  this.fP = false
            } else {
               this.angPitch = if (this is IPitchRange)
                  CMath.wrapAngleToAngleRange(this.angPitch, var23, this as IPitchRange.getPitchRange())
                  else
                  this.angPitch + var23
                  this.fP = true
            }
         } else if (var23 > 0) {
            if (var23 > var24) {
               this.angPitch = if (this is IPitchRange)
                  CMath.wrapAngleToAngleRange(this.angPitch, var24, this as IPitchRange.getPitchRange())
                  else
                  this.angPitch + var24
                  this.fP = false
            } else {
               this.angPitch = if (this is IPitchRange)
                  CMath.wrapAngleToAngleRange(this.angPitch, var23, this as IPitchRange.getPitchRange())
                  else
                  this.angPitch + var23
                  this.fP = true
            }
         }

         this.angYaw = CMath.wrapAngleTo360180Double(angYaw + diffTo0Direction)
         this.angPitch = CMath.wrapAngleTo360180Double(this.angPitch)
         if (var23 != 0.0 && var10000 != 0.0) {
            this.sendSyncMsg()
         }
      }

      super.func_145845_h()
   }

   private fun sendSyncMsg() {
      if (!this.field_145850_b.field_72995_K) {
         this.sendToLoadingPlayers(PacketHandlerASM.INSTANCE, AngPitchYawMessage(this, this.tangPitch, this.tangYaw))
      }
   }

   public fun setAngPitchYaw(pitch: Double, yaw: Double) {
      this.tangPitch = pitch
      this.tangYaw = yaw
   }

   open fun func_145839_a(compound: NBTTagCompound) {
      super.func_145839_a(compound)
      this.tangYaw = compound.func_74769_h("tangYaw")
      this.angPitch = this.tangYaw
      this.tangPitch = compound.func_74769_h("tangPitch")
      this.angPitch = this.tangPitch
      this.setAngleSPD(compound.func_74760_g("angleSPD"))
      this.setRotateONOFF(compound.func_74767_n("rotateONOFF"))
   }

   open fun func_145841_b(compound: NBTTagCompound) {
      super.func_145841_b(compound)
      compound.func_74780_a("tangYaw", this.tangYaw)
      compound.func_74780_a("tangPitch", this.tangPitch)
      compound.func_74776_a("angleSPD", this.getAngleSPD())
      compound.func_74757_a("rotateONOFF", this.getRotateONOFF())
   }

   open fun RotateModelTile2() {
   }
}
