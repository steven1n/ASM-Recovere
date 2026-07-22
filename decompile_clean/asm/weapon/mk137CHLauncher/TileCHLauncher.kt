package com.gitlab.minecraft_defense_force.asm.weapon.mk137CHLauncher

import com.gitlab.minecraft_defense_force.asm.Logger
import com.gitlab.minecraft_defense_force.asm.TickEventManager
import com.gitlab.minecraft_defense_force.asm.cable.CableConnectableInfo
import com.gitlab.minecraft_defense_force.asm.cable.ICableConnectableTile
import com.gitlab.minecraft_defense_force.asm.enums.LaunchableMissileType
import com.gitlab.minecraft_defense_force.asm.enums.LauncherType
import com.gitlab.minecraft_defense_force.asm.enums.MissileType
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.TileUYK43_CD
import com.gitlab.minecraft_defense_force.asm.missile.entity.EntityMissile
import com.gitlab.minecraft_defense_force.asm.missile.entity.EntityMissileBase
import com.gitlab.minecraft_defense_force.asm.missile.entity.EntitySRBOC
import com.gitlab.minecraft_defense_force.asm.missile.item.MissileItem
import com.gitlab.minecraft_defense_force.asm.radarEntity.server.ServerRadarEntityData
import com.gitlab.minecraft_defense_force.asm.toolStruct.KotlinUtil
import com.gitlab.minecraft_defense_force.asm.toolStruct.MissileId
import com.gitlab.minecraft_defense_force.asm.toolStruct.MissileLaunchingItem
import com.gitlab.minecraft_defense_force.asm.toolStruct.Tool
import com.gitlab.minecraft_defense_force.asm.vector.Vec3D
import com.gitlab.minecraft_defense_force.asm.weapon.base.TileLauncherNormal
import cpw.mods.fml.relauncher.Side
import cpw.mods.fml.relauncher.SideOnly
import kotlin.jvm.internal.Intrinsics
import net.minecraft.entity.player.EntityPlayer
import net.minecraft.inventory.IInventory
import net.minecraft.item.ItemStack
import net.minecraft.util.AxisAlignedBB
import net.minecraft.util.Vec3
import net.minecraft.world.World

public class TileCHLauncher : TileLauncherNormal(6), ICableConnectableTile, IInventory {
   public open val launcherType: LauncherType = LauncherType.Mk137
   private final var launcherTimer: Int
   @JvmStatic
   private java.lang.String customName = "Harpoon Missile Launcher";
   @JvmStatic
   public TileCHLauncher.Companion Companion = TileCHLauncher.Companion(null);

   public override fun getCellPosWithAng(cell: Int): Vec3D {
      when (this.func_145832_p() and 3) {
         0 -> {
            when (cell) {
               1 -> return Vec3D(0.42, 0.9, 0.4)
               2 -> return Vec3D(0.67, 0.9, 0.53)
               3 -> return Vec3D(0.19, 0.9, 0.63)
               4 -> return Vec3D(0.47, 0.9, 0.73)
               5 -> return Vec3D(-0.09, 0.9, 0.9)
               6 -> return Vec3D(0.22, 0.9, 0.97)
               else -> throw NotImplementedError("") as java.lang.Throwable
            }
         }
         1 -> {
            when (cell) {
               1 -> return Vec3D(0.62, 0.9, 0.44)
               2 -> return Vec3D(0.51, 0.9, 0.71)
               3 -> return Vec3D(0.21, 0.9, 0.37)
               4 -> return Vec3D(0.37, 0.9, 0.64)
               5 -> return Vec3D(0.13, 0.9, -0.05)
               6 -> return Vec3D(0.05, 0.9, 0.25)
               else -> throw NotImplementedError("") as java.lang.Throwable
            }
         }
         2 -> {
            when (cell) {
               1 -> return Vec3D(0.61, 0.9, 0.59)
               2 -> return Vec3D(0.34, 0.9, 0.48)
               3 -> return Vec3D(0.38, 0.9, 0.2)
               4 -> return Vec3D(0.31, 0.9, 0.51)
               5 -> return Vec3D(1.09, 0.9, 0.1)
               6 -> return Vec3D(0.75, 0.9, 0.06)
               else -> throw NotImplementedError("") as java.lang.Throwable
            }
         }
         3 -> {
            when (cell) {
               1 -> return Vec3D(0.39, 0.9, 0.59)
               2 -> return Vec3D(0.52, 0.9, 0.34)
               3 -> return Vec3D(0.62, 0.9, 0.82)
               4 -> return Vec3D(0.73, 0.9, 0.54)
               5 -> return Vec3D(0.9, 0.9, 1.09)
               6 -> return Vec3D(0.95, 0.9, 0.76)
               else -> throw NotImplementedError("") as java.lang.Throwable
            }
         }
         else -> throw NotImplementedError("") as java.lang.Throwable
      }
   }

   public open val info: CableConnectableInfo
      public open get() {
         return KotlinUtil.getInfo(BlockCHLauncher.INSTANCE, this)
      }


   protected override fun getCellPosWorld(cell: Int): Vec3D? {
      return this.getCellPosWithAng(cell).plus(Vec3D((double)this.field_145851_c, (double)this.field_145848_d, (double)this.field_145849_e))
   }

