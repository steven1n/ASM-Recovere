package com.gitlab.minecraft_defense_force.asm

import cpw.mods.fml.client.event.ConfigChangedEvent.OnConfigChangedEvent
import cpw.mods.fml.common.event.FMLPreInitializationEvent
import cpw.mods.fml.common.eventhandler.SubscribeEvent
import java.io.File
import java.util.Arrays
import kotlin.jvm.internal.Intrinsics
import kotlin.properties.Delegates
import kotlin.properties.ReadWriteProperty
import net.minecraftforge.common.config.Configuration
import net.minecraftforge.common.config.Property

public object ASMConfigCore {
   public final lateinit var config: Configuration
      internal set

   public const val GENERAL: String = "general"

   public final lateinit var noneLookType: Set<String>
      private set

   public final var rsUptime: Int by Delegates.INSTANCE.notNull()
      public final get() {
         return rsUptime$delegate.getValue(this, $$delegatedProperties[0]) as java.lang.Number.intValue()
      }

      private final set(<set-?>) {
         rsUptime$delegate.setValue(this, $$delegatedProperties[0], Integer.valueOf(var1))
      }


   public final var rsUpdateCount: Int by Delegates.INSTANCE.notNull()
      public final get() {
         return rsUpdateCount$delegate.getValue(this, $$delegatedProperties[1]) as java.lang.Number.intValue()
      }

      private final set(<set-?>) {
         rsUpdateCount$delegate.setValue(this, $$delegatedProperties[1], Integer.valueOf(var1))
      }


   public final var rsLost: Int by Delegates.INSTANCE.notNull()
      public final get() {
         return rsLost$delegate.getValue(this, $$delegatedProperties[2]) as java.lang.Number.intValue()
      }

      private final set(<set-?>) {
         rsLost$delegate.setValue(this, $$delegatedProperties[2], Integer.valueOf(var1))
      }


   public final var teModelDrawDistanceSquared: Double by Delegates.INSTANCE.notNull()
      public final get() {
         return teModelDrawDistanceSquared$delegate.getValue(this, $$delegatedProperties[3]) as java.lang.Number.doubleValue()
      }

      private final set(<set-?>) {
         teModelDrawDistanceSquared$delegate.setValue(this, $$delegatedProperties[3], Double.valueOf(var1))
      }


   private final val defaultUndetectedEntities: Array<String>
   @JvmStatic
   public ASMConfigCore INSTANCE = ASMConfigCore();

   public fun loadConfig(event: FMLPreInitializationEvent) {

      try {
         config = Configuration(
            event.getSuggestedConfigurationFile(),
            "1.0.0",
            true
         )
         this.initConfig()
         this.syncConfig()
      } catch (var5: Exception) {
         try {
            event.getSuggestedConfigurationFile().delete()
            config = Configuration(
               event.getSuggestedConfigurationFile(),
               "1.0.0",
               true
            )
            this.initConfig()
            this.syncConfig()
         } catch (exceptionx: Exception) {
            throw RuntimeException(exceptionx) as java.lang.Throwable
         }
      }
   }

   public fun addNoneLookType(newName: String) {
      val prop: Property = config.get("general", "undetectedEntities", defaultUndetectedEntities)
      val base: Array<java.lang.String> = prop.getStringList()
      val var10000: Array<Any> = Arrays.copyOf(base, base.length + 1)
      val var4: Array<java.lang.String> = var10000 as Array<java.lang.String>
      (var10000 as Array<java.lang.String>)[ArraysKt.getLastIndex(var10000 as Array<java.lang.String>)] = newName
      prop.set(var4)
      this.syncConfig()
   }

   public fun removeNoneLookType(removeName: String) {
      val prop: Property = config.get("general", "undetectedEntities", defaultUndetectedEntities)
      var oldLen: Int = 0

      while (true) {
         if (prop.getStringList().length == oldLen) {
            this.syncConfig()
            return
         }

         val base: Array<java.lang.String> = prop.getStringList()
         val var5: Array<java.lang.String> = arrayOfNulls(base.length - 1)
         val index: Int = ArraysKt.indexOf(base, removeName)
         System.arraycopy(base, 0, var5, 0, index)
         System.arraycopy(base, index + 1, var5, index, var5.length - index)
         prop.set(var5)
         oldLen = var5.length
      }
   }

   private fun initConfig() {
      config.addCustomCategoryComment("general", "A settings of Aegis System Mod.")
   }

   private fun syncConfig() {
      val var10000: Array<java.lang.String> = config.getStringList("undetectedEntities", "general", defaultUndetectedEntities, "entities who radar shouldn't see")
      noneLookType = ArraysKt.toSet(var10000)
      this.rsUptime = config.getInt("updateAllEachTick", "general", 10, 0, 127, "Radar update the entities data each N tick")
      this.rsUpdateCount = config.getInt("maxLoadEntityCountInATick", "general", 1000, 0, 32767, "Radar load N entity in a tick")
      this.rsLost = config.getInt("updateCountToLost", "general", 4, 0, 127, "Radar make lost a entity when It's passed N update until couldn't see.")
      val var10001: Property = config.get("teModelDrawDistance", "general", 256.0, "The tile entity models are drawn if you are closer than this distance")
      this.teModelDrawDistanceSquared = Math.pow(var10001.getDouble(), (double)2)
      config.save()
   }

   public object EventHandler {
      @SubscribeEvent
      public fun onConfigChangedEvent(e: OnConfigChangedEvent) {
         Logger.info("onConfigChangedEvent caught")
         if (Intrinsics.areEqual(e.modID, "AegisSystemMod")) {
            ASMConfigCore.access$syncConfig(ASMConfigCore.INSTANCE)
         }
      }
   }
}
