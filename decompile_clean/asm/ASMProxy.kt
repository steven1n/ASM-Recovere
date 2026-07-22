package com.gitlab.minecraft_defense_force.asm

import com.gitlab.minecraft_defense_force.asm.radarEntity.client.ClientEntityRadarAccess
import com.gitlab.minecraft_defense_force.asm.toolStruct.EntityBasicInfo
import java.util.HashMap
import java.util.HashSet
import kotlin.jvm.internal.Intrinsics
import net.minecraft.entity.player.EntityPlayer
import net.minecraft.world.World

public abstract class ASMProxy {
   @JvmField
   public final var dateInit: Boolean
      private set

   public final lateinit var radarData: ClientEntityRadarAccess
      private set

   public final val dataAddUPIDTr: HashMap<Int, EntityBasicInfo> = HashMap()
   public final val noneAssignEntityType: HashSet<String> = HashSet(3)
   private final var _theWorld: World?

   public open fun init() {
      this.radarData = ClientEntityRadarAccess()
   }

   public abstract fun initTheWorld() {
   }

   public abstract val player: EntityPlayer?

   public abstract fun setReset() {
   }

   public fun hasTheWorld(): Boolean {
      return this._theWorld != null
   }

   public fun resetTheWorld() {
      this._theWorld = null as World
   }

   public final var theWorld: World
      public final get() {
         if (this._theWorld == null) {
            Logger.error("AP non world")
            this.initTheWorld()
            if (this._theWorld == null) {
               Logger.error("AP non world(2)")
            }
         }

         if (this._theWorld != null) {
            return this._theWorld
         } else {
            throw NotImplementedError("initTheWorld don't set world") as java.lang.Throwable
         }
      }

      public final set(value) {
         this._theWorld = value
      }


   public abstract fun sendChatMessage(st: String) {
   }

   public abstract fun sendChatMessage(st: String, EP: EntityPlayer) {
   }

   public open fun registerRenderer() {
   }

   public abstract fun setUpdate() {
   }
}
