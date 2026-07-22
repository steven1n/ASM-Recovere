package com.gitlab.minecraft_defense_force.asm.gui

import com.gitlab.minecraft_defense_force.asm.missile.item.MissileItem
import com.gitlab.minecraft_defense_force.asm.weapon.vls.TileVLS
import kotlin.jvm.internal.Intrinsics
import net.minecraft.inventory.IInventory
import net.minecraft.inventory.Slot
import net.minecraft.item.Item
import net.minecraft.item.ItemStack

public class VLSSlot(inventory: IInventory, tileVLS: TileVLS, slotIndex: Int, xPos: Int, zPos: Int) : Slot {
   private final var offset: Int
   private final val tileVLS: TileVLS

   fun func_75211_c(): ItemStack? {
      this.field_75224_c.func_70301_a(this.getSlotIndex())
   }

   fun func_75209_a(p_75209_1_: Int): ItemStack? {
      this.field_75224_c.func_70298_a(this.getSlotIndex(), p_75209_1_)
   }

   fun func_75214_a(`is`: ItemStack): Boolean {
      val flag: Boolean = `is`.func_77973_b() is MissileItem
      val var10001: TileVLS = this.tileVLS
      val var10002: Item = `is`.func_77973_b()
      flag and var10001.canPutItemFromType(var10002, this.getSlotIndex() + this.offset)
   }

   fun func_75215_d(`is`: ItemStack?) {
      this.field_75224_c.func_70299_a(this.getSlotIndex(), `is`)
      this.func_75218_e()
      this.tileVLS.initModuleCell(this.getSlotIndex() + this.offset)
   }

   fun func_75218_e() {
      super.func_75218_e()
      this.tileVLS.initModuleCell(this.getSlotIndex() + this.offset)
   }

   init {
      Intrinsics.checkParameterIsNotNull(inventory, "inventory")
      Intrinsics.checkParameterIsNotNull(tileVLS, "tileVLS")
      super(inventory, slotIndex, xPos, zPos)
      this.tileVLS = tileVLS
      if (this.field_75224_c is InventoryPages) {
         this.offset = (this.field_75224_c as InventoryPages).offcet
      }
   }
}
