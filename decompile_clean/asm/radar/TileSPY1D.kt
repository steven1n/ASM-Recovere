package com.gitlab.minecraft_defense_force.asm.radar

import com.gitlab.minecraft_defense_force.asm.TickEventManager
import com.gitlab.minecraft_defense_force.asm.cable.ICableUpdateTile
import com.gitlab.minecraft_defense_force.asm.cable.MasterPort
import com.gitlab.minecraft_defense_force.asm.cable.PortsContainer
import com.gitlab.minecraft_defense_force.asm.cable.SignalKind
import com.gitlab.minecraft_defense_force.asm.enums.PowerCategory
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.TileUYK43_SPY1D
import com.gitlab.minecraft_defense_force.asm.matrix.Mat3x3D
import com.gitlab.minecraft_defense_force.asm.network.PacketHandlerASM
import com.gitlab.minecraft_defense_force.asm.network.tileSync.RPowerMessage
import com.gitlab.minecraft_defense_force.asm.toolStruct.CustomTileEntity
import com.gitlab.minecraft_defense_force.asm.toolStruct.IPower
import com.gitlab.minecraft_defense_force.asm.toolStruct.Tool
import com.gitlab.minecraft_defense_force.asm.vector.Vec3D
import cpw.mods.fml.relauncher.Side
import cpw.mods.fml.relauncher.SideOnly
import kotlin.jvm.functions.Function1
import kotlin.jvm.internal.Intrinsics
import net.minecraft.nbt.NBTTagCompound
import net.minecraft.util.AxisAlignedBB
import net.minecraft.util.EnumFacing

public abstract class TileSPY1D : CustomTileEntity, ICableUpdateTile, IPower {
   public final val enabled: Boolean = true
   private final var pos: Vec3D?

   public open var power: Boolean
      internal final set

   public open val portContainer: PortsContainer = PortsContainer()
   public final val uykPort: MasterPort<TileSPY1D, TileUYK43_SPY1D>
   @JvmStatic
   public TileSPY1D.Companion Companion = TileSPY1D.Companion(null);

   open fun func_145843_s() {
      TickEventManager.INSTANCE.unRegisterCableTickUpdate(this)
      TickEventManager.INSTANCE.setUpdateAuto(this.field_145850_b.field_72995_K)
      super.func_145843_s()
   }

   public override fun initEntity() {
      TickEventManager.INSTANCE.registerCableTickUpdate(this)
      TickEventManager.INSTANCE.setUpdate()
      if (this.field_145850_b.field_72995_K) {
         PacketHandlerASM.sendPacketServer(RPowerMessage(this))
      }

      super.func_145829_t()
   }

   @SideOnly(Side.CLIENT)
   public open fun getRenderBoundingBox(): AxisAlignedBB {
      val var10000: AxisAlignedBB = AxisAlignedBB.func_72330_a((double)this.field_145851_c - 3.0, (double)this.field_145848_d - 2.0, (double)this.field_145849_e - 3.0, (double)this.field_145851_c + 4.0, (double)this.field_145848_d + 6.0, (double)this.field_145849_e + 4.0)
      return var10000
   }

   open fun func_145839_a(p_145839_1_: NBTTagCompound) {
      super.func_145839_a(p_145839_1_)
      this.setPower(p_145839_1_.func_74767_n("power"))
      this.func_70296_d()
   }

   open fun func_145841_b(p_145841_1_: NBTTagCompound) {
      super.func_145841_b(p_145841_1_)
      p_145841_1_.func_74757_a("power", this.getPower())
   }

   public fun getPos(): Vec3D {
      if (this.pos == null) {
         val vec: Vec3D = Companion.getPosDiff(this.func_145832_p())
         this.pos = Vec3D(vec.x + this.field_145851_c + 0.5, vec.y + this.field_145848_d + 1.5, vec.z + this.field_145849_e + 0.5)
      }

      if (this.pos == null) {
         Intrinsics.throwNpe()
      }

      return this.pos
   }

   public fun getPowerCategory(): PowerCategory {
      return PowerCategory.Radar
   }

   open fun TileSPY1D() {
      val `signalKind$iv`: SignalKind = SignalKind.Gray
      val `slavePortsGetter$iv`: Function1 = TileSPY1D$uykPort$1.INSTANCE /* FIXME: 匿名类名被混淆成数字，需人工确认实际类型 */
      this.uykPort = MasterPort<>(this, CollectionsKt.listOf(TileUYK43_SPY1D.class), `signalKind$iv`, `slavePortsGetter$iv`)
   }

   override fun doSomethingPhase() {
      DefaultImpls.doSomethingPhase(this)
   }

   override fun getCableExtendedLong(side: EnumFacing): Double {
      DefaultImpls.getCableExtendedLong(this, side)
   }

   public companion object {
      public fun getPosDiff(meta: Int): Vec3D {
         return Mat3x3D.Companion.rotateMatrix(Math.toRadians(-Tool.INSTANCE.getAngFromMeta_Math(meta)
                     + (double)90
                     + (double)45), 0.0, 1.0, 0.0).times(Vec3D(0, 0.5, 2.5))
      }
   }
}
