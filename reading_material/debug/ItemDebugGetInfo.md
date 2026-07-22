# 精读材料: ItemDebugGetInfo
> 源文件: asm/debug/ItemDebugGetInfo.kt  总行数: 277

## 算法密集方法（3个，建议逐行精读）

### `public fun printInfo(player: EntityPlayer, te: TileEntity) {`  (行 55-80, 26行)
```kotlin
   public fun printInfo(player: EntityPlayer, te: TileEntity) {
      var tex: Any = te
      if (te is TileHitBox) {
         player.func_145747_a(ChatComponentText(
               StringBuilder().append(te as TileHitBox.getClass().getSimpleName()).append(" so see core").toString()
            ) as IChatComponent)
         val var10000: TileEntity = te as TileHitBox.getCenterTile()
         if (var10000 == null) {
            player.func_145747_a(ChatComponentText("core not found") as IChatComponent)
            return
         }

         tex = var10000
      }

      val `$this$apply`: ItemDebugGetInfo.InfoPrinterImpl = ItemDebugGetInfo.InfoPrinterImpl(player)
      val var10: Function2 = infoPrinters.get(tex.getClass()) as Function2
      if (var10 != null) {
         player.func_145747_a(ChatComponentText(
               StringBuilder().append("§2=====§f").append(`$this$apply`.info((TileEntity)tex)).append("§2=======").toString()
            ) as IChatComponent)
         var10.invoke(`$this$apply`, tex)
      } else {
         player.func_145747_a(ChatComponentText("printer not found") as IChatComponent)
      }
   }
```

### `fun {`  (行 119-206, 88行)
```kotlin
   fun {
      val var0: ItemDebugGetInfo = ItemDebugGetInfo()
      INSTANCE = var0
      var0.func_77655_b("ItemDebugConnections")
      val `block$iv`: Function2 = { te ->
         `$this$addPrinter`.println("powers: ")
         val power: java.lang.Iterable = te.getListPower()
         val `destination$iv$iv`: java.util.Map = LinkedHashMap()
         val var10: java.util.Iterator = power.iterator()

         while (var10.hasNext()) {
            val `element$iv$iv`: Any = var10.next()
            val `key$iv$iv`: Any = `element$iv$iv` as IPowerControlledByUser.getPowerCategory()
            val `value$iv$iv$iv`: Any = `destination$iv$iv`.get(`key$iv$iv`)
            val var10000: Any
            if (`value$iv$iv$iv` == null) {
               val var30: Any = ArrayList()
               `destination$iv$iv`.put(`key$iv$iv`, var30)
               var10000 = var30
            } else {
               var10000 = `value$iv$iv$iv`
            }

            var10000 as java.util.List.add(`element$iv$iv`)
         }

         val var4: java.util.Iterator = `destination$iv$iv`.entrySet().iterator()

         while (var4.hasNext()) {
            val var3: Entry = var4.next() as Entry
            val var20: PowerCategory = var3.getKey() as PowerCategory
            val var22: java.util.List = var3.getValue() as java.util.List
            `$this$addPrinter`.println(StringBuilder().append("  ").append(var20).toString())
            val var28: java.util.Iterator = var22.iterator()

            while (var28.hasNext()) {
               val var25: IPowerControlledByUser = var28.next() as IPowerControlledByUser
               `$this$addPrinter`.println(StringBuilder().append("    ").append(`$this$addPrinter`.info(`$this$addPrinter`.asTe(var25))).append('(').append(var25.getPower()).append(')').toString())
            }
         }
      }
      if ({ te ->
            `$this$addPrinter`.println("powers: ")
            val power: java.lang.Iterable = te.getListPower()
            val `destination$iv$iv`: java.util.Map = LinkedHashMap()
            val var10: java.util.Iterator = power.iterator()

            while (var10.hasNext()) {
               val `element$iv$iv`: Any = var10.next()
               val `key$iv$iv`: Any = `element$iv$iv` as IPowerControlledByUser.getPowerCategory()
               val `value$iv$iv$iv`: Any = `destination$iv$iv`.get(`key$iv$iv`)
               val var10000: Any
               if (`value$iv$iv$iv` == null) {
                  val var30: Any = ArrayList()
                  `destination$iv$iv`.put(`key$iv$iv`, var30)
                  var10000 = var30
               } else {
                  var10000 = `value$iv$iv$iv`
               }

               var10000 as java.util.List.add(`element$iv$iv`)
            }

            val var4: java.util.Iterator = `destination$iv$iv`.entrySet().iterator()

            while (var4.hasNext()) {
               val var3: Entry = var4.next() as Entry
               val var20: PowerCategory = var3.getKey() as PowerCategory
               val var22: java.util.List = var3.getValue() as java.util.List
               `$this$addPrinter`.println(StringBuilder().append("  ").append(var20).toString())
               val var28: java.util.Iterator = var22.iterator()

               while (var28.hasNext()) {
                  val var25: IPowerControlledByUser = var28.next() as IPowerControlledByUser
                  `$this$addPrinter`.println(StringBuilder().append("    ").append(`$this$addPrinter`.info(`$this$addPrinter`.asTe(var25))).append('(').append(var25.getPower()).append(')').toString())
               }
            }
         }
         == null) {
         throw TypeCastException(
            "null cannot be cast to non-null type com.gitlab.minecraft_defense_force.asm.debug.ItemDebugGetInfo.InfoPrinter.(net.minecraft.tileentity.TileEntity) -> kotlin.Unit"
         )
      } else {
         var0.addPrinter(
            TileUYK43_CD::class.java, TypeIntrinsics.beforeCheckcastToFunctionOfArity(`block$iv`, 2) as (ItemDebugGetInfo.InfoPrinter?, TileEntity?) -> Unit
         )
      }
   }
```

