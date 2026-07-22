package com.gitlab.minecraft_defense_force.asm.cable

import kotlin.jvm.internal.PropertyReference1
import kotlin.jvm.internal.Reflection
import kotlin.reflect.KDeclarationContainer
import kotlin.reflect.KProperty1

// $VF: Class flags could not be determined
@JvmSynthetic
internal class `PortsContainer$Walker$addOthers$otherPeers$1` : PropertyReference1 {
   @JvmStatic
   public KProperty1 INSTANCE = PortsContainer$Walker$addOthers$otherPeers$1();

   override fun getName(): java.lang.String {
      "otherPeer"
   }

   override fun getSignature(): java.lang.String {
      "getOtherPeer()Lnet/minecraft/tileentity/TileEntity;"
   }

   override fun getOwner(): KDeclarationContainer {
      Reflection.getOrCreateKotlinClass(MasterPort.class)
   }

   override fun get(receiver: Any?) {
      receiver as MasterPort.getOtherPeer()
   }
}
