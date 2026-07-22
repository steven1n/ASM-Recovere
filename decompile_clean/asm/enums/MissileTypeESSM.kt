// ===== 本文件由CFR反编译（Vineflower Kotlin插件对此类崩溃）=====
// 语法为Java而非Kotlin，逻辑完整。精读时注意与其余.kt文件的语法差异。

/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  org.jetbrains.annotations.NotNull
 */
package com.gitlab.minecraft_defense_force.asm.enums;

import com.gitlab.minecraft_defense_force.asm.enums.LaunchableMissileType;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016\u00a8\u0006\u0005"}, d2={"Lcom/gitlab/minecraft_defense_force/asm/enums/MissileTypeESSM;", "Lcom/gitlab/minecraft_defense_force/asm/enums/LaunchableMissileType;", "()V", "toStringGUI", "", "ASM-[1.7.10]"})
public final class MissileTypeESSM
extends LaunchableMissileType {
    public static final MissileTypeESSM INSTANCE;

    @Override
    @NotNull
    public String toStringGUI() {
        return "ESSM";
    }

    private MissileTypeESSM() {
        super("ESSM", 4, 0.0, 0.0, 0.0, 0.0, null, 0.0, 0.0, 0.0, 0, 0, 4092, null);
    }

    static {
        MissileTypeESSM missileTypeESSM;
        INSTANCE = missileTypeESSM = new MissileTypeESSM();
    }
}
