# 精读材料: RadarCommandGui
> 源文件: asm/gui/RadarCommandGui.kt  总行数: 54

## 类声明
```
public class RadarCommandGui(entityPlayer: EntityPlayer, tileR: TileLSD) : GuiContainerGuiElement {
protected open val containerImpl: SimpleContainerGuiElement
private final val tileR: TileLSD

```

## 算法密集方法（1个，建议逐行精读）

### `public class RadarCommandGui(entityPlayer: EntityPlayer, tileR: TileLSD) : GuiContainerGuiElement {`  (行 16-53, 38行)
```kotlin
public class RadarCommandGui(entityPlayer: EntityPlayer, tileR: TileLSD) : GuiContainerGuiElement {
   protected open val containerImpl: SimpleContainerGuiElement
   private final val tileR: TileLSD

   private fun onClearNowRadarData() {
      if (this.tileR.getTileCD()
         != null) {
         val var10000: ClearRadarDataMessage = ClearRadarDataMessage
         val var10002: TileUYK43_CD = this.tileR.getTileCD()
         if (var10002 == null) {
            Intrinsics.throwNpe()
         }

         var10000./* $VF: Unable to resugar constructor */<init>(var10002)
         PacketHandlerASM.sendPacketServer(var10000)
      }

      this.field_146297_k.field_71439_g.func_71053_j()
   }

   init {
      Intrinsics.checkParameterIsNotNull(entityPlayer, "entityPlayer")
      Intrinsics.checkParameterIsNotNull(tileR, "tileR")
      super(ContainerASM(entityPlayer, tileR))
      this.tileR = tileR
      val var3: SimpleContainerGuiElement = SimpleContainerGuiElement(guiSize)
      var3.setBackGroundColor(0)
      val `$this$applyx`: NGuiButton = NGuiButton(80, Vec2D(10, 40), "clearNowRadarData", null, 8, null)
      `$this$applyx`.setOnClick(RadarCommandGui$1$1$1(this))
      var3.unaryPlus(`$this$applyx`)
      var3.unaryPlus(ToastContainer(var3.size, GuiId.RadarCommand))
      this.containerImpl = var3
   }

   public companion object {
      public final val guiSize: Vec2D
   }
}
```

## 简单方法（0个，getter/setter/短方法，折叠）
