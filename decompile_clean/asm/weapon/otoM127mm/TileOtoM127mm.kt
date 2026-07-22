package com.gitlab.minecraft_defense_force.asm.weapon.otoM127mm

import com.gitlab.minecraft_defense_force.asm.cable.CableConnectableInfo
import com.gitlab.minecraft_defense_force.asm.enums.LauncherType
import com.gitlab.minecraft_defense_force.asm.matrix.Mat3x3D
import com.gitlab.minecraft_defense_force.asm.network.PacketHandlerASM
import com.gitlab.minecraft_defense_force.asm.network.tileSync.SyncAutoWeaponMessage
import com.gitlab.minecraft_defense_force.asm.particle.CustomParticle
import com.gitlab.minecraft_defense_force.asm.particle.ParticleType
import com.gitlab.minecraft_defense_force.asm.toolStruct.AngleRange
import com.gitlab.minecraft_defense_force.asm.toolStruct.KotlinUtil
import com.gitlab.minecraft_defense_force.asm.vector.Vec3D
import com.gitlab.minecraft_defense_force.asm.weapon.ISimpleBulletWeapon
import com.gitlab.minecraft_defense_force.asm.weapon.TileNavalGun
import com.gitlab.minecraft_defense_force.asm.weapon.WeaponType
import com.gitlab.minecraft_defense_force.asm.weapon.TileNavalGun.FCSType
import com.gitlab.minecraft_defense_force.asm.weapon.base.EntityWeaponBase
import com.gitlab.minecraft_defense_force.asm.weapon.otoM127mm.bullet127.EntityBullet127mm
import com.gitlab.minecraft_defense_force.asm.weapon.otoM127mm.bullet127.ItemBullet127mm
import com.gitlab.minecraft_defense_force.asm.weapon.otoM127mm.cartridge127.EntityCartridge127mm
import cpw.mods.fml.relauncher.Side
import cpw.mods.fml.relauncher.SideOnly
import kotlin.jvm.internal.Intrinsics
import net.minecraft.item.Item
import net.minecraft.item.ItemStack
import net.minecraft.nbt.NBTTagCompound
import net.minecraft.util.AxisAlignedBB
import net.minecraft.util.ChatComponentText
import net.minecraft.util.IChatComponent
import net.minecraft.world.World

public class TileOtoM127mm : TileNavalGun, ISimpleBulletWeapon {
   public open val launcherType: LauncherType = LauncherType.Oto127mm

   public open var bulletStack: Int
      internal final set

   public open val bulletSpeed: Double = 52.58
   public open val maxTime: Int = 760
   public open val maxStackSize: Int = 66
   public open val gunHeight: Double = 2.82
   public open val yawRange: AngleRange = -this.yawMaxMin angleRangeTo this.yawMaxMin
   public open val pitchRange: AngleRange = -15.0 angleRangeTo 83.0
   public open val thisWeaponType: WeaponType = WeaponType.Oto127mm
   public open val defaultCoolingTime: Int = 26

   public override fun makeBulletEntity(limit: Int): EntityWeaponBase {
      val var10002: World = this.field_145850_b
      return EntityBullet127mm(
         var10002,
         this,
         this.getAngPitch(),
         this.getAngYaw(),
         this.getBulletSpeed(),
         limit
      )
   }

   public override fun makeCartridge(): EntityWeaponBase {
      val var10002: World = this.field_145850_b
      return EntityCartridge127mm(var10002, this, this.getAngYaw(), 0.5)
   }

   public override fun canChargeType(item: Item): Boolean {
      return item is ItemBullet127mm
   }

   public override fun getSenderName(): IChatComponent {
      return ChatComponentText("Oto127mmGun") as IChatComponent
   }

   public open val info: CableConnectableInfo
      public open get() {
         return KotlinUtil.getInfo(BlockOtoM127mm.INSTANCE, this)
      }


   public open val yawMaxMin: Double
      public open get() {
         return 165.0
      }


   public open val fcsType: FCSType
      public open get() {
         return TileNavalGun.FCSType.TileFCS2
      }


   override fun func_145845_h() {
      super.func_145845_h()
   }

   public override fun canLaunching(): Boolean {
      return this.getFireTime() == 0
         && this.getBulletStack() > 0
      }

