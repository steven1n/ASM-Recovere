package com.gitlab.minecraft_defense_force.asm.toolStruct

import com.gitlab.minecraft_defense_force.asm.enums.ActsMode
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
import java.util.BitSet

public interface IASMNetworkData {
   public val actsMode: ActsMode

   public val surfaceRadarEnabled: Boolean

   public val noraEnabled: Boolean

   public val usc42Enabled: Boolean

   public val listSurfaceRadar: List<TileSurfaceRadarBase>

   public val tileNora: TileNORA?

   public val posUYK43SPY: Vec3I?

   public val listSPY1D_All: List<TileSPY1D>?

   public val listSPY1D_ON: List<TileSPY1D>?

   public val tileUSC42: TileUSC42?

   public val spy1DAng: BitSet

   public var radarAccess: ServerEntityRadarAccess
      internal final set

   public val listVLS: List<TileVLS>

   public val listHML: List<TileHMLauncher>

   public val listSPG: List<TileSPG62>

   public val listCIWS: List<TileCIWSBlock1B>

   public val tileNavGuns: List<TileNavalGun>

   public val tileOtoM127mms: List<TileOtoM127mm>

   public val tileMk45mod2s: List<TileMk455inchGunMod2>

   public val tileMk45mod4s: List<TileMk455inchGunMod4>
}
