# 精读材料: LSDEntityRadarGui
> 源文件: asm/gui/LSDEntityRadarGui.kt  总行数: 572

## 类声明
```
public final class LSDEntityRadarGui
```

## 算法密集方法（3个，建议逐行精读）

### `private final ScrollGuiElement createDialog(List<String> videoNames) {`  (行 99-158, 60行)
```kotlin
    private final ScrollGuiElement createDialog(List<String> videoNames) {
        void $this$mapIndexedTo$iv$iv;
        ScrollGuiElement scrollGuiElement = new ScrollGuiElement(dialogSize);
        boolean bl = false;
        boolean bl2 = false;
        ScrollGuiElement $this$apply = scrollGuiElement;
        boolean bl3 = false;
        $this$apply.setBackGroundColor(0);
        Iterable $this$mapIndexed$iv = videoNames;
        boolean $i$f$mapIndexed = false;
        Iterable iterable = $this$mapIndexed$iv;
        Collection destination$iv$iv = new ArrayList((int)CollectionsKt.collectionSizeOrDefault($this$mapIndexed$iv, 10));
        boolean $i$f$mapIndexedTo = false;
        int index$iv$iv = 0;
        CallSite callSite = $this$mapIndexedTo$iv$iv.iterator();
        while (((Object)callSite).hasNext() != false) {
            void name;
            void index;
            CallSite item$iv$iv = ((Object)callSite).next();
            int n = index$iv$iv++;
            Collection collection = destination$iv$iv;
            boolean bl4 = false;
            if (n < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            int n2 = n;
            String string = (String)((Object)item$iv$iv);
            int n3 = n2;
            Collection collection2 = collection;
            boolean bl5 = false;
            NGuiButton nGuiButton = new NGuiButton(190, new Vec2D(5, (int)(index * 20)), (String)name, null, 8, null);
            ScrollGuiElement scrollGuiElement2 = $this$apply;
            boolean bl6 = false;
            boolean bl7 = false;
            NGuiButton $this$apply2 = nGuiButton;
            boolean bl8 = false;
            $this$apply2.setOnClick((Function0)((Function0)new Function0<Unit>((String)name, $this$apply, this, videoNames){
                final /* synthetic */ String $name$inlined;
                final /* synthetic */ ScrollGuiElement $this_apply$inlined;
                final /* synthetic */ LSDEntityRadarGui this$0;
                final /* synthetic */ List $videoNames$inlined;
                {
                    this.$name$inlined = string;
                    this.$this_apply$inlined = scrollGuiElement;
                    this.this$0 = lSDEntityRadarGui;
                    this.$videoNames$inlined = list;
                    super(0);
                }

                public final void invoke() {
                    LSDEntityRadarGui.access$onRecordedDataNameClicked(this.this$0, this.$name$inlined);
                }
            }));
            NGuiButton nGuiButton2 = nGuiButton;
            NGuiButton nGuiButton3 = (NGuiButton)((Object)scrollGuiElement2.unaryPlus(nGuiButton2));
            collection2.add(nGuiButton3);
        }
        List cfr_ignored_0 = (List)destination$iv$iv;
        return scrollGuiElement;
    }
```

