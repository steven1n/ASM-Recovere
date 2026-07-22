# 精读材料: MissileTargetEntityClient
> 源文件: asm/missile/MissileTargetEntityClient.kt  总行数: 45

## 算法密集方法（1个，建议逐行精读）

### `public data class MissileTargetEntityClient(target: ClientRadarEntityData) : MissileTargetEntity, Serializable {`  (行 7-44, 38行)
```kotlin
public data class MissileTargetEntityClient(target: ClientRadarEntityData) : MissileTargetEntity, Serializable {
   public open val target: ClientRadarEntityData

   init {
      Intrinsics.checkParameterIsNotNull(target, "target")
      super(null)
      this.target = target
   }

   public operator fun component1(): ClientRadarEntityData {
      return this.getTarget()
   }

   public fun copy(
      target: ClientRadarEntityData = this.getTarget()
   ): MissileTargetEntityClient {
      return MissileTargetEntityClient(target)
   }

   public override fun toString(): String {
      return StringBuilder().append("MissileTargetEntityClient(target=").append(this.getTarget()).append(")").toString()
   }

   public override fun hashCode(): Int {
      val var10000: ClientRadarEntityData = this.getTarget()
      return if (var10000 != null) var10000.hashCode() else 0
   }

   public override operator fun equals(other: Any?): Boolean {
      label21@
      if (this != var1) {
         return var1 is MissileTargetEntityClient
            && Intrinsics.areEqual(this.getTarget(), var1 as MissileTargetEntityClient.getTarget())
         } else {
         return true
      }
   }
}
```

## 简单方法（0个，getter/setter/短方法，折叠）
