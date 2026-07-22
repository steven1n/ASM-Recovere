package com.gitlab.minecraft_defense_force.asm.toolStruct

import net.minecraft.entity.Entity

public interface IFriendIdentification {
   public abstract fun isFriend(entity: Entity): Boolean {
   }
}
