# 精读材料: MissileLaunchingItemTcTM
> 源文件: asm/toolStruct/MissileLaunchingItemTcTM.kt  总行数: 133

## 类声明
```
public class MissileLaunchingItemTcTM : MissileLaunchingItem {
public final var waypoints: MutableList<Vec3D> = ArrayList() as java.util.List
internal set

public final var nextWaypointIndex: Int
internal set

protected open val tag: Int = 1
```

## 算法密集方法（2个，建议逐行精读）

### `public override fun writeData(out: DataOutput) {`  (行 58-85, 28行)
```kotlin
   public override fun writeData(out: DataOutput) {
      out.writeByte(1)
      val var10000: LaunchingItemWeaponType = this.getLaunchingItemWeaponType()
      if (!Intrinsics.areEqual(if (var10000 != null)
            var10000.getMissileType()
            else
            null, MissileType.TcTM)) {
         throw IllegalStateException(
            "launchingItemWeaponType for MissileLaunchingItemTcTM must be TcTM".toString()
         ) as java.lang.Throwable
      } else {
         InlineTypesKt.writeMissileId-NIApQ8w(out, this.getMissileId())
         out.writeByte(this.getPhase().getMemberID())
         val var10001: Ally = this.getTargetEntityAllyBuff()
         out.writeByte(if (var10001 != null) var10001.getMemberID() else -2)
         out.writeInt(this.getEntityMissileId())
         out.writeBoolean(this.isRecommendingFire())
         this.getTarget().writeData(out)
         val var10: DataOutput = out
         val var11: java.util.Collection = this.waypoints
         out.writeInt(this.waypoints.size())
         val var5: java.util.Iterator = var11.iterator()

         while (var5.hasNext()) {
            UtilKt.writeVec3D(var10, var5.next() as Vec3D)
         }
      }
   }
```

### `public fun readDataMain(input: DataInput): MissileLaunchingItem {`  (行 105-130, 26行)
```kotlin
      public fun readDataMain(input: DataInput): MissileLaunchingItem {
         val type: LaunchingItemWeaponMissile = LaunchingItemWeaponMissile(MissileType.TcTM)
         val id: Int = InlineTypesKt.readMissileId(input)
         val phase: MissileLaunchItemPhase = MissileLaunchItemPhase.Companion.getType(input.readByte())
         val targetEntityAllyBuff: Ally = Ally.Companion.getFFFromInt(input.readByte())
         val entityMissileId: Int = input.readInt()
         val isRecommendingFire: Boolean = input.readBoolean()
         val target: MissileTarget = MissileTarget.Companion.readData(input)
         val waypoints: java.util.List = ArrayList()
         val var22: DataInput = input
         val `size$iv`: Int = input.readInt()
         var var27: Int = 0

         for (var15 in `size$iv`..var27) {
            waypoints.add(UtilKt.readVec3D(var22))
         }

         val var24: MissileLaunchingItemTcTM = MissileLaunchingItemTcTM(target, id, true, null)
         var24.setPhase(phase)
         var24.setTargetEntityAllyBuff(targetEntityAllyBuff)
         var24.setLaunchingItemWeaponType(type)
         var24.setEntityMissileId(entityMissileId)
         var24.setRecommendingFire(isRecommendingFire)
         var24.setWaypoints(waypoints)
         return var24
      }
```

## 简单方法（6个，getter/setter/短方法，折叠）
- `public override fun setMissile(EM1: EntityMissile) {` (行27)
- `public override fun setLaunched(EM: EntityMissile) {` (行38)
- `public override fun updateToLI(toLI: MissileLaunchingItem): MissileLaunchingItem {` (行46)
- `public override fun destroy() {` (行53)
- `fun MissileLaunchingItemTcTM(target: MissileTarget, missilegId: Int, isRemote: Boolean) {` (行87)
- `public constructor(launchingItem: MissileLaunchingItem) : Intrinsics.checkParameterIsNotNull(launchingItem, "launchingItem") {` (行91)
