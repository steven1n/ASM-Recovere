# 精读材料: PlayerInstanceHookVisitor
> 源文件: asm/coreMod/PlayerInstanceHookVisitor.kt  总行数: 66

## 类声明
```
public class PlayerInstanceHookVisitor(cv: ClassVisitor) : ClassVisitor {
```

## 算法密集方法（1个，建议逐行精读）

### `public class PlayerInstanceHookVisitor(cv: ClassVisitor) : ClassVisitor {`  (行 10-65, 56行)
```kotlin
public class PlayerInstanceHookVisitor(cv: ClassVisitor) : ClassVisitor {
   public open fun visitMethod(access: Int, name: String, desc: String, signature: String?, exceptions: Array<out String>?): MethodVisitor {
      if (Intrinsics.areEqual(name, TypesKt.getPlayerInstance_addPlayer())
         && Intrinsics.areEqual(desc, StringBuilder().append('(').append(TypesKt.getEntityPlayerMP()).append(')').append(Type.VOID_TYPE).toString())) {
         val var10003: MethodVisitor = super.visitMethod(access, name, desc, signature, exceptions)
         return PlayerInstanceHookVisitor.AddPlayerVisitor(var10003)
      } else {
         val var10000: MethodVisitor = super.visitMethod(access, name, desc, signature, exceptions)
         return var10000
      }
   }

   public open fun visitEnd() {
      val `$this$apply`: MethodVisitor = super.visitMethod(
         1,
         TypesKt.getGetLoadingPlayersHookMethodName(),
         StringBuilder().append("()").append(TypesKt.getList()).toString(),
         StringBuilder().append("()").append(TypesKt.parms(TypesKt.getSet(), arrayOf(
                     StringBuilder().append('+').append(TypesKt.getEntityPlayerMP()).toString()
                  ))).toString(),
         null
      )
      `$this$apply`.visitCode()
      val L1001: Label = Label()
      `$this$apply`.visitLabel(L1001)
      `$this$apply`.visitLineNumber(1001, L1001)
      `$this$apply`.visitVarInsn(25, 0)
      `$this$apply`.visitFieldInsn(180, TypesKt.getPlayerInstance().getInternalName(), TypesKt.getPlayerInstance_playersWatchingChunk(), String.valueOf(TypesKt.getList()))
      `$this$apply`.visitInsn(176)
      `$this$apply`.visitMaxs(1, 1)
      `$this$apply`.visitEnd()
      System.out.println(StringBuilder().append("added PlayerManager$PlayerInstance ").append(TypesKt.getGetLoadingPlayersHookMethodName()).toString())
      super.visitEnd()
   }

   init {
      Intrinsics.checkParameterIsNotNull(cv, "cv")
      super(327680, cv)
   }

   private inner class AddPlayerVisitor(mv: MethodVisitor) : MethodVisitor {
      public open fun visitCode() {
         super.visitCode()
         System.out.println("transformed PlayerManager$PlayerInstance addPlayer")
         this.mv.visitVarInsn(25, 0)
         this.mv.visitFieldInsn(180, TypesKt.getPlayerInstance().getInternalName(), TypesKt.getPlayerInstance_chunkLocation(), String.valueOf(TypesKt.getChunkCoordIntPair()))
         this.mv.visitVarInsn(25, 1)
         this.mv.visitMethodInsn(184, TypesKt.getPlayerLoadChunkEventKt().getInternalName(), "playerInstanceAddPlayer", StringBuilder().append('(').append(TypesKt.getChunkCoordIntPair()).append(TypesKt.getEntityPlayerMP()).append(')').append(Type.VOID_TYPE).toString(), false)
      }

      init {
         Intrinsics.checkParameterIsNotNull(mv, "mv")
         super(327680, mv)
      }
   }
}
```

## 简单方法（0个，getter/setter/短方法，折叠）
