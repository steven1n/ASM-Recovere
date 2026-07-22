package com.gitlab.minecraft_defense_force.asm.debug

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