   public override fun addBullet(`is`: ItemStack): Boolean {
      val var10001: Item = `is`.func_77973_b()
      if (this.canChargeType(var10001)
         && this.getBulletStack()
            < this.getMaxStackSize()) {
         val nk: Int = this.getMaxStackSize()
            - this.getBulletStack()
            if (`is`.field_77994_a < nk) {
            this.setBulletStack(this.getBulletStack() + `is`.field_77994_a)
            `is`.field_77994_a = 0
         } else {
            `is`.func_77979_a(nk)
            this.setBulletStack(this.getMaxStackSize())
         }

         if (!this.field_145850_b.field_72995_K) {
            this.syncDataToClient()
         }

         return true
      } else {
         return false
      }
   }

   public override fun spawnCoolingWaterParticle() {
      val vec: Vec3D = Mat3x3D.Companion.rotateMatrix(-Math.toRadians(this.getAngYaw()), 0.0, 1.0, 0.0).times(Mat3x3D.Companion.rotateMatrix(Math.toRadians(this.getAngPitch()), 0.0, 0.0, 1.0)).times(Vec3D(5.6 - this.getGunLong(), 0.0, 0.0))
      var var10000: CustomParticle = CustomParticle.INSTANCE
      var var10001: World = this.func_145831_w()
      var10000.spawnParticle(var10001, ParticleType.CPSW, (double)this.field_145851_c + 0.5 + vec.x, (double)this.field_145848_d + this.getGunHeight() + vec.y, (double)this.field_145849_e + 0.5 + vec.z, 0.0, -0.2, 0.0, 0.0)
      var10000 = CustomParticle.INSTANCE
      var10001 = this.func_145831_w()
      var10000.spawnParticle(var10001, ParticleType.CPSW, (double)this.field_145851_c + 0.5 + vec.x, (double)this.field_145848_d + this.getGunHeight() + vec.y, (double)this.field_145849_e + 0.5 + vec.z, 0.0, -0.25, 0.0, 0.0)
   }

