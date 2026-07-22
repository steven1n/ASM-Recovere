package com.gitlab.minecraft_defense_force.asm.enums

public enum class MissileLaunchSyncAuto(memberID: Int) {
   Add,
   Update,
   Del;

   public final val memberID: Int
   @JvmStatic
   public MissileLaunchSyncAuto.Companion Companion = MissileLaunchSyncAuto.Companion(null);

   init {
      this.memberID = memberID
   }

   public companion object {
      public fun getMode(ordinal: Int): MissileLaunchSyncAuto {
         when (ordinal) {
            0 -> return MissileLaunchSyncAuto.Add
            1 -> return MissileLaunchSyncAuto.Update
            2 -> return MissileLaunchSyncAuto.Del
            else -> return MissileLaunchSyncAuto.Add
         }
      }
   }
}
