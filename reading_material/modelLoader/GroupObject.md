# 精读材料: GroupObject
> 源文件: asm/modelLoader/GroupObject.kt  总行数: 119

## 类声明
```
public class GroupObject @JvmOverloads  public constructor(name: String = "", glDrawingMode: Int = -1) {
public final val faces: ArrayList<Face>

private final val glId: Int
```

## 算法密集方法（1个，建议逐行精读）

### `public class GroupObject @JvmOverloads  public constructor(name: String = "", glDrawingMode: Int = -1) {`  (行 13-118, 106行)
```kotlin
public class GroupObject @JvmOverloads  public constructor(name: String = "", glDrawingMode: Int = -1) {
   public final val faces: ArrayList<Face>

   private final val glId: Int
      private final get() {
         return this.glId$delegate.getValue() as java.lang.Number.intValue()
      }


   private final var glIds: MutableMap<Int, Int>?
   public final val name: String

   public final var glDrawingMode: Int
      internal set

   public fun render() {
      GL11.glCallList(this.glId)
   }

   private fun renderInternal(light: Int) {
      if (this.faces.size() > 0) {
         val tessellator: Tessellator = Tessellator.field_78398_a
         Tessellator.field_78398_a.func_78371_b(this.glDrawingMode)
         tessellator.func_78380_c(light)
         tessellator.func_78386_a(1.0F, 1.0F, 1.0F)
         this.render(tessellator)
         tessellator.func_78381_a()
      }
   }

   public fun render(light: Int) {
      val glIds: java.util.Map = this.glIds
      if (this.glIds == null) {
         this.renderInternal(light)
      } else {
         var id: Int = this.glIds.get(Integer.valueOf(light)) as Int
         if (id == null) {
            if (glIds.size() == 5) {
               val var6: java.util.Iterator = glIds.values().iterator()

               while (var6.hasNext()) {
                  GL11.glDeleteLists(var6.next() as java.lang.Number.intValue(), 1)
               }

               this.renderInternal(light)
               return
            }

            id = Integer.valueOf(GL11.glGenLists(1))
            GL11.glNewList(id.intValue(), 4864)
            this.renderInternal(light)
            GL11.glEndList()
            glIds.put(Integer.valueOf(light), id)
         }

         GL11.glCallList(id.intValue())
      }
   }

   private fun render(tessellator: Tessellator) {
      if (this.faces.size() > 0) {
         val var3: java.util.Iterator = this.faces.iterator()

         while (var3.hasNext()) {
            var3.next() as Face.addFaceForRender(tessellator)
         }
      }
   }

   init {
      Intrinsics.checkParameterIsNotNull(name, "name")
      super()
      this.name = name
      this.glDrawingMode = glDrawingMode
      this.faces = ArrayList<>()
      this.glId$delegate = LazyKt.lazy(
         LazyThreadSafetyMode.NONE,
         {
            val list: Int = GL11.glGenLists(1)
            GL11.glNewList(list, 4864)
            if (GroupObject.this.getFaces().size()
               > 0) {
               val tessellator: Tessellator = Tessellator.field_78398_a
               Tessellator.field_78398_a.func_78371_b(GroupObject.this.getGlDrawingMode())
               val var10000: GroupObject = GroupObject.this
               GroupObject.access$render(var10000, tessellator)
               tessellator.func_78381_a()
            }

            GL11.glEndList()
            return list
         } as Function0
      )
      this.glIds = LinkedHashMap<>()
   }

   @JvmOverloads
   fun GroupObject(name: java.lang.String) {
      this(name, 0, 2, null)
   }

   @JvmOverloads
   fun GroupObject() {
      this(null, 0, 3, null)
   }
}
```

## 简单方法（0个，getter/setter/短方法，折叠）
