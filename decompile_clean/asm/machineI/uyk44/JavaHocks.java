package com.gitlab.minecraft_defense_force.asm.machineI.uyk44;

import java.util.List;
import org.jetbrains.annotations.NotNull;

public class JavaHocks {
   private JavaHocks() {
   }

   @NotNull
   public static TileUYK44GunFCS.ControllerPort<?> controllerPort(TileUYK44GunFCS me, List<Class<?>> slaveTypes) {
      return new TileUYK44GunFCS.ControllerPort<>(me, slaveTypes);
   }
}
