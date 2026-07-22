# 精读材料: ServerEntityRadarAccess
> 源文件: asm/radarEntity/server/ServerEntityRadarAccess.kt  总行数: 325

## 类声明
```
public class ServerEntityRadarAccess : CommonEntityRadarAccess, IEntityRadarAccess<ServerRadarEntityData> {
public open lateinit var radarSearchPosition: Vec3I
internal final set

public open var dataUpdate: Boolean
internal final set

internal final var isUpdatedAllEntities: Boolean = true
```

## 算法密集方法（2个，建议逐行精读）

### `public override fun lostRadarEntityByTrack(trackNo: Int) {`  (行 185-204, 20行)
```kotlin
   public override fun lostRadarEntityByTrack(trackNo: Int) {
      val var10000: ServerRadarEntityData = this.entityByTrackNo.get(Integer.valueOf(trackNo)) as ServerRadarEntityData
      if (var10000 != null) {
         var10000.lost()
         this.entityByTrackNo.remove(Integer.valueOf(trackNo))
         if (var10000 is SingleServerRadarEntityData) {
            this.entityByEntityId.remove(Integer.valueOf(var10000 as SingleServerRadarEntityData.getEntityID()))
         } else if (var10000 is ComplexServerRadarEntityData) {
            this.getListRMED().remove(var10000)
            val var4: java.util.Iterator = var10000 as ComplexServerRadarEntityData.getEntityList().iterator()

            while (var4.hasNext()) {
               this._onModificationEntity.invoke(var4.next() as SingleServerRadarEntityData)
            }
         }

         this._onRemoveEntity.invoke(var10000)
         var10000.onRemove()
      }
   }
```

### `public constructor() : EventHandler.addInstance(this)`  (行 247-269, 23行)
```kotlin
   public constructor() : EventHandler.addInstance(this)
   public constructor(tileCD: TileUYK43_CD) : Intrinsics.checkParameterIsNotNull(tileCD, "tileCD") {
      super()
      this.isUpdatedAllEntities = true
      this.updateAllEntityListCnt = ASMConfigCore.INSTANCE.rsUptime
      this.addedEntityList = ArrayList<>()
      this.updateEntityList = ArrayList<>()
      this.delEntityList = ArrayList<>()
      this.shareRequestedPlayers = ArrayList<>()
      this.entityByEntityId = HashMap<>(300)
      this.entityByTrackNo = HashMap<>(300)
      this.listRMED = LinkedHashSet<>()
      this._onAddEntity = Subject<>()
      this.onAddEntity$delegate = this._onAddEntity
      this._onModificationEntity = Subject<>()
      this.onModificationEntity$delegate = this._onModificationEntity
      this._onRemoveEntity = Subject<>()
      this.onRemoveEntity$delegate = this._onRemoveEntity
      this.entityBasicInfoByEntityId = HashMap<>(300)
      this._recorders = ArrayList<>()
      this.tileCD = tileCD
      this.radarSearchPosition = vec
   }
```

## 简单方法（31个，getter/setter/短方法，折叠）
- `private final val _onAddEntity: Subject<ServerRadarEntityData> = Subject()` (行52)
- `private final val _onModificationEntity: Subject<ServerRadarEntityData> = Subject()` (行60)
- `private final val _onRemoveEntity: Subject<ServerRadarEntityData> = Subject()` (行68)
- `private final val _recorders: MutableList<RadarDataRecorder> = ArrayList() as java.util.List` (行77)
- `public open get() {` (行85)
- `public fun clearNowRadarData() {` (行92)
- `public final get() {` (行102)
- `public fun radarDataRequestShare(playerMP: EntityPlayerMP) {` (行107)
- `public fun radarDataRequestShare(playerMPs: Collection<EntityPlayerMP>) {` (行111)
- `public fun radarDataUnRequest(playerMP: EntityPlayerMP) {` (行121)
- `public fun radarDataAllUnRequest() {` (行125)
- `public fun sendRadarDataNewMessageTo(playerMP: EntityPlayerMP) {` (行129)
- `public override fun getUpdateMap(): Map<String, DebugPointData?> {` (行140)
- `public fun getEntityDataFromEntity(entityId: Int, notFoundError: Boolean = true): SingleServerRadarEntityData? {` (行144)
- `public open fun getEntityDataFromTrack(trackNo: Int): ServerRadarEntityData? {` (行157)
- `public fun createComplex(entities: Iterable<SingleServerRadarEntityData>): ComplexServerRadarEntityData {` (行161)
- `public open fun addRadarEntity(entity: ServerRadarEntityData) {` (行173)
- `public override fun containsEntityByTrack(trackNo: Int): Boolean {` (行206)
- `public fun containsEntityByEntityId(entityId: Int): Boolean {` (行210)
- `public fun getEntityBasicInfo(entityId: Int): EntityBasicInfo? {` (行214)
- `public fun setEntityBasicInfo(entityId: Int, info: EntityBasicInfo) {` (行218)
- `public final get() {` (行223)
- `public fun addRecorder(recorder: RadarDataRecorder) {` (行228)
- `public fun removeRecorder(recorder: RadarDataRecorder) {` (行232)
- `public override operator fun equals(other: Any?): Boolean {` (行236)
- `public override fun hashCode(): Int {` (行241)
- `fun lostRadarEntity(entity: ServerRadarEntityData) {` (行271)
- `public fun onPlayerLoggedOut(event: PlayerLoggedOutEvent) {` (行280)
- `private fun addInstance(reference: ServerEntityRadarAccess) {` (行293)
- `public override fun run() {` (行304)
- `fun {` (行317)
