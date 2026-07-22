package com.gitlab.minecraft_defense_force.asm

import com.gitlab.minecraft_defense_force.asm.debug.ASMDebugType
import kotlin.jvm.functions.Function0
import kotlin.jvm.internal.Intrinsics

public object ASMDebug {
   public final var missileFlightLogEnabled: Boolean
      internal set

   public final var AddTargetLimitFreeEnabled: Boolean
      internal set

   public final var missileChatLogEnabled: Boolean
      internal set

   public final var complexDebugGuiEnabled: Boolean
      internal set

   public final var nanCrashEnabled: Boolean = isDebugRun
      internal set

   public final var debugNewGuiEnabled: Boolean
      internal set

   @JvmStatic
   public ASMDebug INSTANCE = ASMDebug();

   public fun init() {
   }

   public inline fun missileFlightLog(block: () -> Unit) {
      if (this.getMissileFlightLogEnabled()) {
         block.invoke()
      }
   }

   public inline fun addTargetLimitFree(block: () -> Unit) {
      if (this.getAddTargetLimitFreeEnabled()) {
         block.invoke()
      }
   }

   public inline fun missileChatLog(block: () -> Unit) {
      if (this.getMissileChatLogEnabled()) {
         block.invoke()
      }
   }

   public inline fun complexDebugGui(block: () -> Unit) {
      if (this.getComplexDebugGuiEnabled()) {
         block.invoke()
      }
   }

   public inline fun nanCrash(block: () -> Unit) {
      if (this.getNanCrashEnabled()) {
         block.invoke()
      }
   }

   public inline fun debugNewGui(block: () -> Unit) {
      if (this.getDebugNewGuiEnabled()) {
         block.invoke()
      }
   }

   public fun setDebugEnabled(type: ASMDebugType, authority: Boolean) {
      when (ASMDebug$WhenMappings.$EnumSwitchMapping$0[type.ordinal()]) {
         1 -> missileFlightLogEnabled = authority
         2 -> AddTargetLimitFreeEnabled = authority
         3 -> missileChatLogEnabled = authority
         4 -> complexDebugGuiEnabled = authority
         5 -> nanCrashEnabled = authority
         6 -> debugNewGuiEnabled = authority
         else -> {}
      }
   }

   public fun getDebugEnabled(type: ASMDebugType): Boolean {
var var10000: Boolean
      when (ASMDebug$WhenMappings.$EnumSwitchMapping$1[type.ordinal()]) {
         1 -> var10000 = missileFlightLogEnabled
         2 -> var10000 = AddTargetLimitFreeEnabled
         3 -> var10000 = missileChatLogEnabled
         4 -> var10000 = complexDebugGuiEnabled
         5 -> var10000 = nanCrashEnabled
         6 -> var10000 = debugNewGuiEnabled
         else -> throw NoWhenBranchMatchedException()
      }

      return var10000
   }
}