   public override fun getCellItem(cell: Int): ItemStack? {
      return this.getItemStack()[cell - 1]
   }

   public override fun initEntity() {
      TickEventManager.INSTANCE.setUpdate()
      super.func_145829_t()
   }

   override fun func_145845_h() {
      super.func_145845_h()
      if (this.launcherTimer > 0) {
         val var1: Int = this.launcherTimer
         this.launcherTimer += -1
      }
   }

   public override fun canLaunchTime(): Boolean {
      return this.launcherTimer <= 0
   }

   public override fun canLaunch(type: MissileType): Boolean {
      return (
            this.launcherTimer > 0
               || Intrinsics.areEqual(type, MissileType.SRBOC)
         )
         && false
      }

   public override fun mqiLaunchSer(
      tileuyk43Cd: TileUYK43_CD,
      launchingItem: MissileLaunchingItem,
      missileID: MissileId,
      term: Vec3D,
      cell: Int,
      type: LaunchableMissileType?
   ): EntityMissile? {
      return null
   }

   public override fun mqiLaunchSer(
      uyk43Cd: TileUYK43_CD,
      launchingItem: MissileLaunchingItem,
      missileID: MissileId,
      target: ServerRadarEntityData,
      cell: Int,
      type: LaunchableMissileType?
   ): EntityMissile? {
      return null
   }

   public fun mqiLaunchSer(uyk43Cd: TileUYK43_CD, missileID: MissileId, Cell: Int): EntityMissileBase {
      val var10000: Vec3D = this.getCellPosWorld(Cell)
      if (var10000 == null) {
         Intrinsics.throwNpe()
      }

      val launchX: Double = var10000.x
      val launchY: Double = var10000.y
      val launchZ: Double = var10000.z
      val k: EntitySRBOC = EntitySRBOC(
         uyk43Cd,
         this,
         Cell,
         var10000.x,
         var10000.y,
         var10000.z,
         TileCHLauncher.Companion.access$getLaunchPitch(Companion, Cell),
         Tool.INSTANCE.getAngFromMeta_Math(this.func_145832_p())
            + 45,
         missileID,
         null
      )
      this.field_145850_b.func_72838_d(k)
      this.getItemStack()[Cell - 1] = Tool.INSTANCE.getMSItemStack(MissileType.Companion.getCanister(MissileType.SRBOC))
      Logger.info(StringBuilder().append("(ser)Launched Missile From: ").append(Vec3.func_72443_a(launchX, launchY, launchZ)).toString())
      return k
   }

   public override fun launch() {
      this.launcherTimer = 10
   }

   @SideOnly(Side.CLIENT)
   public open fun getRenderBoundingBox(): AxisAlignedBB {
      val var10000: AxisAlignedBB = AxisAlignedBB.func_72330_a((double)this.field_145851_c - 2.2, (double)this.field_145848_d, (double)this.field_145849_e - 2.2, (double)this.field_145851_c + 3.2, (double)this.field_145848_d + 4.7, (double)this.field_145849_e + 3.2)
      return var10000
   }

   protected override fun update() {
      this.func_70296_d()
      this.field_145850_b.func_147471_g(this.field_145851_c, this.field_145848_d, this.field_145849_e)
   }

   fun func_94041_b(id: Int, `is`: ItemStack): Boolean {
      id >= this.getItemStack().length
         || `is`.func_77973_b() is MissileItem
      }

   fun func_70302_i_(): Int {
      this.getItemStack().length
   }

   fun func_70301_a(p_70301_1_: Int): ItemStack? {
      this.getItemStack()[p_70301_1_]
   }

   fun func_70304_b(p_70304_1_: Int): ItemStack? {
      if (this.getItemStack()[p_70304_1_]
         != null) {
         val itemstack: ItemStack = this.getItemStack()[p_70304_1_]
         this.getItemStack()[p_70304_1_] = null as ItemStack
         itemstack
      } else {
         null
      }
   }

   fun func_70299_a(p_70299_1_: Int, p_70299_2_: ItemStack?) {
      this.getItemStack()[p_70299_1_] = p_70299_2_
      if (p_70299_2_ != null
         && p_70299_2_.field_77994_a > this.func_70297_j_()) {
         p_70299_2_.field_77994_a = this.func_70297_j_()
      }
   }

   fun func_145825_b(): java.lang.String {
      "Harpoon Missile Launcher"
   }

   fun func_145818_k_(): Boolean {
      true
   }

   fun func_70297_j_(): Int {
      1
   }

   fun func_70300_a(p_70300_1_: EntityPlayer): Boolean {
      this.field_145850_b.func_147438_o(this.field_145851_c, this.field_145848_d, this.field_145849_e) === this as TileCHLauncher
         && p_70300_1_.func_70092_e((double)this.field_145851_c + 0.5, (double)this.field_145848_d + 0.5, (double)this.field_145849_e + 0.5)
            <= 64.0
         }

   fun func_70295_k_() {
   }

   fun func_70305_f() {
   }

   public companion object {
      private fun getLaunchPitch(cell: Int): Double {
         when (cell) {
            1 -> return 66.0
            2 -> return 74.0
            3 -> return 64.0
            4 -> return 74.0
            5 -> return 62.0
            6 -> return 71.0
            else -> return 45.0
         }
      }
   }
}
