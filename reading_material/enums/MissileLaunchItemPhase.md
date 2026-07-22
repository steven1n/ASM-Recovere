# 精读材料: MissileLaunchItemPhase
> 源文件: asm/enums/MissileLaunchItemPhase.kt  总行数: 112

## 算法密集方法（1个，建议逐行精读）

### `public enum class MissileLaunchItemPhase(memberID: Int, guiString: String, color: Color, nexts: () -> Set<MissileLaunchItemPhase>) : IColoredText {`  (行 8-111, 104行)
```kotlin
public enum class MissileLaunchItemPhase(memberID: Int, guiString: String, color: Color, nexts: () -> Set<MissileLaunchItemPhase>) : IColoredText {
   GunManualReady,
   GunManualFire,
   GunHidden,
   GunLost,
   GunHit,
   GunFire,
   GunStandBy,
   Lost,
   Hidden,
   hit,
   destroyed,
   Flying,
   Launched,
   Launching,
   Standby,
   Add;

   public open val color: Int
   public final val nextPhases: Set<MissileLaunchItemPhase>
   public final val memberID: Int
   public open val guiString: String
   private final val nexts: () -> Set<MissileLaunchItemPhase>
   @JvmStatic
   private java.util.Set<MissileLaunchItemPhase> hiddenStates = SetsKt.setOf(Lost, Hidden);
   @JvmStatic
   private java.util.Set<MissileLaunchItemPhase> gunStatus = SetsKt.setOf(GunManualReady, GunManualFire, GunHidden, GunLost, GunHit, GunFire, GunStandBy);
   @JvmStatic
   public MissileLaunchItemPhase.Companion Companion = MissileLaunchItemPhase.Companion(null);

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @JvmStatic
   fun {
      try {
         val e: Field = MissileLaunchItemPhase.class.getDeclaredField("nextPhases")
         Intrinsics.checkExpressionValueIsNotNull(e, "nextPhases")
         e.setAccessible(true)
         val var3: Array<MissileLaunchItemPhase> = values()
         val var4: Int = var3.length

         repeat(var4) { var2 ->
            e.set(var3[var2], var3[var2].nexts())
         }
      } catch (var6: NoSuchFieldException) {
         throw RuntimeException(var6) as java.lang.Throwable
      } catch (var7: IllegalAccessException) {
         throw RuntimeException(var7) as java.lang.Throwable
      }
   }

   public fun toStringGUI(): String {
      return this.getGuiString()
   }

   public fun isBefore(that: MissileLaunchItemPhase): Boolean {
      return this.memberID < that.memberID
   }

   public fun isAfter(that: MissileLaunchItemPhase): Boolean {
      return this.memberID > that.memberID
   }

   init {
      this.memberID = memberID
      this.guiString = guiString
      this.nexts = nexts
      this.color = color.getRGB()
      this.nextPhases = SetsKt.emptySet()
   }

   public companion object {
      public final val hiddenStates: Set<MissileLaunchItemPhase>

      public final val gunStatus: Set<MissileLaunchItemPhase>

      public fun getType(ordinal: Int): MissileLaunchItemPhase {
         when (ordinal) {
            0 -> return MissileLaunchItemPhase.Add
            1 -> return MissileLaunchItemPhase.Standby
            2 -> return MissileLaunchItemPhase.Launching
            3 -> return MissileLaunchItemPhase.Launched
            4 -> return MissileLaunchItemPhase.Flying
            5 -> return MissileLaunchItemPhase.destroyed
            6 -> return MissileLaunchItemPhase.hit
            7 -> return MissileLaunchItemPhase.Hidden
            8 -> return MissileLaunchItemPhase.Lost
            9 -> throw IllegalArgumentException(
                  StringBuilder().append("invalid oridinal: ").append(ordinal).toString()
               ) as java.lang.Throwable
            10 -> return MissileLaunchItemPhase.GunStandBy
            11 -> return MissileLaunchItemPhase.GunFire
            12 -> return MissileLaunchItemPhase.GunHit
            13 -> return MissileLaunchItemPhase.GunLost
            14 -> return MissileLaunchItemPhase.GunHidden
            15 -> return MissileLaunchItemPhase.GunManualFire
            16 -> return MissileLaunchItemPhase.GunManualReady
            else -> throw IllegalArgumentException(
                  StringBuilder().append("invalid oridinal: ").append(ordinal).toString()
               ) as java.lang.Throwable
         }
      }
   }
}
```

## 简单方法（0个，getter/setter/短方法，折叠）
