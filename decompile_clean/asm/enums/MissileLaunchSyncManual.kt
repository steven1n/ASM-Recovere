package com.gitlab.minecraft_defense_force.asm.enums

public enum class MissileLaunchSyncManual(memberID: Int) {
   Assign,
   Cancel,
   Destroy,
   Clean,
   Fire,
   FireRecommendingOnly,
   Salvo;

   public final val memberID: Int
   @JvmStatic
   public MissileLaunchSyncManual.Companion Companion = MissileLaunchSyncManual.Companion(null);

   init {
      this.memberID = memberID
   }

   public companion object {
      public fun getMode(ordinal: Int): MissileLaunchSyncManual {
         when (ordinal) {
            0 -> return MissileLaunchSyncManual.Assign
            1 -> return MissileLaunchSyncManual.Cancel
            2 -> return MissileLaunchSyncManual.Destroy
            3 -> return MissileLaunchSyncManual.Clean
            4 -> return MissileLaunchSyncManual.Fire
            5 -> return MissileLaunchSyncManual.FireRecommendingOnly
            6 -> return MissileLaunchSyncManual.Salvo
            else -> return MissileLaunchSyncManual.Assign
         }
      }
   }
}
