// ===== 本文件由CFR反编译（Vineflower Kotlin插件对此类崩溃）=====
// 语法为Java而非Kotlin，逻辑完整。精读时注意与其余.kt文件的语法差异。

/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableBiMap
 *  kotlin.Lazy
 *  kotlin.LazyKt
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.JvmStatic
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  net.minecraft.item.Item
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.gitlab.minecraft_defense_force.asm.enums;

import com.gitlab.minecraft_defense_force.asm.enums.CanisterType;
import com.gitlab.minecraft_defense_force.asm.enums.CanisterType13;
import com.gitlab.minecraft_defense_force.asm.enums.CanisterType14;
import com.gitlab.minecraft_defense_force.asm.enums.CanisterType15;
import com.gitlab.minecraft_defense_force.asm.enums.CanisterType21;
import com.gitlab.minecraft_defense_force.asm.enums.CanisterType214;
import com.gitlab.minecraft_defense_force.asm.enums.CanisterType25;
import com.gitlab.minecraft_defense_force.asm.enums.LaunchableMissileType;
import com.gitlab.minecraft_defense_force.asm.enums.MissileType;
import com.gitlab.minecraft_defense_force.asm.enums.MissileTypeESSM;
import com.gitlab.minecraft_defense_force.asm.enums.MissileTypeKt;
import com.gitlab.minecraft_defense_force.asm.enums.MissileTypeSM2;
import com.gitlab.minecraft_defense_force.asm.enums.MissileTypeSM2Block4;
import com.gitlab.minecraft_defense_force.asm.enums.MissileTypeSM3;
import com.gitlab.minecraft_defense_force.asm.enums.MissileTypeSRBOC;
import com.gitlab.minecraft_defense_force.asm.enums.MissileTypeTcTM;
import com.gitlab.minecraft_defense_force.asm.enums.MissileTypeVLA;
import com.gitlab.minecraft_defense_force.asm.missile.item.MissileCanister13Item;
import com.gitlab.minecraft_defense_force.asm.missile.item.MissileCanister14Item;
import com.gitlab.minecraft_defense_force.asm.missile.item.MissileCanister15Item;
import com.gitlab.minecraft_defense_force.asm.missile.item.MissileCanister214Item;
import com.gitlab.minecraft_defense_force.asm.missile.item.MissileCanister21Item;
import com.gitlab.minecraft_defense_force.asm.missile.item.MissileCanister25Item;
import com.gitlab.minecraft_defense_force.asm.missile.item.MissileESSMItem;
import com.gitlab.minecraft_defense_force.asm.missile.item.MissileSM2Block4Item;
import com.gitlab.minecraft_defense_force.asm.missile.item.MissileSM2Item;
import com.gitlab.minecraft_defense_force.asm.missile.item.MissileSM3Item;
import com.gitlab.minecraft_defense_force.asm.missile.item.MissileTcTMItem;
import com.gitlab.minecraft_defense_force.asm.missile.item.MissileVLAItem;
import com.google.common.collect.ImmutableBiMap;
import java.lang.invoke.CallSite;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.item.Item;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0017\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\b\u0010\u000b\u001a\u00020\u0003H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u0082\u0001\u0002\r\u000e\u00a8\u0006\u000f"}, d2={"Lcom/gitlab/minecraft_defense_force/asm/enums/MissileType;", "", "guiString", "", "memberID", "", "(Ljava/lang/String;I)V", "getGuiString", "()Ljava/lang/String;", "getMemberID", "()I", "toString", "Companion", "Lcom/gitlab/minecraft_defense_force/asm/enums/LaunchableMissileType;", "Lcom/gitlab/minecraft_defense_force/asm/enums/CanisterType;", "ASM-[1.7.10]"})
public abstract class MissileType {
    @NotNull
    private final String guiString;
    private final int memberID;
    @JvmField
    @Nullable
    public static final LaunchableMissileType NONE;
    @JvmField
    @NotNull
    public static final MissileTypeSM2 SM2;
    @JvmField
    @NotNull
    public static final MissileTypeVLA VLA;
    @JvmField
    @NotNull
    public static final MissileTypeTcTM TcTM;
    @JvmField
    @NotNull
    public static final MissileTypeESSM ESSM;
    @JvmField
    @NotNull
    public static final MissileTypeSRBOC SRBOC;
    @JvmField
    @NotNull
    public static final MissileTypeSM3 SM3;
    @JvmField
    @NotNull
    public static final MissileTypeSM2Block4 SM2Block4;
    @JvmField
    @Nullable
    public static final CanisterType NONECanister;
    @JvmField
    @NotNull
    public static final CanisterType13 CANI13;
    @JvmField
    @NotNull
    public static final CanisterType14 CANI14;
    @JvmField
    @NotNull
    public static final CanisterType15 CANI15;
    @JvmField
    @NotNull
    public static final CanisterType25 CANI25;
    @JvmField
    @NotNull
    public static final CanisterType214 CANI214;
    @JvmField
    @NotNull
    public static final CanisterType21 CANI21;
    @NotNull
    private static final List<MissileType> values;
    @NotNull
    private static final Lazy missiles$delegate;
    @NotNull
    private static final Lazy missilesMaximalFlightLong$delegate;
    @NotNull
    private static final Lazy missilesMinimalFlightLong$delegate;
    @NotNull
    private static final Lazy missilesMinimalFlightLongSquared$delegate;
    private static final ImmutableBiMap<Class<? extends Item>, MissileType> missileItemTypes;
    public static final Companion Companion;

