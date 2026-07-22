package com.gitlab.minecraft_defense_force.asm.weapon.base

import com.gitlab.minecraft_defense_force.asm.cable.ICableConnectableTile
import com.gitlab.minecraft_defense_force.asm.enums.LaunchableMissileType
import com.gitlab.minecraft_defense_force.asm.enums.LauncherType
import com.gitlab.minecraft_defense_force.asm.enums.MissileType
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.TileUYK43_CD
import com.gitlab.minecraft_defense_force.asm.missile.entity.EntityMissile
import com.gitlab.minecraft_defense_force.asm.radarEntity.server.ServerRadarEntityData
import com.gitlab.minecraft_defense_force.asm.toolStruct.CustomTileEntity
import com.gitlab.minecraft_defense_force.asm.toolStruct.MissileId
import com.gitlab.minecraft_defense_force.asm.toolStruct.MissileLaunchingItem
import com.gitlab.minecraft_defense_force.asm.vector.Vec3D
import com.gitlab.minecraft_defense_force.asm.vector.Vec3I
import com.gitlab.minecraft_defense_force.asm.weapon.vls.CellMissileStatus
import kotlin.jvm.functions.Function0
import kotlin.jvm.internal.Intrinsics
import net.minecraft.inventory.IInventory
import net.minecraft.util.EnumFacing

public abstract class TileLauncherBase : CustomTileEntity, ICableConnectableTile, IInventory {
   public final val coord: Vec3I by LazyKt.lazy({
      return Vec3I(TileLauncherBase.this.field_145851_c, TileLauncherBase.this.field_145848_d, TileLauncherBase.this.field_145849_e)
   } as Function0)
      public final get() {
         return this.coord$delegate.getValue() as Vec3I
      }


   public abstract val launcherType: LauncherType

   public abstract fun setCellMissileStatus(cell: Int, status: CellMissileStatus) {
   }

   public abstract fun setCellItem(cell: Int, type: MissileType?) {
   }

   public abstract fun canLaunch(type: MissileType): Boolean {
   }

   public abstract fun canLaunchTime(): Boolean {
   }

   public abstract fun launch() {
   }

   public abstract fun mqiLaunchSer(
      uyk43Cd: TileUYK43_CD,
      launchingItem: MissileLaunchingItem,
      missileID: MissileId,
      term: Vec3D,
      cell: Int,
      type: LaunchableMissileType?
   ): EntityMissile? {
   }

   public abstract fun mqiLaunchSer(
      uyk43Cd: TileUYK43_CD,
      launchingItem: MissileLaunchingItem,
      missileID: MissileId,
      target: ServerRadarEntityData,
      cell: Int,
      type: LaunchableMissileType?
   ): EntityMissile? {
   }

   protected abstract fun update() {
   }

   override fun getCableExtendedLong(side: EnumFacing): Double {
      DefaultImpls.getCableExtendedLong(this, side)
   }
}
