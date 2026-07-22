package com.gitlab.minecraft_defense_force.asm.gui.newGui

import com.gitlab.minecraft_defense_force.asm.observer.Observable
import com.gitlab.minecraft_defense_force.asm.observer.Subject
import com.google.common.collect.BiMap
import com.google.common.collect.HashBiMap
import kotlin.jvm.internal.Intrinsics

public class RadioButtonController<T> @JvmOverloads  public constructor(noneValue: Any? = null,
      uncheckable: Boolean = noneValue != null,
      allowUnknownValue: Boolean = false
   )
   : GuiElementGroup {
   private final val byButton: HashBiMap<OnOffButtonBase, Any>
   private final val byValue: BiMap<Any, OnOffButtonBase>

   public final var enabled: Boolean
      public final set(value) {
         this.enabled = value
         val var3: java.util.Iterator = this.byButton.keySet().iterator()

         while (var3.hasNext()) {
            var3.next() as OnOffButtonBase.setEnabled(value)
         }
      }


   private final var _value: Any?
   private final val _onChanged: Subject<Any>

   public final val onChanged: Observable<Any>
      public final get() {
         return this.onChanged$delegate.getValue(this, $$delegatedProperties[0])
      }


   private final val noneValue: Any?
   private final val uncheckable: Boolean
   private final val allowUnknownValue: Boolean

   public final var value: Any
      public final get() {
         if (this._value != null) {
            return this._value
         } else {
            throw IllegalStateException(
               "value not set".toString()
            ) as java.lang.Throwable
         }
      }

      public final set(value) {
         var var11: Boolean
         run label23@{
            if (!this.allowUnknownValue) {
               val var10000: BiMap = this.byValue
               if (!var10000 as java.util.Map.containsKey(value)
                  && !Intrinsics.areEqual(value, this.noneValue)) {
                  var11 = false
                  return@label23
               }
            }

            var11 = true
         }

         if (!var11) {
            throw IllegalArgumentException(
               "button for the value is not added".toString()
            ) as java.lang.Throwable
         } else {
            this.pushButtonFor((T)value)
            this._value = (T)value
         }
      }


   public fun <E : OnOffButtonBase> E.addAsRadio(value: Any): E {
      val var10000: BiMap = this.byValue
      var10000 as java.util.Map.put(value, `$this$addAsRadio`)
      `$this$addAsRadio`.setOnClick(RadioButtonController$addAsRadio$$inlined$also$lambda$1(this, value))
      this.addToGroup(`$this$addAsRadio`)
      return (E)`$this$addAsRadio`
   }

   private fun onButtonClick(value: Any) {
      if (this.uncheckable
         && this.noneValue != null
         && Intrinsics.areEqual(this._value, value)
         )
       {
         this.pushButtonFor(this.noneValue)
         this._value = this.noneValue
         this._onChanged.invoke(this.noneValue)
      } else {
         this.pushButtonFor((T)value)
         this._value = (T)value
         this._onChanged.invoke(value)
      }
   }

   private fun pushButtonFor(value: Any) {
      if (Intrinsics.areEqual(value, this.noneValue)
         )
       {
         val var3: OnOffButtonBase = this.byValue.get(this._value) as OnOffButtonBase
         if (var3 != null) {
            var3.setPush(false)
         }
      } else {
         val button: OnOffButtonBase = this.byValue.get(value) as OnOffButtonBase
         val var10000: OnOffButtonBase = this.byValue.get(this._value) as OnOffButtonBase
         if (var10000 != null) {
            var10000.setPush(false)
         }

         if (button != null) {
            button.setPush(true)
         }
      }
   }

   init {
      this.noneValue = (T)noneValue
      this.uncheckable = uncheckable
      this.allowUnknownValue = allowUnknownValue
      this.byButton = HashBiMap.create()
      this.byValue = this.byButton.inverse()
      this.enabled = true
      this._onChanged = Subject<>()
      this.onChanged$delegate = this._onChanged
   }

   @JvmOverloads
   fun RadioButtonController(noneValue: T?, uncheckable: Boolean) {
      this(noneValue, uncheckable, false, 4, null)
   }

   @JvmOverloads
   fun RadioButtonController(noneValue: T?) {
      this(noneValue, false, false, 6, null)
   }

   @JvmOverloads
   fun RadioButtonController() {
      this(null, false, false, 7, null)
   }
}
