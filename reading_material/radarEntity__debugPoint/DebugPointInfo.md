# 精读材料: DebugPointInfo
> 源文件: asm/radarEntity/debugPoint/DebugPointInfo.kt  总行数: 66

## 类声明
```
public class DebugPointInfo(era: CommonEntityRadarAccess, name: String, id: String) {
private final lateinit var _pos: Vec3D
private final val era: CommonEntityRadarAccess

public final var name: String
internal set

public final val id: String
```

## 算法密集方法（1个，建议逐行精读）

### `public class DebugPointInfo(era: CommonEntityRadarAccess, name: String, id: String) {`  (行 7-65, 59行)
```kotlin
public class DebugPointInfo(era: CommonEntityRadarAccess, name: String, id: String) {
   private final lateinit var _pos: Vec3D
   private final val era: CommonEntityRadarAccess

   public final var name: String
      internal set

   public final val id: String

   public final var pos: Vec3D
      public final get() {
         return this._pos
      }

      public final set(value) {
         run label21@{
            if (this._pos != null) {
               if (!(
                  Intrinsics.areEqual(this._pos, value) xor true
               )) {
                  return@label21
               }
            }

            this.era.updateDebugPoint$ASM__1_7_10_(this.id)
         }

         this._pos = value
      }


   public operator fun component1(): String {
      return this.id
   }

   public operator fun component2(): Vec3D {
      return this.getPos()
   }

   public operator fun component3(): String {
      return this.name
   }

   init {
      Intrinsics.checkParameterIsNotNull(era, "era")
      Intrinsics.checkParameterIsNotNull(name, "name")
      Intrinsics.checkParameterIsNotNull(id, "id")
      super()
      this.era = era
      this.name = name
      this.id = id
   }

   public constructor(era: CommonEntityRadarAccess, debugPoint: DebugPointData) : Intrinsics.checkParameterIsNotNull(era, "era") {
      Intrinsics.checkParameterIsNotNull(debugPoint, "debugPoint")
      this(era, debugPoint.name, debugPoint.id)
      this._pos = debugPoint.pos
   }
}
```

## 简单方法（0个，getter/setter/短方法，折叠）
