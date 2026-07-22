package com.gitlab.minecraft_defense_force.asm.gui

import com.gitlab.minecraft_defense_force.asm.gui.newGui.GuiContainerGuiElement
import com.gitlab.minecraft_defense_force.asm.gui.newGui.RadioButtonController
import com.gitlab.minecraft_defense_force.asm.gui.newGui.SimpleContainerGuiElement
import com.gitlab.minecraft_defense_force.asm.gui.newGui.buttons.NCustomGuiButtonOnOff
import com.gitlab.minecraft_defense_force.asm.gui.toastAlert.ToastContainer
import com.gitlab.minecraft_defense_force.asm.machineI.uyk44.TileUYK44
import com.gitlab.minecraft_defense_force.asm.machineI.uyk44.UYK44Type
import com.gitlab.minecraft_defense_force.asm.network.PacketHandlerASM
import com.gitlab.minecraft_defense_force.asm.network.tileSync.UYK44ModeSetMessage
import com.gitlab.minecraft_defense_force.asm.vector.Vec2D
import kotlin.jvm.internal.Intrinsics
import net.minecraft.entity.player.EntityPlayer
import net.minecraft.world.World

public class UYK44GUI(player: EntityPlayer, world: World, tileUYK44: TileUYK44) : GuiContainerGuiElement {
   protected open val containerImpl: SimpleContainerGuiElement
   private final val modeRadio: RadioButtonController<UYK44Type>
   private final val tileUYK44: TileUYK44

   private fun onChangeMode(type: UYK44Type) {
      this.tileUYK44.setMode(type)
      PacketHandlerASM.sendPacketServer(UYK44ModeSetMessage(this.tileUYK44, type))
   }

   init {
      Intrinsics.checkParameterIsNotNull(player, "player")
      Intrinsics.checkParameterIsNotNull(world, "world")
      Intrinsics.checkParameterIsNotNull(tileUYK44, "tileUYK44")
      super(ContainerASM(player, world, tileUYK44))
      this.tileUYK44 = tileUYK44
      this.containerImpl = SimpleContainerGuiElement(Vec2D(400, 220))
      this.modeRadio = RadioButtonController<>(UYK44Type.None, false, false, 6, null)
      val `$this$apply`: SimpleContainerGuiElement = this.containerImpl
      `$this$apply`.setBackGroundColor(0)
      val `$this$applyx`: RadioButtonController = this.modeRadio
      val uyk44Types: Array<UYK44Type> = UYK44Type.values()
      val rowCount: Int = 4
      var index: Int = 1
      val var17: Int = ArraysKt.getLastIndex(uyk44Types)
      if (1 <= var17) {
         while (true) {
            `$this$apply`.unaryPlus(
               `$this$applyx`.addAsRadio(
                  NCustomGuiButtonOnOff(
                     60,
                     `$this$apply`.size.div(2).plus(Vec2D(-180 + 70 * ((index - 1) / rowCount), -100 + 30 * ((index - 1) % rowCount))),
                     uyk44Types[index].viewName,
                     null,
                     8,
                     null
                  ),
                  uyk44Types[index]
               )
            )
            if (index == var17) {
               break
            }

            index++
         }
      }

      `$this$applyx`.onChanged.subscribe(UYK44GUI$1$1$1(this))
      `$this$apply`.unaryPlus(ToastContainer(`$this$apply`.size, GuiId.UYK44))
      this.modeRadio.value = this.tileUYK44.mode
   }
}