### `protected void tick() {`  (行 235-276, 42行)
```kotlin
    protected void tick() {
        CallSite clickedTarget = ((Object)this.getRadarGui()).getClickedTarget();
        if (clickedTarget != null) {
            this.allyRadio.setValue(((Object)clickedTarget).getAlly());
            this.allyRadio.setVisible(true);
        } else {
            this.allyRadio.setVisible(false);
        }
        super.tick();
        CallSite callSite = ((TileLSD)((Object)this.getTileR())).getTileCD();
        if ((callSite != null ? ((Object)callSite).getActsMode() : null) == ActsMode.ACTS) {
            Object object;
            this.addDemoButton.setVisible(true);
            this.removeDemoAllButton.setVisible(true);
            NGuiButton nGuiButton = this.removeDemoAllButton;
            boolean bl = false;
            CallSite callSite2 = ((TileLSD)((Object)this.getTileR())).getTileCD();
            if (callSite2 == null) {
                Intrinsics.throwNpe();
            }
            CallSite callSite3 = ((Object)callSite2).getTileACTS();
            if (callSite3 != null) {
                CallSite callSite4 = callSite3;
                boolean bl2 = bl;
                NGuiButton nGuiButton2 = nGuiButton;
                boolean bl3 = false;
                boolean bl4 = false;
                CallSite it = callSite4;
                boolean bl5 = false;
                CallSite callSite5 = DemoEntity.Companion.getDemoEntityCount(((Object)KotlinUtil.getVec(((TileEntity)it))));
                nGuiButton = nGuiButton2;
                bl = bl2;
                object = callSite5;
            } else {
                object = false;
            }
            nGuiButton.setEnabled((bl < object ? 1 : 0) != 0);
        } else {
            this.addDemoButton.setVisible(false);
            this.removeDemoAllButton.setVisible(false);
        }
    }
```

