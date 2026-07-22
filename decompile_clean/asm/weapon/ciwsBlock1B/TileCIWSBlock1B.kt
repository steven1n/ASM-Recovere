package com.gitlab.minecraft_defense_force.asm.weapon.ciwsBlock1B

import com.gitlab.minecraft_defense_force.asm.TickEventManager
import com.gitlab.minecraft_defense_force.asm.cable.CableConnectableInfo
import com.gitlab.minecraft_defense_force.asm.cable.MasterPort
import com.gitlab.minecraft_defense_force.asm.cable.PortsContainer
import com.gitlab.minecraft_defense_force.asm.enums.LauncherType
import com.gitlab.minecraft_defense_force.asm.enums.PowerCategory
import com.gitlab.minecraft_defense_force.asm.machineI.uyk44.TileUYK44CIWS
import com.gitlab.minecraft_defense_force.asm.network.PacketHandlerASM
import com.gitlab.minecraft_defense_force.asm.network.other.PositionSoundMessage
import com.gitlab.minecraft_defense_force.asm.network.tileSync.GunMessage
import com.gitlab.minecraft_defense_force.asm.network.tileSync.PowerMessage
import com.gitlab.minecraft_defense_force.asm.network.tileSync.RPowerMessage
import com.gitlab.minecraft_defense_force.asm.network.tileSync.SyncAutoWeaponMessage
import com.gitlab.minecraft_defense_force.asm.particle.CustomParticle
import com.gitlab.minecraft_defense_force.asm.particle.ParticleType
import com.gitlab.minecraft_defense_force.asm.radar.EntityRadar
import com.gitlab.minecraft_defense_force.asm.toolStruct.AngleRange
import com.gitlab.minecraft_defense_force.asm.toolStruct.AngleRangeKt
import com.gitlab.minecraft_defense_force.asm.toolStruct.IPowerControlledByUser
import com.gitlab.minecraft_defense_force.asm.toolStruct.KotlinUtil
import com.gitlab.minecraft_defense_force.asm.toolStruct.Tool
import com.gitlab.minecraft_defense_force.asm.toolStruct.WeaponEntity
import com.gitlab.minecraft_defense_force.asm.toolStruct.WeaponEntityData
import com.gitlab.minecraft_defense_force.asm.vector.Vec3D
import com.gitlab.minecraft_defense_force.asm.weapon.ISimpleBulletWeapon
import com.gitlab.minecraft_defense_force.asm.weapon.TileAutoWeapon
import com.gitlab.minecraft_defense_force.asm.weapon.TileAutoWeapon.TargetLongPair
import com.gitlab.minecraft_defense_force.asm.weapon.ciwsBlock1B.bulletCIWS.EntityBulletCIWS
import com.gitlab.minecraft_defense_force.asm.weapon.ciwsBlock1B.bulletCIWS.ItemBulletCIWS
import cpw.mods.fml.relauncher.Side
import cpw.mods.fml.relauncher.SideOnly
import kotlin.jvm.internal.Intrinsics
import net.minecraft.item.ItemStack
import net.minecraft.nbt.NBTTagCompound
import net.minecraft.util.AxisAlignedBB
import net.minecraft.util.ChatComponentText
import net.minecraft.util.IChatComponent
import net.minecraft.world.World

public class TileCIWSBlock1B : TileAutoWeapon, IPowerControlledByUser, ISimpleBulletWeapon {
   public open val launcherType: LauncherType = LauncherType.CIWS

   public open var bulletStack: Int
      internal final set

   public final var gunAng: Double
      private set

   private final var launching: Int

   protected open var targetLongPair: TargetLongPair<WeaponEntity> = TileAutoWeapon.TargetLongPair(null, 0, 3, null)
      public open set(<set-?>) {
         this.targetLongPair = var1
      }


   public open var power: Boolean
      public open set(power) {
         this.power = power
         if (this.field_145850_b != null) {
            if (!this.field_145850_b.field_72995_K
               && !this.getRotateONOFF()) {
               this.setRotateONOFFSer(true)
            }
         }
      }


   public open val portContainer: PortsContainer
   public final val uykPort: MasterPort<TileCIWSBlock1B, TileUYK44CIWS>
   @JvmStatic
   private AngleRange yawRange = -TileCIWSBlock1B.Companion.yawMaxMin angleRangeTo TileCIWSBlock1B.Companion.yawMaxMin;
   @JvmStatic
   public TileCIWSBlock1B.Companion Companion = TileCIWSBlock1B.Companion(null);

