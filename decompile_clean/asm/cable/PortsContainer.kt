package com.gitlab.minecraft_defense_force.asm.cable

import java.util.ArrayList
import java.util.LinkedHashSet
import kotlin.coroutines.Continuation
import kotlin.jvm.functions.Function2
import kotlin.jvm.internal.Intrinsics
import net.minecraft.tileentity.TileEntity

public class PortsContainer {
   private final val masterPorts: MutableList<MasterPort<*, *>> = ArrayList() as java.util.List
   private final val slavePorts: MutableList<SlavePort<*, *>> = ArrayList() as java.util.List
   private final val infinitySlavePortses: MutableList<InfinitySlavePorts<*, *>> = ArrayList() as java.util.List

   public fun addPort(masterPort: MasterPort<*, *>) {
      this.masterPorts.add(masterPort)
   }

   public fun addPort(slavePort: SlavePort<*, *>) {
      this.slavePorts.add(slavePort)
   }

   public fun addPort(infinitySlavePorts: InfinitySlavePorts<*, *>) {
      this.infinitySlavePortses.add(infinitySlavePorts)
   }

   public fun doIo(io: IConnectionIO) {
      var var3: java.util.Iterator = this.masterPorts.iterator()

      while (var3.hasNext()) {
         io.doIo(var3.next() as MasterPort)
      }

      var3 = this.slavePorts.iterator()

      while (var3.hasNext()) {
         io.doIo(var3.next() as SlavePort)
      }

      var3 = this.infinitySlavePortses.iterator()

      while (var3.hasNext()) {
         io.doIo(var3.next() as InfinitySlavePorts)
      }
   }

   public fun doResetPhase() {
      var var2: java.util.Iterator = this.masterPorts.iterator()

      while (var2.hasNext()) {
         var2.next() as MasterPort.checkValid()
      }

      var2 = this.slavePorts.iterator()

      while (var2.hasNext()) {
         var2.next() as SlavePort.checkValid()
      }

      var2 = this.infinitySlavePortses.iterator()

      while (var2.hasNext()) {
         var2.next() as InfinitySlavePorts.checkValid()
      }
   }

   public fun doConnectPhase() {
      val var2: java.util.Iterator = this.masterPorts.iterator()

      while (var2.hasNext()) {
         var2.next() as MasterPort.tryConnectTo()
      }
   }

   public fun walk(): Iterable<ICableUpdateTile> {
      return PortsContainer$walk$$inlined$Iterable$1(this)
   }

   private class Walker(container: PortsContainer) {
      public final val willWalk: MutableList<ICableUpdateTile>
      public final val lookedSet: MutableSet<ICableUpdateTile>

      public fun addWillWalk(tile: ICableUpdateTile) {
         if (!this.lookedSet.contains(tile)) {
            this.willWalk.add(tile)
            this.lookedSet.add(tile)
         }
      }

      public fun addOthers(container: PortsContainer) {
         val var5: java.util.Iterator = SequencesKt.plus(SequencesKt.plus(SequencesKt.mapNotNull(CollectionsKt.asSequence(PortsContainer.access$getMasterPorts$p(container)), PortsContainer$Walker$addOthers$otherPeers$1.INSTANCE /* FIXME: 匿名类名被混淆成数字，需人工确认实际类型 */), SequencesKt.mapNotNull(CollectionsKt.asSequence(PortsContainer.access$getSlavePorts$p(container)), PortsContainer$Walker$addOthers$1.INSTANCE /* FIXME: 匿名类名被混淆成数字，需人工确认实际类型 */)), SequencesKt.mapNotNull(SequencesKt.flatMap(CollectionsKt.asSequence(PortsContainer.access$getInfinitySlavePortses$p(container)), { it ->
                        it
                     }),
                  PortsContainer$Walker$addOthers$3.INSTANCE /* FIXME: 匿名类名被混淆成数字，需人工确认实际类型 */)).iterator()

         while (var5.hasNext()) {
            val it: TileEntity = var5.next() as TileEntity
            if (it == null) {
               throw TypeCastException("null cannot be cast to non-null type com.gitlab.minecraft_defense_force.asm.cable.ICableUpdateTile")
            }

            this.addWillWalk(it as ICableUpdateTile)
         }
      }

      public fun walk(): Iterator<ICableUpdateTile> {
         return SequencesKt.iterator({
               return this.create(var1, var2 as Continuation) as <unrepresentable>.invokeSuspend(Unit.INSTANCE)
            } as Function2)
      }

      init {
         Intrinsics.checkParameterIsNotNull(container, "container")
         super()
         this.willWalk = ArrayList<>()
         this.lookedSet = LinkedHashSet<>()
         this.addOthers(container)
      }
   }
}
