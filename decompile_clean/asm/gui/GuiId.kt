package com.gitlab.minecraft_defense_force.asm.gui

import java.util.ArrayList

public enum class GuiId(id: Int) {
   Any,
   EntityRadar,
   UYQ21EntryGui,
   TargetEntity,
   VLSPage0,
   VLSPage1,
   TargetPos,
   TargetTrNo,
   Power,
   UYK43,
   UYK44,
   RadarCommand,
   RecordedRadar,
   RecordingRadar,
   WaypointSet,
   GunManualFire;

   public final val id: Int

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @JvmStatic
   fun {
      val `$this$map$iv`: Array<GuiId> = values()
      val `destination$iv$iv`: java.util.Collection = ArrayList(`$this$map$iv`.length)
      val var5: Array<GuiId> = `$this$map$iv`
      val var6: Int = `$this$map$iv`.length

      repeat(var6) { var7 ->
         `destination$iv$iv`.add(var5[var7].id to var5[var7])
      }

      idMap = MapsKt.toMap(`destination$iv$iv`)
   }

   init {
      this.id = id
   }

   public companion object {
      private final val idMap: Map<Int, GuiId>

      public fun getById(id: Int): GuiId? {
         return GuiId.access$getIdMap$cp().get(Integer.valueOf(id)) as GuiId
      }
   }
}
