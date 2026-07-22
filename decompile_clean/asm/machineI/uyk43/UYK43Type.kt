package com.gitlab.minecraft_defense_force.asm.machineI.uyk43

public enum class UYK43Type {
   None,
   ADS,
   CD,
   SPY1,
   WCS,
   LINK,
   GunFCS,
   BMD,
   ACTS;

   public final val viewName: String

   public abstract fun createTE(): TileUYK43 {
   }

   private constructor()  {
      this.viewName = this.name()
   }

   private constructor(viewName: String)  {
      this.viewName = viewName
   }

   public class ACTS : UYK43Type {
      public open fun createTE(): TileUYK43_ACTS {
         return TileUYK43_ACTS()
      }

      fun ACTS(`$enum_name_or_ordinal$0`: java.lang.String, `$enum_name_or_ordinal$1`: Int) {
         super(null)
      }
   }

   public class ADS : UYK43Type {
      public open fun createTE(): TileUYK43_ADS {
         return TileUYK43_ADS()
      }

      fun ADS(`$enum_name_or_ordinal$0`: java.lang.String, `$enum_name_or_ordinal$1`: Int) {
         super(null)
      }
   }

   public class BMD : UYK43Type {
      public open fun createTE(): TileUYK43_BMD {
         return TileUYK43_BMD()
      }

      fun BMD(`$enum_name_or_ordinal$0`: java.lang.String, `$enum_name_or_ordinal$1`: Int) {
         super(null)
      }
   }

   public class CD : UYK43Type {
      public open fun createTE(): TileUYK43_CD {
         return TileUYK43_CD()
      }

      fun CD(`$enum_name_or_ordinal$0`: java.lang.String, `$enum_name_or_ordinal$1`: Int) {
         super(null)
      }
   }

   public class GunFCS : UYK43Type {
      public open fun createTE(): TileUYK43_GunFCS {
         return TileUYK43_GunFCS()
      }

      fun GunFCS(`$enum_name_or_ordinal$0`: java.lang.String, `$enum_name_or_ordinal$1`: Int) {
         super(null)
      }
   }

   public class LINK : UYK43Type {
      public open fun createTE(): TileUYK43_LINK {
         return TileUYK43_LINK()
      }

      fun LINK(`$enum_name_or_ordinal$0`: java.lang.String, `$enum_name_or_ordinal$1`: Int) {
         super(null)
      }
   }

   public class None : UYK43Type {
      public override fun createTE(): TileUYK43 {
         return TileUYK43()
      }

      fun None(`$enum_name_or_ordinal$0`: java.lang.String, `$enum_name_or_ordinal$1`: Int) {
         super(null)
      }
   }

   public class SPY1 : UYK43Type {
      public open fun createTE(): TileUYK43_SPY1D {
         return TileUYK43_SPY1D()
      }

      fun SPY1(`$enum_name_or_ordinal$0`: java.lang.String, `$enum_name_or_ordinal$1`: Int) {
         super(null)
      }
   }

   public class WCS : UYK43Type {
      public open fun createTE(): TileUYK43_WCS {
         return TileUYK43_WCS()
      }

      fun WCS(`$enum_name_or_ordinal$0`: java.lang.String, `$enum_name_or_ordinal$1`: Int) {
         super(null)
      }
   }
}
