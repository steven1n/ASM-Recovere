package com.gitlab.minecraft_defense_force.asm.weapon.base

import com.gitlab.minecraft_defense_force.asm.enums.MissileType
import com.gitlab.minecraft_defense_force.asm.enums.MissileTypeKt
import com.gitlab.minecraft_defense_force.asm.missile.item.MissileItem
import com.gitlab.minecraft_defense_force.asm.toolStruct.Tool
import com.gitlab.minecraft_defense_force.asm.vector.Vec3D
import com.gitlab.minecraft_defense_force.asm.weapon.vls.CellMissileStatus
import kotlin.jvm.internal.Intrinsics
import net.minecraft.item.Item
import net.minecraft.item.ItemStack
import net.minecraft.nbt.NBTTagCompound

public abstract class TileLauncherNormal : TileLauncherBase {
   public final var itemStack: Array<ItemStack?>
      protected final set(<set-?>) {
         this.itemStack = var1
      }


   protected abstract fun getCellPosWithAng(cell: Int): Vec3D? {
   }

   protected abstract fun getCellPosWorld(cell: Int): Vec3D? {
   }

   public open fun getCellItem(cell: Int): ItemStack? {
      return if (cell < this.itemStack.length) this.itemStack[cell] else null
   }

   public override fun setCellItem(cell: Int, type: MissileType?) {
      if (cell < this.itemStack.length) {
         this.itemStack[cell] = Tool.INSTANCE.getMSItemStack(type)
      }
   }

   public fun getStackSize(MT: MissileType): Int {
      var ret: Int = 0
      val var5: Array<ItemStack> = this.itemStack
      val var6: Int = this.itemStack.length

      repeat(var6) { var4 ->
         var var12: MissileType
         run label31@{
            val chestContent: ItemStack = var5[var4]
            if (var5[var4] != null) {
               val var10000: Item = chestContent.func_77973_b()
               if (var10000 != null) {
                  var12 = MissileType.Companion.getType(var10000)
                  return@label31
               }
            }

            var12 = null
         }

         if (Intrinsics.areEqual(var12, MT)) {
            ret++
         }
      }

      return ret
   }

   public override fun setCellMissileStatus(cell: Int, status: CellMissileStatus) {
   }

   open fun func_145839_a(compound: NBTTagCompound) {
      super.func_145839_a(compound)
      val intArray: IntArray = compound.func_74759_k("itemStacks")
      if (intArray != null && intArray.length == this.itemStack.length) {
         var i: Int = 0

         for (m in intArray.length..i) {
            this.setCellItem(i, MissileType.Companion.getType(intArray[i]))
         }
      }
   }

   open fun func_145841_b(compound: NBTTagCompound) {
      super.func_145841_b(compound)
      val intArray: IntArray = IntArray(this.itemStack.length)
      var i: Int = 0

      for (var5 in this.itemStack.length..i) {
         val var6: ItemStack = this.itemStack[i]
         if (this.itemStack[i] == null) {
            intArray[i] = MissileTypeKt.getMemberID(MissileType.NONE)
         } else {
            intArray[i] = MissileTypeKt.getMemberID(MissileItem.Companion.getMSType(var6.func_77973_b()))
         }
      }

      compound.func_74783_a("itemStacks", intArray)
   }

   open fun func_70298_a(p_70298_1_: Int, p_70298_2_: Int): ItemStack? {
      if (this.itemStack[p_70298_1_] != null) {
         var var10000: ItemStack = this.itemStack[p_70298_1_]
         if (this.itemStack[p_70298_1_] == null) {
            Intrinsics.throwNpe()
         }

         if (var10000.field_77994_a <= p_70298_2_) {
            this.itemStack[p_70298_1_] = null as ItemStack
            var10000
         } else {
            var10000 = this.itemStack[p_70298_1_]
            if (this.itemStack[p_70298_1_] == null) {
               Intrinsics.throwNpe()
            }

            val var5: ItemStack = var10000.func_77979_a(p_70298_2_)
            var10000 = this.itemStack[p_70298_1_]
            if (this.itemStack[p_70298_1_] == null) {
               Intrinsics.throwNpe()
            }

            if (var10000.field_77994_a == 0) {
               this.itemStack[p_70298_1_] = null as ItemStack
            }

            this.update()
            var5
         }
      } else {
         null
      }
   }

   protected abstract override fun update() {
   }

   open fun TileLauncherNormal(chestSize: Int) {
      this.itemStack = arrayOfNulls(chestSize)
   }
}
