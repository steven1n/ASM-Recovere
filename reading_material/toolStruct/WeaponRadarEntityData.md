# 精读材料: WeaponRadarEntityData
> 源文件: asm/toolStruct/WeaponRadarEntityData.kt  总行数: 99

## 类声明
```
public class WeaponRadarEntityData(baseEntity: ServerRadarEntityData) : WeaponEntityData {
public final var baseEntity: ServerRadarEntityData
internal set

public open val posX: Double
```

## 算法密集方法（1个，建议逐行精读）

### `public class WeaponRadarEntityData(baseEntity: ServerRadarEntityData) : WeaponEntityData {`  (行 7-98, 92行)
```kotlin
public class WeaponRadarEntityData(baseEntity: ServerRadarEntityData) : WeaponEntityData {
   public final var baseEntity: ServerRadarEntityData
      internal set

   public open val posX: Double
      public open get() {
         return this.baseEntity.getEntityX()
      }


   public open val posY: Double
      public open get() {
         return this.baseEntity.getEntityY()
      }


   public open val posZ: Double
      public open get() {
         return this.baseEntity.getEntityZ()
      }


   public open val height: Float
      public open get() {
         return this.baseEntity.getEntityHeight()
      }


   public open val lastTickPosX: Double
      public open get() {
         return this.baseEntity.getPrevTickPos()
            .x
      }


   public open val lastTickPosY: Double
      public open get() {
         return this.baseEntity.getPrevTickPos()
            .y
      }


   public open val lastTickPosZ: Double
      public open get() {
         return this.baseEntity.getPrevTickPos()
            .z
      }


   public open val prevPosX: Double
      public open get() {
         return this.baseEntity.getPrevTickPos()
            .x
      }


   public open val prevPosY: Double
      public open get() {
         return this.baseEntity.getPrevTickPos()
            .y
      }


   public open val prevPosZ: Double
      public open get() {
         return this.baseEntity.getPrevTickPos()
            .z
      }


   public open val isDead: Boolean
      public open get() {
         return this.baseEntity.getStatus().isVisibleFromRadar()
      }


   public open val entityString: String
      public open get() {
         return this.baseEntity.getEntityName()
      }


   public override fun canAttackWithItem(): Boolean {
      return true
   }

   init {
      Intrinsics.checkParameterIsNotNull(baseEntity, "baseEntity")
      super(null)
      this.baseEntity = baseEntity
   }
}
```

## 简单方法（0个，getter/setter/短方法，折叠）
