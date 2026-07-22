package com.gitlab.minecraft_defense_force.asm.block.cable

import com.gitlab.minecraft_defense_force.asm.TickEventManager
import com.gitlab.minecraft_defense_force.asm.block.hitBox.TileHitBox
import com.gitlab.minecraft_defense_force.asm.cable.CableConnectableInfo
import com.gitlab.minecraft_defense_force.asm.cable.CableKind
import com.gitlab.minecraft_defense_force.asm.cable.ICableConnectableTile
import com.gitlab.minecraft_defense_force.asm.cable.SignalKind
import com.gitlab.minecraft_defense_force.asm.toolStruct.CustomTileEntity
import com.gitlab.minecraft_defense_force.asm.toolStruct.KotlinUtil
import com.gitlab.minecraft_defense_force.asm.vector.UtilKt
import com.gitlab.minecraft_defense_force.asm.vector.Vec3I
import java.util.ArrayList
import java.util.LinkedHashMap
import java.util.LinkedHashSet
import kotlin.coroutines.Continuation
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function1
import kotlin.jvm.functions.Function2
import kotlin.jvm.internal.Intrinsics
import kotlin.jvm.internal.Ref.BooleanRef
import kotlin.jvm.internal.Ref.ObjectRef
import net.minecraft.tileentity.TileEntity
import net.minecraft.util.EnumFacing
import net.minecraft.world.IBlockAccess
import net.minecraft.world.World

public class TileCable : CustomTileEntity, ICableConnectableTile {
   public final val cableKind: CableKind by LazyKt.lazy(
      {
         val var5: Array<CableKind> = CableKind.values()
         val var6: Int = var5.length
         var var7: Int = 0

         var var10000: CableKind
         while (true) {
            if (var7 >= var6) {
               var10000 = null
               break
            }

            val var8: CableKind = var5[var7]
            if (var5[var7].getMeta()
               == TileCable.this.func_145832_p()) {
               var10000 = var8
               break
            }

            var7++
         }

         if (var10000 == null) {
            Intrinsics.throwNpe()
         }

         return var10000
      } as Function0
   )
      public final get() {
         return this.cableKind$delegate.getValue() as CableKind
      }


   private final var whiteNetwork: com.gitlab.minecraft_defense_force.asm.block.cable.TileCable.CableNetwork?
   private final var grayNetwork: com.gitlab.minecraft_defense_force.asm.block.cable.TileCable.CableNetwork?

   public open val info: CableConnectableInfo
      public open get() {
         return this.getCableKind().getInfo()
      }


   public override fun initEntity() {
      TickEventManager.INSTANCE.registerCable(this)
      TickEventManager.INSTANCE.setUpdate()
      super.func_145829_t()
   }

   fun func_145843_s() {
      TickEventManager.INSTANCE.unRegisterCable(this)
      super.func_145843_s()
   }

   internal fun getElements(signalKind: SignalKind): MutableMap<Class<out ICableConnectableTile>, MutableSet<ICableConnectableTile>>? {
      val var10000: TileCable.CableNetwork = this.getNetwork(signalKind)
      return if (var10000 != null)
         var10000.getElements$ASM__1_7_10_()
         else
         null
      }

   private fun getNetwork(signalKind: SignalKind): com.gitlab.minecraft_defense_force.asm.block.cable.TileCable.CableNetwork? {
      var var10000: TileCable.CableNetwork
      when (TileCable$WhenMappings.$EnumSwitchMapping$0[signalKind.ordinal()]) {
         1 -> var10000 = this.whiteNetwork
         2 -> var10000 = this.grayNetwork
         else -> throw NoWhenBranchMatchedException()
      }

      return var10000
   }

   @PublishedApi
   internal fun <T : ICableConnectableTile> getElement(signalKind: SignalKind, type: Class<out T>): Sequence<T> {
      val var10000: TileCable.CableNetwork = this.getNetwork(signalKind)
      val var3: Sequence = if (var10000 != null)
         var10000.getElement$ASM__1_7_10_(type)
         else
         null
         var var5: Sequence = var3
      if (var3 == null) {
         var5 = SequencesKt.emptySequence()
      }

      return var5
   }

   public fun updateCableNetwork(cables: MutableCollection<TileCable>) {
      val var10002: World = this.field_145850_b
      val maker: TileCable.CableConnectionMaker = TileCable.CableConnectionMaker(var10002)
      maker.foo(this)
      cables.removeAll(maker.getAllCables())
   }

