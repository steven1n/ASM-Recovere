# 精读材料: Observable
> 源文件: asm/observer/Observable.kt  总行数: 20

## 算法密集方法（0个，建议逐行精读）

## 简单方法（3个，getter/setter/短方法，折叠）
- `public abstract fun subscribe(block: (Any) -> Unit): Observer {` (行6)
- `public open operator fun invoke(block: (Any) -> Unit): Observer {` (行9)
- `fun <T> invoke(`$this`: Observable<T>, block: (T?) -> Unit): Observer {` (行15)
