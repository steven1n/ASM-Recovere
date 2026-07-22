# 精读材料: ASMDebugType
> 源文件: asm/debug/ASMDebugType.kt  总行数: 39

## 算法密集方法（1个，建议逐行精读）

### `public enum class ASMDebugType(debugTypeId: Int, description: String) {`  (行 3-38, 36行)
```kotlin
public enum class ASMDebugType(debugTypeId: Int, description: String) {
   MissileFlightLog,
   AddTargetLimitFree,
   MissileChatLog,
   ComplexDebugGui,
   NaNCrash,
   DebugNewGui;

   public final val debugTypeId: Int
   public final val description: String
   @JvmStatic
   public ASMDebugType.Companion Companion = ASMDebugType.Companion(null);

   init {
      this.debugTypeId = debugTypeId
      this.description = description
   }

   public companion object {
      public fun getDebugTypeFromInt(debugTypeId: Int): ASMDebugType {
         var var10000: ASMDebugType
         when (debugTypeId) {
            0 -> var10000 = ASMDebugType.MissileFlightLog
            1, 5, 6, 7, 8, 10 -> throw IllegalArgumentException("ASMDebugType getType Argument is Illegal") as java.lang.Throwable
            2 -> var10000 = ASMDebugType.AddTargetLimitFree
            3 -> var10000 = ASMDebugType.MissileChatLog
            4 -> var10000 = ASMDebugType.ComplexDebugGui
            9 -> var10000 = ASMDebugType.NaNCrash
            11 -> var10000 = ASMDebugType.DebugNewGui
            else -> throw IllegalArgumentException("ASMDebugType getType Argument is Illegal") as java.lang.Throwable
         }

         return var10000
      }
   }
}
```

## 简单方法（0个，getter/setter/短方法，折叠）