   public open val gunHeight: Double
      public open get() {
         return 1.6
      }


   public override fun initEntity() {
      TickEventManager.INSTANCE.registerCableTickUpdate(this)
      this.setTangYaw(Tool.INSTANCE.getAngFromMeta_Math(this.func_145832_p()))
      this.setAngYaw(this.getTangYaw())
      TickEventManager.INSTANCE.setUpdate()
      if (this.field_145850_b.field_72995_K) {
         PacketHandlerASM.sendPacketServer(RPowerMessage(this))
      }

      super.func_145829_t()
   }

   public open val canPass180Degrees: Boolean
      public open get() {
         return false
      }


   public final val yawRange: AngleRange
      public final get() {
         return Companion.getYawRange(this.func_145832_p())
      }


   fun func_145843_s() {
      TickEventManager.INSTANCE.unRegisterCableTickUpdate(this)
      TickEventManager.INSTANCE.setUpdateAuto(this.field_145850_b.field_72995_K)
      super.func_145843_s()
   }

   override fun func_145845_h() {
      this.tryInitEntity()
      if (!this.field_145850_b.field_72995_K) {
         if (this.getPower()
            && this.getBulletStack() >= 3) {
            val var10001: EntityRadar = EntityRadar.INSTANCE
            val var10002: TileAutoWeapon = this
            val var10003: WeaponEntity = this.getTargetLongPair()
               .target as WeaponEntity
            val var10006: AngleRange = AngleRangeKt.angleRangeTo(-25.0, 85.0)
            val var10007: AngleRange = this.getYawRange()
            val var10008: Boolean = this.getUpdateCnt() >= 5
            val var10009: World = this.field_145850_b
            this.setTargetLongPair(var10001.autoWeaponRadar(var10002, var10003, 55.0, 27, var10006, var10007, var10008, KotlinUtil.getLoadedEntitiesList(var10009)))
            val bullet: Int
            this.setUpdateCnt((bullet = this.getUpdateCnt()) + 1)
            if (bullet >= 5) {
               this.setUpdateCnt(0)
            }
         } else {
            this.getTargetLongPair()
               .target = (Data)(null as WeaponEntityData)
            this.setTangYaw(Tool.INSTANCE.getAngFromMeta_Math(this.func_145832_p()))
            this.setTangPitch(0.0)
         }
      }

      super.func_145845_h()
      if (this.getTargetLongPair()
               .target
            != null
         && !this.field_145850_b.field_72995_K
         && this.getBulletStack() >= 3) {
         if (this.launching == 0) {
            PacketHandlerASM.sendPacketAround(PositionSoundMessage("aegissystemmod:ciws_start", this.field_145851_c, this.field_145848_d, this.field_145849_e), this.field_145850_b.field_73011_w.field_76574_g, (double)this.field_145851_c, (double)this.field_145848_d, (double)this.field_145849_e, 500.0)
         } else if (this.launching % 20 == 0) {
            PacketHandlerASM.sendPacketAround(PositionSoundMessage("aegissystemmod:ciws_launch", this.field_145851_c, this.field_145848_d, this.field_145849_e), this.field_145850_b.field_73011_w.field_76574_g, (double)this.field_145851_c, (double)this.field_145848_d, (double)this.field_145849_e, 500.0)
         }

         var var3: EntityBulletCIWS = EntityBulletCIWS(
            this.field_145850_b,
            this,
            this.getAngPitch(),
            this.getAngYaw(),
            55.0,
            this.getTargetLongPair()
               .Long
         )
         this.field_145850_b.func_72838_d(var3)
         var3.firstUpdate(3)
         var3 = EntityBulletCIWS(
            this.field_145850_b,
            this,
            this.getAngPitch(),
            this.getAngYaw(),
            55.0,
            this.getTargetLongPair()
               .Long
         )
         this.field_145850_b.func_72838_d(var3)
         var3.firstUpdate(2)
         var3 = EntityBulletCIWS(
            this.field_145850_b,
            this,
            this.getAngPitch(),
            this.getAngYaw(),
            55.0,
            this.getTargetLongPair()
               .Long
         )
         this.field_145850_b.func_72838_d(var3)
         var3.firstUpdate(1)
         this.setBulletStack(this.getBulletStack() - 3)
         this.sendToLoadingPlayers(PacketHandlerASM.INSTANCE, GunMessage(this))
         val var2: Int = this.launching++
      } else if (this.launching > 0) {
         PacketHandlerASM.sendPacketAround(PositionSoundMessage("aegissystemmod:ciws_stop", this.field_145851_c, this.field_145848_d, this.field_145849_e), this.field_145850_b.field_73011_w.field_76574_g, (double)this.field_145851_c, (double)this.field_145848_d, (double)this.field_145849_e, 500.0)
         this.launching = 0
      }
   }

