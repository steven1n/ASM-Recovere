package com.gitlab.minecraft_defense_force.asm.machineI.electric

import com.gitlab.minecraft_defense_force.asm.TickEventManager
import com.gitlab.minecraft_defense_force.asm.block.seat.EntitySeat
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.TileUYK43_CD
import com.gitlab.minecraft_defense_force.asm.network.PacketHandlerASM
import com.gitlab.minecraft_defense_force.asm.network.tileSync.MSetSeat
import com.gitlab.minecraft_defense_force.asm.toolStruct.CustomTileEntity
import com.gitlab.minecraft_defense_force.asm.toolStruct.ISeat
import cpw.mods.fml.relauncher.Side
import cpw.mods.fml.relauncher.SideOnly
import kotlin.jvm.internal.Intrinsics
import net.minecraft.tileentity.TileEntity
import net.minecraft.util.AxisAlignedBB
import net.minecraft.world.World

public class TileElectric : CustomTileEntity, ISeat {
   private final var checkWCS: Int

   public final var tileUYK43CD: TileUYK43_CD?
      private set

   private final var isRemote: Boolean

   public open var seat: EntitySeat?
      public open set(seat) {
         if (this.getSeat()
               != null
            && this.getSeat()
               != seat) {
            val var10000: EntitySeat = this.getSeat()
            if (var10000 == null) {
               Intrinsics.throwNpe()
            }

            var10000.func_70106_y()
         }

         this.seat = seat
      }


   override fun func_145845_h() {
      super.func_145845_h()
      if (this.getSeat()
            == null
         && !this.field_145850_b.field_72995_K) {
         val var10003: World = this.field_145850_b
this.setSeat(EntitySeat(var10003, this))
         when (this.func_145832_p()) {
            0 -> {
               val var4: EntitySeat = this.getSeat()
               if (var4 == null) {
                  Intrinsics.throwNpe()
               }

               var4.func_70107_b((double)this.field_145851_c + 0.5, (double)this.field_145848_d - 0.25, (double)this.field_145849_e + 0.5 + 1.2)
               break
            }
            1 -> {
               val var3: EntitySeat = this.getSeat()
               if (var3 == null) {
                  Intrinsics.throwNpe()
               }

               var3.func_70107_b((double)this.field_145851_c + 0.5 - 1.2, (double)this.field_145848_d - 0.25, (double)this.field_145849_e + 0.5)
               break
            }
            2 -> {
               val var2: EntitySeat = this.getSeat()
               if (var2 == null) {
                  Intrinsics.throwNpe()
               }

               var2.func_70107_b((double)this.field_145851_c + 0.5, (double)this.field_145848_d - 0.25, (double)this.field_145849_e + 0.5 - 1.2)
               break
            }
            3 -> {
               val var10000: EntitySeat = this.getSeat()
               if (var10000 == null) {
                  Intrinsics.throwNpe()
               }

               var10000.func_70107_b((double)this.field_145851_c + 0.5 + 1.2, (double)this.field_145848_d - 0.25, (double)this.field_145849_e + 0.5)
            }
            else -> {}
         }

         this.field_145850_b.func_72838_d(this.getSeat())
         val var10001: PacketHandlerASM = PacketHandlerASM.INSTANCE
         val var10002: MSetSeat = MSetSeat
         val var10004: ISeat = this
         val var10005: EntitySeat = this.getSeat()
         if (var10005 == null) {
            Intrinsics.throwNpe()
         }

         var10002./* $VF: Unable to resugar constructor */<init>(
            var10004, var10005.func_145782_y()
         )
         this.sendToLoadingPlayers(var10001, var10002)
      }

      val bCheck: Int = TickEventManager.INSTANCE.getBCheck(this.isRemote)
      if (TickEventManager.INSTANCE.canBCheck(this.isRemote)
         && bCheck > 0
         && this.checkWCS != 0
         && this.checkWCS < bCheck) {
         this.checkWCS = 0
         this.tileUYK43CD = null as TileUYK43_CD
      }
   }

   public fun setWCSData(theWorld: World, check: Int, tileSC: TileUYK43_CD) {
      this.checkWCS = check
      this.tileUYK43CD = tileSC
      this.isRemote = theWorld.field_72995_K
   }

   @SideOnly(Side.CLIENT)
   public open fun getRenderBoundingBox(): AxisAlignedBB {
      val var10000: AxisAlignedBB = AxisAlignedBB.func_72330_a((double)this.field_145851_c - 1.0, (double)this.field_145848_d - 0.5, (double)this.field_145849_e - 1.0, (double)this.field_145851_c + 2.0, (double)this.field_145848_d + 1.05, (double)this.field_145849_e + 2.0)
      return var10000
   }

   public open val tileEntity: TileEntity
      public open get() {
         return this
      }


   public open val seats: Array<EntitySeat>?
      public open get() {
         return null
      }


   public override fun setSeat(id: Int, seat: EntitySeat) {
      if (this.getSeat()
            != null
         && this.getSeat()
            != seat) {
         val var10000: EntitySeat = this.getSeat()
         if (var10000 == null) {
            Intrinsics.throwNpe()
         }

         var10000.func_70106_y()
      }

      this.setSeat(seat)
   }
}