    @NotNull
    public String toString() {
        return this.guiString;
    }

    @NotNull
    public final String getGuiString() {
        return this.guiString;
    }

    public final int getMemberID() {
        return this.memberID;
    }

    private MissileType(String guiString, int memberID) {
        this.guiString = guiString;
        this.memberID = memberID;
    }

    static {
        Companion = new Companion(null);
        SM2 = MissileTypeSM2.INSTANCE;
        VLA = MissileTypeVLA.INSTANCE;
        TcTM = MissileTypeTcTM.INSTANCE;
        ESSM = MissileTypeESSM.INSTANCE;
        SRBOC = MissileTypeSRBOC.INSTANCE;
        SM3 = MissileTypeSM3.INSTANCE;
        SM2Block4 = MissileTypeSM2Block4.INSTANCE;
        CANI13 = CanisterType13.INSTANCE;
        CANI14 = CanisterType14.INSTANCE;
        CANI15 = CanisterType15.INSTANCE;
        CANI25 = CanisterType25.INSTANCE;
        CANI214 = CanisterType214.INSTANCE;
        CANI21 = CanisterType21.INSTANCE;
        values = CollectionsKt.listOf((Object[])new MissileType[]{NONE, SM2, VLA, TcTM, ESSM, SRBOC, SM3, SM2Block4, NONECanister, CANI13, CANI14, CANI15, CANI25, CANI214, CANI21});
        missiles$delegate = LazyKt.lazy((Function0)Companion.missiles.2.INSTANCE);
        missilesMaximalFlightLong$delegate = LazyKt.lazy((Function0)Companion.missilesMaximalFlightLong.2.INSTANCE);
        missilesMinimalFlightLong$delegate = LazyKt.lazy((Function0)Companion.missilesMinimalFlightLong.2.INSTANCE);
        missilesMinimalFlightLongSquared$delegate = LazyKt.lazy((Function0)Companion.missilesMinimalFlightLongSquared.2.INSTANCE);
        missileItemTypes = ImmutableBiMap.builder().put(MissileSM2Item.class, (Object)SM2).put(MissileVLAItem.class, (Object)VLA).put(MissileTcTMItem.class, (Object)TcTM).put(MissileESSMItem.class, (Object)ESSM).put(MissileSM3Item.class, (Object)SM3).put(MissileSM2Block4Item.class, (Object)SM2Block4).put(MissileCanister13Item.class, (Object)CANI13).put(MissileCanister14Item.class, (Object)CANI14).put(MissileCanister15Item.class, (Object)CANI15).put(MissileCanister25Item.class, (Object)CANI25).put(MissileCanister214Item.class, (Object)CANI214).put(MissileCanister21Item.class, (Object)CANI21).build();
    }

