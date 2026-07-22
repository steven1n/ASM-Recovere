# 精读材料: RecordingPoint
> 源文件: asm/radarEntity/recording/RecordingPoint.kt  总行数: 82

## 算法密集方法（1个，建议逐行精读）

### `public data class RecordingPoint(pointId: String, posX: Double, posZ: Double, name: String) {`  (行 7-81, 75行)
```kotlin
public data class RecordingPoint(pointId: String, posX: Double, posZ: Double, name: String) {
   public final val pointId: String
   public final val posX: Double
   public final val posZ: Double
   public final val name: String

   public fun toDebugPoint(): DebugPointData {
      return DebugPointData(this.pointId, this.name, Vec3D(this.posX, 0, this.posZ))
   }

   init {
      Intrinsics.checkParameterIsNotNull(pointId, "pointId")
      Intrinsics.checkParameterIsNotNull(name, "name")
      super()
      this.pointId = pointId
      this.posX = posX
      this.posZ = posZ
      this.name = name
   }

   public constructor(data: DebugPointData) : Intrinsics.checkParameterIsNotNull(data, "data") {
      this(data.id, data.pos.x, data.pos.z, data.name)
   }

   public operator fun component1(): String {
      return this.pointId
   }

   public operator fun component2(): Double {
      return this.posX
   }

   public operator fun component3(): Double {
      return this.posZ
   }

   public operator fun component4(): String {
      return this.name
   }

   public fun copy(pointId: String = this.pointId, posX: Double = this.posX, posZ: Double = this.posZ, name: String = this.name): RecordingPoint {
      return RecordingPoint(pointId, posX, posZ, name)
   }

   public override fun toString(): String {
      return StringBuilder().append("RecordingPoint(pointId=").append(this.pointId).append(", posX=").append(this.posX).append(", posZ=").append(this.posZ).append(", name=").append(this.name).append(")").toString()
   }

   public override fun hashCode(): Int {
      var var10000: Int = (
            if (this.pointId != null) this.pointId.hashCode() else 0
         )
         * 31
         var var10001: Long = Double.doubleToLongBits(this.posX)
      var10000 = (var10000 + (int)(var10001 xor var10001 ushr 32)) * 31
      var10001 = Double.doubleToLongBits(this.posZ)
      return (var10000 + (int)(var10001 xor var10001 ushr 32)) * 31
         + (if (this.name != null) this.name.hashCode() else 0)
      }

   public override operator fun equals(other: Any?): Boolean {
      label27@
      if (this != var1) {
         return var1 is RecordingPoint
            && Intrinsics.areEqual(this.pointId, (var1 as RecordingPoint).pointId)
            && Double.compare(this.posX, (var1 as RecordingPoint).posX)
               == 0
            && Double.compare(this.posZ, (var1 as RecordingPoint).posZ)
               == 0
            && Intrinsics.areEqual(this.name, (var1 as RecordingPoint).name)
         } else {
         return true
      }
   }
}
```

## 简单方法（0个，getter/setter/短方法，折叠）
