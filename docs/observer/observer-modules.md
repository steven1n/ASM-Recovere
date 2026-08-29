# observer 模块 — 完整精读（4/4文件，125行）

> 精读来源：Observable, Observer, ObserverKt, Subject。
> 这是全项目反复使用（ServerEntityRadarAccess/LIContainer/GunLIController等）
> 但一直没有正式读过实现的Subject/Observer模式本体。体量虽小但意义重大——
> 是理解整个项目"事件驱动"架构的地基。

---

## 1. Observer / Observable — 两个基础接口

```kotlin
interface Observer : Closeable {
    fun unsubscribe()
    override fun close() = unsubscribe()   // Closeable直接委托给unsubscribe
}
interface Observable<T> {
    fun subscribe(block: (T) -> Unit): Observer
    operator fun invoke(block: (T) -> Unit): Observer = subscribe(block)   // 函数调用式订阅语法
}
```

`Observer`实现`Closeable`——**可用Kotlin的`use{}`语法自动管理订阅生命周期**
（离开作用域自动unsubscribe）。`Observable`的`invoke`运算符重载让订阅语法
简化为`observable { ... }`而非`observable.subscribe { ... }`。

## 2.【重要发现】Subject — 真正实现载体，支持"属性委托"用法

```kotlin
class Subject<T> {
    observerImpls: MutableSet<ObserverImpl>
    observable: ObservableImpl

    fun invoke(arg: T) {
        observerImpls.toList().forEach { it.invoke(arg) }   // 先转List避免并发修改异常！
    }

    fun getValue(thisRef, property): Observable<T> = observable   // 属性委托协议标准签名！

    private inner class ObserverImpl(block) : Observer {
        fun unsubscribe() { observerImpls.remove(this) }
    }
}
```

**两个值得注意的设计**：

1. **广播时先把observerImpls转成List再遍历**——防御性设计，避免"订阅者在
   收到通知的回调里又调用unsubscribe（修改正在被遍历的集合）"导致并发修改
   异常。观察者模式实现里的经典坑，原作者有意识地避开了。

2. **`getValue(thisRef, property)`是Kotlin属性委托协议的标准签名**，意味着
   `Subject`可配合`by`关键字直接当属性委托用：
   ```kotlin
   val onAddEntity: Observable<ServerRadarEntityData> by Subject()
   ```
   **这解释了ServerEntityRadarAccess里`_onAddEntity`/`onAddEntity`这种
   "私有Subject+公开Observable"成对字段的真身**——不是手写两个字段，而是
   Kotlin属性委托的自动产物：`by Subject()`一行代码，编译器自动生成私有
   委托对象存储实际Subject，以及公开的、通过getValue暴露的Observable只读
   视图。地道的Kotlin写法，让"内部能广播、外部只能订阅"的权限分离几乎零
   样板代码实现。

## 3. ObserverKt.subscribes — use{}风格的批量订阅管理

```kotlin
inline fun subscribes(vararg observers: Observer, block: () -> Unit) {
    try { block() }
    finally { observers.forEach { it.unsubscribe() } }   // 无论是否抛异常都退订
}
```
接收一批Observer和代码块，保证代码块执行完（无论正常结束还是抛异常）所有
订阅都被清理。类似`Closeable.use{}`的批量版本，专门处理"临时订阅几个事件，
执行逻辑，确保清理干净"的场景——**呼应EntityRadar.updateRadar里"处理过程中
临时订阅onAdd/onRemove事件，处理完立刻退订"的模式**，现在找到了它可能复用
的工具函数。

## 4. observer 模块精读 100% 完成总结

**全部4个文件、125行精读完毕**。这是一套教科书级的观察者模式实现，核心亮点：
1. 并发安全的广播机制（先转List再遍历）
2. 巧妙复用Kotlin属性委托协议，让"内部Subject广播+外部Observable订阅"的
   权限分离零样板代码
3. `Closeable`接口集成，配合`use{}`/`subscribes{}`自动化订阅生命周期管理

**架构意义**：这套观察者实现是全项目"事件驱动"设计（雷达系统的
新增/修改/移除通知、LIContainer的发射项变更通知等）的地基，体量虽小
（125行）但被大量复用，是理解整个项目松耦合架构的关键拼图。