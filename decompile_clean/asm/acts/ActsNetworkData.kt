package com.gitlab.minecraft_defense_force.asm.acts

import com.gitlab.minecraft_defense_force.asm.enums.ActsMode
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.TileUYK43_ACTS
import com.gitlab.minecraft_defense_force.asm.machineO.nora1.TileNORA
import com.gitlab.minecraft_defense_force.asm.machineO.spg62.TileSPG62
import com.gitlab.minecraft_defense_force.asm.machineO.usc42.TileUSC42
import com.gitlab.minecraft_defense_force.asm.radar.TileSPY1D
import com.gitlab.minecraft_defense_force.asm.radar.TileSurfaceRadarBase
import com.gitlab.minecraft_defense_force.asm.radarEntity.server.ServerEntityRadarAccess
import com.gitlab.minecraft_defense_force.asm.toolStruct.IASMNetworkData
import com.gitlab.minecraft_defense_force.asm.toolStruct.KotlinUtil
import com.gitlab.minecraft_defense_force.asm.vector.Vec3I
import com.gitlab.minecraft_defense_force.asm.weapon.TileNavalGun
import com.gitlab.minecraft_defense_force.asm.weapon.ciwsBlock1B.TileCIWSBlock1B
import com.gitlab.minecraft_defense_force.asm.weapon.mk141HMLauncher.TileHMLauncher
import com.gitlab.minecraft_defense_force.asm.weapon.mk455inchGun.mod2.TileMk455inchGunMod2
import com.gitlab.minecraft_defense_force.asm.weapon.mk455inchGun.mod4.TileMk455inchGunMod4
import com.gitlab.minecraft_defense_force.asm.weapon.otoM127mm.TileOtoM127mm
import com.gitlab.minecraft_defense_force.asm.weapon.vls.TileVLS
import java.util.ArrayList
import java.util.BitSet
import kotlin.jvm.internal.Intrinsics

public class ActsNetworkData(centerACTS: TileUYK43_ACTS) : IASMNetworkData {
   public open val actsMode: ActsMode
   public open val listSurfaceRadar: ArrayList<TileSurfaceRadarBase>

   public open var tileNora: TileNORA?
      internal final set

   public final var actsUYK43SPY: ActsUYK43_SPY1D?
      internal set

   public open val posUYK43SPY: Vec3I?
   private final val emptyArrayList: ArrayList<TileSPY1D>

   public open var listSPY1D_All: ArrayList<TileSPY1D>
      internal final set

   public open var tileUSC42: TileUSC42?
      internal final set

   public open lateinit var radarAccess: ServerEntityRadarAccess
      internal final set

   public open val listVLS: ArrayList<TileVLS>
   public open val listHML: ArrayList<TileHMLauncher>
   public open val listSPG: ArrayList<TileSPG62>
   public open val listCIWS: ArrayList<TileCIWSBlock1B>
   public open val tileNavGuns: ArrayList<TileNavalGun>
   public final val centerACTS: TileUYK43_ACTS

   public open val surfaceRadarEnabled: Boolean
      public open get() {
         val `$this$any$iv`: java.lang.Iterable = this.getListSurfaceRadar()
         var var10000: Boolean
         if (`$this$any$iv` is java.util.Collection
            && `$this$any$iv` as java.util.Collection.isEmpty()) {
            var10000 = false
         } else {
            val var3: java.util.Iterator = `$this$any$iv`.iterator()

            while (true) {
               if (!var3.hasNext()) {
                  var10000 = false
                  break
               }

               if (var3.next() as TileSurfaceRadarBase.getPower()) {
                  var10000 = true
                  break
               }
            }
         }

         return var10000
      }


   public open val noraEnabled: Boolean
      public open get() {
         return this.getTileNora()
            != null
         }


   public open val usc42Enabled: Boolean
      public open get() {
         val var10000: TileUSC42 = this.getTileUSC42()
         return var10000 != null && var10000.getPower()
      }


