package com.gitlab.minecraft_defense_force.asm.toolStruct

import com.gitlab.minecraft_defense_force.asm.cable.MasterPort
import com.gitlab.minecraft_defense_force.asm.cable.SlavePort
import com.gitlab.minecraft_defense_force.asm.enums.ActsMode
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.TileUYK43_CD
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.TileUYK43_GunFCS
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.TileUYK43_LINK
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.TileUYK43_SPY1D
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.TileUYK43_WCS
import com.gitlab.minecraft_defense_force.asm.machineI.uyk44.TileUYK44CIWS
import com.gitlab.minecraft_defense_force.asm.machineI.uyk44.TileUYK44GunFCS
import com.gitlab.minecraft_defense_force.asm.machineI.uyk44.TileUYK44HarpoonMissile
import com.gitlab.minecraft_defense_force.asm.machineI.uyk44.TileUYK44MissileFCS
import com.gitlab.minecraft_defense_force.asm.machineI.uyk44.TileUYK44MissileVLS
import com.gitlab.minecraft_defense_force.asm.machineI.uyk44.TileUYK44SatelliteTR
import com.gitlab.minecraft_defense_force.asm.machineI.uyk44.TileUYK44SurfaceRadar
import com.gitlab.minecraft_defense_force.asm.machineO.nora1.TileNORA
import com.gitlab.minecraft_defense_force.asm.machineO.spg62.TileSPG62
import com.gitlab.minecraft_defense_force.asm.machineO.usc42.TileUSC42
import com.gitlab.minecraft_defense_force.asm.radar.TileSPY1D
import com.gitlab.minecraft_defense_force.asm.radar.TileSurfaceRadarBase
import com.gitlab.minecraft_defense_force.asm.radarEntity.server.ServerEntityRadarAccess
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

public class NormalNetworkData(tileCD: TileUYK43_CD) : IASMNetworkData {
   public open val actsMode: ActsMode

   public open lateinit var radarAccess: ServerEntityRadarAccess
      internal final set

   public final val tileCD: TileUYK43_CD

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


   public open val listSurfaceRadar: List<TileSurfaceRadarBase>
      public open get() {
         return SequencesKt.toList(SequencesKt.mapNotNull(this.tileCD.getSurfaceRadarPorts(), { it ->
                  val var10000: TileUYK44SurfaceRadar = it.getOtherPeer() as TileUYK44SurfaceRadar
                  if (var10000 != null) {
                     val var2: SlavePort = var10000.getSurfaceRadarPort()
                     if (var2 != null) {
                        var2.getOtherPeer() as TileSurfaceRadarBase
                     }
                  }

                  null
               }))
      }


   public open val tileNora: TileNORA?
      public open get() {
         val var10000: TileUYK44SatelliteTR = this.tileCD.getSatellitePort().getOtherPeer() as TileUYK44SatelliteTR
         if (var10000 != null) {
            val var1: SlavePort = var10000.getNorPort()
            if (var1 != null) {
               return var1.getOtherPeer() as TileNORA
            }
         }

         return null
      }


   public open val posUYK43SPY: Vec3I?
      public open get() {
         val var10000: TileUYK43_SPY1D = this.tileCD.getSpyPort().getOtherPeer() as TileUYK43_SPY1D
         return if (var10000 != null)
            KotlinUtil.getVec(var10000)
            else
            null
         }


   public open val listSPY1D_All: List<TileSPY1D>?
      public open get() {
         val var10000: TileUYK43_SPY1D = this.tileCD.getSpyPort().getOtherPeer() as TileUYK43_SPY1D
         return if (var10000 != null)
            var10000.getListSPY1D()
            else
            null
         }


   public open val listSPY1D_ON: List<TileSPY1D>?
      public open get() {
         val it: TileUYK43_SPY1D = this.tileCD.getSpyPort().getOtherPeer() as TileUYK43_SPY1D
         return if (it != null && it.getPower())
            it.getListSPY1D()
            else
            null
         }


   public open val tileUSC42: TileUSC42?
      public open get() {
         val var10000: TileUYK43_LINK = this.tileCD.getLinkPort().getOtherPeer() as TileUYK43_LINK
         return if (var10000 != null)
            var10000.getTileUSC42()
            else
            null
         }


   public open val spy1DAng: BitSet
      public open get() {
         val it: TileUYK43_SPY1D = this.tileCD.getSpyPort().getOtherPeer() as TileUYK43_SPY1D
         return if (it != null && it.getPower())
            it.getSpy1DAng()
            else
            BitSet()
         }


   public open val listVLS: List<TileVLS>
      public open get() {
         val var10000: TileUYK43_WCS = this.tileCD.getWcsPort().getOtherPeer() as TileUYK43_WCS
         val var1: Sequence = if (var10000 != null)
            var10000.getMissileVLSPorts()
            else
            null
            var var3: Sequence = var1
         if (var1 == null) {
            var3 = SequencesKt.emptySequence()
         }

         return SequencesKt.toList(SequencesKt.mapNotNull(var3, { it ->
                  val var10000: TileUYK44MissileVLS = it.getOtherPeer() as TileUYK44MissileVLS
                  if (var10000 != null) {
                     val var2: SlavePort = var10000.getVlsPort()
                     if (var2 != null) {
                        var2.getOtherPeer() as TileVLS
                     }
                  }

                  null
               }))
      }


