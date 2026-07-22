package com.gitlab.minecraft_defense_force.asm.coreMod

import java.io.PrintStream
import kotlin.jvm.internal.Intrinsics
import org.objectweb.asm.ClassVisitor
import org.objectweb.asm.Label
import org.objectweb.asm.MethodVisitor
import org.objectweb.asm.Opcodes
import org.objectweb.asm.Type

public class PlayerManagerHookVisitor(cv: ClassVisitor) : ClassVisitor {
   public open fun visitEnd() {
      val `$this$apply`: MethodVisitor = super.visitMethod(
         1,
         TypesKt.getGetLoadingPlayersHookMethodName(),
         StringBuilder().append('(').append(Type.INT_TYPE).append(Type.INT_TYPE).append(')').append(TypesKt.getList()).toString(),
         StringBuilder().append('(').append(Type.INT_TYPE).append(Type.INT_TYPE).append(')').append(TypesKt.parms(TypesKt.getSet(), arrayOf(
                     StringBuilder().append('+').append(TypesKt.getEntityPlayerMP()).toString()
                  ))).toString(),
         null
      )
      `$this$apply`.visitCode()
      val L1002: Label = Label()
      `$this$apply`.visitLabel(L1002)
      `$this$apply`.visitLineNumber(1002, L1002)
      `$this$apply`.visitVarInsn(25, 0)
      `$this$apply`.visitVarInsn(21, 1)
      `$this$apply`.visitVarInsn(21, 2)
      `$this$apply`.visitInsn(3)
      `$this$apply`.visitMethodInsn(182, TypesKt.getPlayerManager().getInternalName(), TypesKt.getPlayerManager_getOrCreateChunkWatcher(), StringBuilder().append('(').append(Type.INT_TYPE).append(Type.INT_TYPE).append(Type.BOOLEAN_TYPE).append(')').append(TypesKt.getPlayerInstance()).toString(), false)
      `$this$apply`.visitInsn(89)
      val ifnotnull: Label = Label()
      `$this$apply`.visitJumpInsn(199, ifnotnull)
      `$this$apply`.visitInsn(176)
      `$this$apply`.visitFrame(0, 3, arrayOf(
            TypesKt.getPlayerManager().getInternalName(),
            Opcodes.INTEGER,
            Opcodes.INTEGER
         ), 1, arrayOf(
            TypesKt.getPlayerInstance().getInternalName()
         ))
      `$this$apply`.visitLabel(ifnotnull)
      `$this$apply`.visitMethodInsn(182, TypesKt.getPlayerInstance().getInternalName(), TypesKt.getGetLoadingPlayersHookMethodName(), StringBuilder().append("()").append(TypesKt.getList()).toString(), false)
      `$this$apply`.visitInsn(176)
      `$this$apply`.visitMaxs(4, 3)
      `$this$apply`.visitEnd()
      System.out.println(StringBuilder().append("added PlayerManager ").append(TypesKt.getGetLoadingPlayersHookMethodName()).toString())
      super.visitEnd()
   }

   init {
      Intrinsics.checkParameterIsNotNull(cv, "cv")
      super(327680, cv)
   }
}
