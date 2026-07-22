# 精读材料: MissileLaunchSyncAuto
> 源文件: asm/enums/MissileLaunchSyncAuto.kt  总行数: 27

## 算法密集方法（1个，建议逐行精读）

### `public enum class MissileLaunchSyncAuto(memberID: Int) {`  (行 3-26, 24行)
```kotlin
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
```

## 简单方法（0个，getter/setter/短方法，折叠）
