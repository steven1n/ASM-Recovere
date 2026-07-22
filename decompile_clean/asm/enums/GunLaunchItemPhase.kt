package com.gitlab.minecraft_defense_force.asm.enums

import com.gitlab.minecraft_defense_force.asm.gui.IColoredText
import java.lang.reflect.Field
import kotlin.jvm.internal.Intrinsics
import kotlin.reflect.jvm.ReflectJvmMapping

public enum class GunLaunchItemPhase(memberID: Int,
      color: Int,
      guiName: String,
      nextPhasesCreator: () -> Set<GunLaunchItemPhase>,
      isReAssignable: Boolean = false
   ) :
   IColoredText {
   Add,
   StandBy,
   Ready,
   Fire,
   Hit,
   Hidden,
   Lost,
   ManualFire,
   ManualReady;

   public final val nextPhases: Set<GunLaunchItemPhase>
   public final val memberID: Int
   public open val color: Int
   private final val guiName: String
   private final val nextPhasesCreator: () -> Set<GunLaunchItemPhase>
   public final val isReAssignable: Boolean
   @JvmStatic
   private java.util.Set<GunLaunchItemPhase> hiddenStates = SetsKt.setOf(Lost, Hidden);
   @JvmStatic
   public GunLaunchItemPhase.Companion Companion = GunLaunchItemPhase.Companion(null);

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @JvmStatic
   fun {
      try {
         val var2: Array<GunLaunchItemPhase> = values()
         val var3: Int = var2.length

         repeat(var3) { var1 ->
            val e: GunLaunchItemPhase = var2[var1]
            val newPhases: java.util.Set = var2[var1].nextPhasesCreator()
            val var10001: Field = ReflectJvmMapping.getJavaField(GunLaunchItemPhase$Companion$nextPhases$1.INSTANCE /* FIXME: 匿名类名被混淆成数字，需人工确认实际类型 */)
            if (var10001 == null) {
               Intrinsics.throwNpe()
            }

            var10001.setAccessible(true)
            var10001.set(e, newPhases)
         }
      } catch (var7: NoSuchFieldException) {
         throw RuntimeException(var7) as java.lang.Throwable
      } catch (var8: IllegalAccessException) {
         throw RuntimeException(var8) as java.lang.Throwable
      }
   }

   public open val guiString: String
      public open get() {
         return this.guiName
      }


   public fun isBefore(that: GunLaunchItemPhase): Boolean {
      return this.memberID < that.memberID
   }

   public fun isAfter(that: GunLaunchItemPhase): Boolean {
      return this.memberID > that.memberID
   }

   init {
      this.memberID = memberID
      this.color = color
      this.guiName = guiName
      this.nextPhasesCreator = nextPhasesCreator
      this.isReAssignable = isReAssignable
      this.nextPhases = SetsKt.emptySet()
   }

   public companion object {
      public final val hiddenStates: Set<GunLaunchItemPhase>

      public fun getType(ordinal: Int): GunLaunchItemPhase {
         var var10000: GunLaunchItemPhase
         when (ordinal) {
            0 -> var10000 = GunLaunchItemPhase.Add
            1 -> var10000 = GunLaunchItemPhase.StandBy
            2 -> var10000 = GunLaunchItemPhase.Ready
            3 -> var10000 = GunLaunchItemPhase.Fire
            4 -> var10000 = GunLaunchItemPhase.Hit
            5 -> var10000 = GunLaunchItemPhase.Hidden
            6 -> var10000 = GunLaunchItemPhase.Lost
            7 -> var10000 = GunLaunchItemPhase.ManualFire
            8 -> var10000 = GunLaunchItemPhase.ManualReady
            else -> throw IllegalArgumentException(
                  StringBuilder().append("invalid oridinal: ").append(ordinal).toString()
               ) as java.lang.Throwable
         }

         return var10000
      }
   }
}
