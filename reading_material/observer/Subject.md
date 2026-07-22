# 精读材料: Subject
> 源文件: asm/observer/Subject.kt  总行数: 62

## 类声明
```
public class Subject<T> {
private final val observerImpls: MutableSet<com.gitlab.minecraft_defense_force.asm.observer.Subject.ObserverImpl> = LinkedHashSet() as java.util.Set
private final val observable: com.gitlab.minecraft_defense_force.asm.observer.Subject.ObservableImpl = Subject.ObservableImpl()

```

## 算法密集方法（1个，建议逐行精读）

### `private inner class ObserverImpl(block: (Any) -> Unit) : Observer {`  (行 40-60, 21行)
```kotlin
   private inner class ObserverImpl(block: (Any) -> Unit) : Observer {
      public final val block: (Any) -> Unit

      public operator fun invoke(arg: Any) {
         this.block.invoke(arg)
      }

      public override fun unsubscribe() {
         Subject.access$getObserverImpls$p(Subject.this).remove(this)
      }

      init {
         Intrinsics.checkParameterIsNotNull(block, "block")
         super()
         this.block = block
      }

      override fun close() {
         DefaultImpls.close(this)
      }
   }
```

## 简单方法（5个，getter/setter/短方法，折叠）
- `private final val observerImpls: MutableSet<com.gitlab.minecraft_defense_force.asm.observer.Subject.ObserverImpl> = LinkedHashSet() as java.util.Set` (行9)
- `public fun getObserveable(): Observable<Any> {` (行20)
- `public operator fun getValue(thisRef: Any?, property: KProperty<*>): Observable<Any> {` (行24)
- `public override fun subscribe(block: (Any) -> Unit): Observer {` (行29)
- `override fun invoke(block: (T?) -> Unit): Observer {` (行35)
