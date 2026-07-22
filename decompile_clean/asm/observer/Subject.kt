package com.gitlab.minecraft_defense_force.asm.observer

import java.util.LinkedHashSet
import kotlin.jvm.functions.Function1
import kotlin.jvm.internal.Intrinsics
import kotlin.reflect.KProperty

public class Subject<T> {
   private final val observerImpls: MutableSet<com.gitlab.minecraft_defense_force.asm.observer.Subject.ObserverImpl> = LinkedHashSet() as java.util.Set
   private final val observable: com.gitlab.minecraft_defense_force.asm.observer.Subject.ObservableImpl = Subject.ObservableImpl()

   public operator fun invoke(arg: Any) {
      val var4: java.util.Iterator = this.observerImpls.iterator()

      while (var4.hasNext()) {
         var4.next() as Subject.ObserverImpl.invoke(arg)
      }
   }

   public fun getObserveable(): Observable<Any> {
      return this.observable as Observable<T>
   }

   public operator fun getValue(thisRef: Any?, property: KProperty<*>): Observable<Any> {
      return this.getObserveable()
   }

   private inner class ObservableImpl : Observable<T> {
      public override fun subscribe(block: (Any) -> Unit): Observer {
         val var2: Subject.ObserverImpl = Subject.this.ObserverImpl(block)
         Subject.access$getObserverImpls$p(Subject.this).add(var2)
         return var2
      }

      override fun invoke(block: (T?) -> Unit): Observer {
         DefaultImpls.invoke(this, block)
      }
   }

   private inner class ObserverImpl(block: (Any) -> Unit) : Observer {
      public final val block: (Any) -> Unit

      public operator fun invoke(arg: Any) {
         this.block.invoke(arg)
      }

      public override fun unsubscribe() {
         Subject.access$getObserverImpls$p(Subject.this).remove(this)
      }

      init {
         Intrinsics.checkParameterIsNotNull(block, "block")
         super()
         this.block = block
      }

      override fun close() {
         DefaultImpls.close(this)
      }
   }
}