    public /* synthetic */ MissileType(String guiString, int memberID, DefaultConstructorMarker $constructor_marker) {
        this(guiString, memberID);
    }

    public static final /* synthetic */ List access$getValues$cp() {
        return values;
    }

    public static final /* synthetic */ Lazy access$getMissiles$cp() {
        return missiles$delegate;
    }

    public static final /* synthetic */ Lazy access$getMissilesMaximalFlightLong$cp() {
        return missilesMaximalFlightLong$delegate;
    }

    public static final /* synthetic */ Lazy access$getMissilesMinimalFlightLong$cp() {
        return missilesMinimalFlightLong$delegate;
    }

    public static final /* synthetic */ Lazy access$getMissilesMinimalFlightLongSquared$cp() {
        return missilesMinimalFlightLongSquared$delegate;
    }

    public static final /* synthetic */ ImmutableBiMap access$getMissileItemTypes$cp() {
        return missileItemTypes;
    }

    @NotNull
    public static final List<LaunchableMissileType> getMissiles() {
        return Companion.getMissiles();
    }

    public static final double getMissilesMaximalFlightLong() {
        return (double)Companion.getMissilesMaximalFlightLong();
    }

    public static final double getMissilesMinimalFlightLong() {
        return (double)Companion.getMissilesMinimalFlightLong();
    }

    public static final double getMissilesMinimalFlightLongSquared() {
        return (double)Companion.getMissilesMinimalFlightLongSquared();
    }

    @JvmStatic
    @Nullable
    public static final MissileType getType(int ordinal) {
        return Companion.getType(ordinal);
    }

    @JvmStatic
    @Nullable
    public static final MissileType getType(@NotNull Item item) {
        return Companion.getType(item);
    }

    @JvmStatic
    @Nullable
    public static final MissileType getCanister(@Nullable MissileType type) {
        return Companion.getCanister(type);
    }

    @JvmStatic
    public static final boolean isNotCanister(@Nullable MissileType type) {
        return (boolean)Companion.isNotCanister(type);
    }

