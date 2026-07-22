# 精读材料: MissileUpdateItem
> 源文件: asm/toolStruct/MissileUpdateItem.kt  总行数: 91

## 类声明
```
public class MissileUpdateItem(missile: EntityMissile, targetPos: Vec3D) : java.lang.Comparable<MissileUpdateItem> {
public final var targetPos: Vec3D
private set

public final var yLessThanMinus400At: Long
internal set

public final var interval: Int
```

## 算法密集方法（1个，建议逐行精读）

### `public class MissileUpdateItem(missile: EntityMissile, targetPos: Vec3D) : java.lang.Comparable<MissileUpdateItem> {`  (行 9-90, 82行)
```kotlin
public class MissileUpdateItem(missile: EntityMissile, targetPos: Vec3D) : java.lang.Comparable<MissileUpdateItem> {
   public final var targetPos: Vec3D
      private set

   public final var yLessThanMinus400At: Long
      internal set

   public final var interval: Int
      internal set

   public final var upDateCount: Int
      internal set

   public final var timeToCollision: Int
      internal set

   public final var speedAtCollision: Double
      internal set

   public final var needUpdate: Boolean
      internal set

   public final var flag: Boolean
      internal set

   public final val missile: EntityMissile

   private fun createDebugPointName(li: MissileLaunchingItem, cd: TileUYK43_CD): String {
      return if (li.getTargetIsEntity())
         StringBuilder().append(li.getMissileTrNo(cd.getErAccess())).append('→').append(li.getTrackNumber()).toString()
         else
         StringBuilder().append(li.getMissileTrNo(cd.getErAccess())).append("→Pos").toString()
      }

   public fun setTargetPosCli(targetPos: Vec3D) {
      this.targetPos = targetPos
   }

   public fun setTargetPos(targetPos: Vec3D, tileCD: TileUYK43_CD) {
      this.targetPos = targetPos
      this.updateDebugPoint(tileCD)
   }

   public fun updateDebugPoint(tileCD: TileUYK43_CD) {
      val li: MissileLaunchingItem = this.missile.getLaunchingItem$ASM__1_7_10_()
      if (li != null && li.getTargetIsEntity()) {
         tileCD.getErAccess().setDebugPoint(StringBuilder().append("Missile.targetPos.").append(MissileId.toString-impl(li.getMissileId())).toString(), this.targetPos, this.createDebugPointName(li, tileCD))
      }
   }

   public open operator fun compareTo(o: MissileUpdateItem): Int {
      return Integer.compare(this.timeToCollision, o.timeToCollision)
   }

   public fun destroy() {
      val li: MissileLaunchingItem = this.missile.getLaunchingItem$ASM__1_7_10_()
      val tileCD: TileUYK43_CD = this.missile.getTileCD()
      if (li != null && tileCD != null) {
         tileCD.getErAccess().removeDebugPoint(StringBuilder().append("Missile.targetPos.").append(MissileId.toString-impl(li.getMissileId())).toString())
      }
   }

   public override fun toString(): String {
      return StringBuilder().append("MissileUpdateItem(missile=").append(this.missile).append(", targetPos=").append(this.targetPos).append(", interval=").append(this.interval).append(", upDateCount=").append(this.upDateCount).append(", timeToCollision=").append(this.timeToCollision).append(", speedAtCollision=").append(this.speedAtCollision).append(", needUpdate=").append(this.needUpdate).append(", flag=").append(this.flag).append(')').toString()
   }

   init {
      Intrinsics.checkParameterIsNotNull(missile, "missile")
      Intrinsics.checkParameterIsNotNull(targetPos, "targetPos")
      super()
      this.missile = missile
      this.yLessThanMinus400At = -1L
      this.interval = 50
      this.timeToCollision = Integer.MAX_VALUE
      this.needUpdate = true
      this.targetPos = targetPos
      val var10000: TileUYK43_CD = this.missile.getTileCD()
      if (var10000 != null) {
         this.updateDebugPoint(var10000)
      }
   }
}
```

## 简单方法（0个，getter/setter/短方法，折叠）
