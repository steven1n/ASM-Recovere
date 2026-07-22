package com.gitlab.minecraft_defense_force.asm.gui

import com.gitlab.minecraft_defense_force.asm.gui.newGui.GuiContainerGuiElement
import com.gitlab.minecraft_defense_force.asm.gui.newGui.IconGuiElement
import com.gitlab.minecraft_defense_force.asm.gui.newGui.SimpleContainerGuiElement
import com.gitlab.minecraft_defense_force.asm.gui.newGui.TextGuiElement
import com.gitlab.minecraft_defense_force.asm.gui.newGui.buttons.NGuiButton
import com.gitlab.minecraft_defense_force.asm.network.PacketHandlerASM
import com.gitlab.minecraft_defense_force.asm.network.other.SwitchVLSPage
import com.gitlab.minecraft_defense_force.asm.vector.Vec2D
import com.gitlab.minecraft_defense_force.asm.weapon.vls.TileVLS
import kotlin.jvm.internal.Intrinsics
import net.minecraft.client.resources.I18n
import net.minecraft.inventory.IInventory
import net.minecraft.util.ResourceLocation

public class VLSGuiChest(vlsChestInventory: TileVLS, upperChestInventory: IInventory, page: Int) : GuiContainerGuiElement {
   protected open val containerImpl: SimpleContainerGuiElement
   public final val prevButton: NGuiButton
   public final val nextButton: NGuiButton
   private final val vlsChestInventory: TileVLS
   private final val upperChestInventory: IInventory
   @JvmStatic
   private int sizeX = 176;
   @JvmStatic
   private int sizeY = 200;
   @JvmStatic
   private Vec2D guiSize = Vec2D(176, 200);
   @JvmStatic
   private ResourceLocation backgoround = ResourceLocation("aegissystemmod", "textures/gui/vls_inventory.png");
   @JvmStatic
   public VLSGuiChest.Companion Companion = VLSGuiChest.Companion(null);

   private fun getInventoryName(inventory: IInventory): String {
      if (inventory.func_145818_k_()) {
         val var2: java.lang.String = inventory.func_145825_b()
         return var2
      } else {
         val var10000: java.lang.String = I18n.func_135052_a(inventory.func_145825_b(), arrayOfNulls(0))
         return var10000
      }
   }

   private fun onPrevClick() {
      PacketHandlerASM.sendPacketServer(SwitchVLSPage(this.vlsChestInventory, 0))
   }

   private fun onNextClick() {
      PacketHandlerASM.sendPacketServer(SwitchVLSPage(this.vlsChestInventory, 1))
   }

   init {
      Intrinsics.checkParameterIsNotNull(vlsChestInventory, "vlsChestInventory")
      Intrinsics.checkParameterIsNotNull(upperChestInventory, "upperChestInventory")
      super(VLSContainerChest(InventoryPages(vlsChestInventory, page), vlsChestInventory, upperChestInventory))
      this.vlsChestInventory = vlsChestInventory
      this.upperChestInventory = upperChestInventory
      this.containerImpl = SimpleContainerGuiElement(guiSize)
      val `$this$apply`: SimpleContainerGuiElement = this.containerImpl
      `$this$apply`.unaryPlus(IconGuiElement(guiSize, backgoround, Vec2D(0.6875, 0.78125), false, 8, null))
      this.prevButton = `$this$apply`.unaryPlus(NGuiButton(20, 12, Vec2D(108, 98), null, VLSGuiChest$1$1(this), 8, null))
      this.nextButton = `$this$apply`.unaryPlus(NGuiButton(20, 12, Vec2D(133, 98), null, VLSGuiChest$1$2(this), 8, null))
      `$this$apply`.unaryPlus(TextGuiElement(this.getInventoryName(this.vlsChestInventory), 4210752, Vec2D(18, 8), null, 8, null))
      `$this$apply`.unaryPlus(TextGuiElement(this.getInventoryName(this.upperChestInventory), 4210752, Vec2D(8, 106), null, 8, null))
      if (32 < this.vlsChestInventory.func_70302_i_()) {
         if (page == 0) {
            this.prevButton.setVisible(false)
            this.nextButton.setVisible(true)
         } else if (page == 1) {
            this.prevButton.setVisible(true)
            this.nextButton.setVisible(false)
         }
      } else {
         this.prevButton.setVisible(false)
         this.nextButton.setVisible(false)
      }
   }

   public companion object
}