### `public LSDEntityRadarGui(@NotNull TileLSD tileR, int x, int z) {`  (行 278-514, 237行)
```kotlin
    public LSDEntityRadarGui(@NotNull TileLSD tileR, int x, int z) {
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
        Object object3 = this;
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
                LSDEntityRadarGui.access$onAllyChanged(((LSDEntityRadarGui)((Object)this.receiver)), p1);
            }

            public final KDeclarationContainer getOwner() {
                return Reflection.getOrCreateKotlinClass(LSDEntityRadarGui.class);
            }

            public final String getName() {
                return "onAllyChanged";
            }

            public final String getSignature() {
                return "onAllyChanged(Lcom/gitlab/minecraft_defense_force/asm/radarEntity/Ally;)V";
            }
        });
        Object object4 = object2;
        object3.allyRadio = object4;
        object2 = new NCustomGuiButtonDrawing(20, EntityRadarBasedGui.Companion.getGuiSize().div(2).plus(new Vec2D(125, -110)), null, 1.1.2.INSTANCE, 4, null);
        Object object5 = $this$apply2;
        object4 = $this$apply;
        object3 = this;
        bl7 = false;
        bl8 = false;
        $this$apply3 = object2;
        boolean bl10 = false;
        ((NGuiButtonBase)$this$apply3).setOnClick((Function0<Unit>)((Function0)new Function0<Unit>(this){

            public final void invoke() {
                LSDEntityRadarGui.access$onRecordingButtonClicked(((LSDEntityRadarGui)((Object)this.receiver)));
            }

            public final KDeclarationContainer getOwner() {
                return Reflection.getOrCreateKotlinClass(LSDEntityRadarGui.class);
            }

            public final String getName() {
                return "onRecordingButtonClicked";
            }

            public final String getSignature() {
                return "onRecordingButtonClicked()V";
            }
        }));
        Object object6 = object2;
        object3.recordingButton = (NCustomGuiButtonDrawing)((SimpleContainerGuiElement)object4).unaryPlus(((GuiElementGroup)object5).addToGroup((GuiElement)object6));
        object2 = this.recordingButtons;
        object3 = $this$apply2;
        bl7 = false;
        bl8 = false;
        $this$apply3 = object2;
        boolean bl11 = false;
        NGuiButton nGuiButton = new NGuiButton(40, EntityRadarBasedGui.Companion.getGuiSize().div(2).plus(new Vec2D(145, -90)), "Play", null, 8, null);
        Object object7 = $this$apply3;
        SimpleContainerGuiElement simpleContainerGuiElement2 = $this$apply;
        LSDEntityRadarGui lSDEntityRadarGui = this;
        boolean bl12 = false;
        boolean bl13 = false;
        NGuiButton $this$apply4 = nGuiButton;
        boolean bl14 = false;
        $this$apply4.setOnClick((Function0<Unit>)((Function0)new Function0<Unit>(this){

            public final void invoke() {
                LSDEntityRadarGui.access$onPlayButtonClicked(((LSDEntityRadarGui)((Object)this.receiver)));
            }

            public final KDeclarationContainer getOwner() {
                return Reflection.getOrCreateKotlinClass(LSDEntityRadarGui.class);
            }

            public final String getName() {
                return "onPlayButtonClicked";
            }

            public final String getSignature() {
                return "onPlayButtonClicked()V";
            }
        }));
        NGuiButton nGuiButton2 = nGuiButton;
        lSDEntityRadarGui.playButton = (NGuiButton)simpleContainerGuiElement2.unaryPlus(((GuiElementGroup)object7).addToGroup((GuiElement)nGuiButton2));
        nGuiButton = new NGuiButton(40, EntityRadarBasedGui.Companion.getGuiSize().div(2).plus(new Vec2D(145, -70)), "Record", null, 8, null);
        object7 = $this$apply3;
        simpleContainerGuiElement2 = $this$apply;
        lSDEntityRadarGui = this;
        bl12 = false;
        bl13 = false;
        $this$apply4 = nGuiButton;
        boolean bl15 = false;
        $this$apply4.setOnClick((Function0<Unit>)((Function0)new Function0<Unit>(this){

            public final void invoke() {
                LSDEntityRadarGui.access$onRecordButtonClicked(((LSDEntityRadarGui)((Object)this.receiver)));
            }

            public final KDeclarationContainer getOwner() {
                return Reflection.getOrCreateKotlinClass(LSDEntityRadarGui.class);
            }

            public final String getName() {
                return "onRecordButtonClicked";
            }

            public final String getSignature() {
                return "onRecordButtonClicked()V";
            }
        }));
        nGuiButton2 = nGuiButton;
        lSDEntityRadarGui.recordButton = (NGuiButton)simpleContainerGuiElement2.unaryPlus(((GuiElementGroup)object7).addToGroup((GuiElement)nGuiButton2));
        ((GuiElementGroup)$this$apply3).setVisible(false);
        object4 = object2;
        ((GuiElementGroup)object3).addToGroup(object4);
        object2 = new SimpleSingleChildGuiElement(dialogSize);
        object4 = $this$apply;
        object3 = this;
        bl7 = false;
        bl8 = false;
        $this$apply3 = object2;
        boolean bl16 = false;
        ((GuiElement)$this$apply3).setOffset(EntityRadarBasedGui.Companion.getGuiSize().div(2).plus(new Vec2D(-55, -70)));
        object5 = object2;
        object3.recordSelectDialog = (SimpleSingleChildGuiElement)((SimpleContainerGuiElement)object4).unaryPlus((GuiElement)object5);
        object2 = new NGuiButton(60, EntityRadarBasedGui.Companion.getGuiSize().div(2).plus(new Vec2D(-185, 70)), "AddDemo", null, 8, null);
        object5 = $this$apply2;
        object4 = $this$apply;
        object3 = this;
        bl7 = false;
        bl8 = false;
        $this$apply3 = object2;
        boolean bl17 = false;
        ((NGuiButtonBase)$this$apply3).setOnClick((Function0<Unit>)((Function0)new Function0<Unit>(this){

            public final void invoke() {
                LSDEntityRadarGui.access$onAddDemo(((LSDEntityRadarGui)((Object)this.receiver)));
            }

            public final KDeclarationContainer getOwner() {
                return Reflection.getOrCreateKotlinClass(LSDEntityRadarGui.class);
            }

            public final String getName() {
                return "onAddDemo";
            }

            public final String getSignature() {
                return "onAddDemo()V";
            }
        }));
        object6 = object2;
        object3.addDemoButton = (NGuiButton)((SimpleContainerGuiElement)object4).unaryPlus(((GuiElementGroup)object5).addToGroup((GuiElement)object6));
        object2 = new NGuiButton(60, EntityRadarBasedGui.Companion.getGuiSize().div(2).plus(new Vec2D(-185, 90)), "RemoveDemoAll", null, 8, null);
        object5 = $this$apply2;
        object4 = $this$apply;
        object3 = this;
        bl7 = false;
        bl8 = false;
        $this$apply3 = object2;
        boolean bl18 = false;
        ((NGuiButtonBase)$this$apply3).setOnClick((Function0<Unit>)((Function0)new Function0<Unit>(this){

            public final void invoke() {
                LSDEntityRadarGui.access$onRemoveDemoAll(((LSDEntityRadarGui)((Object)this.receiver)));
            }

            public final KDeclarationContainer getOwner() {
                return Reflection.getOrCreateKotlinClass(LSDEntityRadarGui.class);
            }

            public final String getName() {
                return "onRemoveDemoAll";
            }

            public final String getSignature() {
                return "onRemoveDemoAll()V";
            }
        }));
        object6 = object2;
        object3.removeDemoAllButton = (NGuiButton)((SimpleContainerGuiElement)object4).unaryPlus(((GuiElementGroup)object5).addToGroup((GuiElement)object6));
        object = new NGuiButton(40, EntityRadarBasedGui.Companion.getGuiSize().div(2).plus(new Vec2D(145, -110)), "Power OFF", null, 8, null);
        SimpleContainerGuiElement simpleContainerGuiElement3 = $this$apply;
        LSDEntityRadarGui lSDEntityRadarGui2 = this;
        bl4 = false;
        bl5 = false;
        $this$apply2 = object;
        boolean bl19 = false;
        ((NGuiButtonBase)$this$apply2).setOnClick((Function0<Unit>)((Function0)new Function0<Unit>(this){

            public final void invoke() {
                LSDEntityRadarGui.access$onPowerButtonClicked(((LSDEntityRadarGui)((Object)this.receiver)));
            }

            public final KDeclarationContainer getOwner() {
                return Reflection.getOrCreateKotlinClass(LSDEntityRadarGui.class);
            }

            public final String getName() {
                return "onPowerButtonClicked";
            }

            public final String getSignature() {
                return "onPowerButtonClicked()V";
            }
        }));
        Object object8 = object;
        lSDEntityRadarGui2.powerButton = (NGuiButton)simpleContainerGuiElement3.unaryPlus((GuiElement)object8);
        if (this.isPowerOn()) {
            this.powerButton.setDisplayText("Power ON");
        } else {
            this.getGuiButtons().setVisible(false);
        }
        $this$apply.unaryPlus((GuiElement)new ToastContainer(EntityRadarBasedGui.Companion.getGuiSize(), GuiId.EntityRadar));
    }
```

