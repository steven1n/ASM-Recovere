package com.gitlab.minecraft_defense_force.asm.enums

public object MissileTypeSRBOC : LaunchableMissileType("SRBOC", 5, 0.0, 0.0, 0.0, 0.0, null, 0.0, 0.0, 0.0, 0, 0, 4092) {
   @JvmStatic
   public MissileTypeSRBOC INSTANCE = MissileTypeSRBOC();

   public override fun toStringGUI(): String {
      return "SRBOC"
   }
}