   public open val listSPY1D_ON: ArrayList<TileSPY1D>
      public open get() {
         return if (this.actsUYK43SPY != null
               && this.actsUYK43SPY.getPower())
            this.getListSPY1D_All()
            else
            this.emptyArrayList
         }


   public open val spy1DAng: BitSet
      public open get() {
         val `$this$map$iv`: java.lang.Iterable = this.getListSPY1D_ON()
         val `destination$iv$iv`: java.util.Collection = ArrayList(
            CollectionsKt.collectionSizeOrDefault(`$this$map$iv`, 10)
         )
         val var6: java.util.Iterator = `$this$map$iv`.iterator()

         while (var6.hasNext()) {
            `destination$iv$iv`.add(Integer.valueOf(var6.next() as TileSPY1D.func_145832_p()))
         }

         return KotlinUtil.bitSetFromIndices(CollectionsKt.asSequence(`destination$iv$iv` as java.util.List))
      }


   public open val tileOtoM127mms: ArrayList<TileOtoM127mm>
      public open get() {
         val `$this$filterIsInstanceTo$iv$iv`: java.lang.Iterable = this.getTileNavGuns()
         val `destination$iv$iv`: java.util.Collection = ArrayList()
         val var6: java.util.Iterator = `$this$filterIsInstanceTo$iv$iv`.iterator()

         while (var6.hasNext()) {
            val `element$iv$iv`: Any = var6.next()
            if (`element$iv$iv` is TileOtoM127mm) {
               `destination$iv$iv`.add(`element$iv$iv`)
            }
         }

         return (`destination$iv$iv` as java.util.List) as ArrayList<TileOtoM127mm>
      }


   public open val tileMk45mod2s: ArrayList<TileMk455inchGunMod2>
      public open get() {
         val `$this$filterIsInstanceTo$iv$iv`: java.lang.Iterable = this.getTileNavGuns()
         val `destination$iv$iv`: java.util.Collection = ArrayList()
         val var6: java.util.Iterator = `$this$filterIsInstanceTo$iv$iv`.iterator()

         while (var6.hasNext()) {
            val `element$iv$iv`: Any = var6.next()
            if (`element$iv$iv` is TileMk455inchGunMod2) {
               `destination$iv$iv`.add(`element$iv$iv`)
            }
         }

         return (`destination$iv$iv` as java.util.List) as ArrayList<TileMk455inchGunMod2>
      }


   public open val tileMk45mod4s: ArrayList<TileMk455inchGunMod4>
      public open get() {
         val `$this$filterIsInstanceTo$iv$iv`: java.lang.Iterable = this.getTileNavGuns()
         val `destination$iv$iv`: java.util.Collection = ArrayList()
         val var6: java.util.Iterator = `$this$filterIsInstanceTo$iv$iv`.iterator()

         while (var6.hasNext()) {
            val `element$iv$iv`: Any = var6.next()
            if (`element$iv$iv` is TileMk455inchGunMod4) {
               `destination$iv$iv`.add(`element$iv$iv`)
            }
         }

         return (`destination$iv$iv` as java.util.List) as ArrayList<TileMk455inchGunMod4>
      }


   init {
      Intrinsics.checkParameterIsNotNull(centerACTS, "centerACTS")
      super()
      this.centerACTS = centerACTS
      this.actsMode = ActsMode.ACTS
      this.listSurfaceRadar = ArrayList<>()
      this.posUYK43SPY = if (this.actsUYK43SPY != null) vec else null
      this.emptyArrayList = ArrayList<>()
      this.listSPY1D_All = ArrayList<>()
      this.listVLS = ArrayList<>()
      this.listHML = ArrayList<>()
      this.listSPG = ArrayList<>()
      this.listCIWS = ArrayList<>()
      this.tileNavGuns = ArrayList<>()
   }
}
