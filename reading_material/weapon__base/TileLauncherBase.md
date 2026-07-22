# 精读材料: TileLauncherBase
> 源文件: asm/weapon/base/TileLauncherBase.kt  总行数: 74

## 类声明
```
public abstract class TileLauncherBase : CustomTileEntity, ICableConnectableTile, IInventory {
```

## 算法密集方法（0个，建议逐行精读）

## 简单方法（9个，getter/setter/短方法，折叠）
- `public final val coord: Vec3I by LazyKt.lazy({` (行22)
- `public final get() {` (行25)
- `public abstract fun setCellMissileStatus(cell: Int, status: CellMissileStatus) {` (行32)
- `public abstract fun setCellItem(cell: Int, type: MissileType?) {` (行35)
- `public abstract fun canLaunch(type: MissileType): Boolean {` (行38)
- `public abstract fun canLaunchTime(): Boolean {` (行41)
- `public abstract fun launch() {` (行44)
- `protected abstract fun update() {` (行67)
- `override fun getCableExtendedLong(side: EnumFacing): Double {` (行70)
