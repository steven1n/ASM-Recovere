package com.gitlab.minecraft_defense_force.asm.debug

import com.gitlab.minecraft_defense_force.asm.block.hitBox.TileHitBox
import com.gitlab.minecraft_defense_force.asm.enums.PowerCategory
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.TileUYK43_CD
import com.gitlab.minecraft_defense_force.asm.network.PacketHandlerASM
import com.gitlab.minecraft_defense_force.asm.network.other.DebugGetInfoMessage
import com.gitlab.minecraft_defense_force.asm.toolStruct.IPowerControlledByUser
import com.gitlab.minecraft_defense_force.asm.toolStruct.KotlinUtil
import java.lang.reflect.Field
import java.util.ArrayList
import java.util.LinkedHashMap
import java.util.Map.Entry
import kotlin.coroutines.Continuation
import kotlin.jvm.functions.Function2
import kotlin.jvm.internal.Intrinsics
import kotlin.jvm.internal.TypeIntrinsics
import net.minecraft.entity.player.EntityPlayer
import net.minecraft.item.Item
import net.minecraft.item.ItemStack
import net.minecraft.tileentity.TileEntity
import net.minecraft.util.ChatComponentText
import net.minecraft.util.IChatComponent
import net.minecraft.world.World

public object ItemDebugGetInfo : Item {
   private final val infoPrinters: MutableMap<Class<*>, (com.gitlab.minecraft_defense_force.asm.debug.ItemDebugGetInfo.InfoPrinter, TileEntity) -> Unit> =
      LinkedHashMap() as java.util.Map
      @JvmStatic
   public ItemDebugGetInfo INSTANCE;

   public open fun onItemUseFirst(
      stack: ItemStack?,
      player: EntityPlayer,
      world: World,
      x: Int,
      y: Int,
      z: Int,
      side: Int,
      hitX: Float,
      hitY: Float,
      hitZ: Float
   ): Boolean {
      if (!world.field_72995_K) {
         return false
      } else {
         val te: TileEntity = world.func_147438_o(x, y, z)
         player.func_145747_a(ChatComponentText("§2=====client§2=======") as IChatComponent)
         this.printInfo(player, te)
         PacketHandlerASM.sendPacketServer(DebugGetInfoMessage(te))
         return true
      }
   }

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

   private fun getInfoPrinter(tileEntity: TileEntity): ((com.gitlab.minecraft_defense_force.asm.debug.ItemDebugGetInfo.InfoPrinter, TileEntity) -> Unit)? {
      return infoPrinters.get(tileEntity.getClass()) as (ItemDebugGetInfo.InfoPrinter?, TileEntity?) -> Unit
   }

   @PublishedApi
   internal fun addPrinter(`for`: Class<*>, block: (com.gitlab.minecraft_defense_force.asm.debug.ItemDebugGetInfo.InfoPrinter, TileEntity) -> Unit) {
      infoPrinters.put(var1, block)
   }

   private final val allDeclaredFields: Sequence<Field>
      private final get() {
         return SequencesKt.sequence({
               return this.create(var1, var2 as Continuation) as <unrepresentable>.invokeSuspend(Unit.INSTANCE)
            } as Function2)
      }


   public fun Any.objHash(): String {
      val var10000: StringBuilder = StringBuilder().append('(')
      val var13: java.lang.String = Integer.toString(System.identityHashCode(`$this$objHash`), CharsKt.checkRadix(16))
      val var8: java.lang.String = StringsKt.padStart$default(var13, 4, '\u0000', 2, null)
      if (var8 == null) {
         throw TypeCastException("null cannot be cast to non-null type java.lang.String")
      } else {
         val var14: java.lang.String = var8.substring(0, 4)
         return var10000.append(var14).append(')').toString()
      }
   }

   public fun TileEntity?.info(): String {
      return if (`$this$info` != null)
         StringBuilder().append(`$this$info`.getClass().getSimpleName()).append(this.objHash(`$this$info`)).append(' ').append(KotlinUtil.getVec(`$this$info`)).toString()
         else
         "null"
      }

   @JvmStatic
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

   public interface InfoPrinter {
      public open fun Any.objHash(): String {
      }

      public open fun TileEntity?.info(): String {
      }

      public open fun Any.asTe(): TileEntity {
      }

      public abstract fun println(any: Any) {
      }

      // $VF: Class flags could not be determined
      internal class DefaultImpls {
         @JvmStatic
         fun objHash(`$this`: ItemDebugGetInfo.InfoPrinter, `$this$objHash`: Any): java.lang.String {
            val var10000: StringBuilder = StringBuilder().append('(')
            val var13: java.lang.String = Integer.toString(System.identityHashCode(`$this$objHash`), CharsKt.checkRadix(16))
            val var8: java.lang.String = StringsKt.padStart$default(var13, 4, '\u0000', 2, null)
            if (var8 == null) {
               throw TypeCastException("null cannot be cast to non-null type java.lang.String")
            } else {
               val var14: java.lang.String = var8.substring(0, 4)
               var10000.append(var14).append(')').toString()
            }
         }

         @JvmStatic
         fun info(`$this`: ItemDebugGetInfo.InfoPrinter, `$this$info`: TileEntity?): java.lang.String {
            if (`$this$info` != null)
               StringBuilder().append(`$this$info`.getClass().getSimpleName()).append(`$this`.objHash(`$this$info`)).append(' ').append(KotlinUtil.getVec(`$this$info`)).toString()
               else
               "null"
            }

         @JvmStatic
         fun asTe(`$this`: ItemDebugGetInfo.InfoPrinter, `$this$asTe`: Any): TileEntity {
            `$this$asTe` as TileEntity
         }
      }
   }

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
}
