# 精读材料: ItemDebugConnections
> 源文件: asm/debug/ItemDebugConnections.kt  总行数: 288

## 算法密集方法（2个，建议逐行精读）

### `public fun writeConnections(player: EntityPlayer, te: TileEntity) {`  (行 89-237, 149行)
```kotlin
   public fun writeConnections(player: EntityPlayer, te: TileEntity) {
      if (te is TileCable) {
         this.writeNetworkToLog(player, te as TileCable)
      } else {
         var var10000: java.util.List = SequencesKt.toList(SequencesKt.map(SequencesKt.filter(this.allDeclaredFields, { it ->
                     MasterPort.class.isAssignableFrom(it.getType())
                  }),
               { it: Field ->
                  it.setAccessible(true)
                  return TuplesKt.to(it, it.get(te))
               } as Function1))
         if (var10000 == null) {
            throw TypeCastException(
               "null cannot be cast to non-null type kotlin.collections.List<kotlin.Pair<java.lang.reflect.Field, com.gitlab.minecraft_defense_force.asm.cable.MasterPort<*, *>>>"
            )
         } else {
            var10000 = SequencesKt.toList(SequencesKt.map(SequencesKt.filter(this.allDeclaredFields, { it ->
                        SlavePort.class.isAssignableFrom(it.getType())
                     }),
                  { it: Field ->
                     it.setAccessible(true)
                     return TuplesKt.to(it, it.get(te))
                  } as Function1))
            if (var10000 == null) {
               throw TypeCastException(
                  "null cannot be cast to non-null type kotlin.collections.List<kotlin.Pair<java.lang.reflect.Field, com.gitlab.minecraft_defense_force.asm.cable.SlavePort<*, *>>>"
               )
            } else {
               val var16: java.util.List = var10000
               var10000 = SequencesKt.toList(SequencesKt.filter(SequencesKt.map(SequencesKt.filter(this.allDeclaredFields, { it ->
                              Sequence.class.isAssignableFrom(it.getType())
                           }),
                        { it: Field ->
                           it.setAccessible(true)
                           return TuplesKt.to(it, it.get(te))
                        } as Function1),
                     { it ->
                        val var10000: Any = it.getSecond()
                        if (var10000 == null) {
                           throw TypeCastException("null cannot be cast to non-null type kotlin.sequences.Sequence<kotlin.Any>")
                        } else {
                           SequencesKt.firstOrNull(var10000 as Sequence) is SlavePort
                        }
                     }))
               if (var10000 == null) {
                  throw TypeCastException(
                     "null cannot be cast to non-null type kotlin.collections.List<kotlin.Pair<java.lang.reflect.Field, kotlin.sequences.Sequence<com.gitlab.minecraft_defense_force.asm.cable.SlavePort<*, *>>>>"
                  )
               } else {
                  player.func_145747_a(ChatComponentText(
                        StringBuilder().append("§2=====ports for §f").append(this.info(te)).append("§2=======").toString()
                     ) as IChatComponent)
                  player.func_145747_a(ChatComponentText("master ports") as IChatComponent)
                  var var23: java.util.Iterator = var10000.iterator()

                  while (var23.hasNext()) {
                     val var20: Pair = var23.next() as Pair
                     val field: Field = var20.component1() as Field
                     val slavesPort: MasterPort = var20.component2() as MasterPort
                     if (slavesPort.getAccept()) {
                        player.func_145747_a(ChatComponentText(
                              StringBuilder().append(field.getName()).append(" : ").append(this.info(
                                       slavesPort.getOtherPeer()
                                    )).toString()
                           ) as IChatComponent)
                     } else {
                        player.func_145747_a(ChatComponentText(
                              StringBuilder().append(field.getName()).append(" : <not accept>").toString()
                           ) as IChatComponent)
                     }
                  }

                  player.func_145747_a(ChatComponentText("slavePorts ports") as IChatComponent)
                  var23 = var10000.iterator()

                  while (var23.hasNext()) {
                     val var21: Pair = var23.next() as Pair
                     val var26: Field = var21.component1() as Field
                     val var28: SlavePort = var21.component2() as SlavePort
                     if (var28.getAccept()) {
                        player.func_145747_a(ChatComponentText(
                              StringBuilder().append(var26.getName()).append(" : ").append(this.info(
                                       var28.getOtherPeer()
                                    )).toString()
                           ) as IChatComponent)
                     } else {
                        player.func_145747_a(ChatComponentText(
                              StringBuilder().append(var26.getName()).append(" : <not accept>").toString()
                           ) as IChatComponent)
                     }
                  }

                  var23 = var10000.iterator()

                  label124@ while (var23.hasNext()) {
                     val var22: Pair = var23.next() as Pair
                     val var27: Field = var22.component1() as Field
                     val var29: Sequence = var22.component2() as Sequence
                     val port: java.lang.Iterable = var16
                     var var34: Boolean
                     if (var16 is java.util.Collection
                        && var16 as java.util.Collection.isEmpty()) {
                        var34 = false
                     } else {
                        val var12: java.util.Iterator = port.iterator()

                        while (true) {
                           if (!var12.hasNext()) {
                              var34 = false
                              break
                           }

                           if (SequencesKt.contains(var29, var12.next() as Pair.getSecond())) {
                              var34 = true
                              break
                           }
                        }
                     }

                     if (!var34) {
                        val var31: java.util.Iterator = var29.iterator()

                        while (var31.hasNext()) {
                           val var30: SlavePort = var31.next() as SlavePort
                           if (var30.getAccept()) {
                              if (var30.getHasConnection()) {
                                 continue@label124
                              }

                              player.func_145747_a(ChatComponentText(
                                    StringBuilder().append(var27.getName()).append(" : ").append(this.info(
                                             var30.getOtherPeer()
                                          )).toString()
                                 ) as IChatComponent)
                           } else {
                              player.func_145747_a(ChatComponentText(
                                    StringBuilder().append(var27.getName()).append(" : <not accept>").toString()
                                 ) as IChatComponent)
                           }
                        }
                     }
                  }

                  player.func_145747_a(ChatComponentText("§2================") as IChatComponent)
               }
            }
         }
      }
   }
```

