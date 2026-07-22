# 精读材料: ElectricModel
> 源文件: asm/machineI/electric/ElectricModel.kt  总行数: 48

## 类声明
```
public class ElectricModel : DirectionModelParallelLoad<TileElectric> {
private final lateinit var tON: ResourceLocation
private final lateinit var tOFF: ResourceLocation
private final lateinit var control: MetasequoiaObject

@Synchronized
```

## 算法密集方法（1个，建议逐行精读）

### `protected open fun render(tile: TileElectric) {`  (行 30-46, 17行)
```kotlin
   protected open fun render(tile: TileElectric) {
      if (tile.getTileUYK43CD()
         != null) {
         val var10000: FMLClientHandler = FMLClientHandler.instance()
         var10000.getClient().field_71446_o.func_110577_a(this.tON)
      } else {
         val var3: FMLClientHandler = FMLClientHandler.instance()
         var3.getClient().field_71446_o.func_110577_a(this.tOFF)
      }

      this.control.renderOnly(arrayOf("obj1", "obj3"))
      this.control.renderPart(160, "obj4")
      GL11.glMaterial(1032, 5632, BuffersKt.toFloatBuffer(floatArrayOf(0.0F, 0.6F, 0.9F, 1.0F)))
      this.control.renderPart(200, "obj2")
      this.control.renderPart("obj5")
      GL11.glMaterial(1032, 5632, BuffersKt.toFloatBuffer(floatArrayOf(0.0F, 0.0F, 0.0F, 1.0F)))
   }
```

## 简单方法（1个，getter/setter/短方法，折叠）
- `protected override fun loadModels() {` (行21)