   override fun getCableExtendedLong(side: EnumFacing): Double {
      DefaultImpls.getCableExtendedLong(this, side)
   }

   private class CableConnectionMaker(world: World) {
      public final val allCables: MutableSet<TileCable>
      private final val willSearch: MutableList<TileCable>

      public final var runCableCallParameters: MutableList<com.gitlab.minecraft_defense_force.asm.block.cable.TileCable.CableConnectionMaker.RunCableParameter>
         internal set

      public final val world: World

      public fun foo(start: TileCable) {
         this.addAllCables(start)
         this.resetCables()
         this.runCables()
      }

      private fun addAllCables(start: TileCable) {
         this.allCables.add(start)
         this.willSearch.add(start)

         while (true) {
            if (this.willSearch.isEmpty()) {
               return
            }

            this.searchCables(
               this.willSearch.remove(0) as TileCable
            )
         }
      }

      private fun searchCables(cable: TileCable) {
         this.addCable(
            UtilKt.up(KotlinUtil.getVec(cable))
         )
         this.addCable(
            UtilKt.down(KotlinUtil.getVec(cable))
         )
         this.addCable(
            UtilKt.south(KotlinUtil.getVec(cable))
         )
         this.addCable(
            UtilKt.north(KotlinUtil.getVec(cable))
         )
         this.addCable(
            UtilKt.east(KotlinUtil.getVec(cable))
         )
         this.addCable(
            UtilKt.west(KotlinUtil.getVec(cable))
         )
      }

      private fun addCable(at: Vec3I) {
         val cable: TileEntity = KotlinUtil.getTileEntity(this.world as IBlockAccess, at)
         if (cable is TileCable) {
            if (this.allCables.add(cable)) {
               this.willSearch.add(cable)
            }
         }
      }

      private fun resetCables() {
         val var2: java.util.Iterator = this.allCables.iterator()

         while (var2.hasNext()) {
            val cable: TileCable = var2.next() as TileCable
            TileCable.access$setGrayNetwork$p(cable, null as TileCable.CableNetwork)
            TileCable.access$setWhiteNetwork$p(cable, null as TileCable.CableNetwork)
         }
      }

      private fun runCables() {
         val var2: java.util.Iterator = this.allCables.iterator()

         while (var2.hasNext()) {
            this.runCable(
               TileCable.CableConnectionMaker.RunCableParameter(
                  var2.next() as TileCable,
                  true,
                  TileCable.CableNetwork(),
                  true,
                  TileCable.CableNetwork()
               )
            )
         }
      }

      private fun runCable(paramIn: com.gitlab.minecraft_defense_force.asm.block.cable.TileCable.CableConnectionMaker.RunCableParameter) {
         this.runCableCallParameters.add(paramIn)

         while (true) {
            if (this.runCableCallParameters.isEmpty()) {
               return
            }

            this.doRunCable(
               this.runCableCallParameters.remove(CollectionsKt.getLastIndex(this.runCableCallParameters)) as TileCable.CableConnectionMaker.RunCableParameter
            )
         }
      }