   public override fun fire() {
      this.gunAng += 36.0
      if (this.gunAng >= 360) {
         this.gunAng = 0.0
      }

      if (this.field_145850_b.field_72995_K) {
         val xz: Double = Math.cos(Math.toRadians(this.getAngPitch()))
         val var8: Vec3D = Vec3D(
                  xz
                     * Math.cos(Math.toRadians(this.getAngYaw())),
                  Math.sin(Math.toRadians(this.getAngPitch())),
                  xz
                     * Math.sin(Math.toRadians(this.getAngYaw()))
               ).normalized().times(2.5)
         var vecH: Vec3D = Vec3D(var8.x, var8.y, var8.z).times(2.5)
         var i: Int = 1

         // $VF: Unable to resugar Kotlin loop from Java for loop
         val var6: Byte = 1
         while (true) {
            if (i >= var6) break
            var var10000: CustomParticle = CustomParticle.INSTANCE
            var var10001: World = this.field_145850_b
            var10000.spawnParticle(var10001, ParticleType.CPWEF, (double)this.field_145851_c + 0.5 + var8.x, (double)this.field_145848_d
                  + this.getGunHeight()
                  + var8.y, (double)this.field_145849_e + 0.5 + var8.z, vecH.x * 0.04, vecH.y * 0.04, vecH.z * 0.04, 0.0)
            var10000 = CustomParticle.INSTANCE
            var10001 = this.field_145850_b
            var10000.spawnParticle(var10001, ParticleType.CPS, (double)this.field_145851_c + 0.5 + var8.x, (double)this.field_145848_d
                  + this.getGunHeight()
                  + var8.y, (double)this.field_145849_e + 0.5 + var8.z, vecH.x * 0.07, vecH.y * 0.07, vecH.z * 0.07, 0.85)
            var10000 = CustomParticle.INSTANCE
            var10001 = this.field_145850_b
            var10000.spawnParticle(var10001, ParticleType.CPDSM, (double)this.field_145851_c + 0.5 + var8.x, (double)this.field_145848_d
                  + this.getGunHeight()
                  + var8.y, (double)this.field_145849_e + 0.5 + var8.z, vecH.x * 0.1, vecH.y * 0.1, vecH.z * 0.1, 0.0)
            var10000 = CustomParticle.INSTANCE
            var10001 = this.field_145850_b
            var10000.spawnParticle(var10001, ParticleType.CPS, (double)this.field_145851_c + 0.5 + var8.x, (double)this.field_145848_d
                  + this.getGunHeight()
                  + var8.y, (double)this.field_145849_e + 0.5 + var8.z, vecH.x * 0.12, vecH.y * 0.12, vecH.z * 0.12, 0.8)
            vecH = vecH.times(1.5)

            i--
         }

         vecH = vecH.times(0.5)
         i = 20

         // $VF: Unable to resugar Kotlin loop from Java for loop
         val var11: Byte = 1
         while (true) {
            if (i >= var11) break
            var var15: CustomParticle = CustomParticle.INSTANCE
            var var23: World = this.field_145850_b
            var15.spawnParticle(var23, ParticleType.CPAF, (double)this.field_145851_c + 0.5 + var8.x, (double)this.field_145848_d
                  + this.getGunHeight()
                  + var8.y, (double)this.field_145849_e + 0.5 + var8.z, vecH.x * 0.07, vecH.y * 0.07, vecH.z * 0.07, 0.0)
            var15 = CustomParticle.INSTANCE
            var23 = this.field_145850_b
            var15.spawnParticle(var23, ParticleType.CPDSM, (double)this.field_145851_c + 0.5 + var8.x, (double)this.field_145848_d
                  + this.getGunHeight()
                  + var8.y, (double)this.field_145849_e + 0.5 + var8.z, vecH.x * 0.07, vecH.y * 0.07, vecH.z * 0.07, 0.0)
            var15 = CustomParticle.INSTANCE
            var23 = this.field_145850_b
            var15.spawnParticle(var23, ParticleType.CPAF, (double)this.field_145851_c + 0.5 + var8.x, (double)this.field_145848_d
                  + this.getGunHeight()
                  + var8.y, (double)this.field_145849_e + 0.5 + var8.z, vecH.x * 0.08, vecH.y * 0.08, vecH.z * 0.08, 0.0)
            var15 = CustomParticle.INSTANCE
            var23 = this.field_145850_b
            var15.spawnParticle(var23, ParticleType.CPDSM, (double)this.field_145851_c + 0.5 + var8.x, (double)this.field_145848_d
                  + this.getGunHeight()
                  + var8.y, (double)this.field_145849_e + 0.5 + var8.z, vecH.x * 0.09, vecH.y * 0.09, vecH.z * 0.09, 0.0)
            var15 = CustomParticle.INSTANCE
            var23 = this.field_145850_b
            var15.spawnParticle(var23, ParticleType.CPAF, (double)this.field_145851_c + 0.5 + var8.x, (double)this.field_145848_d
                  + this.getGunHeight()
                  + var8.y, (double)this.field_145849_e + 0.5 + var8.z, vecH.x * 0.11, vecH.y * 0.11, vecH.z * 0.11, 0.0)
            vecH = vecH.times(1.2)

            i--
         }
      }
   }

