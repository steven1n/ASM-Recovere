// ===== 本文件由CFR反编译（Vineflower Kotlin插件对此类崩溃）=====
// 语法为Java而非Kotlin，逻辑完整。精读时注意与其余.kt文件的语法差异。

/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.common.network.simpleimpl.IMessage
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  kotlin.reflect.KDeclarationContainer
 *  net.minecraft.tileentity.TileEntity
 *  org.jetbrains.annotations.NotNull
 */
package com.gitlab.minecraft_defense_force.asm.gui;

import com.gitlab.minecraft_defense_force.asm.ASMProxy;
import com.gitlab.minecraft_defense_force.asm.ModAegisSystem;
import com.gitlab.minecraft_defense_force.asm.block.DemoEntity;
import com.gitlab.minecraft_defense_force.asm.enums.ActsMode;
import com.gitlab.minecraft_defense_force.asm.gui.ContainerLSDEntityRadar;
import com.gitlab.minecraft_defense_force.asm.gui.GuiId;
import com.gitlab.minecraft_defense_force.asm.gui.LSDEntityRadarGui;
import com.gitlab.minecraft_defense_force.asm.gui.newGui.GuiElement;
import com.gitlab.minecraft_defense_force.asm.gui.newGui.GuiElementGroup;
import com.gitlab.minecraft_defense_force.asm.gui.newGui.OnOffButtonBase;
import com.gitlab.minecraft_defense_force.asm.gui.newGui.RadioButtonController;
import com.gitlab.minecraft_defense_force.asm.gui.newGui.ScrollGuiElement;
import com.gitlab.minecraft_defense_force.asm.gui.newGui.SimpleContainerGuiElement;
import com.gitlab.minecraft_defense_force.asm.gui.newGui.SimpleSingleChildGuiElement;
import com.gitlab.minecraft_defense_force.asm.gui.newGui.buttons.NCustomGuiButtonDrawing;
import com.gitlab.minecraft_defense_force.asm.gui.newGui.buttons.NCustomGuiButtonOnOff;
import com.gitlab.minecraft_defense_force.asm.gui.newGui.buttons.NGuiButton;
import com.gitlab.minecraft_defense_force.asm.gui.newGui.buttons.NGuiButtonBase;
import com.gitlab.minecraft_defense_force.asm.gui.radarGui.EntityRadarBasedGui;
import com.gitlab.minecraft_defense_force.asm.gui.radarGui.NRadarGuiElement;
import com.gitlab.minecraft_defense_force.asm.gui.toastAlert.ToastContainer;
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.TileUYK43_ACTS;
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.TileUYK43_CD;
import com.gitlab.minecraft_defense_force.asm.network.PacketHandlerASM;
import com.gitlab.minecraft_defense_force.asm.network.other.RequestSpawnDemoEntity;
import com.gitlab.minecraft_defense_force.asm.network.radar.AllyShareMessage;
import com.gitlab.minecraft_defense_force.asm.network.tileSync.LSDOperationMessage;
import com.gitlab.minecraft_defense_force.asm.network.tileSync.PowerMessage;
import com.gitlab.minecraft_defense_force.asm.radar.lsd.TileLSD;
import com.gitlab.minecraft_defense_force.asm.radarEntity.Ally;
import com.gitlab.minecraft_defense_force.asm.radarEntity.client.ClientEntityRadarAccess;
import com.gitlab.minecraft_defense_force.asm.radarEntity.client.ClientRadarEntityData;
import com.gitlab.minecraft_defense_force.asm.toolStruct.IPower;
import com.gitlab.minecraft_defense_force.asm.toolStruct.KotlinUtil;
import com.gitlab.minecraft_defense_force.asm.vector.Vec2D;
import com.gitlab.minecraft_defense_force.asm.vector.Vec3I;
import cpw.mods.fml.common.network.simpleimpl.IMessage;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KDeclarationContainer;
import net.minecraft.tileentity.TileEntity;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\u0018\u0000 .2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001.B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0007J\u0016\u0010\u001b\u001a\u00020\u001c2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0002J\b\u0010 \u001a\u00020!H\u0002J\u0010\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020\fH\u0002J\b\u0010$\u001a\u00020!H\u0002J\b\u0010%\u001a\u00020!H\u0002J\b\u0010&\u001a\u00020!H\u0002J\u0010\u0010'\u001a\u00020!2\u0006\u0010(\u001a\u00020\u001fH\u0002J\u0014\u0010)\u001a\u00020!2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eJ\b\u0010+\u001a\u00020!H\u0002J\b\u0010,\u001a\u00020!H\u0002J\b\u0010-\u001a\u00020!H\u0014R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000eX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006/"}, d2={"Lcom/gitlab/minecraft_defense_force/asm/gui/LSDEntityRadarGui;", "Lcom/gitlab/minecraft_defense_force/asm/gui/radarGui/EntityRadarBasedGui;", "Lcom/gitlab/minecraft_defense_force/asm/radar/lsd/TileLSD;", "tileR", "x", "", "z", "(Lcom/gitlab/minecraft_defense_force/asm/radar/lsd/TileLSD;II)V", "addDemoButton", "Lcom/gitlab/minecraft_defense_force/asm/gui/newGui/buttons/NGuiButton;", "allyRadio", "Lcom/gitlab/minecraft_defense_force/asm/gui/newGui/RadioButtonController;", "Lcom/gitlab/minecraft_defense_force/asm/radarEntity/Ally;", "enemyButton", "Lcom/gitlab/minecraft_defense_force/asm/gui/newGui/buttons/NCustomGuiButtonOnOff;", "friendButton", "neutralButton", "playButton", "powerButton", "recordButton", "recordSelectDialog", "Lcom/gitlab/minecraft_defense_force/asm/gui/newGui/SimpleSingleChildGuiElement;", "recordingButton", "Lcom/gitlab/minecraft_defense_force/asm/gui/newGui/buttons/NCustomGuiButtonDrawing;", "recordingButtons", "Lcom/gitlab/minecraft_defense_force/asm/gui/newGui/GuiElementGroup;", "removeDemoAllButton", "createDialog", "Lcom/gitlab/minecraft_defense_force/asm/gui/newGui/ScrollGuiElement;", "videoNames", "", "", "onAddDemo", "", "onAllyChanged", "ally", "onPlayButtonClicked", "onPowerButtonClicked", "onRecordButtonClicked", "onRecordedDataNameClicked", "name", "onRecordedDataNames", "names", "onRecordingButtonClicked", "onRemoveDemoAll", "tick", "Companion", "ASM-[1.7.10]"})
public final class LSDEntityRadarGui
extends EntityRadarBasedGui<TileLSD> {
    private final NCustomGuiButtonOnOff friendButton;
    private final NCustomGuiButtonOnOff neutralButton;
    private final NCustomGuiButtonOnOff enemyButton;
    private final RadioButtonController<Ally> allyRadio;
    private final NCustomGuiButtonDrawing recordingButton;
    private final GuiElementGroup recordingButtons;
    private final NGuiButton playButton;
    private final NGuiButton recordButton;
    private SimpleSingleChildGuiElement recordSelectDialog;
    private final NGuiButton addDemoButton;
    private final NGuiButton removeDemoAllButton;
    private final NGuiButton powerButton;
    @NotNull
    private static final Vec2D dialogSize;
    public static final Companion Companion;

    /*
     * WARNING - void declaration
     */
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

    private final void onAllyChanged(Ally ally) {
        CallSite callSite = ((Object)this.getRadarGui()).getClickedTarget();
        if (callSite == null) {
            Intrinsics.throwNpe();
        }
        CallSite target = callSite;
        ((Object)target).setAlly(ally);
        PacketHandlerASM.sendPacketServer(new AllyShareMessage((ClientEntityRadarAccess)((Object)((Object)ModAegisSystem.Companion.getProxy()).getRadarData()), (int)((Object)target).getTrNo(), ally));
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

    private final void onRecordingButtonClicked() {
        this.recordingButtons.setVisible((this.recordingButtons.getVisible() == false ? 1 : 0) != 0);
        if (this.recordingButtons.getVisible() == false) {
            this.recordSelectDialog.setChild(null);
        }
    }

    private final void onPlayButtonClicked() {
        if (this.recordSelectDialog.getChild() == null) {
            PacketHandlerASM.sendPacketServer(((IMessage)LSDOperationMessage.Companion.showRecordedDataNames(((TileLSD)((Object)this.getTileR())))));
        } else {
            this.recordSelectDialog.setChild(null);
        }
    }

    public final void onRecordedDataNames(@NotNull List<String> names) {
        /* removed Intrinsics.checkParameterIsNotNull */;
        this.recordSelectDialog.setChild(this.createDialog(names));
    }

    private final void onRecordButtonClicked() {
        PacketHandlerASM.sendPacketServer(((IMessage)LSDOperationMessage.Companion.recordingRadar(((TileLSD)((Object)this.getTileR())))));
    }

    private final void onRecordedDataNameClicked(String name) {
        PacketHandlerASM.sendPacketServer(((IMessage)LSDOperationMessage.Companion.recordedRadar(((TileLSD)((Object)this.getTileR())), name)));
    }

    private final void onAddDemo() {
        block0: {
            CallSite callSite = ((TileLSD)((Object)this.getTileR())).getTileCD();
            if (callSite == null || (callSite = ((Object)callSite).getTileACTS()) == null) break block0;
            CallSite callSite2 = callSite;
            boolean bl = false;
            boolean bl2 = false;
            CallSite it = callSite2;
            boolean bl3 = false;
            PacketHandlerASM.sendPacketServer(new RequestSpawnDemoEntity((TileUYK43_ACTS)((Object)it), true));
        }
    }

    private final void onRemoveDemoAll() {
        block0: {
            CallSite callSite = ((TileLSD)((Object)this.getTileR())).getTileCD();
            if (callSite == null || (callSite = ((Object)callSite).getTileACTS()) == null) break block0;
            CallSite callSite2 = callSite;
            boolean bl = false;
            boolean bl2 = false;
            CallSite it = callSite2;
            boolean bl3 = false;
            PacketHandlerASM.sendPacketServer(new RequestSpawnDemoEntity((TileUYK43_ACTS)((Object)it), false));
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

    static {
        Companion = new Companion(null);
        dialogSize = new Vec2D(200, 100);
    }

    public static final /* synthetic */ void access$onRecordedDataNameClicked(LSDEntityRadarGui $this, String name) {
        $this.onRecordedDataNameClicked(name);
    }

    public static final /* synthetic */ void access$onAllyChanged(LSDEntityRadarGui $this, Ally ally) {
        $this.onAllyChanged(ally);
    }

    public static final /* synthetic */ void access$onRecordingButtonClicked(LSDEntityRadarGui $this) {
        $this.onRecordingButtonClicked();
    }

    public static final /* synthetic */ void access$onPlayButtonClicked(LSDEntityRadarGui $this) {
        $this.onPlayButtonClicked();
    }

    public static final /* synthetic */ void access$onRecordButtonClicked(LSDEntityRadarGui $this) {
        $this.onRecordButtonClicked();
    }

    public static final /* synthetic */ void access$onAddDemo(LSDEntityRadarGui $this) {
        $this.onAddDemo();
    }

    public static final /* synthetic */ void access$onRemoveDemoAll(LSDEntityRadarGui $this) {
        $this.onRemoveDemoAll();
    }

    public static final /* synthetic */ void access$onPowerButtonClicked(LSDEntityRadarGui $this) {
        $this.onPowerButtonClicked();
    }

    public static final /* synthetic */ Vec2D access$getDialogSize$cp() {
        return dialogSize;
    }

    @Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0007"}, d2={"Lcom/gitlab/minecraft_defense_force/asm/gui/LSDEntityRadarGui$Companion;", "", "()V", "dialogSize", "Lcom/gitlab/minecraft_defense_force/asm/vector/Vec2D;", "getDialogSize", "()Lcom/gitlab/minecraft_defense_force/asm/vector/Vec2D;", "ASM-[1.7.10]"})
    public static final class Companion {
        @NotNull
        public final Vec2D getDialogSize() {
            return LSDEntityRadarGui.access$getDialogSize$cp();
        }

        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}
