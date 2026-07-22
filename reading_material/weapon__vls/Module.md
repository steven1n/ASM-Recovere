# 精读材料: Module
> 源文件: asm/weapon/vls/Module.kt  总行数: 145

## 类声明
```
public class Module(vararg Contents: Any, moduleNum: Int) {
private final val launching: BitSet

public final var msType: MissileType?
internal set

private final var launcherTimer: Int
private final var StackSize: Int
```

## 算法密集方法（1个，建议逐行精读）

### `public class Module(vararg Contents: Any, moduleNum: Int) {`  (行 12-144, 133行)
```kotlin
public class Module(vararg Contents: Any, moduleNum: Int) {
   private final val launching: BitSet

   public final var msType: MissileType?
      internal set

   private final var launcherTimer: Int
   private final var StackSize: Int
   private final val Contents: Array<ItemStack?>
   public final val moduleNum: Int

   public final val stackSize: Int
      public final get() {
         if (this.StackSize == -1) {
            this.init()
         }

         return this.StackSize
      }


   public final val launchCellG: Int
      public final get() {
         repeat(7) { var4 ->
            if (!this.launching.get(var4)) {
               val `is`: ItemStack = this.Contents[var4]
               if (this.Contents[var4] != null) {
                  val item: Item = `is`.func_77973_b()
                  if (item == null) {
                     throw TypeCastException("null cannot be cast to non-null type com.gitlab.minecraft_defense_force.asm.missile.item.MissileItem")
                  }

                  if (MissileType.Companion.isNotCanister(item as MissileItem.getMsType())) {
                     break
                  }
               }
            }
         }

         return if (var4 < 8) this.moduleNum * 8 + var4 else -1
      }


   public fun init() {
      var ret: Int = 0
      val kari: HashMap = HashMap(5)
      val var7: Array<ItemStack> = this.Contents
      val var8: Int = this.Contents.length

      repeat(var8) { num ->
         val buff: ItemStack = var7[num]
         if (var7[num] != null) {
            val var14: MissileType = MissileItem.Companion.getMSType(buff.func_77973_b())
            if (var14 == null) {
               Intrinsics.throwNpe()
            }

            if (MissileType.Companion.isNotCanister(var14)) {
               var var13: Int = kari.get(var14) as Int
               if (var13 == null) {
                  var13 = Integer.valueOf(0)
               }

               kari.put(var14, Integer.valueOf(var13.intValue() + 1))
               ret++
            }
         }
      }

      this.StackSize = ret
      if (ret == 0) {
         this.msType = MissileType.NONE
      } else {
         var var15: Int = 0
         val var19: java.util.Iterator = kari.entrySet().iterator()

         while (var19.hasNext()) {
            val var18: Entry = var19.next() as Entry
            val var20: MissileType = var18.getKey() as MissileType
            val var17: Int = var18.getValue() as java.lang.Number.intValue()
            if (var17 > var15) {
               this.msType = var20
               var15 = var17
            }
         }
      }
   }

   public fun setCellItem(item: Item, localCell: Int): Boolean {
      if (MissileItem.Companion.getMSType(item) === this.msType) {
         this.Contents[localCell] = ItemStack(item)
         return true
      } else {
         return false
      }
   }

   public fun canLaunch(): Boolean {
      return this.StackSize > 0 && this.launcherTimer <= 0
   }

   public fun setLaunched(LCell: Int) {
      this.launching.clear(LCell)
   }

   public fun moduleLaunch(LCell: Int, LaunchCoolTimeModule: Int) {
      this.launching.set(LCell)
      val var3: Int = this.StackSize
      this.StackSize += -1
      if (this.StackSize <= 0) {
         this.msType = MissileType.NONE
      }

      this.launcherTimer = LaunchCoolTimeModule
   }

   public fun tick() {
      if (this.launcherTimer > 0) {
         val var1: Int = this.launcherTimer
         this.launcherTimer += -1
      }
   }

   init {
      Intrinsics.checkParameterIsNotNull(Contents, "Contents")
      super()
      this.Contents = Contents
      this.moduleNum = moduleNum
      this.launching = BitSet(8)
      this.msType = MissileType.NONE
      this.StackSize = -1
   }
}
```

## 简单方法（0个，getter/setter/短方法，折叠）
