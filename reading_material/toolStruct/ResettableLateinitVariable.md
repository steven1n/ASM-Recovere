# 精读材料: ResettableLateinitVariable
> 源文件: asm/toolStruct/ResettableLateinitVariable.kt  总行数: 27

## 类声明
```
public class ResettableLateinitVariable<T> {
private final var _value: Any? = UNINITIALIZED.INSTANCE

```

## 算法密集方法（0个，建议逐行精读）

## 简单方法（3个，getter/setter/短方法，折叠）
- `public fun get(): Any? {` (行8)
- `public fun getOrInit(value: Any): Any {` (行15)
- `public fun reset() {` (行23)
