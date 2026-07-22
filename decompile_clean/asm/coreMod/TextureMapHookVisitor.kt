package com.gitlab.minecraft_defense_force.asm.coreMod

import kotlin.jvm.internal.Intrinsics
import org.objectweb.asm.ClassVisitor
import org.objectweb.asm.MethodVisitor
import org.objectweb.asm.Type

public class TextureMapHookVisitor(cv: ClassVisitor) : ClassVisitor {
   public open fun visitMethod(access: Int, name: String?, desc: String?, signature: String?, exceptions: Array<out String>?): MethodVisitor {
      if (Intrinsics.areEqual(name, TypesKt.getTextureMap_addPlayer())
         && Intrinsics.areEqual(desc, StringBuilder().append("()").append(Type.VOID_TYPE).toString())) {
         val var10003: MethodVisitor = super.visitMethod(access, name, desc, signature, exceptions)
         return TextureMapHookVisitor.RegisterIconsVisitor(var10003)
      } else {
         val var10000: MethodVisitor = super.visitMethod(access, name, desc, signature, exceptions)
         return var10000
      }
   }

   init {
      Intrinsics.checkParameterIsNotNull(cv, "cv")
      super(327680, cv)
   }

   private inner class RegisterIconsVisitor(mv: MethodVisitor) : MethodVisitor {
      public open fun visitInsn(opcode: Int) {
         if (opcode == 177) {
            super.visitVarInsn(25, 0)
            super.visitMethodInsn(
               184,
               TypesKt.getTextureMapKt().getInternalName(),
               "fireRegisterIconsEvent",
               StringBuilder().append('(').append(TypesKt.getTextureMap()).append(')').append(Type.VOID_TYPE).toString(),
               false
            )
         }

         super.visitInsn(opcode)
      }

      init {
         Intrinsics.checkParameterIsNotNull(mv, "mv")
         super(327680, mv)
      }
   }
}
