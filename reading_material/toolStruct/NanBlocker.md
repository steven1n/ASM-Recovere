# 精读材料: NanBlocker
> 源文件: asm/toolStruct/NanBlocker.kt  总行数: 124

## 类声明
```
public class NanBlocker(prefix: String) : Closeable {
private final val nans: MutableList<Pair<String, StackTraceElement>>
public final val prefix: String
@JvmStatic
public NanBlocker.Companion Companion = NanBlocker.Companion(null);

@PublishedApi
```

## 算法密集方法（1个，建议逐行精读）

### `public class NanBlocker(prefix: String) : Closeable {`  (行 12-123, 112行)
```kotlin
public class NanBlocker(prefix: String) : Closeable {
   private final val nans: MutableList<Pair<String, StackTraceElement>>
   public final val prefix: String
   @JvmStatic
   public NanBlocker.Companion Companion = NanBlocker.Companion(null);

   @PublishedApi
   internal fun nan(name: String, at: StackTraceElement) {
      this.nans.add(TuplesKt.to(name, at))
   }

   public fun collect() {
      if (!this.nans.isEmpty()) {
         Logger.fatal("ASM 1.5.7a, those values are NaN")
         Logger.fatal(StringBuilder().append("prefix: ").append(this.prefix).toString())
         val var23: java.util.Iterator = this.nans.iterator()

         while (var23.hasNext()) {
            val var21: Pair = var23.next() as Pair
            Logger.fatal(StringBuilder().append("    '").append(var21.component1() as java.lang.String).append("' at ").append(var21.component2() as StackTraceElement).toString())
         }

         if (ASMDebug.INSTANCE.getNanCrashEnabled()) {
            val var7: StringBuilder = StringBuilder()
            val `$this$buildString`: StringBuilder = var7
            var var10000: StringBuilder = var7.append("ASM 1.5.7a, some values are NaN")
            StringsKt.appendln(var10000)
            var10000 = var7.append(StringBuilder().append("ASM prefix: ").append(this.prefix).toString())
            StringsKt.appendln(var10000)
            val var29: java.util.Iterator = this.nans.iterator()

            while (var29.hasNext()) {
               val var27: Pair = var29.next() as Pair
               var10000 = `$this$buildString`.append(StringBuilder().append("    '").append(var27.component1() as java.lang.String).append("' at ").append(var27.component2() as StackTraceElement).toString())
               StringsKt.appendln(var10000)
            }

            val var34: java.lang.String = var7.toString()
            throw RuntimeException(var34) as java.lang.Throwable
         }
      }
   }

   public override fun close() {
      this.collect()
   }

   init {
      Intrinsics.checkParameterIsNotNull(prefix, "prefix")
      super()
      this.prefix = prefix
      this.nans = ArrayList<>()
   }

   public companion object {
      public fun Double.nanBlocking(name: String, blocker: NanBlocker): Double {
         if (Double.isNaN(`$this$nanBlocking`)) {
            val var10002: Thread = Thread.currentThread()
            val var15: StackTraceElement = var10002.getStackTrace()[2]
            blocker.nan(name, var15)
         }

         return `$this$nanBlocking`
      }

      public fun Float.nanBlocking(name: String, blocker: NanBlocker): Float {
         if (Float.isNaN(`$this$nanBlocking`)) {
            val var10002: Thread = Thread.currentThread()
            val var11: StackTraceElement = var10002.getStackTrace()[2]
            blocker.nan(name, var11)
         }

         return `$this$nanBlocking`
      }

      public inline fun Double.nanBlocking(name: () -> String, blocker: NanBlocker): Double {
         if (Double.isNaN(`$this$nanBlocking`)) {
            val var10001: java.lang.String = name.invoke() as java.lang.String
            val var10002: Thread = Thread.currentThread()
            val var16: StackTraceElement = var10002.getStackTrace()[1]
            blocker.nan(var10001, var16)
         }

         return `$this$nanBlocking`
      }

      public inline fun Float.nanBlocking(name: () -> String, blocker: NanBlocker): Float {
         if (Float.isNaN(`$this$nanBlocking`)) {
            val var10001: java.lang.String = name.invoke() as java.lang.String
            val var10002: Thread = Thread.currentThread()
            val var12: StackTraceElement = var10002.getStackTrace()[1]
            blocker.nan(var10001, var12)
         }

         return `$this$nanBlocking`
      }

      public inline fun Vec3D.nanBlocking(name: (Vec3D) -> String, blocker: NanBlocker): Vec3D {
         if (!Double.isNaN(`$this$nanBlocking`.x)
            && !Double.isNaN(`$this$nanBlocking`.y)
            && !Double.isNaN(`$this$nanBlocking`.z)) {
            return `$this$nanBlocking`
         } else {
            val var10001: java.lang.String = name.invoke(`$this$nanBlocking`) as java.lang.String
            val var10002: Thread = Thread.currentThread()
            val var17: StackTraceElement = var10002.getStackTrace()[1]
            blocker.nan(var10001, var17)
            return `$this$nanBlocking`
         }
      }
   }
}
```

## 简单方法（0个，getter/setter/短方法，折叠）