### `private class InfoPrinterImpl(player: EntityPlayer) : ItemDebugGetInfo.InfoPrinter {`  (行 251-275, 25行)
```kotlin
   private class InfoPrinterImpl(player: EntityPlayer) : ItemDebugGetInfo.InfoPrinter {
      public final val player: EntityPlayer

      public override fun println(any: Any) {
         this.player.func_145747_a(ChatComponentText(any.toString()) as IChatComponent)
      }

      init {
         Intrinsics.checkParameterIsNotNull(player, "player")
         super()
         this.player = player
      }

      override fun Any.objHash(): java.lang.String {
         DefaultImpls.objHash(this, `$this$objHash`)
      }

      override fun TileEntity?.info(): java.lang.String {
         DefaultImpls.info(this, `$this$info`)
      }

      override fun Any.asTe(): TileEntity {
         DefaultImpls.asTe(this, `$this$asTe`)
      }
   }
```

## 简单方法（12个，getter/setter/短方法，折叠）
- `private fun getInfoPrinter(tileEntity: TileEntity): ((com.gitlab.minecraft_defense_force.asm.debug.ItemDebugGetInfo.InfoPrinter, TileEntity) -> Unit)? {` (行82)
- `internal fun addPrinter(`for`: Class<*>, block: (com.gitlab.minecraft_defense_force.asm.debug.ItemDebugGetInfo.InfoPrinter, TileEntity) -> Unit) {` (行87)
- `private final get() {` (行92)
- `public fun Any.objHash(): String {` (行99)
- `public fun TileEntity?.info(): String {` (行111)
- `public open fun Any.objHash(): String {` (行209)
- `public open fun TileEntity?.info(): String {` (行212)
- `public open fun Any.asTe(): TileEntity {` (行215)
- `public abstract fun println(any: Any) {` (行218)
- `fun objHash(`$this`: ItemDebugGetInfo.InfoPrinter, `$this$objHash`: Any): java.lang.String {` (行224)
- `fun info(`$this`: ItemDebugGetInfo.InfoPrinter, `$this$info`: TileEntity?): java.lang.String {` (行237)
- `fun asTe(`$this`: ItemDebugGetInfo.InfoPrinter, `$this$asTe`: Any): TileEntity {` (行245)
