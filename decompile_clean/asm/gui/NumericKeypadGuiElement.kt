// ===== 本文件由CFR反编译（Vineflower Kotlin插件对此类崩溃）=====
// 语法为Java而非Kotlin，逻辑完整。精读时注意与其余.kt文件的语法差异。

/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.PropertyReference1
 *  kotlin.jvm.internal.PropertyReference1Impl
 *  kotlin.jvm.internal.Reflection
 *  kotlin.ranges.ClosedRange
 *  kotlin.ranges.IntRange
 *  kotlin.ranges.RangesKt
 *  kotlin.reflect.KDeclarationContainer
 *  kotlin.reflect.KProperty
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.gitlab.minecraft_defense_force.asm.gui;

import com.gitlab.minecraft_defense_force.asm.gui.newGui.ContainerGuiElement;
import com.gitlab.minecraft_defense_force.asm.gui.newGui.buttons.NGuiButton;
import com.gitlab.minecraft_defense_force.asm.observer.Observable;
import com.gitlab.minecraft_defense_force.asm.observer.Subject;
import com.gitlab.minecraft_defense_force.asm.vector.Vec2D;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.ClosedRange;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KDeclarationContainer;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u0000 '2\u00020\u0001:\u0001'B\u001b\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0002\u0010\u0006B\u0019\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u00a2\u0006\u0002\u0010\tJ\b\u0010\"\u001a\u00020#H\u0002J\u0010\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020\fH\u0002J\b\u0010&\u001a\u00020#H\u0002R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R!\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000e8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\u00020\bX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001a\u001a\u00020\u00038VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001d\u001a\u00020\fX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!\u00a8\u0006("}, d2={"Lcom/gitlab/minecraft_defense_force/asm/gui/NumericKeypadGuiElement;", "Lcom/gitlab/minecraft_defense_force/asm/gui/newGui/ContainerGuiElement;", "offset", "Lcom/gitlab/minecraft_defense_force/asm/vector/Vec2D;", "range", "Lkotlin/ranges/IntRange;", "(Lcom/gitlab/minecraft_defense_force/asm/vector/Vec2D;Lkotlin/ranges/IntRange;)V", "plusMinus", "", "(Lkotlin/ranges/IntRange;Z)V", "_onChange", "Lcom/gitlab/minecraft_defense_force/asm/observer/Subject;", "", "onChange", "Lcom/gitlab/minecraft_defense_force/asm/observer/Observable;", "getOnChange", "()Lcom/gitlab/minecraft_defense_force/asm/observer/Observable;", "onChange$delegate", "Lcom/gitlab/minecraft_defense_force/asm/observer/Subject;", "getRange", "()Lkotlin/ranges/IntRange;", "resetOnInput", "getResetOnInput", "()Z", "setResetOnInput", "(Z)V", "size", "getSize", "()Lcom/gitlab/minecraft_defense_force/asm/vector/Vec2D;", "value", "getValue", "()I", "setValue", "(I)V", "onClickClear", "", "onClickNumber", "number", "onClickPlusMinus", "Companion", "ASM-[1.7.10]"})
public final class NumericKeypadGuiElement
extends ContainerGuiElement {
    static final /* synthetic */ KProperty[] $$delegatedProperties;
    private final Subject<Integer> _onChange;
    @NotNull
    private final Subject onChange$delegate;
    private boolean resetOnInput;
    private int value;
    @Nullable
    private final IntRange range;
    private static final Vec2D size;
    private static final Vec2D offsetFor9;
    private static final Vec2D offsetFor8;
    private static final Vec2D offsetFor7;
    private static final Vec2D offsetFor6;
    private static final Vec2D offsetFor5;
    private static final Vec2D offsetFor4;
    private static final Vec2D offsetFor3;
    private static final Vec2D offsetFor2;
    private static final Vec2D offsetFor1;
    private static final Vec2D offsetFor0;
    private static final Vec2D offsetForM;
    private static final Vec2D offsetForC;
    public static final Companion Companion;

    static {
        $$delegatedProperties = new KProperty[]{(KProperty)Reflection.property1((PropertyReference1)new PropertyReference1Impl((KDeclarationContainer)Reflection.getOrCreateKotlinClass(NumericKeypadGuiElement.class), "onChange", "getOnChange()Lcom/gitlab/minecraft_defense_force/asm/observer/Observable;"))};
        Companion = new Companion(null);
        size = new Vec2D(60, 80);
        offsetFor9 = new Vec2D(40, 0);
        offsetFor8 = new Vec2D(20, 0);
        offsetFor7 = new Vec2D(0, 0);
        offsetFor6 = new Vec2D(40, 20);
        offsetFor5 = new Vec2D(20, 20);
        offsetFor4 = new Vec2D(0, 20);
        offsetFor3 = new Vec2D(40, 40);
        offsetFor2 = new Vec2D(20, 40);
        offsetFor1 = new Vec2D(0, 40);
        offsetFor0 = new Vec2D(0, 60);
        offsetForM = new Vec2D(20, 60);
        offsetForC = new Vec2D(40, 60);
    }

    @NotNull
    public final Observable<Integer> getOnChange() {
        return this.onChange$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final boolean getResetOnInput() {
        return this.resetOnInput;
    }

    public final void setResetOnInput(boolean bl) {
        this.resetOnInput = bl;
    }

    @Override
    @NotNull
    public Vec2D getSize() {
        return size;
    }

    public final int getValue() {
        return this.value;
    }

    public final void setValue(int n) {
        this.value = n;
    }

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

    private final void onClickPlusMinus() {
        this.value *= -1;
    }

    private final void onClickClear() {
        this.value = 0;
    }

    @Nullable
    public final IntRange getRange() {
        return this.range;
    }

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

    public /* synthetic */ NumericKeypadGuiElement(IntRange intRange, boolean bl, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 2) != 0) {
            bl = false;
        }
        this(intRange, bl);
    }

    public NumericKeypadGuiElement(@NotNull Vec2D offset, @Nullable IntRange range) {
        Intrinsics.checkParameterIsNotNull((Object)offset, (String)"offset");
        this(range, false, 2, null);
        this.setOffset(offset);
    }

    public /* synthetic */ NumericKeypadGuiElement(Vec2D vec2D, IntRange intRange, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 2) != 0) {
            intRange = null;
        }
        this(vec2D, intRange);
    }

    public static final /* synthetic */ void access$onClickNumber(NumericKeypadGuiElement $this, int number) {
        $this.onClickNumber(number);
    }

    public static final /* synthetic */ void access$onClickPlusMinus(NumericKeypadGuiElement $this) {
        $this.onClickPlusMinus();
    }

    public static final /* synthetic */ void access$onClickClear(NumericKeypadGuiElement $this) {
        $this.onClickClear();
    }

    @Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0011"}, d2={"Lcom/gitlab/minecraft_defense_force/asm/gui/NumericKeypadGuiElement$Companion;", "", "()V", "offsetFor0", "Lcom/gitlab/minecraft_defense_force/asm/vector/Vec2D;", "offsetFor1", "offsetFor2", "offsetFor3", "offsetFor4", "offsetFor5", "offsetFor6", "offsetFor7", "offsetFor8", "offsetFor9", "offsetForC", "offsetForM", "size", "ASM-[1.7.10]"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}
