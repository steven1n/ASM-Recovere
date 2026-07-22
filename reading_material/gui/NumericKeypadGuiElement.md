# 精读材料: NumericKeypadGuiElement
> 源文件: asm/gui/NumericKeypadGuiElement.kt  总行数: 311

## 类声明
```
public final class NumericKeypadGuiElement
```

## 算法密集方法（2个，建议逐行精读）

### `private final void onClickNumber(int number) {`  (行 118-132, 15行)
```kotlin
    private final void onClickNumber(int number) {
        int valueOld = this.value;
        if (this.resetOnInput) {
            this.value = 0;
        }
        long newValue = this.value;
        newValue *= (long)10;
        if ((long)((int)(newValue += (long)number)) != newValue || this.range != null && RangesKt.intRangeContains(((ClosedRange)this.range), newValue) == false) {
            this.value = valueOld;
        } else {
            this.value = (int)newValue;
            this.resetOnInput = false;
            this._onChange.invoke(Integer.valueOf(((int)newValue)));
        }
    }
```

### `public NumericKeypadGuiElement(@Nullable IntRange range, boolean plusMinus) {`  (行 147-267, 121行)
```kotlin
    public NumericKeypadGuiElement(@Nullable IntRange range, boolean plusMinus) {
        this.range = range;
        this.onChange$delegate = this._onChange = new Subject();
        this.addElement(new NGuiButton(20, offsetFor9, "9", (Function0<Unit>)((Function0)new Function0<Unit>(){

            public final void invoke() {
                NumericKeypadGuiElement.access$onClickNumber(this, 9);
            }
        })));
        this.addElement(new NGuiButton(20, offsetFor8, "8", (Function0<Unit>)((Function0)new Function0<Unit>(){

            public final void invoke() {
                NumericKeypadGuiElement.access$onClickNumber(this, 8);
            }
        })));
        this.addElement(new NGuiButton(20, offsetFor7, "7", (Function0<Unit>)((Function0)new Function0<Unit>(){

            public final void invoke() {
                NumericKeypadGuiElement.access$onClickNumber(this, 7);
            }
        })));
        this.addElement(new NGuiButton(20, offsetFor6, "6", (Function0<Unit>)((Function0)new Function0<Unit>(){

            public final void invoke() {
                NumericKeypadGuiElement.access$onClickNumber(this, 6);
            }
        })));
        this.addElement(new NGuiButton(20, offsetFor5, "5", (Function0<Unit>)((Function0)new Function0<Unit>(){

            public final void invoke() {
                NumericKeypadGuiElement.access$onClickNumber(this, 5);
            }
        })));
        this.addElement(new NGuiButton(20, offsetFor4, "4", (Function0<Unit>)((Function0)new Function0<Unit>(){

            public final void invoke() {
                NumericKeypadGuiElement.access$onClickNumber(this, 4);
            }
        })));
        this.addElement(new NGuiButton(20, offsetFor3, "3", (Function0<Unit>)((Function0)new Function0<Unit>(){

            public final void invoke() {
                NumericKeypadGuiElement.access$onClickNumber(this, 3);
            }
        })));
        this.addElement(new NGuiButton(20, offsetFor2, "2", (Function0<Unit>)((Function0)new Function0<Unit>(){

            public final void invoke() {
                NumericKeypadGuiElement.access$onClickNumber(this, 2);
            }
        })));
        this.addElement(new NGuiButton(20, offsetFor1, "1", (Function0<Unit>)((Function0)new Function0<Unit>(){

            public final void invoke() {
                NumericKeypadGuiElement.access$onClickNumber(this, 1);
            }
        })));
        this.addElement(new NGuiButton(20, offsetFor0, "0", (Function0<Unit>)((Function0)new Function0<Unit>(){

            public final void invoke() {
                NumericKeypadGuiElement.access$onClickNumber(this, 0);
            }
        })));
        if (plusMinus) {
            this.addElement(new NGuiButton(20, offsetForM, "\u00b1", (Function0<Unit>)((Function0)new Function0<Unit>(this){

                public final void invoke() {
                    NumericKeypadGuiElement.access$onClickPlusMinus(((NumericKeypadGuiElement)this.receiver));
                }

                public final KDeclarationContainer getOwner() {
                    return Reflection.getOrCreateKotlinClass(NumericKeypadGuiElement.class);
                }

                public final String getName() {
                    return "onClickPlusMinus";
                }

                public final String getSignature() {
                    return "onClickPlusMinus()V";
                }
            })));
            this.addElement(new NGuiButton(20, offsetForC, "C", (Function0<Unit>)((Function0)new Function0<Unit>(this){

                public final void invoke() {
                    NumericKeypadGuiElement.access$onClickClear(((NumericKeypadGuiElement)this.receiver));
                }

                public final KDeclarationContainer getOwner() {
                    return Reflection.getOrCreateKotlinClass(NumericKeypadGuiElement.class);
                }

                public final String getName() {
                    return "onClickClear";
                }

                public final String getSignature() {
                    return "onClickClear()V";
                }
            })));
        } else {
            this.addElement(new NGuiButton(40, offsetForM, "C", (Function0<Unit>)((Function0)new Function0<Unit>(this){

                public final void invoke() {
                    NumericKeypadGuiElement.access$onClickClear(((NumericKeypadGuiElement)this.receiver));
                }

                public final KDeclarationContainer getOwner() {
                    return Reflection.getOrCreateKotlinClass(NumericKeypadGuiElement.class);
                }

                public final String getName() {
                    return "onClickClear";
                }

                public final String getSignature() {
                    return "onClickClear()V";
                }
            })));
        }
    }
```

## 简单方法（17个，getter/setter/短方法，折叠）
- `public final Observable<Integer> getOnChange() {` (行92)
- `public final boolean getResetOnInput() {` (行96)
- `public final void setResetOnInput(boolean bl) {` (行100)
- `public Vec2D getSize() {` (行106)
- `public final int getValue() {` (行110)
- `public final void setValue(int n) {` (行114)
- `private final void onClickPlusMinus() {` (行134)
- `private final void onClickClear() {` (行138)
- `public final IntRange getRange() {` (行143)
- `public /* synthetic */ NumericKeypadGuiElement(IntRange intRange, boolean bl, int n, DefaultConstructorMarker defaultConstructorMarker) {` (行269)
- `public NumericKeypadGuiElement(@NotNull Vec2D offset, @Nullable IntRange range) {` (行276)
- `public /* synthetic */ NumericKeypadGuiElement(Vec2D vec2D, IntRange intRange, int n, DefaultConstructorMarker defaultConstructorMarker) {` (行282)
- `public static final /* synthetic */ void access$onClickNumber(NumericKeypadGuiElement $this, int number) {` (行289)
- `public static final /* synthetic */ void access$onClickPlusMinus(NumericKeypadGuiElement $this) {` (行293)
- `public static final /* synthetic */ void access$onClickClear(NumericKeypadGuiElement $this) {` (行297)
- `private Companion() {` (行303)
- `public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {` (行306)
