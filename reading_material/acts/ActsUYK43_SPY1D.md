# 精读材料: ActsUYK43_SPY1D
> 源文件: asm/acts/ActsUYK43_SPY1D.kt  总行数: 82

## 类声明
```
public class ActsUYK43_SPY1D(worldObj: World, pos: Vec3I, listSPY1D: ArrayList<TileSPY1D>) : TileEntity, IPowerControlledByUser {
public open var power: Boolean
```

## 算法密集方法（1个，建议逐行精读）

### `public class ActsUYK43_SPY1D(worldObj: World, pos: Vec3I, listSPY1D: ArrayList<TileSPY1D>) : TileEntity, IPowerControlledByUser {`  (行 15-81, 67行)
```kotlin
public class ActsUYK43_SPY1D(worldObj: World, pos: Vec3I, listSPY1D: ArrayList<TileSPY1D>) : TileEntity, IPowerControlledByUser {
   public open var power: Boolean
      public open set(power) {
         if (!this.field_145850_b.field_72995_K) {
            KotlinUtilKt.sendPacketPlayersLoadingTheBlock(PacketHandlerASM.INSTANCE, PowerMessage(this, this.getPower()), this)
         }

         this.power = power
         val var3: java.util.Iterator = this.listSPY1D.iterator()

         while (var3.hasNext()) {
            var3.next() as TileSPY1D.setPower(power)
         }
      }


   public final val listSPY1D: ArrayList<TileSPY1D>

   public open val powerCategory: PowerCategory
      public open get() {
         return PowerCategory.Radar
      }


   public open val powerName: String
      public open get() {
         return "SPY-1D"
      }


   init {
      Intrinsics.checkParameterIsNotNull(worldObj, "worldObj")
      Intrinsics.checkParameterIsNotNull(pos, "pos")
      Intrinsics.checkParameterIsNotNull(listSPY1D, "listSPY1D")
      super()
      this.listSPY1D = listSPY1D
      this.field_145850_b = worldObj
      val `$this$any$iv`: java.lang.Iterable = this.listSPY1D
      var var10000: Boolean
      if (this.listSPY1D is java.util.Collection && this.listSPY1D.isEmpty()) {
         var10000 = false
      } else {
         val var6: java.util.Iterator = `$this$any$iv`.iterator()

         while (true) {
            if (!var6.hasNext()) {
               var10000 = false
               break
            }

            if ((var6.next() as TileSPY1D).power) {
               var10000 = true
               break
            }
         }
      }

      this.power = var10000
      this.field_145851_c = pos.x
      this.field_145848_d = pos.y
      this.field_145849_e = pos.z
   }

   override fun canChangePower(): Boolean {
      DefaultImpls.canChangePower(this)
   }
}
```

## 简单方法（0个，getter/setter/短方法，折叠）
