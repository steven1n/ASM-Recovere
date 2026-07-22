package com.gitlab.minecraft_defense_force.asm.machineO.spg62

import com.gitlab.minecraft_defense_force.asm.Logger
import com.gitlab.minecraft_defense_force.asm.ModAegisSystem
import com.gitlab.minecraft_defense_force.asm.TickEventManager
import com.gitlab.minecraft_defense_force.asm.cable.CableConnectableInfo
import com.gitlab.minecraft_defense_force.asm.cable.ICableUpdateTile
import com.gitlab.minecraft_defense_force.asm.cable.MasterPort
import com.gitlab.minecraft_defense_force.asm.cable.PortsContainer
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.TileUYK43_CD
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.TileUYK43_WCS
import com.gitlab.minecraft_defense_force.asm.machineI.uyk44.TileUYK44MissileFCS
import com.gitlab.minecraft_defense_force.asm.radarEntity.UtilKt
import com.gitlab.minecraft_defense_force.asm.radarEntity.server.ServerRadarEntityData
import com.gitlab.minecraft_defense_force.asm.roateModelBase.RotateModelTile2
import com.gitlab.minecraft_defense_force.asm.toolStruct.KotlinUtil
import com.gitlab.minecraft_defense_force.asm.toolStruct.MissileUpdateItem
import com.gitlab.minecraft_defense_force.asm.toolStruct.Tool
import com.gitlab.minecraft_defense_force.asm.toolStruct.YawPitchPair
import com.gitlab.minecraft_defense_force.asm.vector.Vec3D
import cpw.mods.fml.relauncher.Side
import cpw.mods.fml.relauncher.SideOnly
import java.util.ArrayList
import java.util.HashMap
import kotlin.jvm.internal.Intrinsics
import net.minecraft.util.AxisAlignedBB
import net.minecraft.util.EnumFacing
import net.minecraft.world.World

public class TileSPG62 : RotateModelTile2, ICableUpdateTile {
   public final val targetEL: HashMap<ServerRadarEntityData, MissileUpdateItem> = HashMap(2)

   public final lateinit var posCoord: Vec3D
      internal set

   public open val portContainer: PortsContainer
   public final val uykPort: MasterPort<TileSPG62, TileUYK44MissileFCS>

   private final val tileCD: TileUYK43_CD?
      private final get() {
         val var10000: TileUYK44MissileFCS = this.uykPort.getOtherPeer() as TileUYK44MissileFCS
         if (var10000 != null) {
            val var1: MasterPort = var10000.getWcsPort()
            if (var1 != null) {
               val var2: TileUYK43_WCS = var1.getOtherPeer() as TileUYK43_WCS
               if (var2 != null) {
                  val var3: MasterPort = var2.getCdPort()
                  if (var3 != null) {
                     return var3.getOtherPeer() as TileUYK43_CD
                  }
               }
            }
         }

         return null
      }


   public final val isConnect: Boolean
      public final get() {
         return this.tileCD != null
      }


   public fun canAddTarget(tmpYPPair: YawPitchPair): Boolean {
      return this.targetEL.size() == 0
         || this.targetEL.size() < 6
            && Math.abs(this.getAngYaw()
                     - tmpYPPair.getYaw())
               < 10
            && Math.abs(this.getAngPitch()
                     - tmpYPPair.getPitch())
               < 10
            }

   public fun addTerm(targetData: ServerRadarEntityData, updateItem: MissileUpdateItem): Boolean {
      if (this.targetEL.containsKey(targetData)) {
         return true
      } else if (this.targetEL.size() < 6) {
         this.targetEL.put(targetData, updateItem)
         if (this.field_145850_b.field_72995_K) {
            Logger.info(StringBuilder().append("(Cli) Add term to SPG. ").append(targetData).toString())
         } else {
            Logger.info(StringBuilder().append("(Ser) Add term to SPG. ").append(targetData).toString())
         }

         return true
      } else {
         return false
      }
   }

   public fun removeTerm(targetMissile: ServerRadarEntityData): Boolean {
      val ret: Boolean = this.targetEL.remove(targetMissile)
         != null
         if (ret) {
         Logger.info(StringBuilder().append(if (this.field_145850_b.field_72995_K) "(Cli)" else "(Ser)").append(" Remove targetMissile From SPG.").append(targetMissile).toString())
      }

      return ret
   }