### `public fun writeNetworkToLog(player: EntityPlayer, te: TileCable) {`  (行 239-279, 41行)
```kotlin
   public fun writeNetworkToLog(player: EntityPlayer, te: TileCable) {
      player.func_145747_a(ChatComponentText("§2=====that is cable=======") as IChatComponent)
      val var5: StringBuilder = StringBuilder()
      val `$this$buildString`: StringBuilder = var5
      StringsKt.appendln(var5)
      val var10: Array<SignalKind> = SignalKind.values()
      val var11: Int = var10.length

      repeat(var11) { var12 ->
         val signalKind: SignalKind = var10[var12]
         val var10000: java.util.Map = te.getElements$ASM__1_7_10_(var10[var12])
         if (var10000 != null) {
            val var36: StringBuilder = `$this$buildString`.append(StringBuilder().append("for ").append(signalKind).toString())
            StringsKt.appendln(var36)
            val var25: java.util.Iterator = var10000.entrySet().iterator()

            while (var25.hasNext()) {
               val var24: Entry = var25.next() as Entry
               val var27: Class = var24.getKey() as Class
               val var28: java.util.Set = var24.getValue() as java.util.Set
               val var37: StringBuilder = `$this$buildString`.append(StringBuilder().append("  type ").append(var27.getSimpleName()).toString())
               StringsKt.appendln(var37)
               val var34: java.util.Iterator = var28.iterator()

               while (var34.hasNext()) {
                  val var31: ICableConnectableTile = var34.next() as ICableConnectableTile
                  if (var31 == null) {
                     throw TypeCastException("null cannot be cast to non-null type net.minecraft.tileentity.TileEntity")
                  }

                  val var38: StringBuilder = `$this$buildString`.append(StringBuilder().append("    ").append(INSTANCE.info(var31 as TileEntity)).toString())
                  StringsKt.appendln(var38)
               }
            }
         }
      }

      val var39: java.lang.String = var5.toString()
      Logger.info(var39)
      player.func_145747_a(ChatComponentText("info was written to log") as IChatComponent)
   }
```

## 简单方法（4个，getter/setter/短方法，折叠）
- `private final get() {` (行63)
- `private fun Any.objHash(): String {` (行70)
- `private fun TileEntity?.info(): String {` (行82)
- `fun {` (行282)
