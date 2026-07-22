# 精读材料: LSDRecordingRadarGui
> 源文件: asm/gui/LSDRecordingRadarGui.kt  总行数: 268

## 类声明
```
public final class LSDRecordingRadarGui
```

## 算法密集方法（1个，建议逐行精读）

### `public LSDRecordingRadarGui(@NotNull TileLSD tileR, int x, int z) {`  (行 112-250, 139行)
```kotlin
    public LSDRecordingRadarGui(@NotNull TileLSD tileR, int x, int z) {
        Intrinsics.checkParameterIsNotNull((Object)tileR, (String)"tileR");
        super((TileEntity)tileR, x, z, new ContainerLSDEntityRadar());
        this.recordingButtons = new GuiElementGroup();
        SimpleContainerGuiElement simpleContainerGuiElement = this.getContainerImpl();
        boolean bl = false;
        boolean bl2 = false;
        SimpleContainerGuiElement $this$apply = simpleContainerGuiElement;
        boolean bl3 = false;
        Object object = this.getGuiButtons();
        boolean bl4 = false;
        boolean bl5 = false;
        Object $this$apply2 = object;
        boolean bl6 = false;
        Object object2 = new RadioButtonController<Ally>((Object)Ally.Unknown, false, false, 4, null);
        LSDRecordingRadarGui lSDRecordingRadarGui = this;
        boolean bl7 = false;
        boolean bl8 = false;
        Object $this$apply3 = object2;
        boolean bl9 = false;
        this.friendButton = (NCustomGuiButtonOnOff)$this$apply.unaryPlus((GuiElement)((RadioButtonController)$this$apply3).addAsRadio((OnOffButtonBase)new NCustomGuiButtonOnOff(60, EntityRadarBasedGui.Companion.getGuiSize().div(2).plus(new Vec2D(125, -80)), "Friend", null, 8, null), Ally.Friend));
        this.neutralButton = (NCustomGuiButtonOnOff)$this$apply.unaryPlus((GuiElement)((RadioButtonController)$this$apply3).addAsRadio((OnOffButtonBase)new NCustomGuiButtonOnOff(60, EntityRadarBasedGui.Companion.getGuiSize().div(2).plus(new Vec2D(125, -50)), "Neutral", null, 8, null), Ally.Neutral));
        this.enemyButton = (NCustomGuiButtonOnOff)$this$apply.unaryPlus((GuiElement)((RadioButtonController)$this$apply3).addAsRadio((OnOffButtonBase)new NCustomGuiButtonOnOff(60, EntityRadarBasedGui.Companion.getGuiSize().div(2).plus(new Vec2D(125, -20)), "Enemy", null, 8, null), Ally.Enemy));
        ((RadioButtonController)$this$apply3).getOnChanged().subscribe((Function1)new Function1<Ally, Unit>(this){

            public final void invoke(@NotNull Ally p1) {
                /* removed Intrinsics.checkParameterIsNotNull */;
                LSDRecordingRadarGui.access$onAllyChanged(((LSDRecordingRadarGui)((Object)this.receiver)), p1);
            }

            public final KDeclarationContainer getOwner() {
                return Reflection.getOrCreateKotlinClass(LSDRecordingRadarGui.class);
            }

            public final String getName() {
                return "onAllyChanged";
            }

            public final String getSignature() {
                return "onAllyChanged(Lcom/gitlab/minecraft_defense_force/asm/radarEntity/Ally;)V";
            }
        });
        Object object3 = object2;
        lSDRecordingRadarGui.allyRadio = object3;
        object2 = new NCustomGuiButtonDrawing(20, EntityRadarBasedGui.Companion.getGuiSize().div(2).plus(new Vec2D(125, -110)), null, 1.1.2.INSTANCE, 4, null);
        GuiElementGroup guiElementGroup = $this$apply2;
        object3 = $this$apply;
        lSDRecordingRadarGui = this;
        bl7 = false;
        bl8 = false;
        $this$apply3 = object2;
        boolean bl10 = false;
        ((NGuiButtonBase)$this$apply3).setOnClick((Function0<Unit>)((Function0)new Function0<Unit>(this){

            public final void invoke() {
                LSDRecordingRadarGui.access$onRecordingButtonClicked(((LSDRecordingRadarGui)((Object)this.receiver)));
            }

            public final KDeclarationContainer getOwner() {
                return Reflection.getOrCreateKotlinClass(LSDRecordingRadarGui.class);
            }

            public final String getName() {
                return "onRecordingButtonClicked";
            }

            public final String getSignature() {
                return "onRecordingButtonClicked()V";
            }
        }));
        Object object4 = object2;
        lSDRecordingRadarGui.recordingButton = (NCustomGuiButtonDrawing)((SimpleContainerGuiElement)object3).unaryPlus(guiElementGroup.addToGroup((GuiElement)object4));
        object2 = this.recordingButtons;
        bl7 = false;
        bl8 = false;
        $this$apply3 = object2;
        boolean bl11 = false;
        NGuiButton nGuiButton = new NGuiButton(40, EntityRadarBasedGui.Companion.getGuiSize().div(2).plus(new Vec2D(145, -70)), "Stop", null, 8, null);
        Object object5 = $this$apply3;
        SimpleContainerGuiElement simpleContainerGuiElement2 = $this$apply;
        LSDRecordingRadarGui lSDRecordingRadarGui2 = this;
        boolean bl12 = false;
        boolean bl13 = false;
        NGuiButton $this$apply4 = nGuiButton;
        boolean bl14 = false;
        $this$apply4.setOnClick((Function0<Unit>)((Function0)new Function0<Unit>(this){

            public final void invoke() {
                LSDRecordingRadarGui.access$onStopButtonClicked(((LSDRecordingRadarGui)((Object)this.receiver)));
            }

            public final KDeclarationContainer getOwner() {
                return Reflection.getOrCreateKotlinClass(LSDRecordingRadarGui.class);
            }

            public final String getName() {
                return "onStopButtonClicked";
            }

            public final String getSignature() {
                return "onStopButtonClicked()V";
            }
        }));
        NGuiButton nGuiButton2 = nGuiButton;
        lSDRecordingRadarGui2.stopButton = (NGuiButton)simpleContainerGuiElement2.unaryPlus(((GuiElementGroup)object5).addToGroup((GuiElement)nGuiButton2));
        object = new NGuiButton(40, EntityRadarBasedGui.Companion.getGuiSize().div(2).plus(new Vec2D(145, -110)), "Power OFF", null, 8, null);
        SimpleContainerGuiElement simpleContainerGuiElement3 = $this$apply;
        LSDRecordingRadarGui lSDRecordingRadarGui3 = this;
        bl4 = false;
        bl5 = false;
        $this$apply2 = object;
        boolean bl15 = false;
        ((NGuiButtonBase)$this$apply2).setOnClick((Function0<Unit>)((Function0)new Function0<Unit>(this){

            public final void invoke() {
                LSDRecordingRadarGui.access$onPowerButtonClicked(((LSDRecordingRadarGui)((Object)this.receiver)));
            }

            public final KDeclarationContainer getOwner() {
                return Reflection.getOrCreateKotlinClass(LSDRecordingRadarGui.class);
            }

            public final String getName() {
                return "onPowerButtonClicked";
            }

            public final String getSignature() {
                return "onPowerButtonClicked()V";
            }
        }));
        Object object6 = object;
        lSDRecordingRadarGui3.powerButton = (NGuiButton)simpleContainerGuiElement3.unaryPlus((GuiElement)object6);
        if (this.isPowerOn()) {
            this.powerButton.setDisplayText("Power ON");
        } else {
            this.getGuiButtons().setVisible(false);
        }
        $this$apply.unaryPlus((GuiElement)new ToastContainer(EntityRadarBasedGui.Companion.getGuiSize(), GuiId.EntityRadar));
    }
```

## 简单方法（9个，getter/setter/短方法，折叠）
- `private final void onAllyChanged(Ally ally) {` (行72)
- `private final void onRecordingButtonClicked() {` (行82)
- `private final void onStopButtonClicked() {` (行86)
- `private final void onPowerButtonClicked() {` (行90)
- `protected void tick() {` (行101)
- `public static final /* synthetic */ void access$onAllyChanged(LSDRecordingRadarGui $this, Ally ally) {` (行252)
- `public static final /* synthetic */ void access$onRecordingButtonClicked(LSDRecordingRadarGui $this) {` (行256)
- `public static final /* synthetic */ void access$onStopButtonClicked(LSDRecordingRadarGui $this) {` (行260)
- `public static final /* synthetic */ void access$onPowerButtonClicked(LSDRecordingRadarGui $this) {` (行264)
