package com.gitlab.minecraft_defense_force.asm.coreMod

import kotlin.jvm.internal.Intrinsics
import net.minecraft.launchwrapper.IClassTransformer
import org.objectweb.asm.ClassReader
import org.objectweb.asm.ClassVisitor
import org.objectweb.asm.ClassWriter
import org.objectweb.asm.Type

public class ASMClassTransformer : IClassTransformer {
   public open fun transform(name: String?, transformedName: String?, basicClass: ByteArray): ByteArray {
      val cw: ClassWriter = ClassWriter(0)
      var var6: ClassVisitor = EntityAttackEventVisitor(cw as ClassVisitor)
      if (Intrinsics.areEqual(transformedName, "net.minecraft.server.management.PlayerManager$PlayerInstance")) {
         var6 = PlayerInstanceHookVisitor(var6)
      }

      if (Intrinsics.areEqual(transformedName, TypesKt.getPlayerManager().getClassName())) {
         var6 = PlayerManagerHookVisitor(var6)
      }

      if (Intrinsics.areEqual(transformedName, TypesKt.getHooksKt().getClassName())) {
         var6 = HooksKtVisitor(var6)
      }

      if (Intrinsics.areEqual(transformedName, TypesKt.getTextureMap().getClassName())) {
         var6 = TextureMapHookVisitor(var6)
      }

      ClassReader(basicClass).accept(var6, 0)
      val var10000: ByteArray = cw.toByteArray()
      return var10000
   }
}
