# 精读材料: MissileItem
> 源文件: asm/missile/item/MissileItem.kt  总行数: 30

## 类声明
```
public abstract class MissileItem : Item {
public final val msType: MissileType
@JvmStatic
public MissileItem.Companion Companion = MissileItem.Companion(null);

```

## 算法密集方法（0个，建议逐行精读）

## 简单方法（2个，getter/setter/短方法，折叠）
- `public MissileItem.Companion Companion = MissileItem.Companion(null);` (行11)
- `public fun getMSType(ms: Item?): MissileType? {` (行22)
