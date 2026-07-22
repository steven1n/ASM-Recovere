# 精读材料: MissileQueItem
> 源文件: asm/missile/MissileQueItem.kt  总行数: 43

## 类声明
```
public class MissileQueItem(missileID: MissileId, target: MissileTarget, tileCD: TileUYK43_CD, tileV: TileVLS, Cell: Int, type: LaunchableMissileType?) : MissileQueItem(
missileID, target, tileCD, tileV, Cell, type
```

## 算法密集方法（1个，建议逐行精读）

### `public class MissileQueItem(missileID: MissileId, target: MissileTarget, tileCD: TileUYK43_CD, tileV: TileVLS, Cell: Int, type: LaunchableMissileType?) : MissileQueItem(`  (行 8-42, 35行)
```kotlin
public class MissileQueItem(missileID: MissileId, target: MissileTarget, tileCD: TileUYK43_CD, tileV: TileVLS, Cell: Int, type: LaunchableMissileType?) : MissileQueItem(
      missileID, target, tileCD, tileV, Cell, type
   ) {
   private final val cell: Int
   private final var wait: Int
   private final val missileID: MissileId
   private final val target: MissileTarget
   private final val tileCD: TileUYK43_CD
   private final val tileV: TileVLS
   private final val type: LaunchableMissileType?

   public fun tick() {
      val var1: Int = this.wait
      this.wait += -1
      if (this.wait <= 0) {
         if (this.target is MissileTargetEntityServer) {
            this.tileCD.launchSer-z0bKyrA(this.tileV, this.missileID, this.target as MissileTargetEntityServer.getTarget(), this.cell, this.type)
         } else if (this.target is MissileTargetPosition) {
            this.tileCD.launchSer-X-OsdEY(this.tileV, this.missileID, this.target as MissileTargetPosition.getTarget(), this.cell, this.type)
         }

         this.tileCD.removeMQI(this)
      }
   }

   fun MissileQueItem(missileID: Int, target: MissileTarget, tileCD: TileUYK43_CD, tileV: TileVLS, Cell: Int, type: LaunchableMissileType) {
      this.missileID = missileID
      this.target = target
      this.tileCD = tileCD
      this.tileV = tileV
      this.type = type
      this.cell = Cell
      this.wait = 80
   }
}
```

## 简单方法（0个，getter/setter/短方法，折叠）
