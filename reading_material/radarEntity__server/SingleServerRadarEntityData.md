# 精读材料: SingleServerRadarEntityData
> 源文件: asm/radarEntity/server/SingleServerRadarEntityData.kt  总行数: 396

## 类声明
```
public class SingleServerRadarEntityData(trAlly: EntityBasicInfo,
riders: ArrayList<EntityBasicInfo>,
entity: Entity,
era: ServerEntityRadarAccess,
entityName: String = EntityRadar.INSTANCE.getEntityNameForAssign(entity)
)
```

## 算法密集方法（1个，建议逐行精读）

### `public fun update(update: SingleServerRadarEntityData, radarData: ServerEntityRadarAccess) {`  (行 63-83, 21行)
```kotlin
   public fun update(update: SingleServerRadarEntityData, radarData: ServerEntityRadarAccess) {
      this.setAlly(update.getAlly())
      this.spd = update.spd
      this.rider = update.rider
      this.entityHeight = update.getEntityHeight()
      var var9: ComplexServerRadarEntityData
      if (update.registerComplex != null) {
         var9 = radarData.getEntityDataFromTrack(update.registerComplex.getTrNo())
         if (var9 !is ComplexServerRadarEntityData) {
            var9 = null
         }

         var9 = var9
      } else {
         var9 = null
      }

      if (var9 != null) {
         var9.registerEntity(this)
      }
   }
```

## 简单方法（8个，getter/setter/短方法，折叠）
- `public open set(value) {` (行25)
- `public fun isLost(): Boolean {` (行307)
- `public fun updateRiders(rider1: List<EntityBasicInfo>, time: Long) {` (行312)
- `public override fun toString(): String {` (行320)
- `public override fun realEntityPos(world: World): Vec3D {` (行324)
- `public override fun realEntityMotion(world: World): Vec3D {` (行336)
- `public override fun realEntities(world: World): List<Entity> {` (行348)
- `public override fun sync(radarData: ServerEntityRadarAccess) {` (行352)
