package com.gitlab.minecraft_defense_force.asm.datalink

import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.TileUYK43_CD
import com.gitlab.minecraft_defense_force.asm.radar.IRadarAntenna
import com.gitlab.minecraft_defense_force.asm.toolStruct.IFriendIdentification
import kotlin.jvm.internal.Intrinsics
import net.minecraft.world.World
import org.jetbrains.annotations.NotNull
import org.jetbrains.annotations.Nullable

public class RadarSystemInfo(worldObj: World,
   iff: IFriendIdentification,
   tileCD: TileUYK43_CD,
   radarAntennas: List<IRadarAntenna>,
   bmdExtraRadarInfo: BmdExtraRadarInfo? = null as BmdExtraRadarInfo,
   surveillanceMaxHeight: Boolean = false
) {
   @JvmField
   @NotNull
   public final val worldObj: World

   @JvmField
   @NotNull
   public final val iff: IFriendIdentification

   @JvmField
   @NotNull
   public final val tileCD: TileUYK43_CD

   @JvmField
   @NotNull
   public final val radarAntennas: List<IRadarAntenna>

   @JvmField
   @Nullable
   public final val bmdExtraRadarInfo: BmdExtraRadarInfo?

   @JvmField
   public final val surveillanceMaxHeight: Boolean

   init {
      Intrinsics.checkParameterIsNotNull(worldObj, "worldObj")
      Intrinsics.checkParameterIsNotNull(iff, "iff")
      Intrinsics.checkParameterIsNotNull(tileCD, "tileCD")
      Intrinsics.checkParameterIsNotNull(radarAntennas, "radarAntennas")
      super()
      this.worldObj = worldObj
      this.iff = iff
      this.tileCD = tileCD
      this.radarAntennas = radarAntennas
      this.bmdExtraRadarInfo = bmdExtraRadarInfo
      this.surveillanceMaxHeight = surveillanceMaxHeight
   }
}