      private fun doRunCable(param: com.gitlab.minecraft_defense_force.asm.block.cable.TileCable.CableConnectionMaker.RunCableParameter) {
         val cable: ObjectRef = ObjectRef()
         val runWhite: BooleanRef = BooleanRef()
         val whiteNetwork: ObjectRef = ObjectRef()
         val runGray: BooleanRef = BooleanRef()
         val grayNetwork: ObjectRef = ObjectRef()
         cable.element = (T)param.component1()
         runWhite.element = param.component2()
         whiteNetwork.element = (T)param.component3()
         runGray.element = param.component4()
         grayNetwork.element = (T)param.component5()
         if (!cable.element as TileCable.getInfo().getConnectableSignals().contains(SignalKind.White)) {
            runWhite.element = false
         }

         if (TileCable.access$getWhiteNetwork$p(cable.element as TileCable)
            != null) {
            runWhite.element = false
         }

         if (!cable.element as TileCable.getInfo().getConnectableSignals().contains(SignalKind.Gray)) {
            runGray.element = false
         }

         if (TileCable.access$getGrayNetwork$p(cable.element as TileCable)
            != null) {
            runGray.element = false
         }

         if (runWhite.element) {
            TileCable.access$setWhiteNetwork$p(cable.element as TileCable, whiteNetwork.element as TileCable.CableNetwork)
            whiteNetwork.element as TileCable.CableNetwork.add(cable.element as TileCable)
         }

         if (runGray.element) {
            TileCable.access$setGrayNetwork$p(cable.element as TileCable, grayNetwork.element as TileCable.CableNetwork)
            grayNetwork.element as TileCable.CableNetwork.add(cable.element as TileCable)
         }

         if (runWhite.element || runGray.element) {
            SequencesKt.count(SequencesKt.onEach(SequencesKt.onEach(SequencesKt.onEach(SequencesKt.mapNotNull(SequencesKt.map(SequencesKt.mapNotNull(SequencesKt.map(ArraysKt.asSequence(EnumFacing.values()), { it: EnumFacing ->
                                       return KotlinUtil.getVec(cable.element as TileCable).plus(KotlinUtil.getFront(it))
                                    } as Function1),
                                 { it: Vec3I ->
                                    UtilKt.up(KotlinUtil.getVec(cable.element as TileCable))
                                    return KotlinUtil.getTileEntity(CableConnectionMaker.this.getWorld() as IBlockAccess, it)
                                 } as Function1),
                              { it ->
                                 var var10000: TileHitBox = it
                                 if (it !is TileHitBox) {
                                    var10000 = null
                                 }

                                 var10000 = var10000
                                 if (var10000 != null) {
                                    val var3: TileEntity = var10000.getCenterTile()
                                    if (var3 != null) {
                                       var3
                                    }
                                 }

                                 it
                              }),
                           { it ->
                              var var10000: TileEntity = it
                              if (it !is ICableConnectableTile) {
                                 var10000 = null
                              }

                              var10000 as ICableConnectableTile
                           }),
                        { it: ICableConnectableTile ->
                           if (runWhite.element
                              && it.getInfo().getConnectableSignals().contains(SignalKind.White)) {
                              whiteNetwork.element as TileCable.CableNetwork.add(it)
                           }
                        } as Function1),
                     { it: ICableConnectableTile ->
                        if (runGray.element
                           && it.getInfo().getConnectableSignals().contains(SignalKind.Gray)) {
                           grayNetwork.element as TileCable.CableNetwork.add(it)
                        }
                     } as Function1),
                  { it: ICableConnectableTile ->
                     if (it is TileCable) {
                        CableConnectionMaker.this.getRunCableCallParameters().add(TileCable.CableConnectionMaker.RunCableParameter(
                              it as TileCable,
                              runWhite.element,
                              whiteNetwork.element as TileCable.CableNetwork,
                              runGray.element,
                              grayNetwork.element as TileCable.CableNetwork
                           ))
                     }
                  } as Function1))
         }
      }

      init {
         Intrinsics.checkParameterIsNotNull(world, "world")
         super()
         this.world = world
         this.allCables = LinkedHashSet<>()
         this.willSearch = ArrayList<>()
         this.runCableCallParameters = ArrayList<>()
      }

