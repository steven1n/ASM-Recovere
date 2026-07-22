# 精读材料: MissileTargetPosition
> 源文件: asm/missile/MissileTargetPosition.kt  总行数: 48

## 算法密集方法（1个，建议逐行精读）

### `public data class MissileTargetPosition(target: Vec3D) : MissileTarget, Serializable {`  (行 7-47, 41行)
```kotlin
public data class MissileTargetPosition(target: Vec3D) : MissileTarget, Serializable {
   public final val target: Vec3D

   public open val position: Vec3D
      public open get() {
         return this.target
      }


   init {
      Intrinsics.checkParameterIsNotNull(target, "target")
      super(null)
      this.target = target
   }

   public operator fun component1(): Vec3D {
      return this.target
   }

   public fun copy(target: Vec3D = this.target): MissileTargetPosition {
      return MissileTargetPosition(target)
   }

   public override fun toString(): String {
      return StringBuilder().append("MissileTargetPosition(target=").append(this.target).append(")").toString()
   }

   public override fun hashCode(): Int {
      return if (this.target != null) this.target.hashCode() else 0
   }

   public override operator fun equals(other: Any?): Boolean {
      label21@
      if (this != var1) {
         return var1 is MissileTargetPosition
            && Intrinsics.areEqual(this.target, (var1 as MissileTargetPosition).target)
         } else {
         return true
      }
   }
}
```

## 简单方法（0个，getter/setter/短方法，折叠）