## 简单方法（21个，getter/setter/短方法，折叠）
- `private final void onAllyChanged(Ally ally) {` (行160)
- `private final void onPowerButtonClicked() {` (行170)
- `private final void onRecordingButtonClicked() {` (行180)
- `private final void onPlayButtonClicked() {` (行187)
- `public final void onRecordedDataNames(@NotNull List<String> names) {` (行195)
- `private final void onRecordButtonClicked() {` (行200)
- `private final void onRecordedDataNameClicked(String name) {` (行204)
- `private final void onAddDemo() {` (行208)
- `private final void onRemoveDemoAll() {` (行221)
- `public static final /* synthetic */ void access$onRecordedDataNameClicked(LSDEntityRadarGui $this, String name) {` (行521)
- `public static final /* synthetic */ void access$onAllyChanged(LSDEntityRadarGui $this, Ally ally) {` (行525)
- `public static final /* synthetic */ void access$onRecordingButtonClicked(LSDEntityRadarGui $this) {` (行529)
- `public static final /* synthetic */ void access$onPlayButtonClicked(LSDEntityRadarGui $this) {` (行533)
- `public static final /* synthetic */ void access$onRecordButtonClicked(LSDEntityRadarGui $this) {` (行537)
- `public static final /* synthetic */ void access$onAddDemo(LSDEntityRadarGui $this) {` (行541)
- `public static final /* synthetic */ void access$onRemoveDemoAll(LSDEntityRadarGui $this) {` (行545)
- `public static final /* synthetic */ void access$onPowerButtonClicked(LSDEntityRadarGui $this) {` (行549)
- `public static final /* synthetic */ Vec2D access$getDialogSize$cp() {` (行553)
- `public final Vec2D getDialogSize() {` (行560)
- `private Companion() {` (行564)
- `public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {` (行567)