      private data class RunCableParameter(cable: TileCable,
         runWhite: Boolean,
         whiteNetwork: com.gitlab.minecraft_defense_force.asm.block.cable.TileCable.CableNetwork,
         runGray: Boolean,
         grayNetwork: com.gitlab.minecraft_defense_force.asm.block.cable.TileCable.CableNetwork
      ) {
         public final val cable: TileCable
         public final val runWhite: Boolean
         public final val whiteNetwork: com.gitlab.minecraft_defense_force.asm.block.cable.TileCable.CableNetwork
         public final val runGray: Boolean
         public final val grayNetwork: com.gitlab.minecraft_defense_force.asm.block.cable.TileCable.CableNetwork

         init {
            Intrinsics.checkParameterIsNotNull(cable, "cable")
            Intrinsics.checkParameterIsNotNull(whiteNetwork, "whiteNetwork")
            Intrinsics.checkParameterIsNotNull(grayNetwork, "grayNetwork")
            super()
            this.cable = cable
            this.runWhite = runWhite
            this.whiteNetwork = whiteNetwork
            this.runGray = runGray
            this.grayNetwork = grayNetwork
         }

         public operator fun component1(): TileCable {
            return this.cable
         }

         public operator fun component2(): Boolean {
            return this.runWhite
         }

         public operator fun component3(): com.gitlab.minecraft_defense_force.asm.block.cable.TileCable.CableNetwork {
            return this.whiteNetwork
         }

         public operator fun component4(): Boolean {
            return this.runGray
         }

         public operator fun component5(): com.gitlab.minecraft_defense_force.asm.block.cable.TileCable.CableNetwork {
            return this.grayNetwork
         }

         public fun copy(
            cable: TileCable = this.cable,
            runWhite: Boolean = this.runWhite,
            whiteNetwork: com.gitlab.minecraft_defense_force.asm.block.cable.TileCable.CableNetwork = this.whiteNetwork,
            runGray: Boolean = this.runGray,
            grayNetwork: com.gitlab.minecraft_defense_force.asm.block.cable.TileCable.CableNetwork = this.grayNetwork
         ): com.gitlab.minecraft_defense_force.asm.block.cable.TileCable.CableConnectionMaker.RunCableParameter {
            return TileCable.CableConnectionMaker.RunCableParameter(cable, runWhite, whiteNetwork, runGray, grayNetwork)
         }

         public override fun toString(): String {
            return StringBuilder().append("RunCableParameter(cable=").append(this.cable).append(", runWhite=").append(this.runWhite).append(", whiteNetwork=").append(this.whiteNetwork).append(", runGray=").append(this.runGray).append(", grayNetwork=").append(this.grayNetwork).append(")").toString()
         }

         public override fun hashCode(): Int {
            var var10000: Int = (
                  if (this.cable != null) this.cable.hashCode() else 0
               )
               * 31
               var var10001: Byte = this.runWhite
            if (this.runWhite) {
               var10001 = 1
            }

            var10000 = (
                  (var10000 + var10001) * 31
                     + (
                        if (this.whiteNetwork != null)
                           this.whiteNetwork.hashCode()
                           else
                           0
                     )
               )
               * 31
               var10001 = this.runGray
            if (this.runGray) {
               var10001 = 1
            }

            return (var10000 + var10001) * 31
               + (
                  if (this.grayNetwork != null)
                     this.grayNetwork.hashCode()
                     else
                     0
               )
            }

         public override operator fun equals(other: Any?): Boolean {
            label29@
            if (this != var1) {
               return var1 is TileCable.CableConnectionMaker.RunCableParameter
                  && Intrinsics.areEqual(this.cable, (var1 as TileCable.CableConnectionMaker.RunCableParameter).cable)
                  && this.runWhite == (var1 as TileCable.CableConnectionMaker.RunCableParameter).runWhite
                  && Intrinsics.areEqual(this.whiteNetwork, (var1 as TileCable.CableConnectionMaker.RunCableParameter).whiteNetwork)
                  && this.runGray == (var1 as TileCable.CableConnectionMaker.RunCableParameter).runGray
                  && Intrinsics.areEqual(this.grayNetwork, (var1 as TileCable.CableConnectionMaker.RunCableParameter).grayNetwork)
               } else {
               return true
            }
         }
      }
   }

   private class CableNetwork {
      internal final val elements: MutableMap<Class<out ICableConnectableTile>, MutableSet<ICableConnectableTile>> = LinkedHashMap() as java.util.Map

      internal fun <T : ICableConnectableTile> getElement(type: Class<out T>): Sequence<T> {
         val var10000: java.util.Set = this.elements.get(type) as java.util.Set
         if (var10000 != null) {
            val var2: Sequence = CollectionsKt.asSequence(var10000)
            if (var2 != null) {
               return var2
            }
         }

         return SequencesKt.sequence({
               return this.create(var1, var2 as Continuation) as <unrepresentable>.invokeSuspend(Unit.INSTANCE)
            } as Function2)
      }

      public fun add(element: ICableConnectableTile) {
         var elementClass: Class = element.getClass()

         while (
            ICableConnectableTile::class.java.isAssignableFrom(elementClass)
         ) {
            val `$this$getOrPut$iv`: java.util.Map = this.elements
            val `value$iv`: Any = this.elements.get(elementClass)
            val var10000: Any
            if (`value$iv` == null) {
               val var8: Any = LinkedHashSet()
               `$this$getOrPut$iv`.put(elementClass, var8)
               var10000 = var8
            } else {
               var10000 = `value$iv`
            }

            var10000 as java.util.Set.add(element)
            val var9: Class = elementClass.getSuperclass()
            if (var9 == null) {
               throw TypeCastException(
                  "null cannot be cast to non-null type java.lang.Class<out com.gitlab.minecraft_defense_force.asm.cable.ICableConnectableTile>"
               )
            }

            elementClass = var9
         }
      }
   }
}