   public open val powerCategory: PowerCategory
      public open get() {
         return PowerCategory.WeaponMissile
      }


   public override fun addBullet(`is`: ItemStack): Boolean {
      if (`is`.func_77973_b() is ItemBulletCIWS
         && this.getBulletStack() < 1550) {
         val nk: Int = 1550 - this.getBulletStack()
         if (`is`.field_77994_a * 50 < nk) {
            this.setBulletStack(this.getBulletStack() + `is`.field_77994_a * 50)
            `is`.field_77994_a = 0
         } else {
            `is`.func_77979_a(nk / 50 + (if (nk % 50 > 0) 1 else 0))
            this.setBulletStack(1550)
         }

         return true
      } else {
         return false
      }
   }

   @SideOnly(Side.CLIENT)
   public open fun getRenderBoundingBox(): AxisAlignedBB {
      val var10000: AxisAlignedBB = AxisAlignedBB.func_72330_a((double)this.field_145851_c - 1.5, (double)this.field_145848_d, (double)this.field_145849_e - 1.5, (double)this.field_145851_c + 2.5, (double)this.field_145848_d + 3.6, (double)this.field_145849_e + 2.5)
      return var10000
   }

   public override fun syncDataToClient() {
      PacketHandlerASM.sendPacketAll(SyncAutoWeaponMessage.Companion.invoke(this))
   }

   public open val info: CableConnectableInfo
      public open get() {
         return KotlinUtil.getInfo(BlockCIWSBlock1B.INSTANCE, this)
      }


   override fun func_145839_a(compound: NBTTagCompound) {
      super.func_145839_a(compound)
      this.setBulletStack(compound.func_74762_e("StackSize"))
      val p: Boolean = compound.func_74767_n("power")
      if (this.getPower() != p) {
         this.setPower(p)
         PacketHandlerASM.sendPacketAll(PowerMessage(this, p))
      }
   }

   override fun func_145841_b(compound: NBTTagCompound) {
      super.func_145841_b(compound)
      compound.func_74768_a("StackSize", this.getBulletStack())
      compound.func_74757_a("power", this.getPower())
   }

   override fun canChangePower(): Boolean {
      DefaultImpls.canChangePower(this)
   }

   override fun getPowerName(): java.lang.String {
      DefaultImpls.getPowerName(this)
   }

   public companion object {
      public final val yawMaxMin: Double
         public final get() {
            return 150.0
         }


      public final val yawRange: AngleRange

      public fun getYawRange(metadata: Int): AngleRange {
         return this.getYawRange().plus(Tool.INSTANCE.getAngFromMeta_Math(metadata))
      }

      public fun getSenderName(): IChatComponent {
         return ChatComponentText("CIWS") as IChatComponent
      }
   }
}
