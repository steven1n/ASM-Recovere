# 精读材料: EntityAttackEventVisitor
> 源文件: asm/coreMod/EntityAttackEventVisitor.kt  总行数: 56

## 类声明
```
public class EntityAttackEventVisitor(cv: ClassVisitor) : ClassVisitor {
private final var name: String?

```

## 算法密集方法（1个，建议逐行精读）

### `public class EntityAttackEventVisitor(cv: ClassVisitor) : ClassVisitor {`  (行 10-55, 46行)
```kotlin
public class EntityAttackEventVisitor(cv: ClassVisitor) : ClassVisitor {
   private final var name: String?

   public open fun visit(version: Int, access: Int, name: String?, signature: String?, superName: String?, interfaces: Array<out String>?) {
      this.name = name
      super.visit(version, access, name, signature, superName, interfaces)
   }

   public open fun visitMethod(access: Int, name: String, desc: String, signature: String?, exceptions: Array<out String>?): MethodVisitor {
      if (Intrinsics.areEqual(name, TypesKt.getEntity_attackEntityFrom())
         && Intrinsics.areEqual(desc, StringBuilder().append('(').append(TypesKt.getDamageSource()).append(Type.FLOAT_TYPE).append(')').append(Type.BOOLEAN_TYPE).toString())) {
         val var10003: MethodVisitor = super.visitMethod(access, name, desc, signature, exceptions)
         return EntityAttackEventVisitor.InnerMethodVisitor(var10003)
      } else {
         val var10000: MethodVisitor = super.visitMethod(access, name, desc, signature, exceptions)
         return var10000
      }
   }

   init {
      Intrinsics.checkParameterIsNotNull(cv, "cv")
      super(327680, cv)
   }

   private inner class InnerMethodVisitor(mv: MethodVisitor) : MethodVisitor {
      public open fun visitCode() {
         super.visitCode()
         System.out.println(StringBuilder().append("transformed EntityAttackEvent for ").append(EntityAttackEventVisitor.access$getName$p(EntityAttackEventVisitor.this)).toString())
         this.mv.visitVarInsn(25, 0)
         this.mv.visitVarInsn(25, 1)
         this.mv.visitVarInsn(23, 2)
         this.mv.visitMethodInsn(184, TypesKt.getEntityAttackEventKt().getInternalName(), "fireLivingAttackEvent", StringBuilder().append('(').append(TypesKt.getEntity()).append(TypesKt.getDamageSource()).append(Type.FLOAT_TYPE).append(')').append(Type.BOOLEAN_TYPE).toString(), false)
         val var3: Label = Label()
         this.mv.visitJumpInsn(153, var3)
         this.mv.visitInsn(3)
         this.mv.visitInsn(172)
         this.mv.visitLabel(var3)
         this.mv.visitFrame(3, 0, null, 0, null)
      }

      init {
         Intrinsics.checkParameterIsNotNull(mv, "mv")
         super(327680, mv)
      }
   }
}
```

## 简单方法（0个，getter/setter/短方法，折叠）
