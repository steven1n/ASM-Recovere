# 精读材料: MissileTypeTcTM
> 源文件: asm/enums/MissileTypeTcTM.kt  总行数: 22

## 算法密集方法（1个，建议逐行精读）

### `public object MissileTypeTcTM : LaunchableMissileType(`  (行 7-21, 15行)
```kotlin
public object MissileTypeTcTM : LaunchableMissileType(
      "TcTM", 3, 256.0, 0.0, 2740.0, 1600000.0, RangesKt.rangeTo(20000.0, 1600000.0), 700000.0, 0.0, 4.0, 200, 100, 264
   ) {
   @JvmStatic
   public MissileTypeTcTM INSTANCE = MissileTypeTcTM();

   public override fun canUseFor(launchingItem: MissileLaunchingItem): Boolean {
      return super.canUseFor(launchingItem)
         && launchingItem.getTarget() is MissileTargetPosition
      }

   public override fun toStringGUI(): String {
      return "TcTM"
   }
}
```

## 简单方法（0个，getter/setter/短方法，折叠）
