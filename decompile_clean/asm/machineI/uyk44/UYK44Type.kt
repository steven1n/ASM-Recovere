package com.gitlab.minecraft_defense_force.asm.machineI.uyk44

public enum class UYK44Type {
   None,
   LAMPS,
   VLA,
   SatelliteTR,
   SurfaceRadar,
   DataLINK11,
   DataLINK4A,
   HarpoonMissile,
   TomahawkMissile,
   MissileVLS,
   GunFCS,
   MissileFCS,
   CIWS;

   public final val viewName: String

   public open fun createTE(): TileUYK44 {
      return TileSimpleUYK44(this)
   }

   private constructor()  {
      this.viewName = this.name()
   }

   private constructor(viewName: String)  {
      this.viewName = viewName
   }

   public class CIWS : UYK44Type {
      public override fun createTE(): TileUYK44 {
         return TileUYK44CIWS()
      }

      fun CIWS(`$enum_name_or_ordinal$0`: java.lang.String, `$enum_name_or_ordinal$1`: Int) {
         super(null)
      }
   }

   public class DataLINK11 : UYK44Type {
      public override fun createTE(): TileUYK44 {
         return TileUYK44DataLINK11()
      }

      fun DataLINK11(`$enum_name_or_ordinal$0`: java.lang.String, `$enum_name_or_ordinal$1`: Int) {
         super(null)
      }
   }

   public class GunFCS : UYK44Type {
      public override fun createTE(): TileUYK44 {
         return TileUYK44GunFCS()
      }

      fun GunFCS(`$enum_name_or_ordinal$0`: java.lang.String, `$enum_name_or_ordinal$1`: Int) {
         super(null)
      }
   }

   public class HarpoonMissile : UYK44Type {
      public override fun createTE(): TileUYK44 {
         return TileUYK44HarpoonMissile()
      }

      fun HarpoonMissile(`$enum_name_or_ordinal$0`: java.lang.String, `$enum_name_or_ordinal$1`: Int) {
         super(null)
      }
   }

   public class MissileFCS : UYK44Type {
      public override fun createTE(): TileUYK44 {
         return TileUYK44MissileFCS()
      }

      fun MissileFCS(`$enum_name_or_ordinal$0`: java.lang.String, `$enum_name_or_ordinal$1`: Int) {
         super(null)
      }
   }

   public class MissileVLS : UYK44Type {
      public override fun createTE(): TileUYK44 {
         return TileUYK44MissileVLS()
      }

      fun MissileVLS(`$enum_name_or_ordinal$0`: java.lang.String, `$enum_name_or_ordinal$1`: Int) {
         super(null)
      }
   }

   public class SatelliteTR : UYK44Type {
      public override fun createTE(): TileUYK44 {
         return TileUYK44SatelliteTR()
      }

      fun SatelliteTR(`$enum_name_or_ordinal$0`: java.lang.String, `$enum_name_or_ordinal$1`: Int) {
         super(null)
      }
   }

   public class SurfaceRadar : UYK44Type {
      public override fun createTE(): TileUYK44 {
         return TileUYK44SurfaceRadar()
      }

      fun SurfaceRadar(`$enum_name_or_ordinal$0`: java.lang.String, `$enum_name_or_ordinal$1`: Int) {
         super(null)
      }
   }
}
