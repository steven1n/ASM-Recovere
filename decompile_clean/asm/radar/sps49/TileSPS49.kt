package com.gitlab.minecraft_defense_force.asm.radar.sps49

import com.gitlab.minecraft_defense_force.asm.cable.CableConnectableInfo
import com.gitlab.minecraft_defense_force.asm.enums.RadarType
import com.gitlab.minecraft_defense_force.asm.radar.TileSurfaceRadarBase
import com.gitlab.minecraft_defense_force.asm.toolStruct.KotlinUtil
import com.gitlab.minecraft_defense_force.asm.vector.Vec3D
import com.gitlab.minecraft_defense_force.asm.vector.Vec3I
import cpw.mods.fml.relauncher.Side
import cpw.mods.fml.relauncher.SideOnly
import kotlin.jvm.internal.Intrinsics
import net.minecraft.entity.Entity
import net.minecraft.util.AxisAlignedBB
import net.minecraft.world.World

public class TileSPS49 : TileSurfaceRadarBase {
   public open val radarType: RadarType

   public open val info: CableConnectableInfo
      public open get() {
         return KotlinUtil.getInfo(BlockSPS49.INSTANCE, this)
      }


   @SideOnly(Side.CLIENT)
   public open fun getRenderBoundingBox(): AxisAlignedBB {
      val var10000: AxisAlignedBB = AxisAlignedBB.func_72330_a((double)this.field_145851_c - 3.15, (double)this.field_145848_d, (double)this.field_145849_e - 3.15, (double)this.field_145851_c + 4.15, (double)this.field_145848_d + 6.3, (double)this.field_145849_e + 4.15)
      return var10000
   }

   public override fun canSeeEntityAt(pos: Vec3D, entity: Entity): Boolean {
      if (!this.getRotateONOFF()) {
         return false
      } else {
         var maxlongOPS: Double = (26.06 + 4.12 * Math.sqrt(pos.y - (double)62))
            * 1000
            if (maxlongOPS > 30000) {
            maxlongOPS = 30000.0
         }

         val entlong: Int = (int)KotlinUtil.getVec(this).minus(pos).getNorm()
         label28@
         if (entlong < 20) {
            return false
         } else {
            return entlong <= maxlongOPS
               && this.field_145850_b.func_72933_a(KotlinUtil.getCenterPos(this).plus(Vec3D(0, 1.25, 0)).toVec3(), pos.toVec3())
                  == null
               }
      }
   }
}