   public open val listHML: List<TileHMLauncher>
      public open get() {
         val var10000: TileUYK43_WCS = this.tileCD.getWcsPort().getOtherPeer() as TileUYK43_WCS
         val var1: Sequence = if (var10000 != null)
            var10000.getHarpoonMissilePorts()
            else
            null
            var var3: Sequence = var1
         if (var1 == null) {
            var3 = SequencesKt.emptySequence()
         }

         return SequencesKt.toList(SequencesKt.mapNotNull(var3, { it ->
                  val var10000: TileUYK44HarpoonMissile = it.getOtherPeer() as TileUYK44HarpoonMissile
                  if (var10000 != null) {
                     val var2: SlavePort = var10000.getLauncherPort()
                     if (var2 != null) {
                        var2.getOtherPeer() as TileHMLauncher
                     }
                  }

                  null
               }))
      }


   public open val listSPG: List<TileSPG62>
      public open get() {
         var var5: java.util.List
         run label25@{
            val var10000: TileUYK43_WCS = this.tileCD.getWcsPort().getOtherPeer() as TileUYK43_WCS
            if (var10000 != null) {
               val var3: Sequence = var10000.getMissileFCSPorts()
               if (var3 != null) {
                  val var4: Sequence = SequencesKt.mapNotNull(var3, { it ->
                        val var10000: TileUYK44MissileFCS = it.getOtherPeer() as TileUYK44MissileFCS
                        if (var10000 != null) {
                           val var2: SlavePort = var10000.getSpgPort()
                           if (var2 != null) {
                              var2.getOtherPeer() as TileSPG62
                           }
                        }

                        null
                     })
                  if (var4 != null) {
                     var5 = SequencesKt.toList(var4)
                     return@label25
                  }
               }
            }

            var5 = null
         }

         var5 = var5
         if (var5 == null) {
            var5 = CollectionsKt.emptyList()
         }

         return var5
      }


   public open val listCIWS: List<TileCIWSBlock1B>
      public open get() {
         val var10000: TileUYK43_WCS = this.tileCD.getWcsPort().getOtherPeer() as TileUYK43_WCS
         val var1: Sequence = if (var10000 != null)
            var10000.getCiwsPorts()
            else
            null
            var var3: Sequence = var1
         if (var1 == null) {
            var3 = SequencesKt.emptySequence()
         }

         return SequencesKt.toList(SequencesKt.mapNotNull(var3, { it ->
                  val var10000: TileUYK44CIWS = it.getOtherPeer() as TileUYK44CIWS
                  if (var10000 != null) {
                     val var2: SlavePort = var10000.getCiwsPort()
                     if (var2 != null) {
                        var2.getOtherPeer() as TileCIWSBlock1B
                     }
                  }

                  null
               }))
      }


   public open val tileNavGuns: List<TileNavalGun>
      public open get() {
         val var10000: TileUYK43_WCS = this.tileCD.getWcsPort().getOtherPeer() as TileUYK43_WCS
         val var14: Sequence
         if (var10000 != null) {
            val var12: Sequence = var10000.getUyk44GunPorts()
            val var10001: TileUYK43_GunFCS = var10000.getGunFcsPort().getOtherPeer() as TileUYK43_GunFCS
            val var6: Sequence = if (var10001 != null)
               var10001.getUyk44GunPorts()
               else
               null
               var var13: Sequence = var6
            if (var6 == null) {
               var13 = SequencesKt.emptySequence()
            }

            var14 = SequencesKt.plus(var12, var13)
         } else {
            var14 = null
         }

         var var15: Sequence = var14
         if (var14 == null) {
            var15 = SequencesKt.emptySequence()
         }

         return SequencesKt.toList(SequencesKt.mapNotNull(var15, { it ->
                  val var10000: TileUYK44GunFCS = it.getOtherPeer() as TileUYK44GunFCS
                  if (var10000 != null) {
                     val var2: SlavePort = var10000.getGunPort()
                     if (var2 != null) {
                        var2.getOtherPeer() as TileNavalGun
                     }
                  }

                  null
               }))
      }


   public open val tileOtoM127mms: List<TileOtoM127mm>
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

         return `destination$iv$iv` as MutableList<TileOtoM127mm>
      }


   public open val tileMk45mod2s: List<TileMk455inchGunMod2>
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

         return `destination$iv$iv` as MutableList<TileMk455inchGunMod2>
      }


   public open val tileMk45mod4s: List<TileMk455inchGunMod4>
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

         return `destination$iv$iv` as MutableList<TileMk455inchGunMod4>
      }


   init {
      Intrinsics.checkParameterIsNotNull(tileCD, "tileCD")
      super()
      this.tileCD = tileCD
      this.actsMode = ActsMode.Normal
   }
}
