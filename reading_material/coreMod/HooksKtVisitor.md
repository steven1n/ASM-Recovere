# 精读材料: HooksKtVisitor
> 源文件: asm/coreMod/HooksKtVisitor.kt  总行数: 38

## 类声明
```
public class HooksKtVisitor(cv: ClassVisitor) : ClassVisitor {
```

## 算法密集方法（1个，建议逐行精读）

### `public class HooksKtVisitor(cv: ClassVisitor) : ClassVisitor {`  (行 10-37, 28行)
```kotlin
public class HooksKtVisitor(cv: ClassVisitor) : ClassVisitor {
   public open fun visitMethod(access: Int, name: String, desc: String, signature: String?, exceptions: Array<out String>?): MethodVisitor? {
      if (Intrinsics.areEqual(name, "_getLoadingPlayersAt")
         && Intrinsics.areEqual(desc, StringBuilder().append('(').append(TypesKt.getPlayerManager()).append(Type.INT_TYPE).append(Type.INT_TYPE).append(')').append(TypesKt.getList()).toString())) {
         val `$this$apply`: MethodVisitor = super.visitMethod(access, name, desc, signature, exceptions)
         `$this$apply`.visitCode()
         val L1001: Label = Label()
         `$this$apply`.visitLabel(L1001)
         `$this$apply`.visitLineNumber(1001, L1001)
         `$this$apply`.visitVarInsn(25, 0)
         `$this$apply`.visitVarInsn(21, 1)
         `$this$apply`.visitVarInsn(21, 2)
         `$this$apply`.visitMethodInsn(182, TypesKt.getPlayerManager().getInternalName(), TypesKt.getGetLoadingPlayersHookMethodName(), StringBuilder().append('(').append(Type.INT_TYPE).append(Type.INT_TYPE).append(')').append(TypesKt.getList()).toString(), false)
         `$this$apply`.visitInsn(176)
         `$this$apply`.visitMaxs(3, 3)
         `$this$apply`.visitEnd()
         System.out.println("transformed HooksKt _getLoadingPlayersAt")
         return null
      } else {
         return super.visitMethod(access, name, desc, signature, exceptions)
      }
   }

   init {
      Intrinsics.checkParameterIsNotNull(cv, "cv")
      super(327680, cv)
   }
}
```

## 简单方法（0个，getter/setter/短方法，折叠）
