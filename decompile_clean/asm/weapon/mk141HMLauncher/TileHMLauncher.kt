package com.gitlab.minecraft_defense_force.asm.weapon.mk141HMLauncher

import com.gitlab.minecraft_defense_force.asm.Logger
import com.gitlab.minecraft_defense_force.asm.TickEventManager
import com.gitlab.minecraft_defense_force.asm.cable.CableConnectableInfo
import com.gitlab.minecraft_defense_force.asm.cable.ICableUpdateTile
import com.gitlab.minecraft_defense_force.asm.cable.MasterPort
import com.gitlab.minecraft_defense_force.asm.cable.PortsContainer
import com.gitlab.minecraft_defense_force.asm.cable.SignalKind
import com.gitlab.minecraft_defense_force.asm.enums.LaunchableMissileType
import com.gitlab.minecraft_defense_force.asm.enums.LauncherType
import com.gitlab.minecraft_defense_force.asm.enums.MissileType
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.TileUYK43_CD
import com.gitlab.minecraft_defense_force.asm.machineI.uyk44.TileUYK44HarpoonMissile
import com.gitlab.minecraft_defense_force.asm.missile.entity.EntityMissile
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

public class TileHMLauncher : TileLauncherNormal(6), ICableUpdateTile, IInventory {
   public open val launcherType: LauncherType = LauncherType.Mk141
   private final var launcherTimer: Int
   public open val portContainer: PortsContainer = PortsContainer()
   public final val uykPort: MasterPort<TileHMLauncher, TileUYK44HarpoonMissile> =
      MasterPort(this, TileUYK44HarpoonMissile::class.java, SignalKind.White, TileHMLauncher$uykPort$1.INSTANCE /* FIXME: 匿名类名被混淆成数字，需人工确认实际类型 */)
      @JvmStatic
   private java.lang.String customName = "Harpoon Missile Launcher";
   @JvmStatic
   public TileHMLauncher.Companion Companion = TileHMLauncher.Companion(null);

   public open val info: CableConnectableInfo
      public open get() {
         return KotlinUtil.getInfo(BlockHMLauncher.INSTANCE, this)
      }


   public override fun initEntity() {
      TickEventManager.INSTANCE.registerCableTickUpdate(this)
      TickEventManager.INSTANCE.setUpdate()
      super.func_145829_t()
   }

   fun func_145843_s() {
      TickEventManager.INSTANCE.unRegisterCableTickUpdate(this)
      super.func_145843_s()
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
               || Intrinsics.areEqual(type, MissileType.TcTM)
         )
         && false
      }

   public override fun mqiLaunchSer(
      uyk43Cd: TileUYK43_CD,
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
      val var10000: Vec3D = this.getCellPosWorld(cell)
      if (var10000 == null) {
         Intrinsics.throwNpe()
      }

      val launchX: Double = var10000.x
      val launchY: Double = var10000.y
      val launchZ: Double = var10000.z
      val k: EntityMissile = null as EntityMissile
      this.field_145850_b.func_72838_d(null as EntityMissile)
      this.getItemStack()[cell] = Tool.INSTANCE.getMSItemStack(MissileType.Companion.getCanister(type))
      Logger.info(StringBuilder().append("(ser)Launched Missile From: ").append(Vec3.func_72443_a(launchX, launchY, launchZ)).append("to Target: Tr.").append(target.getTrNo()).toString())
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
      this.field_145850_b.func_147438_o(this.field_145851_c, this.field_145848_d, this.field_145849_e) === this as TileHMLauncher
         && p_70300_1_.func_70092_e((double)this.field_145851_c + 0.5, (double)this.field_145848_d + 0.5, (double)this.field_145849_e + 0.5)
            <= 64.0
         }

   fun func_70295_k_() {
   }

   fun func_70305_f() {
   }

   protected override fun getCellPosWithAng(cell: Int): Vec3D? {
      return null
   }

   protected override fun getCellPosWorld(cell: Int): Vec3D? {
      return null
   }

   override fun doSomethingPhase() {
      DefaultImpls.doSomethingPhase(this)
   }

   public companion object
}
