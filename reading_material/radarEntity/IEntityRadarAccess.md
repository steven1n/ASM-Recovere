# 精读材料: IEntityRadarAccess
> 源文件: asm/radarEntity/IEntityRadarAccess.kt  总行数: 40

## 算法密集方法（0个，建议逐行精读）

## 简单方法（6个，getter/setter/短方法，折叠）
- `public abstract fun getEntityDataFromTrack(trackNo: Int): Any? {` (行17)
- `public abstract fun addRadarEntity(entity: Any) {` (行20)
- `public open fun lostRadarEntity(entity: Any) {` (行23)
- `public abstract fun lostRadarEntityByTrack(trackNo: Int) {` (行26)
- `public abstract fun containsEntityByTrack(trackNo: Int): Boolean {` (行29)
- `fun <RadarEntityData extends IRadarEntityData> lostRadarEntity(`$this`: IEntityRadarAccess<RadarEntityData>, entity: RadarEntityData) {` (行35)
