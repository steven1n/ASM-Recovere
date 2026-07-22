package com.gitlab.minecraft_defense_force.asm.weapon.vls

import com.gitlab.minecraft_defense_force.asm.enums.MissileType
import com.gitlab.minecraft_defense_force.asm.modelLoader.DirectionModelParallelLoad
import kotlin.jvm.internal.Intrinsics
import net.minecraft.util.ResourceLocation
import net.minecraftforge.client.model.AdvancedModelLoader
import net.minecraftforge.client.model.IModelCustom
import org.lwjgl.opengl.GL11

public abstract class VLSModelBase : DirectionModelParallelLoad<TileVLS> {
   private final val let: FloatArray = floatArrayOf(-2.975F, -2.225F, -1.475F, -0.725F, 0.725F, 1.475F, 2.225F, 2.975F)

   protected final lateinit var cell: IModelCustom
      internal set

   protected final lateinit var uptake: IModelCustom
      internal set

   protected final lateinit var canister13: IModelCustom
      internal set

   protected final lateinit var canister14: IModelCustom
      internal set

   protected final lateinit var adapter: IModelCustom
      internal set

   @Synchronized
   protected override fun loadModels() {
      if (!this.flagLoadedModel) {
         var var10001: IModelCustom = AdvancedModelLoader.loadModel(ResourceLocation("aegissystemmod", "models/vls_cell_hatch.obj"))
         this.cell = var10001
         var10001 = AdvancedModelLoader.loadModel(ResourceLocation("aegissystemmod", "models/vls_uptake_hatch.obj"))
         this.uptake = var10001
         var10001 = AdvancedModelLoader.loadModel(ResourceLocation("aegissystemmod", "models/mk13_canister.mqo"))
         this.canister13 = var10001
         var10001 = AdvancedModelLoader.loadModel(ResourceLocation("aegissystemmod", "models/mk14_canister.mqo"))
         this.canister14 = var10001
         var10001 = AdvancedModelLoader.loadModel(ResourceLocation("aegissystemmod", "models/mk18_canister_adapter.mqo"))
         this.adapter = var10001
         this.flagLoadedModel = true
      }
   }

   protected fun renderCell() {
      this.cell.renderAll()
   }

   private fun renderCanisterIfNotNone(TEV: TileVLS, cell: Int) {
      val type: MissileType = TEV.getCellItemSwap(cell)
      if (type != MissileType.NONE) {
         if (!Intrinsics.areEqual(MissileType.SM2, type)
            && !Intrinsics.areEqual(MissileType.VLA, type)
            && !Intrinsics.areEqual(MissileType.CANI13, type)) {
            this.canister14.renderOnly(arrayOf("obj1"))
            if (MissileType.Companion.isNotCanister(TEV.getCellItemSwap(cell))) {
               this.canister14.renderOnly(arrayOf("obj2"))
            }
         } else {
            this.canister13.renderOnly(arrayOf("obj1"))
            if (MissileType.Companion.isNotCanister(TEV.getCellItemSwap(cell))) {
               this.canister13.renderOnly(arrayOf("obj2"))
            }

            this.adapter.renderAll()
         }
      }
   }

   protected fun renderCanistersIfNotNone(TEV: TileVLS, firstCeil: Int) {
      var i: Int = 0

      // $VF: Unable to resugar Kotlin loop from Java for loop
      val var4: Byte = 7
      while (true) {
         if (i <= var4) break
         GL11.glPushMatrix()
         val cell: Int = firstCeil + i
         GL11.glTranslatef(this.let[i], 0.0F, 0.0F)
         this.renderCanisterIfNotNone(TEV, cell)
         GL11.glPopMatrix()

         i++
      }
   }

   protected fun renderCanistersIfNotNone2(TEV: TileVLS, firstCeil: Int) {
      var i: Int = 0

      // $VF: Unable to resugar Kotlin loop from Java for loop
      val var4: Byte = 7
      while (true) {
         if (i <= var4) break
         GL11.glPushMatrix()
         val cell: Int = firstCeil + 7 - i
         GL11.glTranslatef(this.let[i], 0.0F, 0.0F)
         this.renderCanisterIfNotNone(TEV, cell)
         GL11.glPopMatrix()

         i++
      }
   }

   protected fun renderCells(TEV: TileVLS, firstCeil: Int) {
      var i: Int = 0

      // $VF: Unable to resugar Kotlin loop from Java for loop
      val var4: Byte = 7
      while (true) {
         if (i <= var4) break
         val cell: Int = firstCeil + i
         GL11.glPushMatrix()
         GL11.glTranslatef(this.let[i], 0.0F, 0.0F)
         GL11.glRotatef(TEV.getAngle(cell), 1.0F, 0.0F, 0.0F)
         this.renderCell()
         GL11.glPopMatrix()

         i++
      }
   }

   protected fun renderCells2(TEV: TileVLS, firstCeil: Int) {
      var i: Int = 0

      // $VF: Unable to resugar Kotlin loop from Java for loop
      val var4: Byte = 7
      while (true) {
         if (i <= var4) break
         val cell: Int = firstCeil + 7 - i
         GL11.glPushMatrix()
         GL11.glTranslatef(this.let[i], 0.0F, 0.0F)
         GL11.glRotatef(TEV.getAngle(cell), 1.0F, 0.0F, 0.0F)
         this.renderCell()
         GL11.glPopMatrix()

         i++
      }
   }
}
