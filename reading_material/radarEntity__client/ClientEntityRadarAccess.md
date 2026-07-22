# 精读材料: ClientEntityRadarAccess
> 源文件: asm/radarEntity/client/ClientEntityRadarAccess.kt  总行数: 123

## 类声明
```
public class ClientEntityRadarAccess : CommonEntityRadarAccess, IEntityRadarAccess<ClientRadarEntityData> {
public open lateinit var radarSearchPosition: Vec3I
internal final set

public open var dataUpdate: Boolean
internal final set

private final val entityByTrackNo: HashMap<Int, ClientRadarEntityData> = HashMap(300)
```

## 算法密集方法（1个，建议逐行精读）

### `public fun onRadarDataNewMessage(entityList: List<ClientRadarEntityData>, debugPoints: List<DebugPointData>, radarSearchPosition: Vec3I?) {`  (行 59-87, 29行)
```kotlin
   public fun onRadarDataNewMessage(entityList: List<ClientRadarEntityData>, debugPoints: List<DebugPointData>, radarSearchPosition: Vec3I?) {
      this.clearRadarData()
      if (radarSearchPosition != null) {
         this.setRadarSearchPosition(radarSearchPosition)
      }

      var var6: java.util.Iterator = entityList.iterator()

      while (var6.hasNext()) {
         var6.next() as ClientRadarEntityData.bindFor(this)
      }

      var6 = entityList.iterator()

      while (var6.hasNext()) {
         this.addRadarEntity(var6.next() as ClientRadarEntityData)
      }

      var6 = entityList.iterator()

      while (var6.hasNext()) {
         val var19: ClientRadarEntityData = var6.next() as ClientRadarEntityData
         var19.update(var19)
      }

      ModAegisSystem.Companion.getProxy()
         .dateInit = true
      super.setDebugPoints(debugPoints)
   }
```

## 简单方法（10个，getter/setter/短方法，折叠）
- `public open val listRMED: MutableSet<ComplexClientRadarEntityData> = LinkedHashSet() as java.util.Set` (行24)
- `public open fun getEntityDataFromTrack(trackNo: Int): ClientRadarEntityData? {` (行33)
- `public open fun addRadarEntity(entity: ClientRadarEntityData) {` (行37)
- `public override fun lostRadarEntityByTrack(trackNo: Int) {` (行45)
- `public override fun containsEntityByTrack(trackNo: Int): Boolean {` (行55)
- `private fun clearRadarData() {` (行89)
- `public override operator fun equals(other: Any?): Boolean {` (行94)
- `public override fun hashCode(): Int {` (行99)
- `public fun sendRadarDataNewMessageTo(playerMP: EntityPlayerMP) {` (行105)
- `fun lostRadarEntity(entity: ClientRadarEntityData) {` (行119)
