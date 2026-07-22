# 精读材料: EntityMissileExplosionEntity
> 源文件: asm/missile/entity/EntityMissileExplosionEntity.kt  总行数: 29

## 类声明
```
public class EntityMissileExplosionEntity(world: World) : EntityLivingBase {
```

## 算法密集方法（1个，建议逐行精读）

### `public class EntityMissileExplosionEntity(world: World) : EntityLivingBase {`  (行 8-28, 21行)
```kotlin
public class EntityMissileExplosionEntity(world: World) : EntityLivingBase {
   fun func_70062_b(p_70062_1_: Int, p_70062_2_: ItemStack?) {
   }

   fun func_71124_b(p_71124_1_: Int): ItemStack? {
      null
   }

   fun func_70035_c(): Array<ItemStack> {
      arrayOfNulls(0)
   }

   fun func_70694_bm(): ItemStack? {
      null
   }

   init {
      Intrinsics.checkParameterIsNotNull(world, "world")
      super(world)
   }
}
```

## 简单方法（0个，getter/setter/短方法，折叠）
