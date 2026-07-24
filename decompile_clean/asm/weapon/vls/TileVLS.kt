// ===== 本文件由CFR反编译（TileVLS.init()导致Vineflower Kotlin插件崩溃）=====
// 语法为Java而非Kotlin，逻辑完整。精读时注意与其余.kt文件的语法差异。

/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.NoWhenBranchMatchedException
 *  kotlin.collections.ArraysKt
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.sequences.Sequence
 *  kotlin.sequences.SequencesKt
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.inventory.ISidedInventory
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTBase
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.nbt.NBTTagList
 *  net.minecraft.network.NetworkManager
 *  net.minecraft.network.Packet
 *  net.minecraft.network.play.server.S35PacketUpdateTileEntity
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.util.Vec3
 *  net.minecraft.world.ChunkCoordIntPair
 *  net.minecraft.world.World
 *  net.minecraftforge.common.ForgeChunkManager
 *  net.minecraftforge.common.ForgeChunkManager$Ticket
 *  net.minecraftforge.common.ForgeChunkManager$Type
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.gitlab.minecraft_defense_force.asm.weapon.vls;

import com.gitlab.minecraft_defense_force.asm.Logger;
import com.gitlab.minecraft_defense_force.asm.ModAegisSystem;
import com.gitlab.minecraft_defense_force.asm.TickEventManager;
import com.gitlab.minecraft_defense_force.asm.cable.CableConnectableInfo;
import com.gitlab.minecraft_defense_force.asm.cable.ICableConnectableBlock;
import com.gitlab.minecraft_defense_force.asm.cable.ICableUpdateTile;
import com.gitlab.minecraft_defense_force.asm.cable.MasterPort;
import com.gitlab.minecraft_defense_force.asm.cable.PortsContainer;
import com.gitlab.minecraft_defense_force.asm.cable.SignalKind;
import com.gitlab.minecraft_defense_force.asm.cable.SlavePort;
import com.gitlab.minecraft_defense_force.asm.enums.LaunchableMissileType;
import com.gitlab.minecraft_defense_force.asm.enums.MissileType;
import com.gitlab.minecraft_defense_force.asm.enums.MissileTypeKt;
import com.gitlab.minecraft_defense_force.asm.enums.PowerCategory;
import com.gitlab.minecraft_defense_force.asm.enums.TargetType;
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.TileUYK43_CD;
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.TileUYK43_WCS;
import com.gitlab.minecraft_defense_force.asm.machineI.uyk44.TileUYK44MissileVLS;
import com.gitlab.minecraft_defense_force.asm.missile.entity.EntityMissile;
import com.gitlab.minecraft_defense_force.asm.missile.entity.EntitySM2;
import com.gitlab.minecraft_defense_force.asm.missile.entity.EntityTcTM;
import com.gitlab.minecraft_defense_force.asm.missile.item.MissileCanisterItem;
import com.gitlab.minecraft_defense_force.asm.missile.item.MissileItem;
import com.gitlab.minecraft_defense_force.asm.particle.CustomParticle;
import com.gitlab.minecraft_defense_force.asm.particle.ParticleType;
import com.gitlab.minecraft_defense_force.asm.radarEntity.server.ServerRadarEntityData;
import com.gitlab.minecraft_defense_force.asm.toolStruct.IChunkLoadHandler;
import com.gitlab.minecraft_defense_force.asm.toolStruct.IPowerControlledByUser;
import com.gitlab.minecraft_defense_force.asm.toolStruct.KotlinUtil;
import com.gitlab.minecraft_defense_force.asm.toolStruct.MissileLaunchingItem;
import com.gitlab.minecraft_defense_force.asm.toolStruct.Tool;
import com.gitlab.minecraft_defense_force.asm.vector.Vec3D;
import com.gitlab.minecraft_defense_force.asm.weapon.base.TileLauncherBase;
import com.gitlab.minecraft_defense_force.asm.weapon.vls.BlockVLS;
import com.gitlab.minecraft_defense_force.asm.weapon.vls.CellMissileStatus;
import com.gitlab.minecraft_defense_force.asm.weapon.vls.CellOpen;
import com.gitlab.minecraft_defense_force.asm.weapon.vls.IVLSData;
import com.gitlab.minecraft_defense_force.asm.weapon.vls.Module;
import com.gitlab.minecraft_defense_force.asm.weapon.vls.TileVLS;
import com.gitlab.minecraft_defense_force.asm.weapon.vls.TileVLS$WhenMappings;
import com.gitlab.minecraft_defense_force.asm.weapon.vls.TileVLS$uykPort$1;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Random;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.ISidedInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.S35PacketUpdateTileEntity;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.Vec3;
import net.minecraft.world.ChunkCoordIntPair;
import net.minecraft.world.World;
import net.minecraftforge.common.ForgeChunkManager;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000\u00a4\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\b&\u0018\u0000 \u00b4\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005:\u0002\u00b4\u0001B\u0005\u00a2\u0006\u0002\u0010\u0006J\b\u0010I\u001a\u000207H\u0016J \u0010J\u001a\u0002072\u0006\u0010K\u001a\u00020\u00142\u0006\u0010L\u001a\u00020$2\u0006\u0010M\u001a\u00020\u0014H\u0016J \u0010N\u001a\u0002072\u0006\u0010O\u001a\u00020\u00142\u0006\u0010P\u001a\u00020$2\u0006\u0010Q\u001a\u00020\u0014H\u0016J\u0010\u0010R\u001a\u0002072\u0006\u0010S\u001a\u00020TH\u0016J\b\u0010U\u001a\u000207H\u0016J\u0016\u0010V\u001a\u0002072\u0006\u0010W\u001a\u00020X2\u0006\u0010Y\u001a\u00020\u0014J\u0012\u0010Z\u001a\u00020[2\b\u0010\\\u001a\u0004\u0018\u00010\u0016H\u0016J\b\u0010]\u001a\u00020[H\u0016J\u001a\u0010^\u001a\u0004\u0018\u00010$2\u0006\u0010Y\u001a\u00020\u00142\u0006\u0010_\u001a\u00020\u0014H\u0016J\u0012\u0010`\u001a\u0004\u0018\u00010\b2\u0006\u0010a\u001a\u00020\u0014H\u0016J\u000e\u0010b\u001a\u00020c2\u0006\u0010Y\u001a\u00020\u0014J\u001a\u0010d\u001a\b\u0012\u0004\u0012\u0002000e2\f\u0010f\u001a\b\u0018\u00010gj\u0002`hJ\u0010\u0010i\u001a\u0004\u0018\u00010T2\u0006\u0010K\u001a\u00020\u0014J\b\u0010j\u001a\u00020kH\u0016J\u0019\u0010l\u001a\b\u0012\u0004\u0012\u00020m0\f2\u0006\u0010Y\u001a\u00020\u0014\u00a2\u0006\u0002\u0010nJ\b\u0010o\u001a\u00020\u0018H\u0016J\b\u0010p\u001a\u00020\u0014H\u0016J\b\u0010q\u001a\u00020\u0014H\u0016J\u0012\u0010r\u001a\u0004\u0018\u00010$2\u0006\u0010s\u001a\u00020\u0014H\u0016J\u0012\u0010t\u001a\u0004\u0018\u00010$2\u0006\u0010Y\u001a\u00020\u0014H\u0016J\u0010\u0010u\u001a\u00020\u00142\b\u0010S\u001a\u0004\u0018\u00010TJ\b\u0010v\u001a\u000207H\u0016J \u0010w\u001a\u00020[2\u0006\u0010x\u001a\u00020*2\u0006\u0010y\u001a\u00020\u00142\u0006\u0010z\u001a\u00020\u0018H\u0004J\b\u0010{\u001a\u00020[H\u0016J\u0006\u0010|\u001a\u00020[J\u000e\u0010}\u001a\u00020[2\u0006\u0010Y\u001a\u00020\u0014J\b\u0010~\u001a\u00020[H\u0016J\u0018\u0010\u007f\u001a\u0002072\u0006\u0010K\u001a\u00020\u00142\u0006\u0010L\u001a\u00020$H\u0016J\u0013\u0010\u0080\u0001\u001a\u0002072\b\u0010\u0081\u0001\u001a\u00030\u0082\u0001H\u0016J\t\u0010\u0083\u0001\u001a\u00020[H\u0016J!\u0010\u0083\u0001\u001a\u00020[2\u0007\u0010\u0084\u0001\u001a\u00020\u00142\u0006\u0010Y\u001a\u00020\u00142\u0007\u0010\u0085\u0001\u001a\u00020gJ\u0012\u0010\u0086\u0001\u001a\u00020[2\u0007\u0010\u0087\u0001\u001a\u00020\u0014H\u0002JN\u0010\u0088\u0001\u001a\u00020[2\u0007\u0010S\u001a\u00030\u0089\u00012\r\u0010\u008a\u0001\u001a\b\u0012\u0004\u0012\u00020m0\f2\u0007\u0010\u008b\u0001\u001a\u00020\u00142\b\u0010\u008c\u0001\u001a\u00030\u008d\u00012\b\u0010\u008e\u0001\u001a\u00030\u008d\u00012\b\u0010\u008f\u0001\u001a\u00030\u008d\u0001H\u0002\u00a2\u0006\u0003\u0010\u0090\u0001JQ\u0010\u0091\u0001\u001a\u0005\u0018\u00010\u0092\u00012\u0007\u0010\u0093\u0001\u001a\u00020A2\b\u0010\u0094\u0001\u001a\u00030\u0095\u00012\b\u0010\u0096\u0001\u001a\u00030\u0097\u00012\b\u0010\u0098\u0001\u001a\u00030\u0099\u00012\u0006\u0010Y\u001a\u00020\u00142\b\u0010S\u001a\u0004\u0018\u00010gH\u0016\u00f8\u0001\u0000\u00a2\u0006\u0006\b\u009a\u0001\u0010\u009b\u0001JP\u0010\u0091\u0001\u001a\u0005\u0018\u00010\u0092\u00012\u0007\u0010\u0093\u0001\u001a\u00020A2\b\u0010\u0094\u0001\u001a\u00030\u0095\u00012\b\u0010\u0096\u0001\u001a\u00030\u0097\u00012\u0007\u0010\u009c\u0001\u001a\u00020m2\u0006\u0010Y\u001a\u00020\u00142\b\u0010S\u001a\u0004\u0018\u00010gH\u0016\u00f8\u0001\u0000\u00a2\u0006\u0006\b\u009d\u0001\u0010\u009e\u0001J!\u0010\u009f\u0001\u001a\u00020[2\n\u0010\u00a0\u0001\u001a\u0005\u0018\u00010\u00a1\u00012\n\u0010\u00a2\u0001\u001a\u0005\u0018\u00010\u00a3\u0001H\u0016J\t\u0010\u00a4\u0001\u001a\u00020[H\u0016J\u0013\u0010\u00a5\u0001\u001a\u00020[2\b\u0010\u00a6\u0001\u001a\u00030\u00a7\u0001H\u0016J\t\u0010\u00a8\u0001\u001a\u00020[H\u0002J\u0007\u0010\u00a9\u0001\u001a\u00020\u0014J\u001c\u0010\u00aa\u0001\u001a\u00020[2\u0007\u0010\u00ab\u0001\u001a\u00020\u00142\b\u0010S\u001a\u0004\u0018\u00010TH\u0016J\u001a\u0010\u00ac\u0001\u001a\u00020[2\u0006\u0010Y\u001a\u00020\u00142\u0007\u0010\u00ad\u0001\u001a\u00020\rH\u0016J\u001c\u0010\u00ae\u0001\u001a\u00020[2\u0006\u0010Y\u001a\u00020\u00142\t\u0010\u00af\u0001\u001a\u0004\u0018\u00010$H\u0016J\u000f\u0010\u00b0\u0001\u001a\u00020[2\u0006\u0010Y\u001a\u00020\u0014J\t\u0010\u00b1\u0001\u001a\u00020[H\u0014J\t\u0010\u00b2\u0001\u001a\u00020[H\u0016J\u0013\u0010\u00b3\u0001\u001a\u00020[2\b\u0010\u00a6\u0001\u001a\u00030\u00a7\u0001H\u0016R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u000e\u00a2\u0006\u0004\n\u0002\u0010\u000eR\u0016\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\fX\u0082\u000e\u00a2\u0006\u0004\n\u0002\u0010\u0011R\u000e\u0010\u0012\u001a\u00020\bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u000e\u00a2\u0006\u0002\n\u0000R$\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\b@DX\u0086.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u0014\u0010\u001f\u001a\u00020 8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b!\u0010\"R\u000e\u0010#\u001a\u00020\u0014X\u0082\u000e\u00a2\u0006\u0002\n\u0000R<\u0010%\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010$0\f0\f2\u0014\u0010\u0019\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010$0\f0\f@BX\u0086.\u00a2\u0006\n\n\u0002\u0010(\u001a\u0004\b&\u0010'R\u0010\u0010)\u001a\u0004\u0018\u00010*X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0014X\u0082\u000e\u00a2\u0006\u0002\n\u0000R$\u0010,\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\b@DX\u0086.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b-\u0010\u001c\"\u0004\b.\u0010\u001eR\u0016\u0010/\u001a\b\u0012\u0004\u0012\u0002000\fX\u0082.\u00a2\u0006\u0004\n\u0002\u00101R\u0014\u00102\u001a\u000203X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b4\u00105R$\u00106\u001a\u0002072\u0006\u00106\u001a\u000207@VX\u0096\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\u0014\u0010<\u001a\u00020=8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b>\u0010?R\u0013\u0010@\u001a\u0004\u0018\u00010A8F\u00a2\u0006\u0006\u001a\u0004\bB\u0010CR\u001d\u0010D\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020F0E\u00a2\u0006\b\n\u0000\u001a\u0004\bG\u0010H\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006\u00b5\u0001"}, d2={"Lcom/gitlab/minecraft_defense_force/asm/weapon/vls/TileVLS;", "Lcom/gitlab/minecraft_defense_force/asm/weapon/base/TileLauncherBase;", "Lnet/minecraft/inventory/ISidedInventory;", "Lcom/gitlab/minecraft_defense_force/asm/cable/ICableUpdateTile;", "Lcom/gitlab/minecraft_defense_force/asm/toolStruct/IPowerControlledByUser;", "Lcom/gitlab/minecraft_defense_force/asm/toolStruct/IChunkLoadHandler;", "()V", "accessibleSlotsFromSide", "", "cellAngleList", "", "cellMissileStatus", "", "Lcom/gitlab/minecraft_defense_force/asm/weapon/vls/CellMissileStatus;", "[Lcom/gitlab/minecraft_defense_force/asm/weapon/vls/CellMissileStatus;", "cellOpenList", "Lcom/gitlab/minecraft_defense_force/asm/weapon/vls/CellOpen;", "[Lcom/gitlab/minecraft_defense_force/asm/weapon/vls/CellOpen;", "cellOpenTimeList", "changeTimer", "", "chunkTicket", "Lnet/minecraftforge/common/ForgeChunkManager$Ticket;", "customName", "", "<set-?>", "deList", "getDeList", "()[I", "setDeList", "([I)V", "info", "Lcom/gitlab/minecraft_defense_force/asm/cable/CableConnectableInfo;", "getInfo", "()Lcom/gitlab/minecraft_defense_force/asm/cable/CableConnectableInfo;", "inventorySize", "Lnet/minecraft/item/ItemStack;", "itemStack", "getItemStack", "()[[Lnet/minecraft/item/ItemStack;", "[[Lnet/minecraft/item/ItemStack;", "ivlsData", "Lcom/gitlab/minecraft_defense_force/asm/weapon/vls/IVLSData;", "launcherTimer", "list", "getList", "setList", "modules", "Lcom/gitlab/minecraft_defense_force/asm/weapon/vls/Module;", "[Lcom/gitlab/minecraft_defense_force/asm/weapon/vls/Module;", "portContainer", "Lcom/gitlab/minecraft_defense_force/asm/cable/PortsContainer;", "getPortContainer", "()Lcom/gitlab/minecraft_defense_force/asm/cable/PortsContainer;", "power", "", "getPower", "()Z", "setPower", "(Z)V", "powerCategory", "Lcom/gitlab/minecraft_defense_force/asm/enums/PowerCategory;", "getPowerCategory", "()Lcom/gitlab/minecraft_defense_force/asm/enums/PowerCategory;", "tileCD", "Lcom/gitlab/minecraft_defense_force/asm/machineI/uyk43/TileUYK43_CD;", "getTileCD", "()Lcom/gitlab/minecraft_defense_force/asm/machineI/uyk43/TileUYK43_CD;", "uykPort", "Lcom/gitlab/minecraft_defense_force/asm/cable/MasterPort;", "Lcom/gitlab/minecraft_defense_force/asm/machineI/uyk44/TileUYK44MissileVLS;", "getUykPort", "()Lcom/gitlab/minecraft_defense_force/asm/cable/MasterPort;", "canChangePower", "canExtractItem", "id", "is", "side", "canInsertItem", "p_102007_1_", "p_102007_2_", "p_102007_3_", "canLaunch", "type", "Lcom/gitlab/minecraft_defense_force/asm/enums/MissileType;", "canLaunchTime", "canPutItemFromType", "item", "Lnet/minecraft/item/Item;", "cell", "chunkLoaderInit", "", "ticket", "closeInventory", "decrStackSize", "p_70298_2_", "getAccessibleSlotsFromSide", "p_94128_1_", "getAngle", "", "getCanLaunchModule", "Ljava/util/ArrayList;", "MT", "Lcom/gitlab/minecraft_defense_force/asm/enums/LaunchableMissileType;", "Lcom/gitlab/minecraft_defense_force/asm/enums/NoneOrMissileType;", "getCellItemSwap", "getDescriptionPacket", "Lnet/minecraft/network/Packet;", "getFlueGasPosSwap", "Lcom/gitlab/minecraft_defense_force/asm/vector/Vec3D;", "(I)[Lcom/gitlab/minecraft_defense_force/asm/vector/Vec3D;", "getInventoryName", "getInventoryStackLimit", "getSizeInventory", "getStackInSlot", "num", "getStackInSlotOnClosing", "getStackSize", "hasCustomInventoryName", "init", "vlsData", "maxStackSize", "name", "initEntity", "initModule", "initModuleCell", "invalidate", "isItemValidForSlot", "isUseableByPlayer", "p_70300_1_", "Lnet/minecraft/entity/player/EntityPlayer;", "launch", "MoNum", "msType", "launchCellOpen", "inCellNum", "lunchFireParticle", "Lcom/gitlab/minecraft_defense_force/asm/particle/ParticleType;", "xyz", "cnt", "moveXZ", "", "moveY", "opy", "(Lcom/gitlab/minecraft_defense_force/asm/particle/ParticleType;[Lcom/gitlab/minecraft_defense_force/asm/vector/Vec3D;IDDD)V", "mqiLaunchSer", "Lcom/gitlab/minecraft_defense_force/asm/missile/entity/EntityMissile;", "uyk43Cd", "launchingItem", "Lcom/gitlab/minecraft_defense_force/asm/toolStruct/MissileLaunchingItem;", "missileID", "Lcom/gitlab/minecraft_defense_force/asm/toolStruct/MissileId;", "target", "Lcom/gitlab/minecraft_defense_force/asm/radarEntity/server/ServerRadarEntityData;", "mqiLaunchSer-03igQTk", "(Lcom/gitlab/minecraft_defense_force/asm/machineI/uyk43/TileUYK43_CD;Lcom/gitlab/minecraft_defense_force/asm/toolStruct/MissileLaunchingItem;ILcom/gitlab/minecraft_defense_force/asm/radarEntity/server/ServerRadarEntityData;ILcom/gitlab/minecraft_defense_force/asm/enums/LaunchableMissileType;)Lcom/gitlab/minecraft_defense_force/asm/missile/entity/EntityMissile;", "term", "mqiLaunchSer-Ttx_98w", "(Lcom/gitlab/minecraft_defense_force/asm/machineI/uyk43/TileUYK43_CD;Lcom/gitlab/minecraft_defense_force/asm/toolStruct/MissileLaunchingItem;ILcom/gitlab/minecraft_defense_force/asm/vector/Vec3D;ILcom/gitlab/minecraft_defense_force/asm/enums/LaunchableMissileType;)Lcom/gitlab/minecraft_defense_force/asm/missile/entity/EntityMissile;", "onDataPacket", "net", "Lnet/minecraft/network/NetworkManager;", "pkt", "Lnet/minecraft/network/play/server/S35PacketUpdateTileEntity;", "openInventory", "readFromNBT", "compound", "Lnet/minecraft/nbt/NBTTagCompound;", "releaseTicket", "remainingTime", "setCellItem", "Cell", "setCellMissileStatus", "status", "setInventorySlotContents", "p_70299_2_", "setLaunched", "update", "updateEntity", "writeToNBT", "Companion", "ASM-[1.7.10]"})
public abstract class TileVLS
extends TileLauncherBase
implements ISidedInventory,
ICableUpdateTile,
IPowerControlledByUser,
IChunkLoadHandler {
    @NotNull
    protected int[] list;
    @NotNull
    protected int[] deList;
    private IVLSData ivlsData;
    @NotNull
    private ItemStack[][] itemStack;
    private float[] cellAngleList = new float[36];
    private CellOpen[] cellOpenList = CellOpen.Companion.getTypeList(new byte[36]);
    private int[] cellOpenTimeList = new int[36];
    private CellMissileStatus[] cellMissileStatus = CellMissileStatus.Companion.newCellMissileStatus(32);
    private Module[] modules;
    private String customName = "VLS";
    private int inventorySize;
    private int launcherTimer;
    private int[] accessibleSlotsFromSide;
    @NotNull
    private final PortsContainer portContainer = new PortsContainer();
    @NotNull
    private final MasterPort<TileVLS, TileUYK44MissileVLS> uykPort;
    private ForgeChunkManager.Ticket chunkTicket;
    private int changeTimer;
    private boolean power;
    private static final double AngleSPD = 2.25;
    private static final double AngleSPD2 = 4.5;
    private static final int OnLong = 600;
    private static final ParticleType CPHS;
    private static final Random random;
    public static final Companion Companion;

    @NotNull
    public final int[] getList() {
        if (this.list == null) {
            /* removed Intrinsics.throwUninitializedPropertyAccessException */;
        }
        return this.list;
    }

    protected final void setList(@NotNull int[] nArray) {
        /* removed Intrinsics.checkParameterIsNotNull */;
        this.list = nArray;
    }

    @NotNull
    public final int[] getDeList() {
        if (this.deList == null) {
            /* removed Intrinsics.throwUninitializedPropertyAccessException */;
        }
        return this.deList;
    }

    protected final void setDeList(@NotNull int[] nArray) {
        /* removed Intrinsics.checkParameterIsNotNull */;
        this.deList = nArray;
    }

    @NotNull
    public final ItemStack[][] getItemStack() {
        if (this.itemStack == null) {
            /* removed Intrinsics.throwUninitializedPropertyAccessException */;
        }
        return this.itemStack;
    }

    /*
     * WARNING - void declaration
     */
    protected final void init(@NotNull IVLSData vlsData, int maxStackSize, @NotNull String name) {
        int i;
        Object object;
        ItemStack[][] itemStackArrayArray;
        int n;
        /* removed Intrinsics.checkParameterIsNotNull */;
        /* removed Intrinsics.checkParameterIsNotNull */;
        int size = maxStackSize;
        this.ivlsData = vlsData;
        size /= 8;
        int si8 = (size *= 8) / 8;
        TileVLS tileVLS = this;
        ItemStack[][] itemStackArrayArray2 = new ItemStack[si8][];
        int n2 = 0;
        while (n2 < si8) {
            int n3 = n2;
            n = n2++;
            itemStackArrayArray = itemStackArrayArray2;
            boolean bl = false;
            object = new ItemStack[8];
            itemStackArrayArray[n] = object;
        }
        itemStackArrayArray = itemStackArrayArray2;
        tileVLS.itemStack = itemStackArrayArray;
        int n4 = 0;
        n2 = this.inventorySize;
        while (n4 < n2) {
            void i2;
            if (this.itemStack == null) {
                /* removed Intrinsics.throwUninitializedPropertyAccessException */;
            }
            ItemStack is = this.itemStack[i2 / 8][i2 % 8];
            this.cellMissileStatus[i2] = is == null || MissileType.Companion.isNotCanister(((Object)MissileItem.Companion.getMSType(is.func_77973_b()))) != false ? CellMissileStatus.NONE : CellMissileStatus.STARE;
            ++i2;
        }
        this.cellAngleList = new float[size + si8];
        this.cellOpenList = CellOpen.Companion.getTypeList((byte[])new byte[size + si8]);
        this.cellOpenTimeList = new int[size + si8];
        tileVLS = this;
        CellMissileStatus[] i2 = new CellMissileStatus[size];
        n2 = 0;
        while (n2 < size) {
            int is = n2;
            n = n2++;
            itemStackArrayArray = i2;
            boolean bl = false;
            object = CellMissileStatus.NONE;
            itemStackArrayArray[n] = object;
        }
        itemStackArrayArray = i2;
        tileVLS.cellMissileStatus = itemStackArrayArray;
        Module[] modules = new Module[si8];
        n2 = 0;
        int n5 = si8;
        while (n2 < n5) {
            if (this.itemStack == null) {
                /* removed Intrinsics.throwUninitializedPropertyAccessException */;
            }
            modules[i] = new Module(this.itemStack[i], i);
            ++i;
        }
        this.modules = modules;
        this.initModule();
        this.customName = name;
        this.inventorySize = size;
        this.accessibleSlotsFromSide = new int[size];
        n5 = size;
        for (i = 0; i < n5; ++i) {
            if (this.accessibleSlotsFromSide == null) {
                Intrinsics.throwNpe();
            }
            this.accessibleSlotsFromSide[i] = i;
        }
    }

    @Nullable
    public final TileUYK43_CD getTileCD() {
        Object object = (TileUYK44MissileVLS)((Object)this.uykPort.getOtherPeer());
        return object != null && (object = object.getWcsPort()) != null && (object = (TileUYK43_WCS)((Object)object.getOtherPeer())) != null && (object = object.getCdPort()) != null ? (TileUYK43_CD)((Object)object.getOtherPeer()) : null;
    }

    @Override
    @NotNull
    public CableConnectableInfo getInfo() {
        return KotlinUtil.getInfo(BlockVLS.Companion, this);
    }

    @Override
    @NotNull
    public PortsContainer getPortContainer() {
        return this.portContainer;
    }

    @NotNull
    public final MasterPort<TileVLS, TileUYK44MissileVLS> getUykPort() {
        return this.uykPort;
    }

    @NotNull
    public final Vec3D[] getFlueGasPosSwap(int cell) {
        IVLSData iVLSData = this.ivlsData;
        if (iVLSData == null) {
            Intrinsics.throwNpe();
        }
        return iVLSData.getFlueGasPos(cell);
    }

    @Override
    protected void update() {
        this.func_70296_d();
        this.field_145850_b.func_147471_g(this.field_145851_c, this.field_145848_d, this.field_145849_e);
    }

    @Override
    public void setCellMissileStatus(int cell, @NotNull CellMissileStatus status) {
        /* removed Intrinsics.checkParameterIsNotNull */;
        this.cellMissileStatus[cell] = status;
    }

    public final float getAngle(int cell) {
        return this.cellAngleList[cell];
    }

    /*
     * WARNING - void declaration
     */
    private final void lunchFireParticle(ParticleType type, Vec3D[] xyz, int cnt, double moveXZ, double moveY, double opy) {
        double fx = 0.0;
        double fy = 0.0;
        double fz = 0.0;
        Object rx = 0.0;
        Object rX = 0.0;
        Object rz = 0.0;
        Object rZ = 0.0;
        Object vx = 0.0;
        Object vy = 0.0;
        Object vz = 0.0;
        Object bvx = false;
        Object bvz = false;
        double k = 0.0;
        double c = 0.0;
        int n = cnt;
        int n2 = 1;
        while (n >= n2) {
            void i;
            bvx = random.nextBoolean();
            bvz = random.nextBoolean();
            if (moveXZ > moveY) {
                vx = Companion.access$getRandomDouble(Companion, moveXZ, 0.0);
                vz = Companion.access$getRandomDouble(Companion, moveXZ, 0.0);
                k = (vx + vz) / (moveXZ + moveXZ);
                c = moveY * k;
                vy = Companion.access$getRandomDouble(Companion, (c * 1.5), (c * 0.5));
                if (bvx) {
                    vx = -vx;
                }
                if (bvz) {
                    vz = -vz;
                }
            } else {
                vy = Companion.access$getRandomDouble(Companion, moveY, 0.0);
                k = vy / moveY;
                vx = Companion.access$getRandomDouble(Companion, (moveXZ * 1.5 * k), 0.0);
                if (bvx) {
                    vx = -vx;
                }
                vz = Companion.access$getRandomDouble(Companion, (moveXZ * 1.5 * k), 0.0);
                if (bvz) {
                    vz = -vz;
                }
            }
            rx = Companion.access$getRandomDouble(Companion, 0.14, 0.0);
            if (bvx) {
                rx = -rx;
            }
            rX = Companion.access$getRandomDouble(Companion, 1.45, 0.0);
            if (bvx) {
                rX = -rX;
            }
            rz = Companion.access$getRandomDouble(Companion, 0.14, 0.0);
            if (bvz) {
                rz = -rz;
            }
            rZ = Companion.access$getRandomDouble(Companion, 1.45, 0.0);
            if (bvz) {
                rZ = -rZ;
            }
            fx = xyz[1].x + rx;
            fy = xyz[1].y;
            fz = xyz[1].z + rz;
            CustomParticle.INSTANCE.spawnParticle(Tool.INSTANCE.getClientWorld(), type, fx, fy, fz, vx, vy, vz, opy);
            if (this.func_145832_p() % 2 == false) {
                fx = xyz[0].x + rX;
                fy = xyz[0].y;
                fz = xyz[0].z + rz;
            } else {
                fx = xyz[0].x + rx;
                fy = xyz[0].y;
                fz = xyz[0].z + rZ;
            }
            CustomParticle.INSTANCE.spawnParticle(Tool.INSTANCE.getClientWorld(), type, fx, fy, fz, vx, vy, vz, opy);
            --i;
        }
    }

    @Nullable
    public final MissileType getCellItemSwap(int id) {
        if (this.list == null) {
            /* removed Intrinsics.throwUninitializedPropertyAccessException */;
        }
        int cell = this.list[id];
        if (this.itemStack == null) {
            /* removed Intrinsics.throwUninitializedPropertyAccessException */;
        }
        ItemStack itemStack = this.itemStack[cell / 8][cell % 8];
        if (itemStack == null) {
            return MissileType.NONE;
        }
        ItemStack stack = itemStack;
        return MissileItem.Companion.getMSType(stack.func_77973_b());
    }

    @Override
    public void setCellItem(int Cell, @Nullable MissileType type) {
        if (this.itemStack == null) {
            /* removed Intrinsics.throwUninitializedPropertyAccessException */;
        }
        this.itemStack[Cell / 8][Cell % 8] = Tool.INSTANCE.getMSItemStack(type);
    }

    public void func_145843_s() {
        TickEventManager.INSTANCE.unRegisterCableTickUpdate(this);
        this.releaseTicket();
        super.func_145843_s();
    }

    @Override
    public void initEntity() {
        CallSite ticket;
        TickEventManager.INSTANCE.registerCableTickUpdate(this);
        TickEventManager.INSTANCE.setUpdate();
        if (!this.field_145850_b.field_72995_K && this.chunkTicket == null && (ticket = ForgeChunkManager.requestTicket(ModAegisSystem.Companion.getInstance(), this.field_145850_b, ForgeChunkManager.Type.NORMAL)) != null) {
            CallSite tag = ticket.getModData();
            tag.func_74768_a("xCoord", this.field_145851_c);
            tag.func_74768_a("yCoord", this.field_145848_d);
            tag.func_74768_a("zCoord", this.field_145849_e);
            this.chunkLoaderInit(ticket);
        }
    }

    private final void releaseTicket() {
        if (this.chunkTicket != null) {
            ForgeChunkManager.releaseTicket(this.chunkTicket);
        }
    }

    @Override
    public void chunkLoaderInit(@Nullable ForgeChunkManager.Ticket ticket) {
        if (!this.field_145850_b.field_72995_K && ticket != null) {
            if (this.chunkTicket == null) {
                this.chunkTicket = ticket;
            }
            if (this.modules == null) {
                /* removed Intrinsics.throwUninitializedPropertyAccessException */;
            }
            Iterable $this$forEach$iv = (Iterable)((Object)SequencesKt.toSet((Sequence)SequencesKt.map((Sequence)SequencesKt.map((Sequence)SequencesKt.map(SequencesKt.flatMap(SequencesKt.map(ArraysKt.asSequence((Object[])this.modules), chunkLoaderInit.1.INSTANCE), chunkLoaderInit.2.INSTANCE), (Function1)((Function1)new Function1<Integer, Vec3D>(this){
                final /* synthetic */ TileVLS this$0;

                @NotNull
                public final Vec3D invoke(int it) {
                    CallSite callSite = TileVLS.access$getIvlsData$p(this.this$0);
                    if (callSite == null) {
                        Intrinsics.throwNpe();
                    }
                    return ((Object)callSite).getCellPos(it);
                }
                {
                    this.this$0 = tileVLS;
                    super(1);
                }
            })), chunkLoaderInit.4.INSTANCE), chunkLoaderInit.5.INSTANCE)));
            boolean $i$f$forEach = false;
            CallSite callSite = $this$forEach$iv.iterator();
            while (((Object)callSite).hasNext() != false) {
                CallSite element$iv = ((Object)callSite).next();
                ChunkCoordIntPair it = (ChunkCoordIntPair)element$iv;
                boolean bl = false;
                ForgeChunkManager.forceChunk(ticket, it);
            }
            Logger.info("VLS ChunkLoader init!");
        }
    }

    @Override
    public void func_145845_h() {
        super.func_145845_h();
        if (this.changeTimer != 0) {
            int n = this.changeTimer;
            this.changeTimer = n + -1;
        }
        int countI = 0;
        CallSite pos2 = null;
        int smoke = 0;
        CellMissileStatus status = null;
        int m = this.cellOpenList.length;
        block6: for (int i = 0; i < m; ++i) {
            switch (TileVLS$WhenMappings.$EnumSwitchMapping$0[this.cellOpenList[i].ordinal()]) {
                case 1: {
                    int n = i;
                    int n2 = this.cellOpenTimeList[n];
                    this.cellOpenTimeList[n] = n2 + 1;
                    countI = n2;
                    if (countI >= 15) {
                        if (i > 31) {
                            int n3 = i;
                            this.cellAngleList[n3] = this.cellAngleList[n3] - (float)4.5;
                        } else {
                            int n4 = i;
                            this.cellAngleList[n4] = this.cellAngleList[n4] - (float)2.25;
                        }
                    }
                    if (!(this.cellAngleList[i] <= (float)-90)) continue block6;
                    this.cellOpenList[i] = CellOpen.Opened;
                    this.cellAngleList[i] = -90.0f;
                    break;
                }
                case 2: {
                    if (i > 31) {
                        int n = i;
                        this.cellAngleList[n] = this.cellAngleList[n] + (float)4.5;
                    } else {
                        int n = i;
                        this.cellAngleList[n] = this.cellAngleList[n] + (float)2.25;
                    }
                    if (!(this.cellAngleList[i] >= 0.0f)) continue block6;
                    this.cellOpenList[i] = CellOpen.Closed;
                    this.cellAngleList[i] = 0.0f;
                    this.cellOpenTimeList[i] = 0;
                    break;
                }
                case 3: {
                    int n = i;
                    int n2 = this.cellOpenTimeList[n];
                    this.cellOpenTimeList[n] = n2 + 1;
                    countI = n2;
                    if (i >= this.inventorySize) {
                        if (countI < 620) continue block6;
                        boolean ret = true;
                        int i2 = i >= this.inventorySize ? i - this.inventorySize : i;
                        int end = i2 * 8 + 8;
                        CallSite co = CellOpen.Close.getMemberID();
                        i2 *= 8;
                        while (i2 < end) {
                            if (this.cellOpenList[i2].getMemberID() > co) {
                                ret = false;
                            }
                            ++i2;
                        }
                        if (!ret) continue block6;
                        this.cellOpenList[i] = CellOpen.Close;
                        break;
                    }
                    status = this.cellMissileStatus[i];
                    if (countI >= 600) {
                        this.cellOpenList[i] = CellOpen.Close;
                        if (status == CellMissileStatus.Lunched) {
                            this.cellMissileStatus[i] = CellMissileStatus.STARE;
                            break;
                        }
                        if (status != CellMissileStatus.Lunch) continue block6;
                        Tool.INSTANCE.sendChatMessage("ASM: I Can't Connect Server! Please ReStart!");
                        break;
                    }
                    if (status.getMemberID() <= CellMissileStatus.Lunch.getMemberID() || status.getMemberID() >= CellMissileStatus.Explode.getMemberID() || !this.field_145850_b.field_72995_K) continue block6;
                    IVLSData iVLSData = this.ivlsData;
                    if (iVLSData == null) {
                        Intrinsics.throwNpe();
                    }
                    pos2 = iVLSData.getFlueGasPos(i);
                    if (countI >= 440) continue block6;
                    if (countI >= 140) {
                        smoke = 3 - (countI - 140) / 100;
                        this.lunchFireParticle(CPHS, (Vec3D[])pos2, smoke, 0.4, 0.2, 18.0);
                        this.lunchFireParticle(CPHS, (Vec3D[])pos2, smoke, 0.15, 0.1, 18.0);
                        this.lunchFireParticle(CPHS, (Vec3D[])pos2, smoke, 0.01, 0.05, 12.0);
                        break;
                    }
                    if (countI < 120) continue block6;
                    smoke = 3;
                    this.lunchFireParticle(CPHS, (Vec3D[])pos2, smoke, 0.5, 0.3, 18.0);
                    this.lunchFireParticle(CPHS, (Vec3D[])pos2, smoke, 0.1, 0.05, 15.0);
                    this.lunchFireParticle(CPHS, (Vec3D[])pos2, smoke, 0.01, 0.05, 12.0);
                    break;
                }
                case 4: {
                    if (!(this.cellAngleList[i] < 0.0f)) continue block6;
                    this.cellOpenList[i] = CellOpen.Close;
                    break;
                }
                default: {
                    throw new NoWhenBranchMatchedException();
                }
            }
        }
        if (this.modules == null) {
            /* removed Intrinsics.throwUninitializedPropertyAccessException */;
        }
        for (Module module : this.modules) {
            module.tick();
        }
        if (this.launcherTimer > 0) {
            int n = this.launcherTimer;
            this.launcherTimer = n + -1;
        }
    }

    public final void initModule() {
        if (this.modules == null) {
            /* removed Intrinsics.throwUninitializedPropertyAccessException */;
        }
        for (Module m : this.modules) {
            m.init();
        }
    }

    public final void initModuleCell(int cell) {
        if (this.modules == null) {
            /* removed Intrinsics.throwUninitializedPropertyAccessException */;
        }
        this.modules[cell / 8].init();
    }

    public final boolean canPutItemFromType(@NotNull Item item, int cell) {
        CallSite type;
        /* removed Intrinsics.checkParameterIsNotNull */;
        if (this.modules == null) {
            /* removed Intrinsics.throwUninitializedPropertyAccessException */;
        }
        return Intrinsics.areEqual((type = this.modules[cell / 8].getMsType()), MissileType.NONE) != false || Intrinsics.areEqual(type, MissileItem.Companion.getMSType(item)) != false;
    }

    @Override
    public boolean canLaunchTime() {
        return this.launcherTimer <= 0;
    }

    @Override
    public boolean canLaunch(@NotNull MissileType type) {
        /* removed Intrinsics.checkParameterIsNotNull */;
        if (this.launcherTimer > 0) {
            return false;
        }
        if (this.modules == null) {
            /* removed Intrinsics.throwUninitializedPropertyAccessException */;
        }
        for (Module module : this.modules) {
            if (module.canLaunch() == false || Intrinsics.areEqual(module.getMsType(), type) == false) continue;
            return true;
        }
        return false;
    }

    public final int getStackSize(@Nullable MissileType type) {
        if (this.getPower() == false) {
            return 0;
        }
        int ret = 0;
        if (this.modules == null) {
            /* removed Intrinsics.throwUninitializedPropertyAccessException */;
        }
        for (Module module : this.modules) {
            if (Intrinsics.areEqual(module.getMsType(), type) == false) continue;
            ret += module.getStackSize();
        }
        return ret;
    }

    public final void setLaunched(int cell) {
        if (this.modules == null) {
            /* removed Intrinsics.throwUninitializedPropertyAccessException */;
        }
        this.modules[cell / 8].setLaunched((cell % 8));
    }

    @NotNull
    public final ArrayList<Module> getCanLaunchModule(@Nullable LaunchableMissileType MT) {
        ArrayList<Module> ret = new ArrayList<Module>(4);
        if (this.modules == null) {
            /* removed Intrinsics.throwUninitializedPropertyAccessException */;
        }
        for (Module module : this.modules) {
            if (module.canLaunch() == false || Intrinsics.areEqual(module.getMsType(), MT) == false) continue;
            ret.add(module);
        }
        return ret;
    }

    private final void launchCellOpen(int inCellNum) {
        CallSite callSite;
        int cellNum = inCellNum;
        if (this.deList == null) {
            /* removed Intrinsics.throwUninitializedPropertyAccessException */;
        }
        if (this.cellOpenList[cellNum = this.deList[cellNum]] != CellOpen.Opened) {
            this.cellOpenList[cellNum] = CellOpen.Open;
            this.cellOpenTimeList[cellNum] = 0;
        }
        IVLSData iVLSData = this.ivlsData;
        if (iVLSData == null) {
            Intrinsics.throwNpe();
        }
        if ((callSite = iVLSData.getCellFlueGasNam(cellNum)) != -1) {
            reference var3_4 = callSite + this.inventorySize;
            if (this.cellOpenList[var3_4] != CellOpen.Opened) {
                this.cellOpenList[var3_4] = CellOpen.Open;
                this.cellOpenTimeList[var3_4] = -10;
            } else {
                this.cellOpenTimeList[var3_4] = -10;
            }
        }
    }

    @Override
    @Nullable
    public EntityMissile mqiLaunchSer-Ttx_98w(@NotNull TileUYK43_CD uyk43Cd, @NotNull MissileLaunchingItem launchingItem, int missileID, @NotNull Vec3D term, int cell, @Nullable LaunchableMissileType type) {
        /* removed Intrinsics.checkParameterIsNotNull */;
        /* removed Intrinsics.checkParameterIsNotNull */;
        /* removed Intrinsics.checkParameterIsNotNull */;
        IVLSData iVLSData = this.ivlsData;
        if (iVLSData == null) {
            Intrinsics.throwNpe();
        }
        CallSite pos = iVLSData.getCellPos(cell);
        double launchX = ((Vec3D)((Object)pos)).x;
        double launchY = ((Vec3D)((Object)pos)).y;
        double launchZ = ((Vec3D)((Object)pos)).z;
        EntityMissile k = null;
        LaunchableMissileType launchableMissileType = type;
        if (Intrinsics.areEqual(launchableMissileType, MissileType.SM2) != false) {
            k = new EntitySM2(uyk43Cd, this, cell, launchingItem, launchX, launchY, launchZ, term.x, term.y, term.z, missileID, TargetType.XYZ, (LaunchableMissileType)MissileType.SM2, null);
        } else if (Intrinsics.areEqual(launchableMissileType, MissileType.TcTM) != false) {
            k = new EntityTcTM(uyk43Cd, this, cell, launchingItem, launchX, launchY, launchZ, term.x, term.y, term.z, missileID, TargetType.XYZ, (LaunchableMissileType)MissileType.TcTM, null);
        } else {
            Logger.error(((Object)((Object)((Object)((Object)new StringBuilder().append("TileVLS mqiLaunchSer() ")).append(type)).append(" isn't set!")).toString()));
        }
        this.field_145850_b.func_72838_d(k);
        int moduleNum = cell / 8;
        int cellNum = cell % 8;
        if (this.itemStack == null) {
            /* removed Intrinsics.throwUninitializedPropertyAccessException */;
        }
        this.itemStack[moduleNum][cellNum] = Tool.INSTANCE.getMSItemStack(((Object)MissileType.Companion.getCanister(type)));
        if (this.modules == null) {
            /* removed Intrinsics.throwUninitializedPropertyAccessException */;
        }
        this.modules[moduleNum].setLaunched(cellNum);
        Logger.info(((Object)((Object)((Object)((Object)((Object)((Object)new StringBuilder().append("(ser)Launched Missile From: ")).append(Vec3.func_72443_a(launchX, launchY, launchZ))).append(' ')).append("to: ")).append(Vec3.func_72443_a(term.x, term.y, term.z))).toString()));
        return k;
    }

    @Override
    @Nullable
    public EntityMissile mqiLaunchSer-03igQTk(@NotNull TileUYK43_CD uyk43Cd, @NotNull MissileLaunchingItem launchingItem, int missileID, @NotNull ServerRadarEntityData target, int cell, @Nullable LaunchableMissileType type) {
        /* removed Intrinsics.checkParameterIsNotNull */;
        /* removed Intrinsics.checkParameterIsNotNull */;
        /* removed Intrinsics.checkParameterIsNotNull */;
        IVLSData iVLSData = this.ivlsData;
        if (iVLSData == null) {
            Intrinsics.throwNpe();
        }
        CallSite pos = iVLSData.getCellPos(cell);
        double launchX = ((Vec3D)((Object)pos)).x;
        double launchY = ((Vec3D)((Object)pos)).y;
        double launchZ = ((Vec3D)((Object)pos)).z;
        EntityMissile k = null;
        LaunchableMissileType launchableMissileType = type;
        if (Intrinsics.areEqual(launchableMissileType, MissileType.SM2) != false) {
            k = new EntitySM2(uyk43Cd, this, cell, launchingItem, launchX, launchY, launchZ, (double)target.getEntityX(), (double)target.getEntityY(), (double)target.getEntityZ(), missileID, TargetType.Entity, type, null);
        } else if (Intrinsics.areEqual(launchableMissileType, MissileType.TcTM) != false) {
            k = new EntityTcTM(uyk43Cd, this, cell, launchingItem, launchX, launchY, launchZ, (double)target.getEntityX(), (double)target.getEntityY(), (double)target.getEntityZ(), missileID, TargetType.Entity, type, null);
        } else {
            Logger.error(((Object)((Object)((Object)((Object)new StringBuilder().append("TileVLS mqiLaunchSer() ")).append(type)).append(" isn't set!")).toString()));
        }
        this.field_145850_b.func_72838_d(k);
        int moNum = cell / 8;
        int lCell = cell % 8;
        if (this.itemStack == null) {
            /* removed Intrinsics.throwUninitializedPropertyAccessException */;
        }
        this.itemStack[moNum][lCell] = Tool.INSTANCE.getMSItemStack(((Object)MissileType.Companion.getCanister(type)));
        if (this.modules == null) {
            /* removed Intrinsics.throwUninitializedPropertyAccessException */;
        }
        this.modules[moNum].setLaunched(lCell);
        Logger.info(((Object)((Object)((Object)((Object)((Object)new StringBuilder().append("(ser)Launched Missile From: ")).append(Vec3.func_72443_a(launchX, launchY, launchZ))).append("to target: Tr.")).append(target.getTrNo())).toString()));
        return k;
    }

    @Override
    public void launch() {
    }

    public final void launch(int MoNum, int cell, @NotNull LaunchableMissileType msType) {
        /* removed Intrinsics.checkParameterIsNotNull */;
        if (this.modules == null) {
            /* removed Intrinsics.throwUninitializedPropertyAccessException */;
        }
        this.modules[MoNum].moduleLaunch((cell % 8), msType.getLaunchCoolTimeModule());
        this.launchCellOpen(cell);
        this.launcherTimer = (int)msType.getLaunchCoolTimeVLS();
    }

    public void func_145839_a(@NotNull NBTTagCompound compound) {
        CallSite intArray2;
        CallSite intArray;
        CallSite byteArray;
        NBTTagList tagList;
        CallSite callSite;
        /* removed Intrinsics.checkParameterIsNotNull */;
        super.func_145839_a(compound);
        CallSite p = compound.func_74767_n("power");
        if (this.getPower() != p) {
            this.setPower(p);
            this.changeTimer = 0;
        }
        if (!((callSite = compound.func_74781_a("cellAngleList")) instanceof NBTTagList)) {
            callSite = null;
        }
        if ((tagList = (NBTTagList)callSite) != null) {
            Object m = tagList.func_74745_c();
            for (int i = 0; i < m; ++i) {
                float angle;
                CallSite compoundAngle = tagList.func_150305_b(i);
                CallSite a0 = compoundAngle.func_74762_e("a0");
                CallSite a1 = compoundAngle.func_74762_e("a1");
                this.cellAngleList[i] = angle = (float)a0 + (float)a1 / 100.0f;
            }
        }
        if ((byteArray = compound.func_74770_j("cellOpenList")) != null && ((CallSite)byteArray).length == this.cellOpenList.length) {
            this.cellOpenList = CellOpen.Companion.getTypeList((byte[])byteArray);
        }
        if ((intArray = compound.func_74759_k("cellOpenTimeList")) != null && ((CallSite)intArray).length == this.cellOpenList.length) {
            this.cellOpenTimeList = (int[])intArray;
        }
        if ((intArray2 = compound.func_74759_k("itemStacks")) != null && ((CallSite)intArray2).length == this.inventorySize) {
            int m = ((CallSite)intArray2).length;
            for (int i = 0; i < m; ++i) {
                this.setCellItem(i, ((Object)MissileType.Companion.getType(intArray2[i])));
            }
        }
        if ((byteArray = compound.func_74770_j("MissileState")) != null && ((CallSite)byteArray).length == this.cellMissileStatus.length) {
            this.cellMissileStatus = Tool.INSTANCE.getCMSTArrayFromByteArray((byte[])byteArray);
        }
        this.initModule();
    }

    /*
     * WARNING - void declaration
     */
    public void func_145841_b(@NotNull NBTTagCompound compound) {
        /* removed Intrinsics.checkParameterIsNotNull */;
        super.func_145841_b(compound);
        compound.func_74757_a("power", this.getPower());
        NBTTagList tagList = new NBTTagList();
        for (float cellAngle : this.cellAngleList) {
            NBTTagCompound cellAngleCompound = new NBTTagCompound();
            cellAngleCompound.func_74768_a("a0", ((int)Math.floor(cellAngle)));
            int a1 = (int)(cellAngle % 1.0f) * 100;
            cellAngleCompound.func_74768_a("a1", a1);
            tagList.func_74742_a(((NBTBase)cellAngleCompound));
        }
        compound.func_74782_a("cellAngleList", ((NBTBase)tagList));
        compound.func_74773_a("cellOpenList", (byte[])CellOpen.Companion.getByteArray((CellOpen[])this.cellOpenList));
        compound.func_74783_a("cellOpenTimeList", (int[])this.cellOpenTimeList);
        int[] intArray = new int[this.inventorySize];
        ItemStack is = null;
        int n = 0;
        int n2 = this.inventorySize;
        while (n < n2) {
            void i;
            if (this.itemStack == null) {
                /* removed Intrinsics.throwUninitializedPropertyAccessException */;
            }
            intArray[i] = (is = this.itemStack[i / 8][i % 8]) == null ? (int)MissileTypeKt.getMemberID(MissileType.NONE) : (int)MissileTypeKt.getMemberID(((Object)MissileItem.Companion.getMSType(is.func_77973_b())));
            ++i;
        }
        compound.func_74783_a("itemStacks", (int[])intArray);
        compound.func_74773_a("MissileState", (byte[])Tool.INSTANCE.getByteArrayFromCMSTArray((CellMissileStatus[])this.cellMissileStatus));
    }

    @NotNull
    public Packet func_145844_m() {
        NBTTagCompound nbtTagCompound = new NBTTagCompound();
        this.func_145841_b(nbtTagCompound);
        return (Packet)new S35PacketUpdateTileEntity(this.field_145851_c, this.field_145848_d, this.field_145849_e, 1, nbtTagCompound);
    }

    public void onDataPacket(@Nullable NetworkManager net, @Nullable S35PacketUpdateTileEntity pkt) {
        S35PacketUpdateTileEntity s35PacketUpdateTileEntity = pkt;
        if (s35PacketUpdateTileEntity == null) {
            Intrinsics.throwNpe();
        }
        CallSite callSite = s35PacketUpdateTileEntity.func_148857_g();
        /* removed Intrinsics.checkExpressionValueIsNotNull */;
        this.func_145839_a(callSite);
    }

    public int func_70302_i_() {
        return this.inventorySize;
    }

    @Nullable
    public ItemStack func_70301_a(int num) {
        if (this.itemStack == null) {
            /* removed Intrinsics.throwUninitializedPropertyAccessException */;
        }
        return this.itemStack[num / 8][num % 8];
    }

    @Nullable
    public ItemStack func_70298_a(int cell, int p_70298_2_) {
        int cw = cell / 8;
        int cp = cell % 8;
        if (this.itemStack == null) {
            /* removed Intrinsics.throwUninitializedPropertyAccessException */;
        }
        ItemStack itemStack = this.itemStack[cw][cp];
        if (itemStack == null) {
            return null;
        }
        ItemStack itemStack2 = itemStack;
        if (itemStack2.field_77994_a <= p_70298_2_) {
            if (this.itemStack == null) {
                /* removed Intrinsics.throwUninitializedPropertyAccessException */;
            }
            this.itemStack[cw][cp] = null;
            if (this.modules == null) {
                /* removed Intrinsics.throwUninitializedPropertyAccessException */;
            }
            this.modules[cw].init();
            this.update();
            return itemStack2;
        }
        CallSite splitItemStack = itemStack2.func_77979_a(p_70298_2_);
        if (itemStack2.field_77994_a == 0) {
            if (this.itemStack == null) {
                /* removed Intrinsics.throwUninitializedPropertyAccessException */;
            }
            this.itemStack[cw][cp] = null;
            if (this.modules == null) {
                /* removed Intrinsics.throwUninitializedPropertyAccessException */;
            }
            this.modules[cw].init();
        }
        this.update();
        return splitItemStack;
    }

    @Nullable
    public ItemStack func_70304_b(int cell) {
        int cw = cell / 8;
        int cp = cell % 8;
        if (this.itemStack == null) {
            /* removed Intrinsics.throwUninitializedPropertyAccessException */;
        }
        if (this.itemStack[cw][cp] != null) {
            if (this.itemStack == null) {
                /* removed Intrinsics.throwUninitializedPropertyAccessException */;
            }
            ItemStack itemstack = this.itemStack[cw][cp];
            if (this.itemStack == null) {
                /* removed Intrinsics.throwUninitializedPropertyAccessException */;
            }
            this.itemStack[cw][cp] = null;
            if (this.modules == null) {
                /* removed Intrinsics.throwUninitializedPropertyAccessException */;
            }
            this.modules[cw].init();
            return itemstack;
        }
        return null;
    }

    public void func_70299_a(int cell, @Nullable ItemStack p_70299_2_) {
        if (this.itemStack == null) {
            /* removed Intrinsics.throwUninitializedPropertyAccessException */;
        }
        this.itemStack[cell / 8][cell % 8] = p_70299_2_;
        if (p_70299_2_ != null && p_70299_2_.field_77994_a > this.func_70297_j_()) {
            p_70299_2_.field_77994_a = (int)this.func_70297_j_();
        }
        if (this.modules == null) {
            /* removed Intrinsics.throwUninitializedPropertyAccessException */;
        }
        this.modules[cell / 8].init();
        this.update();
    }

    @NotNull
    public String func_145825_b() {
        return this.customName;
    }

    public boolean func_145818_k_() {
        return true;
    }

    public int func_70297_j_() {
        return 1;
    }

    public boolean func_70300_a(@NotNull EntityPlayer p_70300_1_) {
        /* removed Intrinsics.checkParameterIsNotNull */;
        return this.field_145850_b.func_147438_o(this.field_145851_c, this.field_145848_d, this.field_145849_e) == this && p_70300_1_.func_70092_e(((double)this.field_145851_c + 0.5), ((double)this.field_145848_d + 0.5), ((double)this.field_145849_e + 0.5)) <= 64.0;
    }

    public void func_70295_k_() {
    }

    public void func_70305_f() {
    }

    public boolean func_94041_b(int id, @NotNull ItemStack is) {
        /* removed Intrinsics.checkParameterIsNotNull */;
        return id < this.inventorySize ? is.func_77973_b() instanceof MissileItem : true;
    }

    public boolean func_102008_b(int id, @NotNull ItemStack is, int side) {
        /* removed Intrinsics.checkParameterIsNotNull */;
        return id < this.inventorySize ? is.func_77973_b() instanceof MissileCanisterItem : true;
    }

    @Nullable
    public int[] func_94128_d(int p_94128_1_) {
        return this.accessibleSlotsFromSide;
    }

    public boolean func_102007_a(int p_102007_1_, @NotNull ItemStack p_102007_2_, int p_102007_3_) {
        /* removed Intrinsics.checkParameterIsNotNull */;
        return (boolean)this.func_94041_b(p_102007_1_, p_102007_2_);
    }

    @Override
    public boolean getPower() {
        return this.power;
    }

    @Override
    public void setPower(boolean power) {
        block2: {
            if (this.changeTimer != 0) {
                return;
            }
            if (this.getPower() == power) {
                return;
            }
            this.power = power;
            this.changeTimer = 600;
            CallSite callSite = this.getTileCD();
            if (callSite == null) break block2;
            ((Object)callSite).handleOnOffVLS();
        }
    }

    @Override
    @NotNull
    public PowerCategory getPowerCategory() {
        return PowerCategory.WeaponMissile;
    }

    @Override
    public boolean canChangePower() {
        return this.changeTimer == 0;
    }

    public final int remainingTime() {
        return this.changeTimer;
    }

    /*
     * WARNING - void declaration
     */
    public TileVLS() {
        void slavePortGetter$iv;
        void signalKind$iv;
        void $this$MasterPort$iv;
        TileVLS tileVLS = this;
        SignalKind signalKind = SignalKind.White;
        Function1 function1 = (Function1)TileVLS$uykPort$1.INSTANCE /* FIXME: 匿名类名被混淆成数字，需人工确认实际类型 */;
        TileVLS tileVLS2 = this;
        boolean $i$f$MasterPort = false;
        MasterPort<void, TileUYK44MissileVLS> masterPort = new MasterPort<void, TileUYK44MissileVLS>($this$MasterPort$iv, TileUYK44MissileVLS.class, (SignalKind)signalKind$iv, (Function1<TileUYK44MissileVLS, SlavePort<void, TileUYK44MissileVLS>>)slavePortGetter$iv);
        tileVLS2.uykPort = masterPort;
    }

    static {
        Companion = new Companion(null);
        CPHS = ParticleType.CPHS;
        random = new Random();
    }

    @Override
    public void doSomethingPhase() {
        DefaultImpls.doSomethingPhase(this);
    }

    @Override
    @NotNull
    public String getPowerName() {
        return DefaultImpls.getPowerName(this);
    }

    public static final /* synthetic */ IVLSData access$getIvlsData$p(TileVLS $this) {
        return $this.ivlsData;
    }

    public static final /* synthetic */ void access$setIvlsData$p(TileVLS $this, IVLSData iVLSData) {
        $this.ivlsData = iVLSData;
    }

    public static final /* synthetic */ Random access$getRandom$cp() {
        return random;
    }

    @Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0018\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0004H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000f"}, d2={"Lcom/gitlab/minecraft_defense_force/asm/weapon/vls/TileVLS$Companion;", "", "()V", "AngleSPD", "", "AngleSPD2", "CPHS", "Lcom/gitlab/minecraft_defense_force/asm/particle/ParticleType;", "OnLong", "", "random", "Ljava/util/Random;", "getRandomDouble", "inMax", "inMin", "ASM-[1.7.10]"})
    public static final class Companion {
        private final double getRandomDouble(double inMax, double inMin) {
            double max = inMax;
            double min = inMin;
            if (max < min) {
                double kari = min;
                min = max;
                max = kari;
            }
            return (double)(((Object)TileVLS.access$getRandom$cp()).nextDouble() * (max -= min) + min);
        }

        private Companion() {
        }

        public static final /* synthetic */ double access$getRandomDouble(Companion $this, double inMax, double inMin) {
            return $this.getRandomDouble(inMax, inMin);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}