    @Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000\u00a0\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0014\u0010@\u001a\u0004\u0018\u00010(2\b\u0010A\u001a\u0004\u0018\u00010(H\u0007J\u0012\u0010B\u001a\u0004\u0018\u00010(2\u0006\u0010C\u001a\u00020DH\u0007J\u0012\u0010B\u001a\u0004\u0018\u00010(2\u0006\u0010E\u001a\u00020&H\u0007J\u0012\u0010F\u001a\u00020G2\b\u0010A\u001a\u0004\u0018\u00010(H\u0007R\u0010\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u00020\n8\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u00020\f8\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u00020\u000e8\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u00020\u00108\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0011\u001a\b\u0018\u00010\u0012j\u0002`\u00138\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0014\u001a\b\u0018\u00010\u0015j\u0002`\u00168\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u00020\u00188\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u00020\u001a8\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u00020\u001c8\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u00020\u001e8\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u00020 8\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010!\u001a\u00020\"8\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000Rn\u0010#\u001ab\u0012\u001c\u0012\u001a\u0012\u0006\b\u0001\u0012\u00020& '*\f\u0012\u0006\b\u0001\u0012\u00020&\u0018\u00010%0%\u0012\f\u0012\n '*\u0004\u0018\u00010(0( '*0\u0012\u001c\u0012\u001a\u0012\u0006\b\u0001\u0012\u00020& '*\f\u0012\u0006\b\u0001\u0012\u00020&\u0018\u00010%0%\u0012\f\u0012\n '*\u0004\u0018\u00010(0(\u0018\u00010$0$X\u0082\u0004\u00a2\u0006\u0002\n\u0000R'\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00120*8FX\u0087\u0084\u0002\u00a2\u0006\u0012\n\u0004\b.\u0010/\u0012\u0004\b+\u0010\u0002\u001a\u0004\b,\u0010-R!\u00100\u001a\u0002018FX\u0087\u0084\u0002\u00a2\u0006\u0012\n\u0004\b5\u0010/\u0012\u0004\b2\u0010\u0002\u001a\u0004\b3\u00104R!\u00106\u001a\u0002018FX\u0087\u0084\u0002\u00a2\u0006\u0012\n\u0004\b9\u0010/\u0012\u0004\b7\u0010\u0002\u001a\u0004\b8\u00104R!\u0010:\u001a\u0002018FX\u0087\u0084\u0002\u00a2\u0006\u0012\n\u0004\b=\u0010/\u0012\u0004\b;\u0010\u0002\u001a\u0004\b<\u00104R\u0019\u0010>\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010(0*\u00a2\u0006\b\n\u0000\u001a\u0004\b?\u0010-\u00a8\u0006H"}, d2={"Lcom/gitlab/minecraft_defense_force/asm/enums/MissileType$Companion;", "", "()V", "CANI13", "Lcom/gitlab/minecraft_defense_force/asm/enums/CanisterType13;", "CANI14", "Lcom/gitlab/minecraft_defense_force/asm/enums/CanisterType14;", "CANI15", "Lcom/gitlab/minecraft_defense_force/asm/enums/CanisterType15;", "CANI21", "Lcom/gitlab/minecraft_defense_force/asm/enums/CanisterType21;", "CANI214", "Lcom/gitlab/minecraft_defense_force/asm/enums/CanisterType214;", "CANI25", "Lcom/gitlab/minecraft_defense_force/asm/enums/CanisterType25;", "ESSM", "Lcom/gitlab/minecraft_defense_force/asm/enums/MissileTypeESSM;", "NONE", "Lcom/gitlab/minecraft_defense_force/asm/enums/LaunchableMissileType;", "Lcom/gitlab/minecraft_defense_force/asm/enums/NoneOrMissileType;", "NONECanister", "Lcom/gitlab/minecraft_defense_force/asm/enums/CanisterType;", "Lcom/gitlab/minecraft_defense_force/asm/enums/NoneOrCanisterType;", "SM2", "Lcom/gitlab/minecraft_defense_force/asm/enums/MissileTypeSM2;", "SM2Block4", "Lcom/gitlab/minecraft_defense_force/asm/enums/MissileTypeSM2Block4;", "SM3", "Lcom/gitlab/minecraft_defense_force/asm/enums/MissileTypeSM3;", "SRBOC", "Lcom/gitlab/minecraft_defense_force/asm/enums/MissileTypeSRBOC;", "TcTM", "Lcom/gitlab/minecraft_defense_force/asm/enums/MissileTypeTcTM;", "VLA", "Lcom/gitlab/minecraft_defense_force/asm/enums/MissileTypeVLA;", "missileItemTypes", "Lcom/google/common/collect/ImmutableBiMap;", "Ljava/lang/Class;", "Lnet/minecraft/item/Item;", "kotlin.jvm.PlatformType", "Lcom/gitlab/minecraft_defense_force/asm/enums/MissileType;", "missiles", "", "missiles$annotations", "getMissiles", "()Ljava/util/List;", "missiles$delegate", "Lkotlin/Lazy;", "missilesMaximalFlightLong", "", "missilesMaximalFlightLong$annotations", "getMissilesMaximalFlightLong", "()D", "missilesMaximalFlightLong$delegate", "missilesMinimalFlightLong", "missilesMinimalFlightLong$annotations", "getMissilesMinimalFlightLong", "missilesMinimalFlightLong$delegate", "missilesMinimalFlightLongSquared", "missilesMinimalFlightLongSquared$annotations", "getMissilesMinimalFlightLongSquared", "missilesMinimalFlightLongSquared$delegate", "values", "getValues", "getCanister", "type", "getType", "ordinal", "", "item", "isNotCanister", "", "ASM-[1.7.10]"})
    public static final class Companion {
        @NotNull
        public final List<MissileType> getValues() {
            return MissileType.access$getValues$cp();
        }

        @JvmStatic
        public static /* synthetic */ void missiles$annotations() {
        }

        @NotNull
        public final List<LaunchableMissileType> getMissiles() {
            CallSite callSite = MissileType.access$getMissiles$cp();
            Companion companion = Companion;
            Object var3_3 = null;
            boolean bl = false;
            return (List)((Object)callSite.getValue());
        }

        @JvmStatic
        public static /* synthetic */ void missilesMaximalFlightLong$annotations() {
        }

        public final double getMissilesMaximalFlightLong() {
            CallSite callSite = MissileType.access$getMissilesMaximalFlightLong$cp();
            Companion companion = Companion;
            Object var3_3 = null;
            boolean bl = false;
            return (double)((Number)((Object)callSite.getValue())).doubleValue();
        }

        @JvmStatic
        public static /* synthetic */ void missilesMinimalFlightLong$annotations() {
        }

        public final double getMissilesMinimalFlightLong() {
            CallSite callSite = MissileType.access$getMissilesMinimalFlightLong$cp();
            Companion companion = Companion;
            Object var3_3 = null;
            boolean bl = false;
            return (double)((Number)((Object)callSite.getValue())).doubleValue();
        }

        @JvmStatic
        public static /* synthetic */ void missilesMinimalFlightLongSquared$annotations() {
        }

        public final double getMissilesMinimalFlightLongSquared() {
            CallSite callSite = MissileType.access$getMissilesMinimalFlightLongSquared$cp();
            Companion companion = Companion;
            Object var3_3 = null;
            boolean bl = false;
            return (double)((Number)((Object)callSite.getValue())).doubleValue();
        }

        @JvmStatic
        @Nullable
        public final MissileType getType(int ordinal) {
            CallSite callSite = ((Object)this.getValues()).iterator();
            while (((Object)callSite).hasNext() != false) {
                MissileType type = (MissileType)((Object)((Object)callSite).next());
                if (ordinal != MissileTypeKt.getMemberID(type)) continue;
                return type;
            }
            return null;
        }

        @JvmStatic
        @Nullable
        public final MissileType getType(@NotNull Item item) {
            /* removed Intrinsics.checkParameterIsNotNull */;
            MissileType missileType = (MissileType)((Object)MissileType.access$getMissileItemTypes$cp().get(item.getClass()));
            if (missileType == null) {
                missileType = NONE;
            }
            return missileType;
        }

        @JvmStatic
        @Nullable
        public final MissileType getCanister(@Nullable MissileType type) {
            MissileType missileType;
            MissileType missileType2 = type;
            if (Intrinsics.areEqual(missileType2, SM2) != false || Intrinsics.areEqual(missileType2, CANI13) != false) {
                missileType = CANI13;
            } else if (Intrinsics.areEqual(missileType2, TcTM) != false || Intrinsics.areEqual(missileType2, CANI14) != false) {
                missileType = CANI14;
            } else if (Intrinsics.areEqual(missileType2, VLA) != false || Intrinsics.areEqual(missileType2, CANI15) != false) {
                missileType = CANI15;
            } else if (Intrinsics.areEqual(missileType2, ESSM) != false || Intrinsics.areEqual(missileType2, CANI25) != false) {
                missileType = CANI25;
            } else if (Intrinsics.areEqual(missileType2, SRBOC) != false || Intrinsics.areEqual(missileType2, CANI214) != false) {
                missileType = CANI214;
            } else if (Intrinsics.areEqual(missileType2, SM3) != false || Intrinsics.areEqual(missileType2, CANI21) != false) {
                missileType = CANI21;
            } else if (Intrinsics.areEqual(missileType2, SM2Block4) != false || Intrinsics.areEqual(missileType2, CANI13) != false) {
                missileType = CANI13;
            } else if (Intrinsics.areEqual(missileType2, NONE) != false) {
                missileType = NONE;
            } else {
                CallSite callSite = ((Object)((Object)new StringBuilder().append(type)).append(" 's Canister isn't set!")).toString();
                boolean bl = false;
                throw (Throwable)new IllegalStateException((String)((Object)callSite.toString()));
            }
            return missileType;
        }

        @JvmStatic
        public final boolean isNotCanister(@Nullable MissileType type) {
            MissileType missileType = type;
            return Intrinsics.areEqual(missileType, CANI13) == false && Intrinsics.areEqual(missileType, CANI14) == false && Intrinsics.areEqual(missileType, CANI15) == false && Intrinsics.areEqual(missileType, CANI25) == false && Intrinsics.areEqual(missileType, CANI214) == false && Intrinsics.areEqual(missileType, CANI21) == false;
        }

        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}
