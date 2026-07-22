# 精读材料: Tool
> 源文件: asm/toolStruct/Tool.kt  总行数: 248

## 算法密集方法（3个，建议逐行精读）

### `public fun getMSItemStack(ms: MissileType?): ItemStack? {`  (行 118-202, 85行)
```kotlin
   public fun getMSItemStack(ms: MissileType?): ItemStack? {
      return if (Intrinsics.areEqual(ms, MissileType.SM2))
         ItemStack(
            ModAegisSystem.Companion.getItemSM2()
         )
         else
         (
            if (Intrinsics.areEqual(ms, MissileType.VLA))
               ItemStack(
                  ModAegisSystem.Companion.getItemVLA()
               )
               else
               (
                  if (Intrinsics.areEqual(ms, MissileType.TcTM))
                     ItemStack(
                        ModAegisSystem.Companion.getItemTcTM()
                     )
                     else
                     (
                        if (Intrinsics.areEqual(ms, MissileType.ESSM))
                           ItemStack(
                              ModAegisSystem.Companion.getItemESSM()
                           )
                           else
                           (
                              if (Intrinsics.areEqual(ms, MissileType.SRBOC))
                                 ItemStack(
                                    ModAegisSystem.Companion.getItemSRBOC()
                                 )
                                 else
                                 (
                                    if (Intrinsics.areEqual(ms, MissileType.SM3))
                                       ItemStack(
                                          ModAegisSystem.Companion.getItemSM3()
                                       )
                                       else
                                       (
                                          if (Intrinsics.areEqual(ms, MissileType.CANI13))
                                             ItemStack(
                                                ModAegisSystem.Companion.getItemCan13()
                                             )
                                             else
                                             (
                                                if (Intrinsics.areEqual(ms, MissileType.CANI14))
                                                   ItemStack(
                                                      ModAegisSystem.Companion.getItemCan14()
                                                   )
                                                   else
                                                   (
                                                      if (Intrinsics.areEqual(ms, MissileType.CANI15))
                                                         ItemStack(
                                                            ModAegisSystem.Companion.getItemCan15()
                                                         )
                                                         else
                                                         (
                                                            if (Intrinsics.areEqual(ms, MissileType.CANI25))
                                                               ItemStack(
                                                                  ModAegisSystem.Companion.getItemCan25()
                                                               )
                                                               else
                                                               (
                                                                  if (Intrinsics.areEqual(ms, MissileType.CANI214))
                                                                     ItemStack(
                                                                        ModAegisSystem.Companion.getItemCan214()
                                                                     )
                                                                     else
                                                                     (
                                                                        if (Intrinsics.areEqual(ms, MissileType.CANI21))
                                                                           ItemStack(
                                                                              ModAegisSystem.Companion.getItemCan21()
                                                                           )
                                                                           else
                                                                           null
                                                                     )
                                                               )
                                                         )
                                                   )
                                             )
                                       )
                                 )
                           )
                     )
               )
         )
      }
```

### `public fun getCMSTArrayFromByteArray(byteArray: ByteArray): Array<CellMissileStatus> {`  (行 204-225, 22行)
```kotlin
   public fun getCMSTArrayFromByteArray(byteArray: ByteArray): Array<CellMissileStatus> {
      val var2: Int = byteArray.length
      val var3: Array<CellMissileStatus> = arrayOfNulls(byteArray.length)

      repeat(var2) { var4 ->
         var var10000: CellMissileStatus
         when (byteArray[var4]) {
            0 -> var10000 = CellMissileStatus.NONE
            1 -> var10000 = CellMissileStatus.STARE
            2 -> var10000 = CellMissileStatus.Lunch
            3 -> var10000 = CellMissileStatus.Lunched
            4 -> var10000 = CellMissileStatus.Explode
            else -> throw IllegalArgumentException(
                  StringBuilder().append("Input date : ").append(byteArray[var4]).append(" is not Support").toString()
               ) as java.lang.Throwable
         }

         var3[var4] = var10000
      }

      return var3
   }
```

### `public fun getByteArrayFromCMSTArray(statuses: Array<CellMissileStatus>): ByteArray {`  (行 227-246, 20行)
```kotlin
   public fun getByteArrayFromCMSTArray(statuses: Array<CellMissileStatus>): ByteArray {
      val var2: Int = statuses.length
      val var3: ByteArray = ByteArray(statuses.length)

      repeat(var2) { var4 ->
         var var10000: Byte
         when (Tool$WhenMappings.$EnumSwitchMapping$0[statuses[var4].ordinal()]) {
            1 -> var10000 = 0
            2 -> var10000 = 1
            3 -> var10000 = 2
            4 -> var10000 = 3
            5 -> var10000 = 4
            else -> throw NoWhenBranchMatchedException()
         }

         var3[var4] = var10000
      }

      return var3
   }
```

## 简单方法（12个，getter/setter/短方法，折叠）
- `public Tool INSTANCE = Tool();` (行21)
- `public final get() {` (行31)
- `public final get() {` (行38)
- `public final get() {` (行46)
- `public fun setBlockAngMetaData(world: World, entitylivingbase: EntityLivingBase, i: Int, j: Int, k: Int, block: Block) {` (行53)
- `public fun setBlockAngMetaData(world: World, entitylivingbase: EntityLivingBase, i: Int, j: Int, k: Int, block: Block, offcetAng: Double) {` (行58)
- `public fun getAngFromMeta_Math(meta: Int): Double {` (行63)
- `public fun getAngFromMeta_Render(meta: Int): Float {` (行78)
- `public fun getFacingFromMeta(meta: Int): EnumFacing {` (行93)
- `public fun round(var0: Int, var1: Double): Double {` (行106)
- `public fun intCollar(red: Int, green: Int, blue: Int, alpha: Int): Int {` (行110)
- `public fun sendChatMessage(st: String) {` (行114)
