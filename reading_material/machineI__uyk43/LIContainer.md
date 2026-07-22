# 精读材料: LIContainer
> 源文件: asm/machineI/uyk43/LIContainer.kt  总行数: 191

## 类声明
```
public class LIContainer<LaunchingItem, ItemId>(itemId: (Any) -> Any, liName: String) {
private final val _onAdd: Subject<Any>

public final val onAdd: Observable<Any>
```

## 算法密集方法（1个，建议逐行精读）

### `public class LIContainer<LaunchingItem, ItemId>(itemId: (Any) -> Any, liName: String) {`  (行 11-190, 180行)
```kotlin
public class LIContainer<LaunchingItem, ItemId>(itemId: (Any) -> Any, liName: String) {
   private final val _onAdd: Subject<Any>

   public final val onAdd: Observable<Any>
      public final get() {
         return this.onAdd$delegate.getValue(this, $$delegatedProperties[0])
      }


   private final val _onRemove: Subject<Any>

   public final val onRemove: Observable<Any>
      public final get() {
         return this.onRemove$delegate.getValue(this, $$delegatedProperties[1])
      }


   private final val _onReplace: Subject<Any>

   public final val onReplace: Observable<Any>
      public final get() {
         return this.onReplace$delegate.getValue(this, $$delegatedProperties[2])
      }


   private final val _listLaunchingItem: ArrayList<Any>
   private final val liIndexByMissileId: MutableMap<Any, Int>

   public final var limit: Int
      internal set

   public final val itemId: (Any) -> Any
   public final val liName: String
   @JvmStatic
   public int defaultLimit = 32;
   @JvmStatic
   public LIContainer.Companion Companion = LIContainer.Companion(null);

   public final val listLaunchingItem: Collection<Any>
      public final get() {
         if (this._listLaunchingItem == null) {
            throw TypeCastException("null cannot be cast to non-null type kotlin.collections.Collection<LaunchingItem>")
         } else {
            return this._listLaunchingItem
         }
      }


   public fun containsLaunchingItem(li: Any): Boolean {
      return this.liIndexByMissileId.containsKey(this.itemId.invoke(li))
   }

   public fun getLaunchingItemByItemId(missileId: Any, notFoundError: Boolean = true): Any? {
      val var10000: Int = this.liIndexByMissileId.get(missileId) as Int
      if (var10000 != null) {
         return (LaunchingItem)this._listLaunchingItem.get(var10000.intValue())
      } else {
         if (notFoundError) {
            Logger.error(StringBuilder().append(this.liName).append('#').append(missileId).append(" not found from ").append(this.getStackTrace("getLaunchingItemByMissileId")).toString())
         }

         return null
      }
   }

   private fun getStackTrace(cdFunc: String? = null as java.lang.String): StackTraceElement {
      val var10000: Thread = Thread.currentThread()
      val trace: Array<StackTraceElement> = var10000.getStackTrace()
      val var3: StackTraceElement = trace[3]
      if (Intrinsics.areEqual(var3.getClassName(), "com.gitlab.minecraft_defense_force.asm.machineI.uyk43.TileUYK43_CD")) {
         val var4: StackTraceElement = trace[3]
         if (Intrinsics.areEqual(var4.getMethodName(), cdFunc)) {
            val var6: StackTraceElement = trace[4]
            return var6
         }
      }

      val var5: StackTraceElement = trace[3]
      return var5
   }

   @Deprecated(message = "this is only for guis")
   public fun getLaunchingItemByIndex(index: Int): Any {
      return (LaunchingItem)this._listLaunchingItem.get(index)
   }

   public fun addLaunchingItem(LI: Any): Boolean {
      if (this.canAddLI()) {
         this.addLaunchingItemToLast((LaunchingItem)LI)
         return true
      } else {
         Logger.error("too more LI")
         return false
      }
   }

   private fun addLaunchingItemToLast(LI: Any) {
      this.liIndexByMissileId.put(this.itemId.invoke(LI), Integer.valueOf(this.getListLaunchingItem().size()))
      this._listLaunchingItem.add(LI)
      this._onAdd.invoke(LI)
   }

   public fun replaseLaunchingItem(toLI: Any, notFoundError: Boolean = true) {
      val var10000: Int = this.liIndexByMissileId.get(this.itemId.invoke(toLI)) as Int
      if (var10000 != null) {
         this._listLaunchingItem.set(var10000.intValue(), toLI)
         this._onReplace.invoke(toLI)
      } else {
         if (notFoundError) {
            Logger.error(StringBuilder().append(this.liName).append('#').append(toLI).append(".id not found from ").append(this.getStackTrace("replaseLaunchingItem")).toString())
         }
      }
   }

   public fun canAddLI(): Boolean {
      return this.getListLaunchingItem().size()
         < this.limit
      }

   public fun removeLaunchingItems(delList: Collection<Any>): List<Any> {
      return this.removeLaunchingItemIf({ it: LaunchingItem ->
            return delList.contains(LIContainer.this.getItemId().invoke(it))
         } as Function1)
   }

   public fun removeLaunchingItemIf(condition: (Any) -> Boolean): List<Any> {
      val remove: ArrayList = ArrayList()
      val var4: java.util.Iterator = this.getListLaunchingItem().iterator()

      while (var4.hasNext()) {
         val aListLaunchingItem: Any = var4.next()
         if (condition.invoke(aListLaunchingItem) as java.lang.Boolean.booleanValue()) {
            remove.add(aListLaunchingItem)
            this._onRemove.invoke(aListLaunchingItem)
         }
      }

      this._listLaunchingItem.removeAll(remove)
      this.remakeLINumIndexTable()
      return remove
   }

   private fun remakeLINumIndexTable() {
      this.liIndexByMissileId.clear()
      var i: Int = 0

      // $VF: Unable to resugar Kotlin loop from Java for loop
      val var3: java.util.Iterator = this._listLaunchingItem.iterator()
      while (true) {
         if (var3.hasNext()) break
         this.liIndexByMissileId.put(this.itemId.invoke(var3.next()), Integer.valueOf(i))

         i++
      }
   }

   public fun clear() {
      this._listLaunchingItem.clear()
      this.liIndexByMissileId.clear()
   }

   init {
      Intrinsics.checkParameterIsNotNull(itemId, "itemId")
      Intrinsics.checkParameterIsNotNull(liName, "liName")
      super()
      this.itemId = itemId
      this.liName = liName
      this._onAdd = Subject<>()
      this.onAdd$delegate = this._onAdd
      this._onRemove = Subject<>()
      this.onRemove$delegate = this._onRemove
      this._onReplace = Subject<>()
      this.onReplace$delegate = this._onReplace
      this._listLaunchingItem = ArrayList<>(16)
      this.liIndexByMissileId = LinkedHashMap<>()
      this.limit = 32
   }

   public companion object
}
```

## 简单方法（0个，getter/setter/短方法，折叠）
