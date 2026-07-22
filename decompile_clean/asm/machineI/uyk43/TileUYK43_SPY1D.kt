package com.gitlab.minecraft_defense_force.asm.machineI.uyk43

import com.gitlab.minecraft_defense_force.asm.TickEventManager
import com.gitlab.minecraft_defense_force.asm.cable.CableConnectableInfo
import com.gitlab.minecraft_defense_force.asm.cable.ConnectionKt
import com.gitlab.minecraft_defense_force.asm.cable.ICableUpdateTile
import com.gitlab.minecraft_defense_force.asm.cable.PortsContainer
import com.gitlab.minecraft_defense_force.asm.cable.SignalKind
import com.gitlab.minecraft_defense_force.asm.cable.SlavePort
import com.gitlab.minecraft_defense_force.asm.enums.PowerCategory
import com.gitlab.minecraft_defense_force.asm.network.PacketHandlerASM
import com.gitlab.minecraft_defense_force.asm.network.tileSync.PowerMessage
import com.gitlab.minecraft_defense_force.asm.network.tileSync.RPowerMessage
import com.gitlab.minecraft_defense_force.asm.radar.IRadarAntenna
import com.gitlab.minecraft_defense_force.asm.radar.TileSPY1D
import com.gitlab.minecraft_defense_force.asm.toolStruct.CMath
import com.gitlab.minecraft_defense_force.asm.toolStruct.IPowerControlledByUser
import com.gitlab.minecraft_defense_force.asm.toolStruct.IPowerGrayOut
import com.gitlab.minecraft_defense_force.asm.toolStruct.KotlinUtil
import com.gitlab.minecraft_defense_force.asm.vector.Vec3D
import com.gitlab.minecraft_defense_force.asm.vector.Vec3I
import java.util.ArrayList
import java.util.BitSet
import kotlin.jvm.internal.Intrinsics
import net.minecraft.entity.Entity
import net.minecraft.nbt.NBTTagCompound
import net.minecraft.util.MathHelper
import net.minecraft.util.MovingObjectPosition
import net.minecraft.util.MovingObjectPosition.MovingObjectType
import net.minecraft.world.World

public class TileUYK43_SPY1D : TileUYK43(UYK43Type.SPY1), IPowerControlledByUser, IPowerGrayOut, ICableUpdateTile, IRadarAntenna {
   private final var checkWCS: Int

   public final var tileUYK43CD: TileUYK43_CD?
      private set

   public open val info: CableConnectableInfo = CableConnectableInfo(SetsKt.setOf(SignalKind.Gray, SignalKind.White))
   public open val portContainer: PortsContainer = PortsContainer()
   public final val cdPort: SlavePort<TileUYK43_CD, TileUYK43_SPY1D> = ConnectionKt.SlavePort(this)
   private final val spy1dPort0: SlavePort<TileSPY1D, TileUYK43_SPY1D> = ConnectionKt.SlavePort(this)
   private final val spy1dPort1: SlavePort<TileSPY1D, TileUYK43_SPY1D> = ConnectionKt.SlavePort(this)
   private final val spy1dPort2: SlavePort<TileSPY1D, TileUYK43_SPY1D> = ConnectionKt.SlavePort(this)
   private final val spy1dPort3: SlavePort<TileSPY1D, TileUYK43_SPY1D> = ConnectionKt.SlavePort(this)
   public final val spy1dPorts: Sequence<SlavePort<TileSPY1D, TileUYK43_SPY1D>> =
      SequencesKt.sequenceOf(this.spy1dPort0, this.spy1dPort1, this.spy1dPort2, this.spy1dPort3)

   public open var power: Boolean
      public open set(power) {
         if (this.field_145850_b != null && !this.field_145850_b.field_72995_K && this.power != power) {
            this.sendToLoadingPlayers(PacketHandlerASM.INSTANCE, PowerMessage(this, this.getPower()))
         }

         this.power = power
         val var3: java.util.Iterator = this.getListSPY1D().iterator()

         while (var3.hasNext()) {
            var3.next() as TileSPY1D.setPower(power)
         }
      }


