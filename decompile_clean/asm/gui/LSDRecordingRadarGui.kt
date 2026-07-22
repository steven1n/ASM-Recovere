// ===== 本文件由CFR反编译（Vineflower Kotlin插件对此类崩溃）=====
// 语法为Java而非Kotlin，逻辑完整。精读时注意与其余.kt文件的语法差异。

/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.common.network.simpleimpl.IMessage
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  kotlin.reflect.KDeclarationContainer
 *  net.minecraft.tileentity.TileEntity
 *  org.jetbrains.annotations.NotNull
 */
package com.gitlab.minecraft_defense_force.asm.gui;

import com.gitlab.minecraft_defense_force.asm.ASMProxy;
import com.gitlab.minecraft_defense_force.asm.ModAegisSystem;
import com.gitlab.minecraft_defense_force.asm.gui.ContainerLSDEntityRadar;
import com.gitlab.minecraft_defense_force.asm.gui.GuiId;
import com.gitlab.minecraft_defense_force.asm.gui.LSDRecordingRadarGui;
import com.gitlab.minecraft_defense_force.asm.gui.newGui.GuiElement;
import com.gitlab.minecraft_defense_force.asm.gui.newGui.GuiElementGroup;
import com.gitlab.minecraft_defense_force.asm.gui.newGui.OnOffButtonBase;
import com.gitlab.minecraft_defense_force.asm.gui.newGui.RadioButtonController;
import com.gitlab.minecraft_defense_force.asm.gui.newGui.SimpleContainerGuiElement;
import com.gitlab.minecraft_defense_force.asm.gui.newGui.buttons.NCustomGuiButtonDrawing;
import com.gitlab.minecraft_defense_force.asm.gui.newGui.buttons.NCustomGuiButtonOnOff;
import com.gitlab.minecraft_defense_force.asm.gui.newGui.buttons.NGuiButton;
import com.gitlab.minecraft_defense_force.asm.gui.newGui.buttons.NGuiButtonBase;
import com.gitlab.minecraft_defense_force.asm.gui.radarGui.EntityRadarBasedGui;
import com.gitlab.minecraft_defense_force.asm.gui.radarGui.NRadarGuiElement;
import com.gitlab.minecraft_defense_force.asm.gui.toastAlert.ToastContainer;
import com.gitlab.minecraft_defense_force.asm.network.PacketHandlerASM;
import com.gitlab.minecraft_defense_force.asm.network.radar.AllyShareMessage;
import com.gitlab.minecraft_defense_force.asm.network.tileSync.LSDOperationMessage;
import com.gitlab.minecraft_defense_force.asm.network.tileSync.PowerMessage;
import com.gitlab.minecraft_defense_force.asm.radar.lsd.TileLSD;
import com.gitlab.minecraft_defense_force.asm.radarEntity.Ally;
import com.gitlab.minecraft_defense_force.asm.radarEntity.client.ClientEntityRadarAccess;
import com.gitlab.minecraft_defense_force.asm.radarEntity.client.ClientRadarEntityData;
import com.gitlab.minecraft_defense_force.asm.toolStruct.IPower;
import com.gitlab.minecraft_defense_force.asm.vector.Vec2D;
import cpw.mods.fml.common.network.simpleimpl.IMessage;
import java.lang.invoke.CallSite;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KDeclarationContainer;
import net.minecraft.tileentity.TileEntity;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0007J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\nH\u0002J\b\u0010\u0019\u001a\u00020\u0017H\u0002J\b\u0010\u001a\u001a\u00020\u0017H\u0002J\b\u0010\u001b\u001a\u00020\u0017H\u0002J\b\u0010\u001c\u001a\u00020\u0017H\u0014R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0010X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001d"}, d2={"Lcom/gitlab/minecraft_defense_force/asm/gui/LSDRecordingRadarGui;", "Lcom/gitlab/minecraft_defense_force/asm/gui/radarGui/EntityRadarBasedGui;", "Lcom/gitlab/minecraft_defense_force/asm/radar/lsd/TileLSD;", "tileR", "x", "", "z", "(Lcom/gitlab/minecraft_defense_force/asm/radar/lsd/TileLSD;II)V", "allyRadio", "Lcom/gitlab/minecraft_defense_force/asm/gui/newGui/RadioButtonController;", "Lcom/gitlab/minecraft_defense_force/asm/radarEntity/Ally;", "enemyButton", "Lcom/gitlab/minecraft_defense_force/asm/gui/newGui/buttons/NCustomGuiButtonOnOff;", "friendButton", "neutralButton", "powerButton", "Lcom/gitlab/minecraft_defense_force/asm/gui/newGui/buttons/NGuiButton;", "recordingButton", "Lcom/gitlab/minecraft_defense_force/asm/gui/newGui/buttons/NCustomGuiButtonDrawing;", "recordingButtons", "Lcom/gitlab/minecraft_defense_force/asm/gui/newGui/GuiElementGroup;", "stopButton", "onAllyChanged", "", "ally", "onPowerButtonClicked", "onRecordingButtonClicked", "onStopButtonClicked", "tick", "ASM-[1.7.10]"})
public final class LSDRecordingRadarGui
extends EntityRadarBasedGui<TileLSD> {
    private final NCustomGuiButtonOnOff friendButton;
    private final NCustomGuiButtonOnOff neutralButton;
    private final NCustomGuiButtonOnOff enemyButton;
    private final RadioButtonController<Ally> allyRadio;
    private final NCustomGuiButtonDrawing recordingButton;
    private final NGuiButton powerButton;
    private final GuiElementGroup recordingButtons;
    private final NGuiButton stopButton;

    private final void onAllyChanged(Ally ally) {
        CallSite callSite = ((Object)this.getRadarGui()).getClickedTarget();
        if (callSite == null) {
            Intrinsics.throwNpe();
        }
        CallSite target = callSite;
        ((Object)target).setAlly(ally);
        PacketHandlerASM.sendPacketServer(new AllyShareMessage((ClientEntityRadarAccess)((Object)((Object)ModAegisSystem.Companion.getProxy()).getRadarData()), (int)((Object)target).getTrNo(), ally));
    }

    private final void onRecordingButtonClicked() {
        this.recordingButtons.setVisible((this.recordingButtons.getVisible() == false ? 1 : 0) != 0);
    }

    private final void onStopButtonClicked() {
        PacketHandlerASM.sendPacketServer(((IMessage)LSDOperationMessage.Companion.showRadarOnly(((TileLSD)((Object)this.getTileR())))));
    }

    private final void onPowerButtonClicked() {
        boolean power = ((TileLSD)((Object)this.getTileR())).getPower() == false;
        PacketHandlerASM.sendPacketServer(new PowerMessage((IPower)((Object)this.getTileR()), power));
        if (power) {
            this.powerButton.setDisplayText("Power ON");
        } else {
            this.powerButton.setDisplayText("Power OFF");
        }
    }

    @Override
    protected void tick() {
        CallSite clickedTarget = ((Object)this.getRadarGui()).getClickedTarget();
        if (clickedTarget != null) {
            this.allyRadio.setValue(((Object)clickedTarget).getAlly());
            this.allyRadio.setVisible(true);
        } else {
            this.allyRadio.setVisible(false);
        }
        super.tick();
    }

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

    public static final /* synthetic */ void access$onAllyChanged(LSDRecordingRadarGui $this, Ally ally) {
        $this.onAllyChanged(ally);
    }

    public static final /* synthetic */ void access$onRecordingButtonClicked(LSDRecordingRadarGui $this) {
        $this.onRecordingButtonClicked();
    }

    public static final /* synthetic */ void access$onStopButtonClicked(LSDRecordingRadarGui $this) {
        $this.onStopButtonClicked();
    }

    public static final /* synthetic */ void access$onPowerButtonClicked(LSDRecordingRadarGui $this) {
        $this.onPowerButtonClicked();
    }
}
