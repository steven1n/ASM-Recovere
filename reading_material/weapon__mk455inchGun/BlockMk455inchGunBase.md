# 精读材料: BlockMk455inchGunBase
> 源文件: asm/weapon/mk455inchGun/BlockMk455inchGunBase.kt  总行数: 87

## 类声明
```
public abstract class BlockMk455inchGunBase : BlockContainer, ICableConnectableBlock {
```

## 算法密集方法（1个，建议逐行精读）

### `open fun func_149727_a(`  (行 33-63, 31行)
```kotlin
   open fun func_149727_a(
      world: World?, x: Int, y: Int, z: Int, player: EntityPlayer, p_149727_6_: Int, p_149727_7_: Float, p_149727_8_: Float, p_149727_9_: Float
   ): Boolean {
      if (world == null) {
         Intrinsics.throwNpe()
      }

      var var10000: TileMk455inchGunBase = world.func_147438_o(x, y, z)
      if (var10000 !is TileMk455inchGunBase) {
         var10000 = null
      }

      var10000 = var10000
      if (var10000 != null) {
         var ret: Boolean = false
         if (player.func_70694_bm() != null) {
            val var10001: ItemStack = player.func_70694_bm()
            ret = var10000.addBullet(var10001)
         }

         if (!world.field_72995_K) {
            player.func_146105_b(ChatComponentText(
                  StringBuilder().append(StatCollector.func_74838_a("Mk45 5inch Gun remaining bullet")).append(" : ").append(var10000.getBulletStack()).append(" (").append(var10000.getBulletStack1()).append(" + ").append(var10000.getBulletStack2()).append(')').toString()
               ) as IChatComponent)
         }

         ret
      } else {
         false
      }
   }
```

## 简单方法（6个，getter/setter/短方法，折叠）
- `open fun func_149689_a(world: World?, i: Int, j: Int, k: Int, entitylivingbase: EntityLivingBase?, par6ItemStack: ItemStack?) {` (行19)
- `public open fun hasTileEntity(metadata: Int): Boolean {` (行65)
- `open fun func_149686_d(): Boolean {` (行69)
- `open fun func_149662_c(): Boolean {` (行73)
- `open fun func_149645_b(): Int {` (行77)
- `open fun BlockMk455inchGunBase() {` (行81)
