# 精读材料: BlockVLS
> 源文件: asm/weapon/vls/BlockVLS.kt  总行数: 172

## 类声明
```
public abstract class BlockVLS : BlockContainer, ICableConnectableBlock {
private final val random: Random = Random()
@JvmStatic
private CableConnectableInfo info = CableConnectableInfo(SignalKind.White);
@JvmStatic
public BlockVLS.Companion Companion = BlockVLS.Companion(null);

```

## 算法密集方法（2个，建议逐行精读）

### `open fun func_149749_a(world: World, x: Int, y: Int, z: Int, block: Block?, p_149749_6_: Int) {`  (行 58-101, 44行)
```kotlin
   open fun func_149749_a(world: World, x: Int, y: Int, z: Int, block: Block?, p_149749_6_: Int) {
      val f: Float = 0.0F
      val f1: Float = 0.0F
      val f2: Float = 0.0F
      var var10000: TileEntity = world.func_147438_o(x, y, z)
      if (var10000 !is TileVLS) {
         var10000 = null
      }

      val vls: TileVLS = var10000 as TileVLS
      if (var10000 as TileVLS != null) {
         val var15: Array<Array<ItemStack>> = vls.getItemStack()
         val var16: Int = var15.length

         repeat(var16) { var14 ->
            val var19: Array<ItemStack> = var15[var14]
            val var20: Int = var15[var14].length

            repeat(var20) { var18 ->
               val item: ItemStack = var19[var18]
               if (var19[var18] != null) {
                  val var21: EntityItem = EntityItem(
                     world,
                     x + (this.random.nextFloat() * 0.8F + 0.1F),
                     y + (this.random.nextFloat() * 0.8F + 0.1F),
                     z + (this.random.nextFloat() * 0.8F + 0.1F),
                     item
                  )
                  var21.field_70159_w = (float)this.random.nextGaussian() * 0.05F
                  var21.field_70181_x = (float)this.random.nextGaussian() * 0.05F
                     + 0.2F
                     var21.field_70179_y = (float)this.random.nextGaussian()
                     * 0.05F
                     world.func_72838_d(var21 as Entity)
               }
            }
         }

         world.func_147453_f(x, y, z, block)
      }

      super.func_149749_a(world, x, y, z, block, p_149749_6_)
      TickEventManager.INSTANCE.setUpdateAuto(world.field_72995_K)
   }
```

### `open fun func_149727_a(world: World, x: Int, y: Int, z: Int, player: EntityPlayer, side: Int, hitX: Float, hitY: Float, hitZ: Float): Boolean {`  (行 103-139, 37行)
```kotlin
   open fun func_149727_a(world: World, x: Int, y: Int, z: Int, player: EntityPlayer, side: Int, hitX: Float, hitY: Float, hitZ: Float): Boolean {
      var var10000: TileEntity = world.func_147438_o(x, y, z)
      if (var10000 !is TileVLS) {
         var10000 = null
      }

      val vls: TileVLS = var10000 as TileVLS
      if (this.canLaunch(
         player.func_70694_bm()
      )) {
         if (vls != null) {
            if (vls.canChangePower()) {
               if (vls.getPower()) {
                  if (world.field_72995_K) {
                     player.func_145747_a(ChatComponentText("this vls is now ON! please turn off!") as IChatComponent)
                  }
               } else {
                  KotlinUtil.openGui(player, GuiId.VLSPage0, world, x, y, z)
               }
            } else if (vls.getPower()) {
               if (world.field_72995_K) {
                  player.func_145747_a(ChatComponentText(
                        StringBuilder().append("You are booting VLS now. ").append(vls.remainingTime() / 20).append(" seconds remaining.").toString()
                     ) as IChatComponent)
               }
            } else if (world.field_72995_K) {
               player.func_145747_a(ChatComponentText(
                     StringBuilder().append("You are shutting VLS down now. ").append(vls.remainingTime() / 20).append(" seconds remaining.").toString()
                  ) as IChatComponent)
            }
         }

         true
      } else {
         false
      }
   }
```

## 简单方法（9个，getter/setter/短方法，折叠）
- `public BlockVLS.Companion Companion = BlockVLS.Companion(null);` (行33)
- `public override fun getInfo(world: IBlockAccess, x: Int, y: Int, z: Int): CableConnectableInfo {` (行40)
- `open fun func_149689_a(world: World?, x: Int, y: Int, z: Int, entitylivingbase: EntityLivingBase?, par6ItemStack: ItemStack?) {` (行44)
- `public open fun hasTileEntity(metadata: Int): Boolean {` (行141)
- `open fun func_149686_d(): Boolean {` (行145)
- `open fun func_149662_c(): Boolean {` (行149)
- `open fun func_149645_b(): Int {` (行153)
- `open fun BlockVLS() {` (行157)
- `public override fun getInfo(world: IBlockAccess, x: Int, y: Int, z: Int): CableConnectableInfo {` (行167)
