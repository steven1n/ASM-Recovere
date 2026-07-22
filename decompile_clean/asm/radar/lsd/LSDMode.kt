package com.gitlab.minecraft_defense_force.asm.radar.lsd

import com.gitlab.minecraft_defense_force.asm.gui.GuiId
import com.gitlab.minecraft_defense_force.asm.radarEntity.recording.RadarDataRecorder
import com.gitlab.minecraft_defense_force.asm.radarEntity.recording.RecordingDataPlayer
import java.util.Date
import kotlin.jvm.internal.Intrinsics

public sealed class LSDMode private constructor(guiId: GuiId, name: String) {
   public final val guiId: GuiId
   public final val name: String

   init {
      this.guiId = guiId
      this.name = name
   }

   public class RecordedRadar(player: RecordingDataPlayer) : LSDMode {
      public final var paused: Boolean
         internal set

      public final val player: RecordingDataPlayer

      init {
         Intrinsics.checkParameterIsNotNull(player, "player")
         super(GuiId.RecordedRadar, "recorded", null)
         this.player = player
      }
   }

   public class RecordingRadar(recorder: RadarDataRecorder) : LSDMode {
      public final val startAt: Date

      public final var recorder: RadarDataRecorder
         internal set

      init {
         Intrinsics.checkParameterIsNotNull(recorder, "recorder")
         super(GuiId.RecordingRadar, "recording", null)
         this.recorder = recorder
         this.startAt = Date()
      }
   }

   public object ShowRadarOnly : LSDMode(GuiId.EntityRadar, "radar")
}