   @JvmStatic
   private double[] SPY_ANGLE = doubleArrayOf(
      (-Math.PI / 2) - CMath.PI_4,
      -CMath.PI_4,
      (Math.PI * 3.0 / 2.0) - CMath.PI_4,
      Math.PI - CMath.PI_4,
      (Math.PI / 2) - CMath.PI_4,
      -CMath.PI_4
   );
   @JvmStatic
   public TileUYK43_SPY1D.Companion Companion = TileUYK43_SPY1D.Companion(null);

   private final val isRemote: Boolean
      private final get() {
         return this.field_145850_b.field_72995_K
      }


   public final val listSPY1D: List<TileSPY1D>
      public final get() {
         return SequencesKt.toList(SequencesKt.mapNotNull(this.spy1dPorts, { it ->
                  it.getOtherPeer() as TileSPY1D
               }))
      }


   public final val spy1DAng: BitSet
      public final get() {
         return KotlinUtil.bitSetFromIndices(SequencesKt.mapNotNull(this.spy1dPorts, { it ->
                  val var10000: TileSPY1D = it.getOtherPeer() as TileSPY1D
                  if (var10000 != null)
                     Integer.valueOf(var10000.func_145832_p())
                     else
                     null
                  }))
      }


   public override fun initEntity() {
      TickEventManager.INSTANCE.registerCableTickUpdate(this)
      TickEventManager.INSTANCE.setUpdate()
      if (this.field_145850_b.field_72995_K) {
         PacketHandlerASM.sendPacketServer(RPowerMessage(this))
      }
   }

   fun func_145843_s() {
      TickEventManager.INSTANCE.unRegisterCableTickUpdate(this)
      TickEventManager.INSTANCE.setUpdateAuto(this.field_145850_b.field_72995_K)
      super.func_145843_s()
   }

   override fun func_145845_h() {
      super.func_145845_h()
      val bCheck: Int = TickEventManager.INSTANCE.getBCheck(this.isRemote)
      if (TickEventManager.INSTANCE.canBCheck(this.isRemote)
         && bCheck > 0) {
         this.isOnRadar()
         if (this.checkWCS != 0 && this.checkWCS < bCheck) {
            this.checkWCS = 0
            this.tileUYK43CD = null as TileUYK43_CD
            this.setPower(false)
            val var8: java.util.Iterator = this.getListSPY1D().iterator()

            while (var8.hasNext()) {
               var8.next() as TileSPY1D.setPower(false)
            }
         }
      }
   }

   private fun isOnRadar() {
      var flag: Boolean = true
      val var3: java.util.Iterator = this.getListSPY1D().iterator()

      while (var3.hasNext()) {
         if (!var3.next() as TileSPY1D.getPower()) {
            flag = false
         }
      }

      this.setPower(flag)
   }

   public open val isPowerButtonEnabled: Boolean
      public open get() {
         if (this.getListSPY1D().isEmpty()) {
            this.setPower(false)
            return false
         } else {
            return true
         }
      }


   public open val powerCategory: PowerCategory
      public open get() {
         return PowerCategory.Radar
      }


   public open val powerName: String
      public open get() {
         return "SPY-1D"
      }


   public override fun canSeeEntityAt(pos: Vec3D, entity: Entity): Boolean {
      return this.canSeeEntityAt(pos, entity, 450000.0)
   }

