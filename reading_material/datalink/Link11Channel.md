# 精读材料: Link11Channel
> 源文件: asm/datalink/Link11Channel.kt  总行数: 59

## 类声明
```
public class Link11Channel(masterCD: TileUYK43_CD) {
public final val participated: ArrayList<ILink11Member>
public final val masterCD: TileUYK43_CD

public final val participatedSize: Int
```

## 算法密集方法（1个，建议逐行精读）

### `public class Link11Channel(masterCD: TileUYK43_CD) {`  (行 9-58, 50行)
```kotlin
public class Link11Channel(masterCD: TileUYK43_CD) {
   public final val participated: ArrayList<ILink11Member>
   public final val masterCD: TileUYK43_CD

   public final val participatedSize: Int
      public final get() {
         return this.participated.size()
      }


   public fun joinChannel(join: ILink11Member) {
      if (join is TileUYK43_CD
         && !join as TileUYK43_CD.func_145831_w().field_72995_K
         )
       {
         join as TileUYK43_CD.setErAccess(this.masterCD.getErAccess())
      }

      this.participated.add(join)
   }

   public fun withdrawalChannel(withdrawal: ILink11Member) {
      if (withdrawal is TileUYK43_CD) {
         withdrawal as TileUYK43_CD.setErAccess(ServerEntityRadarAccess(withdrawal as TileUYK43_CD))
      }

      this.participated.remove(withdrawal)
   }

   public fun withdrawlAll(masterCD: TileUYK43_CD) {
      if (Intrinsics.areEqual(this.masterCD, masterCD)) {
         val var3: java.util.Iterator = this.participated.iterator()

         while (var3.hasNext()) {
            val menber: ILink11Member = var3.next() as ILink11Member
            if (!Intrinsics.areEqual(menber, masterCD)) {
               menber.setLink11SettingForcibly(Link11Mode.Single, 0)
            }
         }
      }
   }

   init {
      Intrinsics.checkParameterIsNotNull(masterCD, "masterCD")
      super()
      this.masterCD = masterCD
      this.participated = ArrayList<>()
      this.participated.add(this.masterCD)
   }
}
```

## 简单方法（0个，getter/setter/短方法，折叠）