   fun func_145843_s() {
      TickEventManager.INSTANCE.unRegisterCableTickUpdate(this)
      TickEventManager.INSTANCE.setUpdateAuto(this.field_145850_b.field_72995_K)
      super.func_145843_s()
   }

   public override fun initEntity() {
      TickEventManager.INSTANCE.registerCableTickUpdate(this)
      TickEventManager.INSTANCE.setUpdate()
      this.setTangYaw(Tool.INSTANCE.getAngFromMeta_Math(this.func_145832_p()))
      this.setAngYaw(this.getTangYaw())
      super.func_145829_t()
      this.posCoord = Vec3D((double)(this.field_145851_c + 0.5), (double)this.field_145848_d, (double)(this.field_145849_e + 0.5))
   }

   override fun func_145845_h() {
      this.tryInitEntity()
      if (!this.field_145850_b.field_72995_K) {
         val removeList: ArrayList = ArrayList()
         if (this.tileCD != null) {
            val var3: java.util.Iterator = this.targetEL.keySet().iterator()

            while (var3.hasNext()) {
               val sumX: ServerRadarEntityData = var3.next() as ServerRadarEntityData
               val var10000: World = this.field_145850_b
               if (!UtilKt.isLiving(var10000, sumX)) {
                  removeList.add(sumX)
               }
            }
         }

         val var20: java.util.Iterator = removeList.iterator()

         while (var20.hasNext()) {
            val sumY: MissileUpdateItem = this.targetEL.remove(var20.next() as ServerRadarEntityData) as MissileUpdateItem
            if (sumY != null) {
               val var24: TileUYK43_CD = this.tileCD
               if (var24 == null) {
                  Intrinsics.throwNpe()
               }

               var24.downRequest(sumY)
            }
         }

         if (!this.targetEL.isEmpty()) {
            var var19: Double = 0.0
            var var22: Double = 0.0
            var sumZ: Double = 0.0
            var count: Int = 0

            // $VF: Unable to resugar Kotlin loop from Java for loop
            val var10: java.util.Iterator = this.targetEL.keySet().iterator()
            while (true) {
               if (var10.hasNext()) break
               val x: ServerRadarEntityData = var10.next() as ServerRadarEntityData
               var19 += x.getEntityX()
               var22 += x.getEntityY()
               sumZ += x.getEntityZ()

               count++
            }

            val var23: Double = var19 / count - this.field_145851_c - 0.5
            val y: Double = var22 / count - this.field_145848_d
            val z: Double = sumZ / count - this.field_145849_e - 0.5
            val f: Double = Math.sqrt(var23 * var23 + (sumZ / (double)count - (double)this.field_145849_e - 0.5) * (sumZ / (double)count - (double)this.field_145849_e - 0.5))
            this.setTangYaw(Math.toDegrees(Math.atan2(z, var23)))
            this.setTangPitch(-Math.toDegrees(Math.atan2(y, f)))
            this.setUpdate(true)
         } else if (this.isUpdate()
            && ModAegisSystem.Companion.getAsmEnabled()) {
            this.setTangYaw(Tool.INSTANCE.getAngFromMeta_Math(this.func_145832_p()))
            this.setTangPitch(-45.0)
            this.setUpdate(false)
         }
      }

      super.func_145845_h()
   }

   public open val info: CableConnectableInfo
      public open get() {
         return KotlinUtil.getInfo(BlockSPG62.INSTANCE, this)
      }


   @SideOnly(Side.CLIENT)
   public open fun getRenderBoundingBox(): AxisAlignedBB {
      val var10000: AxisAlignedBB = AxisAlignedBB.func_72330_a((double)(this.field_145851_c - 2), (double)this.field_145848_d, (double)(this.field_145849_e - 2), (double)(this.field_145851_c + 3), (double)this.field_145848_d + 4.5, (double)(this.field_145849_e + 3))
      return var10000
   }

   override fun doSomethingPhase() {
      DefaultImpls.doSomethingPhase(this)
   }

   override fun getCableExtendedLong(side: EnumFacing): Double {
      DefaultImpls.getCableExtendedLong(this, side)
   }
}
