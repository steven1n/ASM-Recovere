# 精读材料: ASMClassTransformer
> 源文件: asm/coreMod/ASMClassTransformer.kt  总行数: 35

## 类声明
```
public class ASMClassTransformer : IClassTransformer {
```

## 算法密集方法（1个，建议逐行精读）

### `public open fun transform(name: String?, transformedName: String?, basicClass: ByteArray): ByteArray {`  (行 11-33, 23行)
```kotlin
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
```

## 简单方法（0个，getter/setter/短方法，折叠）
