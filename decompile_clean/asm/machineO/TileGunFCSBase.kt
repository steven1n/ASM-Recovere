package com.gitlab.minecraft_defense_force.asm.machineO

import com.gitlab.minecraft_defense_force.asm.Logger
import com.gitlab.minecraft_defense_force.asm.ModAegisSystem
import com.gitlab.minecraft_defense_force.asm.TickEventManager
import com.gitlab.minecraft_defense_force.asm.cable.ICableConnectableTile
import com.gitlab.minecraft_defense_force.asm.cable.ICableUpdateTile
import com.gitlab.minecraft_defense_force.asm.cable.PortsContainer
import com.gitlab.minecraft_defense_force.asm.roateModelBase.RotateModelTile2
import com.gitlab.minecraft_defense_force.asm.toolStruct.KotlinUtil
import com.gitlab.minecraft_defense_force.asm.toolStruct.WeaponEntityData
import com.gitlab.minecraft_defense_force.asm.vector.Vec3D
import kotlin.jvm.internal.Intrinsics
import net.minecraft.block.Block
import net.minecraft.util.EnumFacing

public abstract class TileGunFCSBase : RotateModelTile2, ICableConnectableTile, ICableUpdateTile {
   private final var target: WeaponEntityData?
   public open val portContainer: PortsContainer

   public fun addTerm(term: WeaponEntityData): Boolean {
      this.target = term
      if (this.field_145850_b.field_72995_K) {
         Logger.info("(Cli) Add term to FCS-2.")
      } else {
         val var10000: StringBuilder = StringBuilder().append("(Ser) Add term to ")
         val var10001: Block = this.func_145838_q()
         Logger.info(var10000.append(var10001.func_149732_F()).append('.').toString())
      }

      return true
   }

   public fun removeTargetEntity(): Boolean {
      this.target = null as WeaponEntityData
      return true
   }

   public override fun initEntity() {
      TickEventManager.INSTANCE.registerCableTickUpdate(this)
      TickEventManager.INSTANCE.setUpdate()
      super.initEntity()
   }

   open fun func_145843_s() {
      TickEventManager.INSTANCE.unRegisterCableTickUpdate(this)
      super.func_145843_s()
   }

   override fun func_145845_h() {
      super.func_145845_h()
      label36@
      if (!this.field_145850_b.field_72995_K) {
         if (this.target != null) {
            if (this.target.isDead()) {
               break@label36
            }
         }

         this.target = null as WeaponEntityData
      }

      if (this.target != null) {
         if (this.target.isDead()) {
            this.target = null as WeaponEntityData
         }
      }

      if (this.target != null) {
         val diff: Vec3D = this.target.getPos().minus(KotlinUtil.getCenterPos(this))
         this.setTYP(Math.toDegrees(Math.atan2(diff.z, diff.x)), -Math.toDegrees(Math.atan2(diff.y, Math.sqrt(Math.pow(diff.x, (double)2)
                        + Math.pow(diff.z, (double)2)))))
      } else if (ModAegisSystem.Companion.getAsmEnabled()) {
         this.setTYP(0.0, 0.0)
      }
   }

   open fun TileGunFCSBase() {
      super.setAngleSPD(18.0F)
      this.portContainer = PortsContainer()
   }

   override fun getCableExtendedLong(side: EnumFacing): Double {
      DefaultImpls.getCableExtendedLong(this, side)
   }

   override fun doSomethingPhase() {
      DefaultImpls.doSomethingPhase(this)
   }
}
