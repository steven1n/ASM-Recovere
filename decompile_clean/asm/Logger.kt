package com.gitlab.minecraft_defense_force.asm

import cpw.mods.fml.common.event.FMLPreInitializationEvent
import java.util.Arrays
import kotlin.jvm.internal.Intrinsics
import kotlin.reflect.KClass
import org.apache.logging.log4j.LogManager

public object Logger {
   public final lateinit var logger: org.apache.logging.log4j.Logger
      internal set

   @JvmStatic
   public Logger INSTANCE = Logger();

   @JvmStatic
   public fun get(): org.apache.logging.log4j.Logger {
      val var10000: org.apache.logging.log4j.Logger = LogManager.getLogger(StringBuilder().append("AegisSystemMod/").append(Logger.getCallerClassSimpleName(2)).toString())
      if (var10000 == null) {
         Intrinsics.throwNpe()
      }

      return var10000
   }

   @JvmStatic
   public fun getCallerClassSimpleName(index: Int): String {
      val var10000: StackTraceElement = java.lang.Throwable().getStackTrace()[index]
      val name: java.lang.String = var10000.getClassName()
      val var2: Class = Class.forName(name)
      val var3: java.lang.String
      if (JvmClassMappingKt.getKotlinClass(var2).isCompanion()) {
         var3 = StringsKt.substringBeforeLast$default(StringsKt.substringAfterLast$default(name, '.', null, 2, null), '$', null, 2, null)
      } else {
         var3 = StringsKt.substringAfterLast$default(name, '.', null, 2, null)
      }

      return var3
   }

   @JvmStatic
   public fun registry(e: FMLPreInitializationEvent) {
      val var10000: org.apache.logging.log4j.Logger = e.getModLog()
      logger = var10000
   }

   @JvmStatic
   public fun info(s: String) {
      logger.info(s)
   }

   @JvmStatic
   public fun info(s: String, vararg params: Any) {
      logger.info(s, Arrays.copyOf(params, params.length))
   }

   @JvmStatic
   public fun warn(s: String) {
      logger.warn(s)
   }

   @JvmStatic
   public fun warn(s: String, vararg params: Any) {
      logger.warn(s, Arrays.copyOf(params, params.length))
   }

   @JvmStatic
   public fun trace(s: String) {
      logger.trace(s)
   }

   @JvmStatic
   public fun trace(s: String, vararg params: Any) {
      logger.trace(s, Arrays.copyOf(params, params.length))
   }

   @JvmStatic
   public fun fatal(s: String) {
      logger.fatal(s)
   }

   @JvmStatic
   public fun fatal(s: String, vararg params: Any) {
      logger.fatal(s, Arrays.copyOf(params, params.length))
   }

   @JvmStatic
   public fun debug(s: String) {
      logger.debug(s)
   }

   @JvmStatic
   public fun debug(s: String, vararg params: Any) {
      logger.debug(s, Arrays.copyOf(params, params.length))
   }

   @JvmStatic
   public fun error(s: String) {
      logger.error(s)
   }

   @JvmStatic
   public fun error(s: String, vararg params: Any) {
      logger.error(s, Arrays.copyOf(params, params.length))
   }
}