   public fun canSeeEntityAt(pos: Vec3D, entity: Entity, maxMaxlongSPY: Double): Boolean {
      if (this.getListSPY1D().isEmpty()) {
         return false
      } else if (!this.getPower()) {
         return false
      } else {
         val spyY: java.lang.Iterable = this.getListSPY1D()
         val `$i$f$map`: java.util.Collection = ArrayList(
            CollectionsKt.collectionSizeOrDefault(spyY, 10)
         )
         val `$i$f$mapx`: java.util.Iterator = spyY.iterator()

         while (`$i$f$mapx`.hasNext()) {
            `$i$f$map`.add(Integer.valueOf((`$i$f$mapx`.next() as TileSPY1D).field_145851_c))
         }

         val spyX: Double = CollectionsKt.averageOfInt(`$i$f$map` as java.util.List)
         val `$this$map$ivx`: java.lang.Iterable = this.getListSPY1D()
         val `destination$iv$ivx`: java.util.Collection = ArrayList(
            CollectionsKt.collectionSizeOrDefault(`$this$map$ivx`, 10)
         )
         val var44: java.util.Iterator = `$this$map$ivx`.iterator()

         while (var44.hasNext()) {
            `destination$iv$ivx`.add(Integer.valueOf((var44.next() as TileSPY1D).field_145851_c))
         }

         val var32: Double = CollectionsKt.averageOfInt(`destination$iv$ivx` as java.util.List)
         val `$this$map$ivxx`: java.lang.Iterable = this.getListSPY1D()
         val `destination$iv$ivxx`: java.util.Collection = ArrayList(
            CollectionsKt.collectionSizeOrDefault(`$this$map$ivxx`, 10)
         )
         val var49: java.util.Iterator = `$this$map$ivxx`.iterator()

         while (var49.hasNext()) {
            `destination$iv$ivxx`.add(Integer.valueOf((var49.next() as TileSPY1D).field_145849_e))
         }

         val var34: Double = CollectionsKt.averageOfInt(`destination$iv$ivxx` as java.util.List)
         val var38: Double = spyX - pos.x
         val var43: Double = var32 - pos.y
         val var48: Double = var34 - pos.z
         if (Vec3D(var38, var43, var34 - pos.z).getNorm() < 20) {
            return false
         } else {
            val var51: Double = -Math.atan2(var48, -var38)
            val var52: Int = MathHelper.func_76128_c(var51 * (double)4.0F / CMath.PI2 + 0.02567) and 3
            var flag: Boolean = false
            if (this.getSpy1DAng().get(var52)) {
               flag = true
            } else if (SPY_ANGLE[var52] - CMath.PI_3 < var51 && var51 < SPY_ANGLE[var52] + CMath.PI_3) {
               flag = true
            } else if (SPY_ANGLE[var52 + 2] - CMath.PI_3 < var51 && var51 < SPY_ANGLE[var52 + 2] + CMath.PI_3) {
               flag = true
            }

            if (flag) {
               val var22: java.util.Iterator = this.getListSPY1D().iterator()

               while (var22.hasNext()) {
                  val tileSPY1D: TileSPY1D = var22.next() as TileSPY1D
                  if (tileSPY1D.func_145832_p() == var52) {
                     val entlong: Double = KotlinUtil.getVec(tileSPY1D).minus(pos).getNorm()
                     var maxlongSPY: Double = (
                           Math.sqrt((double)tileSPY1D.field_145848_d - 62.0)
                              + Math.sqrt(pos.y - (double)62)
                        )
                        * 4120
                        if (maxlongSPY > maxMaxlongSPY) {
                        maxlongSPY = maxMaxlongSPY
                     }

                     if (entlong <= maxlongSPY) {
                        val mop: MovingObjectPosition = this.field_145850_b.func_72933_a(tileSPY1D.getPos().toVec3(), pos.toVec3())
                        if (mop == null || mop.field_72313_a === MovingObjectType.MISS) {
                           return true
                        }
                     }
                  }
               }
            }

            return false
         }
      }
   }

   override fun func_145841_b(p_145841_1_: NBTTagCompound) {
      super.func_145841_b(p_145841_1_)
      p_145841_1_.func_74757_a("power", this.getPower())
   }

   override fun func_145839_a(p_145839_1_: NBTTagCompound) {
      super.func_145839_a(p_145839_1_)
      this.setPower(p_145839_1_.func_74767_n("power"))
   }

   override fun canChangePower(): Boolean {
      DefaultImpls.canChangePower(this)
   }

   override fun doSomethingPhase() {
      DefaultImpls.doSomethingPhase(this)
   }

   public companion object
}
