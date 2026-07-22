# 精读材料: MissileTargetEntityServer
> 源文件: asm/missile/MissileTargetEntityServer.kt  总行数: 58

## 算法密集方法（1个，建议逐行精读）

### `public data class MissileTargetEntityServer(target: ServerRadarEntityData) : MissileTargetEntity {`  (行 8-57, 50行)
```kotlin
public data class MissileTargetEntityServer(target: ServerRadarEntityData) : MissileTargetEntity {
   public open val target: ServerRadarEntityData

   private fun writeObject(stream: ObjectOutputStream) {
      throw IllegalStateException(
         "serialize unsupported".toString()
      ) as java.lang.Throwable
   }

   private fun readObject(stream: ObjectInputStream) {
      throw IllegalStateException(
         "serialize unsupported".toString()
      ) as java.lang.Throwable
   }

   init {
      Intrinsics.checkParameterIsNotNull(target, "target")
      super(null)
      this.target = target
   }

   public operator fun component1(): ServerRadarEntityData {
      return this.getTarget()
   }

   public fun copy(
      target: ServerRadarEntityData = this.getTarget()
   ): MissileTargetEntityServer {
      return MissileTargetEntityServer(target)
   }

   public override fun toString(): String {
      return StringBuilder().append("MissileTargetEntityServer(target=").append(this.getTarget()).append(")").toString()
   }

   public override fun hashCode(): Int {
      val var10000: ServerRadarEntityData = this.getTarget()
      return if (var10000 != null) var10000.hashCode() else 0
   }

   public override operator fun equals(other: Any?): Boolean {
      label21@
      if (this != var1) {
         return var1 is MissileTargetEntityServer
            && Intrinsics.areEqual(this.getTarget(), var1 as MissileTargetEntityServer.getTarget())
         } else {
         return true
      }
   }
}
```

## 简单方法（0个，getter/setter/短方法，折叠）
