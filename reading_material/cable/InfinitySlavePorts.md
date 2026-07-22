# 精读材料: InfinitySlavePorts
> 源文件: asm/cable/InfinitySlavePorts.kt  总行数: 89

## 类声明
```
public class InfinitySlavePorts<Master extends TileEntity & ICableUpdateTile, Slave extends TileEntity & ICableUpdateTile>(me: Any) :
```

## 算法密集方法（1个，建议逐行精读）

### `public class InfinitySlavePorts<Master extends TileEntity & ICableUpdateTile, Slave extends TileEntity & ICableUpdateTile>(me: Any) :`  (行 8-88, 81行)
```kotlin
public class InfinitySlavePorts<Master extends TileEntity & ICableUpdateTile, Slave extends TileEntity & ICableUpdateTile>(me: Any) :
   Sequence<SlavePort<Master, Slave>> {
   private final val innerList: MutableList<SlavePort<Any, Any>>
   private final val me: Any

   public fun checkValid() {
      val `iterator$iv`: java.util.Iterator = this.innerList.iterator()

      while (`iterator$iv`.hasNext()) {
         if (!`iterator$iv`.next() as SlavePort.checkValid()) {
            `iterator$iv`.remove()
         }
      }
   }

   public fun `$innerList`(): MutableList<SlavePort<Any, Any>> {
      return this.innerList
   }

   public override operator fun iterator(): Iterator<SlavePort<Any, Any>> {
      return object : Iterator<SlavePort<Any, Any>> {
         public final var innerIterator: Iterator<SlavePort<Any, Any>>? = InfinitySlavePorts.this.innerList.iterator()
            internal set

         public override operator fun hasNext(): Boolean {
            return this.innerIterator != null
         }

         public open operator fun next(): SlavePort<Any, Any> {
            if (this.innerIterator == null) {
               throw NoSuchElementException() as java.lang.Throwable
            } else {
               if (this.innerIterator == null) {
                  Intrinsics.throwNpe()
               }

               val innerIterator: java.util.Iterator = this.innerIterator
               if (this.innerIterator.hasNext()) {
                  val var8: SlavePort = innerIterator.next() as SlavePort
                  if (!var8.getHasConnection()) {
                     this.innerIterator = null as MutableIterator<SlavePort<Master, Slave>>
                  }

                  return var8
               } else {
                  this.innerIterator = null as MutableIterator<SlavePort<Master, Slave>>
                  if (InfinitySlavePorts.access$getInnerList$p(InfinitySlavePorts.this).isEmpty()) {
                     val var7: SlavePort = SlavePort(
                        (Slave)InfinitySlavePorts.access$getMe$p(InfinitySlavePorts.this),
                        false
                     )
                     InfinitySlavePorts.access$getInnerList$p(InfinitySlavePorts.this).add(var7)
                     return var7
                  } else if (!CollectionsKt.last(InfinitySlavePorts.access$getInnerList$p(InfinitySlavePorts.this)) as SlavePort.getHasConnection()) {
                     return CollectionsKt.last(InfinitySlavePorts.access$getInnerList$p(InfinitySlavePorts.this)) as SlavePort<Master, Slave>
                  } else {
                     val cur: SlavePort = SlavePort(
                        (Slave)InfinitySlavePorts.access$getMe$p(InfinitySlavePorts.this),
                        false
                     )
                     InfinitySlavePorts.access$getInnerList$p(InfinitySlavePorts.this).add(cur)
                     return cur
                  }
               }
            }
         }

         override fun remove() {
            throw UnsupportedOperationException("Operation is not supported for read-only collection")
         }
      }
   }

   init {
      Intrinsics.checkParameterIsNotNull(me, "me")
      super()
      this.me = (Slave)me
      (this.me as ICableUpdateTile).portContainer.addPort(this)
      this.innerList = ArrayList<>()
   }
}
```

## 简单方法（0个，getter/setter/短方法，折叠）
