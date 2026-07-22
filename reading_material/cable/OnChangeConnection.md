# 精读材料: OnChangeConnection
> 源文件: asm/cable/OnChangeConnection.kt  总行数: 51

## 算法密集方法（1个，建议逐行精读）

### `public data class OnChangeConnection<Peer>(isAdd: Boolean, addOrRemove: Any) {`  (行 5-50, 46行)
```kotlin
public data class OnChangeConnection<Peer>(isAdd: Boolean, addOrRemove: Any) {
   public final val isAdd: Boolean
   public final val addOrRemove: Any

   init {
      this.isAdd = isAdd
      this.addOrRemove = (Peer)addOrRemove
   }

   public operator fun component1(): Boolean {
      return this.isAdd
   }

   public operator fun component2(): Any {
      return this.addOrRemove
   }

   public fun copy(isAdd: Boolean = this.isAdd, addOrRemove: Any = this.addOrRemove): OnChangeConnection<Any> {
      return OnChangeConnection<>(isAdd, (Peer)addOrRemove)
   }

   public override fun toString(): String {
      return StringBuilder().append("OnChangeConnection(isAdd=").append(this.isAdd).append(", addOrRemove=").append(this.addOrRemove).append(")").toString()
   }

   public override fun hashCode(): Int {
      var var10000: Byte = this.isAdd
      if (this.isAdd) {
         var10000 = 1
      }

      return var10000 * 31
         + (if (this.addOrRemove != null) this.addOrRemove.hashCode() else 0)
      }

   public override operator fun equals(other: Any?): Boolean {
      label23@
      if (this != var1) {
         return var1 is OnChangeConnection
            && this.isAdd == (var1 as OnChangeConnection).isAdd
            && Intrinsics.areEqual(this.addOrRemove, (var1 as OnChangeConnection).addOrRemove)
         } else {
         return true
      }
   }
}
```

## 简单方法（0个，getter/setter/短方法，折叠）
