package com.gitlab.minecraft_defense_force.asm.cable

import com.gitlab.minecraft_defense_force.asm.block.cable.TileCable
import com.gitlab.minecraft_defense_force.asm.toolStruct.KotlinUtil
import kotlin.jvm.functions.Function1
import kotlin.jvm.internal.Intrinsics
import net.minecraft.tileentity.TileEntity
import net.minecraft.world.IBlockAccess
import net.minecraft.world.World

public class Connection<Master extends TileEntity & ICableUpdateTile, Slave extends TileEntity & ICableUpdateTile> {
   public final val from: MasterPort<Any, Any>
   public final val to: SlavePort<Any, Any>
   public final val signalKind: SignalKind

   public fun disconnect() {
      this.from.setConnection(null as Connection)
      this.to.setConnection(null as Connection)
   }

   public fun isValid(): Boolean {
      if (this.from.getMe().func_145837_r()) {
         return false
      } else if (this.to.getMe().func_145837_r()) {
         return false
      } else if (!this.from.getAccept()) {
         return false
      } else if (!this.to.getAccept()) {
         return false
      } else {
         var var10000: World = this.from.getMe().func_145831_w()
         if (KotlinUtil.getTileEntity(var10000 as IBlockAccess, KotlinUtil.getVec(this.from.getMe()))
            != this.from.getMe()) {
            return false
         } else {
            var10000 = this.to.getMe().func_145831_w()
            return KotlinUtil.getTileEntity(var10000 as IBlockAccess, KotlinUtil.getVec(this.to.getMe())) === this.to.getMe()
               && SequencesKt.firstOrNull(SequencesKt.filter(SequencesKt.flatMap(KotlinUtil.getNearCable(this.from.getMe()), { it: TileCable ->
                              return it.getElement(Connection.this.getSignalKind(), Connection.this.getTo().getMe().getClass())
                           } as Function1),
                        { it: Slave ->
                           return it === Connection.this.getTo().getMe()
                        } as Function1))
                  != null
               }
      }
   }

   public constructor(from: MasterPort<Any, Any>, to: SlavePort<Any, Any>, signalKind: SignalKind) : Intrinsics.checkParameterIsNotNull(from, "from") {
      Intrinsics.checkParameterIsNotNull(to, "to")
      Intrinsics.checkParameterIsNotNull(signalKind, "signalKind")
      super()
      this.from = from
      this.to = to
      this.signalKind = signalKind
      from.connection = this as Connection
      to.connection = this as Connection
   }
}
