package com.gitlab.minecraft_defense_force.asm

import com.gitlab.minecraft_defense_force.asm.debug.CommandASMDebug
import com.gitlab.minecraft_defense_force.asm.network.PacketHandlerASM
import com.gitlab.minecraft_defense_force.asm.network.other.CTULShowMessage
import kotlin.jvm.internal.Intrinsics
import net.minecraft.command.CommandBase
import net.minecraft.command.ICommandSender
import net.minecraft.entity.player.EntityPlayer
import net.minecraft.entity.player.EntityPlayerMP
import net.minecraft.util.ChatComponentText
import net.minecraft.util.IChatComponent

public class CommandASM : CommandBase {
   fun func_71517_b(): java.lang.String {
      "ASM"
   }

   fun func_71518_a(p_71518_1_: ICommandSender): java.lang.String {
      "ASM:commandUsage."
   }

   fun func_82362_a(): Int {
      3
   }

   fun func_71515_b(sender: ICommandSender, var2: Array<java.lang.String>) {
      if (var2.length != 0) {
         val var7: java.lang.String = var2[0]
         when (var2[0].hashCode()) {
            63 -> {
               if (var7.equals("?")) {
                  sender.func_145747_a(ChatComponentText("§2-----ASMコマンドヘルプ-----") as IChatComponent)
                  sender.func_145747_a(ChatComponentText("/ASM CTUL  ->Cable Tick update List ケーブルの処理に登録されているブロックリストを出力") as IChatComponent)
                  sender.func_145747_a(ChatComponentText("/ASM NLT <R|A> [EntityName]  -><Remove or Add>  AddNon Lock Type レーダーに表示しないEntityタイプのリスト") as IChatComponent)
                  CommandASMDebug.Companion.drawCommandHelp(sender)
                  sender.func_145747_a(ChatComponentText("§2----------") as IChatComponent)
               }
            }
            77398 -> {
               if (var7.equals("NLT")) {
                  if (3 <= var2.length) {
                     if (Intrinsics.areEqual(var2[1], "R")) {
                        ASMConfigCore.INSTANCE.removeNoneLookType(var2[2])
                        sender.func_145747_a(ChatComponentText(
                              StringBuilder().append(" ASM : Radar Non Lock Type Remove ").append(var2[2]).toString()
                           ) as IChatComponent)
                     } else if (Intrinsics.areEqual(var2[1], "A")) {
                        ASMConfigCore.INSTANCE.addNoneLookType(var2[2])
                        sender.func_145747_a(ChatComponentText(
                              StringBuilder().append(" ASM : Radar Non Lock Type Add ").append(var2[2]).toString()
                           ) as IChatComponent)
                     }
                  } else {
                     sender.func_145747_a(ChatComponentText("-----------------------") as IChatComponent)
                     sender.func_145747_a(ChatComponentText("ASM NonLock Entity Type List") as IChatComponent)
                     sender.func_145747_a(ChatComponentText("-----------------------") as IChatComponent)
                     var var9: StringBuilder = StringBuilder()
                     val var10: java.util.Iterator = ASMConfigCore.INSTANCE.getNoneLookType().iterator()

                     // $VF: Unable to resugar Kotlin loop from Java for loop
                     var var11: Int = 1
                     while (true) {
                        if (var10.hasNext()) break
                        if (var11 != 1) {
                           var9.append(", ")
                        }

                        var9.append(var10.next() as java.lang.String)
                        if (var11 % 6 == 0) {
                           sender.func_145747_a(ChatComponentText(
                                 StringBuilder().append(' ').append(var9).toString()
                              ) as IChatComponent)
                           var9 = StringBuilder()
                        }

                        var11++
                     }

                     sender.func_145747_a(ChatComponentText(
                           StringBuilder().append(' ').append(var9).toString()
                        ) as IChatComponent)
                     sender.func_145747_a(ChatComponentText("-----------------------") as IChatComponent)
                  }
               }
            }
            2079432 -> {
               if (var7.equals("CTUL")) {
                  val var8: EntityPlayer = sender as EntityPlayer
                  sender as EntityPlayer.func_146105_b(ChatComponentText("-----------------------") as IChatComponent)
                  PacketHandlerASM.sendPacketEPM(CTULShowMessage(), var8 as EntityPlayerMP)
               }
            }
            else -> {}
         }
      }
   }

   fun func_71516_a(p_71516_1_: ICommandSender?, p_71516_2_: Array<java.lang.String>?): MutableList<*>? {
      if (p_71516_2_ == null) {
         Intrinsics.throwNpe()
      }

      if (p_71516_2_.length == 1)
         CommandBase.func_71530_a(p_71516_2_, arrayOf("CTUL", "NLT", "?"))
         else
         (
            if (p_71516_2_.length == 2
                  && Intrinsics.areEqual(p_71516_2_[0], "NLT"))
               CommandBase.func_71530_a(p_71516_2_, arrayOf("R", "A"))
               else
               null
         )
      }
}
