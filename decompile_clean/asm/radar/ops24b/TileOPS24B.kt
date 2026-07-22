package com.gitlab.minecraft_defense_force.asm.radar.ops24b

import com.gitlab.minecraft_defense_force.asm.cable.CableConnectableInfo
import com.gitlab.minecraft_defense_force.asm.cable.ICableConnectableTile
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

public class TileOPS24B : TileSurfaceRadarBase, ICableConnectableTile {
   public open val radarType: RadarType

   public open val info: CableConnectableInfo
      public open get() {
         return KotlinUtil.getInfo(BlockOPS24B.INSTANCE, this)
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

   @SideOnly(Side.CLIENT)
   public open fun getRenderBoundingBox(): AxisAlignedBB {
      val var10000: AxisAlignedBB = AxisAlignedBB.func_72330_a((double)(this.field_145851_c - 1), (double)this.field_145848_d, (double)(this.field_145849_e - 1), (double)(this.field_145851_c + 2), (double)(this.field_145848_d + 3), (double)(this.field_145849_e + 2))
      return var10000
   }
}
