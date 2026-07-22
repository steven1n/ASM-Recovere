# 精读材料: NormalGunNetwork
> 源文件: asm/weapon/NormalGunNetwork.kt  总行数: 36

## 类声明
```
public class NormalGunNetwork(tileGun: TileNavalGun) : IGunNetwork {
private final val tileGun: TileNavalGun

public open val tileFCSBase: TileGunFCSBase?
```

## 算法密集方法（1个，建议逐行精读）

### `public class NormalGunNetwork(tileGun: TileNavalGun) : IGunNetwork {`  (行 9-35, 27行)
```kotlin
public class NormalGunNetwork(tileGun: TileNavalGun) : IGunNetwork {
   private final val tileGun: TileNavalGun

   public open val tileFCSBase: TileGunFCSBase?
      public open get() {
         val var10000: TileUYK44GunFCS = this.tileGun.getUykPort().getOtherPeer() as TileUYK44GunFCS
         var var6: TileGunFCSBase
         if (var10000 != null) {
            when (NormalGunNetwork$WhenMappings.$EnumSwitchMapping$0[this.tileGun.getFcsType().ordinal()]) {
               1 -> var6 = var10000.getFcsPort().getOtherPeer() as TileGunFCSBase
               2 -> var6 = var10000.getSpqPort().getOtherPeer() as TileGunFCSBase
               else -> throw NoWhenBranchMatchedException()
            }
         } else {
            var6 = null
         }

         return var6
      }


   init {
      Intrinsics.checkParameterIsNotNull(tileGun, "tileGun")
      super()
      this.tileGun = tileGun
   }
}
```

## 简单方法（0个，getter/setter/短方法，折叠）
