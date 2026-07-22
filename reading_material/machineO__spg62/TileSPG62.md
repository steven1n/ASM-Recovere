# 精读材料: TileSPG62
> 源文件: asm/machineO/spg62/TileSPG62.kt  总行数: 204

## 类声明
```
public class TileSPG62 : RotateModelTile2, ICableUpdateTile {
public final val targetEL: HashMap<ServerRadarEntityData, MissileUpdateItem> = HashMap(2)

public final lateinit var posCoord: Vec3D
internal set

public open val portContainer: PortsContainer
public final val uykPort: MasterPort<TileSPG62, TileUYK44MissileFCS>
```

## 算法密集方法（3个，建议逐行精读）

### `private final get() {`  (行 40-56, 17行)
```kotlin
      private final get() {
         val var10000: TileUYK44MissileFCS = this.uykPort.getOtherPeer() as TileUYK44MissileFCS
         if (var10000 != null) {
            val var1: MasterPort = var10000.getWcsPort()
            if (var1 != null) {
               val var2: TileUYK43_WCS = var1.getOtherPeer() as TileUYK43_WCS
               if (var2 != null) {
                  val var3: MasterPort = var2.getCdPort()
                  if (var3 != null) {
                     return var3.getOtherPeer() as TileUYK43_CD
                  }
               }
            }
         }

         return null
      }
```

### `public fun addTerm(targetData: ServerRadarEntityData, updateItem: MissileUpdateItem): Boolean {`  (行 76-91, 16行)
```kotlin
   public fun addTerm(targetData: ServerRadarEntityData, updateItem: MissileUpdateItem): Boolean {
      if (this.targetEL.containsKey(targetData)) {
         return true
      } else if (this.targetEL.size() < 6) {
         this.targetEL.put(targetData, updateItem)
         if (this.field_145850_b.field_72995_K) {
            Logger.info(StringBuilder().append("(Cli) Add term to SPG. ").append(targetData).toString())
         } else {
            Logger.info(StringBuilder().append("(Ser) Add term to SPG. ").append(targetData).toString())
         }

         return true
      } else {
         return false
      }
   }
```

### `override fun func_145845_h() {`  (行 118-182, 65行)
```kotlin
   override fun func_145845_h() {
      this.tryInitEntity()
      if (!this.field_145850_b.field_72995_K) {
         val removeList: ArrayList = ArrayList()
         if (this.tileCD != null) {
            val var3: java.util.Iterator = this.targetEL.keySet().iterator()

            while (var3.hasNext()) {
               val sumX: ServerRadarEntityData = var3.next() as ServerRadarEntityData
               val var10000: World = this.field_145850_b
               if (!UtilKt.isLiving(var10000, sumX)) {
                  removeList.add(sumX)
               }
            }
         }

         val var20: java.util.Iterator = removeList.iterator()

         while (var20.hasNext()) {
            val sumY: MissileUpdateItem = this.targetEL.remove(var20.next() as ServerRadarEntityData) as MissileUpdateItem
            if (sumY != null) {
               val var24: TileUYK43_CD = this.tileCD
               if (var24 == null) {
                  Intrinsics.throwNpe()
               }

               var24.downRequest(sumY)
            }
         }

         if (!this.targetEL.isEmpty()) {
            var var19: Double = 0.0
            var var22: Double = 0.0
            var sumZ: Double = 0.0
            var count: Int = 0

            // $VF: Unable to resugar Kotlin loop from Java for loop
            val var10: java.util.Iterator = this.targetEL.keySet().iterator()
            while (true) {
               if (var10.hasNext()) break
               val x: ServerRadarEntityData = var10.next() as ServerRadarEntityData
               var19 += x.getEntityX()
               var22 += x.getEntityY()
               sumZ += x.getEntityZ()

               count++
            }

            val var23: Double = var19 / count - this.field_145851_c - 0.5
            val y: Double = var22 / count - this.field_145848_d
            val z: Double = sumZ / count - this.field_145849_e - 0.5
            val f: Double = Math.sqrt(var23 * var23 + (sumZ / (double)count - (double)this.field_145849_e - 0.5) * (sumZ / (double)count - (double)this.field_145849_e - 0.5))
            this.setTangYaw(Math.toDegrees(Math.atan2(z, var23)))
            this.setTangPitch(-Math.toDegrees(Math.atan2(y, f)))
            this.setUpdate(true)
         } else if (this.isUpdate()
            && ModAegisSystem.Companion.getAsmEnabled()) {
            this.setTangYaw(Tool.INSTANCE.getAngFromMeta_Math(this.func_145832_p()))
            this.setTangPitch(-45.0)
            this.setUpdate(false)
         }
      }

      super.func_145845_h()
   }
```

## 简单方法（9个，getter/setter/短方法，折叠）
- `public final get() {` (行60)
- `public fun canAddTarget(tmpYPPair: YawPitchPair): Boolean {` (行65)
- `public fun removeTerm(targetMissile: ServerRadarEntityData): Boolean {` (行93)
- `fun func_145843_s() {` (行103)
- `public override fun initEntity() {` (行109)
- `public open get() {` (行185)
- `public open fun getRenderBoundingBox(): AxisAlignedBB {` (行191)
- `override fun doSomethingPhase() {` (行196)
- `override fun getCableExtendedLong(side: EnumFacing): Double {` (行200)
