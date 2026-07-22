# 精读材料: RegisterIconsEvent
> 源文件: asm/hooks/RegisterIconsEvent.kt  总行数: 26

## 类声明
```
public class RegisterIconsEvent(textureType: Int, register: IIconRegister) : Event {
public final val textureType: Int
public final val register: IIconRegister

```

## 算法密集方法（1个，建议逐行精读）

### `public class RegisterIconsEvent(textureType: Int, register: IIconRegister) : Event {`  (行 10-25, 16行)
```kotlin
public class RegisterIconsEvent(textureType: Int, register: IIconRegister) : Event {
   public final val textureType: Int
   public final val register: IIconRegister

   public fun registerIcon(textureName: String): IIcon {
      val var10000: IIcon = this.register.func_94245_a(textureName)
      return var10000
   }

   init {
      Intrinsics.checkParameterIsNotNull(register, "register")
      super()
      this.textureType = textureType
      this.register = register
   }
}
```

## 简单方法（0个，getter/setter/短方法，折叠）
