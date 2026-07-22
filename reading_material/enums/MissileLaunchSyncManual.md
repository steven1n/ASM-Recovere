# 精读材料: MissileLaunchSyncManual
> 源文件: asm/enums/MissileLaunchSyncManual.kt  总行数: 35

## 算法密集方法（1个，建议逐行精读）

### `public enum class MissileLaunchSyncManual(memberID: Int) {`  (行 3-34, 32行)
```kotlin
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
```

## 简单方法（0个，getter/setter/短方法，折叠）
