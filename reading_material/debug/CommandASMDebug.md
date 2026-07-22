# 精读材料: CommandASMDebug
> 源文件: asm/debug/CommandASMDebug.kt  总行数: 151

## 类声明
```
public class CommandASMDebug : CommandBase {
```

## 算法密集方法（3个，建议逐行精读）

### `fun func_71515_b(sender: ICommandSender, var2: Array<java.lang.String>) {`  (行 29-99, 71行)
```kotlin
   fun func_71515_b(sender: ICommandSender, var2: Array<java.lang.String>) {
      if (var2.length != 0
         && !Intrinsics.areEqual(var2[0], "?")) {
         if (var2.length != 0) {
            val var8: ASMDebugType = ASMDebugType.valueOf(var2[0])
            val var11: java.lang.Boolean
            if (2 <= var2.length) {
               var var10000: java.lang.Boolean
               run label99@{
                  run label98@{
                     val var12: java.lang.String = var2[1]
                     when (var2[1].hashCode()) {
                        -1298848381 -> {
                           if (!var12.equals("enable")) {
                              throw CommandException("second parameter must be any 'true', 'enable', 'false', 'disable'", arrayOfNulls(0)) as java.lang.Throwable
                           }
                           return@label98
                        }
                        3569038 -> {
                           if (!var12.equals("true")
                              )
                            {
                              throw CommandException("second parameter must be any 'true', 'enable', 'false', 'disable'", arrayOfNulls(0)) as java.lang.Throwable
                           }
                           return@label98
                        }
                        97196323 -> {
                           if (!var12.equals("false")) {
                              throw CommandException("second parameter must be any 'true', 'enable', 'false', 'disable'", arrayOfNulls(0)) as java.lang.Throwable
                           }
                        }
                        1671308008 -> {
                           if (!var12.equals("disable")) {
                              throw CommandException("second parameter must be any 'true', 'enable', 'false', 'disable'", arrayOfNulls(0)) as java.lang.Throwable
                           }
                        }
                        else -> throw CommandException("second parameter must be any 'true', 'enable', 'false', 'disable'", arrayOfNulls(0)) as java.lang.Throwable
                     }

                     var10000 = Boolean.valueOf(false)
                     return@label99
                  }

                  var10000 = Boolean.valueOf(true)
               }

               var11 = var10000
            } else {
               var11 = null as java.lang.Boolean
            }

            if (sender is EntityPlayerMP) {
               PacketHandlerASM.sendPacketEPM(SetASMDebug(var8, var11), sender as EntityPlayerMP)
            }

            if (var11 != null) {
               ASMDebug.INSTANCE.setDebugEnabled(var8, var11.booleanValue())
            }

            sender.func_145747_a(ChatComponentText(
                  StringBuilder().append("S: ASMDebug ").append(var8).append(" : ").append(if (ASMDebug.INSTANCE.getDebugEnabled(var8))
                           "enable"
                           else
                           "disable").toString()
               ) as IChatComponent)
         }
      } else {
         Companion.drawCommandHelp(sender)
         sender.func_145747_a(ChatComponentText("§2----------") as IChatComponent)
      }
   }
```

### `fun func_71516_a(p_71516_1_: ICommandSender?, p_71516_2_: Array<java.lang.String>): MutableList<*>? {`  (行 101-128, 28行)
```kotlin
   fun func_71516_a(p_71516_1_: ICommandSender?, p_71516_2_: Array<java.lang.String>): MutableList<*>? {
var var10000: java.util.List
      when (p_71516_2_.length) {
         1 -> {
            val `$this$toTypedArray$iv`: Array<ASMDebugType> = ASMDebugType.values()
            val var17: java.util.Collection = ArrayList()
            val `$this$apply`: Array<ASMDebugType> = `$this$toTypedArray$iv`
            val var8: Int = `$this$toTypedArray$iv`.length

            repeat(var8) { var9 ->
               var17.add(`$this$apply`[var9].name())
            }

            var17 as java.util.List.add("?")
            val var24: Array<Any> = var17.toArray(arrayOfNulls(0))
            if (var24 == null) {
               throw TypeCastException("null cannot be cast to non-null type kotlin.Array<T>")
            }

            var10000 = CommandBase.func_71530_a(p_71516_2_, Arrays.copyOf(var24 as Array<java.lang.String>, (var24 as Array<java.lang.String>).length) as Array<java.lang.String>)
            break
         }
         2 -> var10000 = CommandBase.func_71530_a(p_71516_2_, arrayOf("true", "false", "enable", "disable"))
         else -> var10000 = null
      }

      var10000
   }
```

### `public fun drawCommandHelp(sender: ICommandSender) {`  (行 131-148, 18行)
```kotlin
      public fun drawCommandHelp(sender: ICommandSender) {
         sender.func_145747_a(ChatComponentText("§2-----ASMDebug command help-----") as IChatComponent)
         sender.func_145747_a(ChatComponentText("/ASMDebug ? ASMDebug: ヘルプを表示") as IChatComponent)
         sender.func_145747_a(ChatComponentText("/ASMDebug <flag name>: フラグのenable/disableを表示") as IChatComponent)
         sender.func_145747_a(ChatComponentText("/ASMDebug <flag name> [ disable | enable ]: フラグのenable/disableを設定") as IChatComponent)
         val var4: Array<ASMDebugType> = ASMDebugType.values()
         val var5: Int = var4.length

         repeat(var5) { var3 ->
            val value: ASMDebugType = var4[var3]
            sender.func_145747_a(ChatComponentText(
                  StringBuilder().append("/ASMDebug ").append(var4[var3].name()).append(':').toString()
               ) as IChatComponent)
            sender.func_145747_a(ChatComponentText(
                  StringBuilder().append("    ").append(value.getDescription()).toString()
               ) as IChatComponent)
         }
      }
```

## 简单方法（3个，getter/setter/短方法，折叠）
- `fun func_71517_b(): java.lang.String {` (行17)
- `fun func_71518_a(p_71518_1_: ICommandSender): java.lang.String {` (行21)
- `fun func_82362_a(): Int {` (行25)
