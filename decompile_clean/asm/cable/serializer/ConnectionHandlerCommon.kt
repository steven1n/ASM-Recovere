package com.gitlab.minecraft_defense_force.asm.cable.serializer

import com.gitlab.minecraft_defense_force.asm.Logger
import com.gitlab.minecraft_defense_force.asm.TickEventManager
import com.gitlab.minecraft_defense_force.asm.block.cable.TileCable
import com.gitlab.minecraft_defense_force.asm.cable.ICableUpdateTile
import com.gitlab.minecraft_defense_force.asm.toolStruct.KotlinUtil
import com.gitlab.minecraft_defense_force.asm.vector.Vec3I
import cpw.mods.fml.relauncher.Side
import java.util.LinkedHashMap
import kotlin.jvm.internal.Intrinsics
import net.minecraft.block.Block
import net.minecraft.tileentity.TileEntity

public abstract class ConnectionHandlerCommon {
   public final val sideShort: String

   public final var bCheck: Int
      internal set

   public final var needUpdate: Boolean
      protected final set(<set-?>) {
         this.needUpdate = var1
      }


   public final val cableTickUpdateList: MutableMap<Vec3I, ICableUpdateTile>
   protected final val cables: MutableMap<Vec3I, TileCable>
   public final val side: Side

   public final val cableTickUpdateListSize: Int
      public final get() {
         return this.cableTickUpdateList.size()
      }


   public fun registerCableTickUpdate(CUi: ICableUpdateTile) {
      val tileEntity: TileEntity = CUi as TileEntity
      this.cableTickUpdateList.put(KotlinUtil.getVec(CUi as TileEntity), CUi)
      val var10000: StringBuilder = StringBuilder().append("ASM(").append(ConnectionHandlerServer.INSTANCE.getSideShort()).append(") RCTU ")
      val var10001: Block = tileEntity.func_145838_q()
      Logger.info(var10000.append(var10001.func_149732_F()).append(" size:").append(this.getCableTickUpdateListSize()).toString())
   }

   public fun unRegisterCableTickUpdate(CUi: ICableUpdateTile) {
      val tileEntity: TileEntity = CUi as TileEntity
      if (this.cableTickUpdateList.remove(Vec3I((CUi as TileEntity).field_145851_c, (CUi as TileEntity).field_145848_d, (CUi as TileEntity).field_145849_e))
         != null) {
         if (this.side === Side.SERVER) {
            TickEventManager.INSTANCE.setUpdateAuto(false)
         }

         val var10000: StringBuilder = StringBuilder().append("ASM(").append(ConnectionHandlerServer.INSTANCE.getSideShort()).append(") URCTU ")
         val var10001: Block = tileEntity.func_145838_q()
         Logger.info(var10000.append(var10001.func_149732_F()).append(" size:").append(this.getCableTickUpdateListSize()).toString())
      }
   }

   public fun unRegisterCableTickUpdateWithPos(x: Int, y: Int, z: Int) {
      this.cableTickUpdateList.remove(Vec3I(x, y, z))
   }

   public fun resetCableTickUpdate() {
      this.cableTickUpdateList.clear()
      this.cables.clear()
   }

   public fun registerCable(cable: TileCable) {
      this.cables.put(KotlinUtil.getVec(cable), cable)
   }

   public fun unRegisterCable(cable: TileCable) {
      this.cables.remove(KotlinUtil.getVec(cable))
   }

   public open fun setUpdate() {
      this.needUpdate = true
   }

   public open fun updateCable() {
      Logger.trace(StringBuilder().append("# CableUpdate ").append(this.sideShort).append('.').toString())
   }

   open fun ConnectionHandlerCommon(side: Side) {
      Intrinsics.checkParameterIsNotNull(side, "side")
super()
this.side = side
var var10001: java.lang.String
      when (ConnectionHandlerCommon$WhenMappings.$EnumSwitchMapping$0[this.side.ordinal()]) {
         1 -> var10001 = "Cli"
         2 -> var10001 = "Ser"
         else -> throw NoWhenBranchMatchedException()
      }

      this.sideShort = var10001
      this.cableTickUpdateList = LinkedHashMap<>()
      this.cables = LinkedHashMap<>()
   }
}