   public override fun fire() {
      this.setBulletStack(this.getBulletStack() + -1)
      this.setGunLong(0.6)
      this.setFireTime(this.getDefaultCoolingTime())
      this.setReloading(true)
      if (this.field_145850_b.field_72995_K) {
         val vec: Vec3D = Mat3x3D.Companion.rotateMatrix(-Math.toRadians(this.getAngYaw()), 0.0, 1.0, 0.0).times(Mat3x3D.Companion.rotateMatrix(Math.toRadians(this.getAngPitch()), 0.0, 0.0, 1.0)).times(Vec3D(5.6 - this.getGunLong(), 0.0, 0.0))
         var vecH: Vec3D = Vec3D(vec.x, vec.y, vec.z).times(2)
         var i: Int = 10

         // $VF: Unable to resugar Kotlin loop from Java for loop
         val var4: Byte = 1
         while (true) {
            if (i >= var4) break
            var var10000: CustomParticle = CustomParticle.INSTANCE
            var var10001: World = this.field_145850_b
            var10000.spawnParticle(var10001, ParticleType.CPWEF, (double)this.field_145851_c + 0.5 + vec.x, (double)this.field_145848_d + this.getGunHeight() + vec.y, (double)this.field_145849_e + 0.5 + vec.z, vecH.x * 0.04, vecH.y * 0.04, vecH.z * 0.04, 0.0)
            var10000 = CustomParticle.INSTANCE
            var10001 = this.field_145850_b
            var10000.spawnParticle(var10001, ParticleType.CPWE, (double)this.field_145851_c + 0.5 + vec.x, (double)this.field_145848_d + this.getGunHeight() + vec.y, (double)this.field_145849_e + 0.5 + vec.z, vecH.x * 0.05, vecH.y * 0.05, vecH.z * 0.05, 0.85)
            var10000 = CustomParticle.INSTANCE
            var10001 = this.field_145850_b
            var10000.spawnParticle(var10001, ParticleType.CPWEF, (double)this.field_145851_c + 0.5 + vec.x, (double)this.field_145848_d + this.getGunHeight() + vec.y, (double)this.field_145849_e + 0.5 + vec.z, vecH.x * 0.06, vecH.y * 0.06, vecH.z * 0.06, 0.0)
            var10000 = CustomParticle.INSTANCE
            var10001 = this.field_145850_b
            var10000.spawnParticle(var10001, ParticleType.CPWE, (double)this.field_145851_c + 0.5 + vec.x, (double)this.field_145848_d + this.getGunHeight() + vec.y, (double)this.field_145849_e + 0.5 + vec.z, vecH.x * 0.07, vecH.y * 0.07, vecH.z * 0.07, 0.8)
            var10000 = CustomParticle.INSTANCE
            var10001 = this.field_145850_b
            var10000.spawnParticle(var10001, ParticleType.CPWEF, (double)this.field_145851_c + 0.5 + vec.x, (double)this.field_145848_d + this.getGunHeight() + vec.y, (double)this.field_145849_e + 0.5 + vec.z, vecH.x * 0.08, vecH.y * 0.08, vecH.z * 0.08, 0.0)
            var10000 = CustomParticle.INSTANCE
            var10001 = this.field_145850_b
            var10000.spawnParticle(var10001, ParticleType.CPWE, (double)this.field_145851_c + 0.5 + vec.x, (double)this.field_145848_d + this.getGunHeight() + vec.y, (double)this.field_145849_e + 0.5 + vec.z, vecH.x * 0.09, vecH.y * 0.09, vecH.z * 0.09, 0.75)
            var10000 = CustomParticle.INSTANCE
            var10001 = this.field_145850_b
            var10000.spawnParticle(var10001, ParticleType.CPWE, (double)this.field_145851_c + 0.5 + vec.x, (double)this.field_145848_d + this.getGunHeight() + vec.y, (double)this.field_145849_e + 0.5 + vec.z, vecH.x * 0.1, vecH.y * 0.1, vecH.z * 0.1, 0.0)
            this.field_145850_b.func_72869_a("explode", (double)this.field_145851_c + 0.5 + vec.x, (double)this.field_145848_d + this.getGunHeight() + vec.y, (double)this.field_145849_e + 0.5 + vec.z, vecH.x * 0.08, vecH.y * 0.08, vecH.z * 0.08)
            this.field_145850_b.func_72869_a("explode", (double)this.field_145851_c + 0.5 + vec.x, (double)this.field_145848_d + this.getGunHeight() + vec.y, (double)this.field_145849_e + 0.5 + vec.z, vecH.x * 0.08, vecH.y * 0.08, vecH.z * 0.08)
            this.field_145850_b.func_72869_a("explode", (double)this.field_145851_c + 0.5 + vec.x, (double)this.field_145848_d + this.getGunHeight() + vec.y, (double)this.field_145849_e + 0.5 + vec.z, vecH.x * 0.09, vecH.y * 0.09, vecH.z * 0.09)
            this.field_145850_b.func_72869_a("explode", (double)this.field_145851_c + 0.5 + vec.x, (double)this.field_145848_d + this.getGunHeight() + vec.y, (double)this.field_145849_e + 0.5 + vec.z, vecH.x * 0.1, vecH.y * 0.1, vecH.z * 0.1)
            vecH = vecH.times(0.9)

            i--
         }
      }
   }

   @SideOnly(Side.CLIENT)
   public override fun getRenderBoundingBox(): AxisAlignedBB {
      val var10000: AxisAlignedBB = AxisAlignedBB.func_72330_a((double)(this.field_145851_c - 4), (double)this.field_145848_d, (double)(this.field_145849_e - 4), (double)(this.field_145851_c + 5), (double)(this.field_145848_d + 7), (double)(this.field_145849_e + 5))
      return var10000
   }

   public override fun syncDataToClient() {
      PacketHandlerASM.sendPacketAll(SyncAutoWeaponMessage.Companion.invoke(this))
   }

   override fun func_145839_a(compound: NBTTagCompound) {
      super.func_145839_a(compound)
      this.setBulletStack(compound.func_74762_e("StackSize"))
   }

   override fun func_145841_b(compound: NBTTagCompound) {
      super.func_145841_b(compound)
      compound.func_74768_a("StackSize", this.getBulletStack())
   }
}
