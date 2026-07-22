// ===== 本文件由CFR反编译（Vineflower Kotlin插件对此类崩溃）=====
// 语法为Java而非Kotlin，逻辑完整。精读时注意与其余.kt文件的语法差异。

/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.common.network.simpleimpl.IMessage
 *  cpw.mods.fml.relauncher.Side
 *  cpw.mods.fml.relauncher.SideOnly
 *  kotlin.Deprecated
 *  kotlin.DeprecationLevel
 *  kotlin.Metadata
 *  kotlin.NoWhenBranchMatchedException
 *  kotlin.Pair
 *  kotlin.TuplesKt
 *  kotlin.TypeCastException
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.SetsKt
 *  kotlin.io.CloseableKt
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function3
 *  kotlin.jvm.functions.Function4
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.DoubleCompanionObject
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Ref$DoubleRef
 *  kotlin.jvm.internal.Ref$IntRef
 *  kotlin.jvm.internal.Ref$ObjectRef
 *  kotlin.jvm.internal.Reflection
 *  kotlin.jvm.internal.StringCompanionObject
 *  kotlin.jvm.internal.TypeIntrinsics
 *  kotlin.reflect.KDeclarationContainer
 *  kotlin.sequences.Sequence
 *  kotlin.sequences.SequencesKt
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.network.NetworkManager
 *  net.minecraft.network.Packet
 *  net.minecraft.network.play.server.S35PacketUpdateTileEntity
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.util.MathHelper
 *  net.minecraft.world.ChunkCoordIntPair
 *  net.minecraft.world.World
 *  net.minecraftforge.common.ForgeChunkManager
 *  net.minecraftforge.common.ForgeChunkManager$Ticket
 *  net.minecraftforge.common.ForgeChunkManager$Type
 *  org.apache.logging.log4j.Logger
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.gitlab.minecraft_defense_force.asm.machineI.uyk43;

import com.gitlab.minecraft_defense_force.asm.ASMDebug;
import com.gitlab.minecraft_defense_force.asm.Logger;
import com.gitlab.minecraft_defense_force.asm.ModAegisSystem;
import com.gitlab.minecraft_defense_force.asm.TickEventManager;
import com.gitlab.minecraft_defense_force.asm.acts.ActsNetworkData;
import com.gitlab.minecraft_defense_force.asm.acts.ActsUYK43_SPY1D;
import com.gitlab.minecraft_defense_force.asm.cable.CableConnectableInfo;
import com.gitlab.minecraft_defense_force.asm.cable.ConnectionKt;
import com.gitlab.minecraft_defense_force.asm.cable.ICableUpdateTile;
import com.gitlab.minecraft_defense_force.asm.cable.InfinitySlavePorts;
import com.gitlab.minecraft_defense_force.asm.cable.MasterPort;
import com.gitlab.minecraft_defense_force.asm.cable.OnChangeConnection;
import com.gitlab.minecraft_defense_force.asm.cable.PortsContainer;
import com.gitlab.minecraft_defense_force.asm.cable.SignalKind;
import com.gitlab.minecraft_defense_force.asm.cable.SlavePort;
import com.gitlab.minecraft_defense_force.asm.datalink.BmdExtraRadarInfo;
import com.gitlab.minecraft_defense_force.asm.datalink.ILink11Member;
import com.gitlab.minecraft_defense_force.asm.datalink.Link11;
import com.gitlab.minecraft_defense_force.asm.datalink.Link11Channel;
import com.gitlab.minecraft_defense_force.asm.datalink.RadarSystemInfo;
import com.gitlab.minecraft_defense_force.asm.enums.ActsMode;
import com.gitlab.minecraft_defense_force.asm.enums.GunLaunchItemPhase;
import com.gitlab.minecraft_defense_force.asm.enums.LaunchableMissileType;
import com.gitlab.minecraft_defense_force.asm.enums.LaunchingItemWeapon;
import com.gitlab.minecraft_defense_force.asm.enums.LaunchingItemWeaponMissile;
import com.gitlab.minecraft_defense_force.asm.enums.LaunchingItemWeaponType;
import com.gitlab.minecraft_defense_force.asm.enums.MissileLaunchItemPhase;
import com.gitlab.minecraft_defense_force.asm.enums.MissileLaunchSyncAuto;
import com.gitlab.minecraft_defense_force.asm.enums.MissileType;
import com.gitlab.minecraft_defense_force.asm.enums.MissileTypeKt;
import com.gitlab.minecraft_defense_force.asm.enums.TargetType;
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.CDResult;
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.GunLIController;
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.LIContainer;
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.OperatingMode;
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.PosSpeed;
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.TargetPosCreator;
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.TileUYK43;
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.TileUYK43_ACTS;
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.TileUYK43_ADS;
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.TileUYK43_BMD;
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.TileUYK43_CD;
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.TileUYK43_CD$WhenMappings;
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.TileUYK43_CD$actsPort$1;
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.TileUYK43_CD$adsPort$1;
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.TileUYK43_CD$bmdPort$1;
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.TileUYK43_CD$liContainer$1;
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.TileUYK43_CD$linkPort$1;
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.TileUYK43_CD$spyPort$1;
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.TileUYK43_CD$updateEntity$;
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.TileUYK43_CD$updateMissileTargetPoint$;
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.TileUYK43_LINK;
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.TileUYK43_SPY1D;
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.TileUYK43_WCS;
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.UYK43Type;
import com.gitlab.minecraft_defense_force.asm.machineI.uyk44.TileUYK44MissileFCS;
import com.gitlab.minecraft_defense_force.asm.machineI.uyk44.TileUYK44SatelliteTR;
import com.gitlab.minecraft_defense_force.asm.machineI.uyk44.TileUYK44SurfaceRadar;
import com.gitlab.minecraft_defense_force.asm.machineO.nora1.TileNORA;
import com.gitlab.minecraft_defense_force.asm.machineO.spg62.TileSPG62;
import com.gitlab.minecraft_defense_force.asm.machineO.usc42.TileUSC42;
import com.gitlab.minecraft_defense_force.asm.missile.MissileQueItem;
import com.gitlab.minecraft_defense_force.asm.missile.MissileTarget;
import com.gitlab.minecraft_defense_force.asm.missile.MissileTargetEntity;
import com.gitlab.minecraft_defense_force.asm.missile.MissileTargetEntityServer;
import com.gitlab.minecraft_defense_force.asm.missile.MissileTargetPosition;
import com.gitlab.minecraft_defense_force.asm.missile.entity.EntityMissile;
import com.gitlab.minecraft_defense_force.asm.missile.entity.EntityMissileBase;
import com.gitlab.minecraft_defense_force.asm.network.KotlinUtilKt;
import com.gitlab.minecraft_defense_force.asm.network.PacketHandlerASM;
import com.gitlab.minecraft_defense_force.asm.network.li.AddRequestTargetMessage;
import com.gitlab.minecraft_defense_force.asm.network.li.LaunchingItemDataNewMessage;
import com.gitlab.minecraft_defense_force.asm.network.li.LaunchingItemUpdateToCliMessage;
import com.gitlab.minecraft_defense_force.asm.network.link11.RequestLink11Setting;
import com.gitlab.minecraft_defense_force.asm.network.link11.SetLink11SettingMessage;
import com.gitlab.minecraft_defense_force.asm.network.link11.ShowToastLink11ChannelNothing;
import com.gitlab.minecraft_defense_force.asm.network.link11.ShowToastLink11ChannelTooFar;
import com.gitlab.minecraft_defense_force.asm.network.missile.LaunchingMessage;
import com.gitlab.minecraft_defense_force.asm.network.missile.MissileLaunchedMessage;
import com.gitlab.minecraft_defense_force.asm.network.missile.RegDelMissileMessage;
import com.gitlab.minecraft_defense_force.asm.network.tileSync.RadarEnabledMessage;
import com.gitlab.minecraft_defense_force.asm.network.tileSync.RequestRadarEnabledMessage;
import com.gitlab.minecraft_defense_force.asm.observer.Observable;
import com.gitlab.minecraft_defense_force.asm.observer.Observer;
import com.gitlab.minecraft_defense_force.asm.radar.EntityRadar;
import com.gitlab.minecraft_defense_force.asm.radar.IRadarAntenna;
import com.gitlab.minecraft_defense_force.asm.radar.TileSPY1D;
import com.gitlab.minecraft_defense_force.asm.radar.TileSurfaceRadarBase;
import com.gitlab.minecraft_defense_force.asm.radarEntity.Ally;
import com.gitlab.minecraft_defense_force.asm.radarEntity.IRadarEntityData;
import com.gitlab.minecraft_defense_force.asm.radarEntity.RadarEntityStatus;
import com.gitlab.minecraft_defense_force.asm.radarEntity.client.ClientRadarEntityData;
import com.gitlab.minecraft_defense_force.asm.radarEntity.server.ComplexServerRadarEntityData;
import com.gitlab.minecraft_defense_force.asm.radarEntity.server.ServerEntityRadarAccess;
import com.gitlab.minecraft_defense_force.asm.radarEntity.server.ServerRadarEntityData;
import com.gitlab.minecraft_defense_force.asm.radarEntity.server.SingleServerRadarEntityData;
import com.gitlab.minecraft_defense_force.asm.toolStruct.CMath;
import com.gitlab.minecraft_defense_force.asm.toolStruct.Coefficients;
import com.gitlab.minecraft_defense_force.asm.toolStruct.GunLIId;
import com.gitlab.minecraft_defense_force.asm.toolStruct.GunLaunchingItem;
import com.gitlab.minecraft_defense_force.asm.toolStruct.IASMNetworkData;
import com.gitlab.minecraft_defense_force.asm.toolStruct.IChunkLoadHandler;
import com.gitlab.minecraft_defense_force.asm.toolStruct.IEntityRadarAccess;
import com.gitlab.minecraft_defense_force.asm.toolStruct.IFriendIdentification;
import com.gitlab.minecraft_defense_force.asm.toolStruct.IPowerControlledByUser;
import com.gitlab.minecraft_defense_force.asm.toolStruct.KotlinUtil;
import com.gitlab.minecraft_defense_force.asm.toolStruct.Link11Mode;
import com.gitlab.minecraft_defense_force.asm.toolStruct.MissileId;
import com.gitlab.minecraft_defense_force.asm.toolStruct.MissileLaunchingItem;
import com.gitlab.minecraft_defense_force.asm.toolStruct.MissileLaunchingItemTcTM;
import com.gitlab.minecraft_defense_force.asm.toolStruct.MissileLaunchingItemViewOfGunLI;
import com.gitlab.minecraft_defense_force.asm.toolStruct.MissileUpdateItem;
import com.gitlab.minecraft_defense_force.asm.toolStruct.NanBlocker;
import com.gitlab.minecraft_defense_force.asm.toolStruct.NormalNetworkData;
import com.gitlab.minecraft_defense_force.asm.toolStruct.Tool;
import com.gitlab.minecraft_defense_force.asm.toolStruct.VlsModuleCell;
import com.gitlab.minecraft_defense_force.asm.toolStruct.YawPitchPair;
import com.gitlab.minecraft_defense_force.asm.vector.Vec3D;
import com.gitlab.minecraft_defense_force.asm.vector.Vec3I;
import com.gitlab.minecraft_defense_force.asm.weapon.TileNavalGun;
import com.gitlab.minecraft_defense_force.asm.weapon.WeaponType;
import com.gitlab.minecraft_defense_force.asm.weapon.mk141HMLauncher.TileHMLauncher;
import com.gitlab.minecraft_defense_force.asm.weapon.mk455inchGun.mod2.TileMk455inchGunMod2;
import com.gitlab.minecraft_defense_force.asm.weapon.mk455inchGun.mod4.TileMk455inchGunMod4;
import com.gitlab.minecraft_defense_force.asm.weapon.otoM127mm.TileOtoM127mm;
import com.gitlab.minecraft_defense_force.asm.weapon.vls.Module;
import com.gitlab.minecraft_defense_force.asm.weapon.vls.TileVLS;
import cpw.mods.fml.common.network.simpleimpl.IMessage;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import java.io.Closeable;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.UUID;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.DoubleCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.reflect.KDeclarationContainer;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.S35PacketUpdateTileEntity;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.MathHelper;
import net.minecraft.world.ChunkCoordIntPair;
import net.minecraft.world.World;
import net.minecraftforge.common.ForgeChunkManager;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000\u00e2\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\"\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010!\n\u0002\b\u0004\u0018\u0000 \u0089\u00032\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u0006:\u0004\u0089\u0003\u008a\u0003B\u0007\b\u0016\u00a2\u0006\u0002\u0010\u0007B\u000f\b\u0016\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ \u0010\u00f5\u0001\u001a\u0012\u0012\u0005\u0012\u00030\u00f7\u0001\u0012\u0006\u0012\u0004\u0018\u0001050\u00f6\u00012\u0007\u0010\u00f8\u0001\u001a\u00020\u007fJ\u0013\u0010\u00f5\u0001\u001a\u00030\u00f9\u00012\u0007\u0010\u00fa\u0001\u001a\u000205H\u0002J!\u0010\u00f5\u0001\u001a\u0012\u0012\u0005\u0012\u00030\u00f7\u0001\u0012\u0006\u0012\u0004\u0018\u0001050\u00f6\u00012\b\u0010\u00fb\u0001\u001a\u00030\u00a0\u0001J\u0017\u0010\u00f5\u0001\u001a\u00030\u00f9\u00012\r\u0010\u00fc\u0001\u001a\b\u0012\u0004\u0012\u0002050eJ\u0012\u0010\u00fd\u0001\u001a\u00020\u00172\u0007\u0010\u00fa\u0001\u001a\u000205H\u0002J\u001b\u0010\u00fe\u0001\u001a\u00030\u00f9\u00012\u0007\u0010\u00ff\u0001\u001a\u0002072\b\u0010\u0080\u0002\u001a\u00030\u0081\u0002J\u0012\u0010\u0082\u0002\u001a\u00020\u00172\u0007\u0010\u00fa\u0001\u001a\u000205H\u0002J,\u0010\u0083\u0002\u001a\u00030\u00f7\u00012\u0007\u0010\u00c2\u0001\u001a\u00020\u007f2\b\u0010\u0084\u0002\u001a\u00030\u00a0\u00012\u000f\u0010\u0085\u0002\u001a\n\u0018\u00010\u0086\u0002j\u0003`\u0087\u0002JH\u0010\u0083\u0002\u001a\u00030\u00f7\u00012\u0007\u0010\u00c2\u0001\u001a\u00020\u007f2\u0007\u0010\u0088\u0002\u001a\u00020\u00112\b\u0010\u0084\u0002\u001a\u00030\u00a0\u00012\b\u0010\u0089\u0002\u001a\u00030\u0081\u00022\u000f\u0010\u0085\u0002\u001a\n\u0018\u00010\u0086\u0002j\u0003`\u0087\u00022\u0007\u0010\u008a\u0002\u001a\u00020\u0011J^\u0010\u008b\u0002\u001a\u0013\u0012\u0005\u0012\u00030\u00f7\u0001\u0012\u0007\u0012\u0005\u0018\u00010\u00a0\u00010\u00f6\u00012\u0007\u0010\u00c2\u0001\u001a\u00020\u007f2\b\u0010\u008c\u0002\u001a\u00030\u00a0\u00012\u000f\u0010\u0085\u0002\u001a\n\u0018\u00010\u0086\u0002j\u0003`\u0087\u00022\t\b\u0002\u0010\u0088\u0002\u001a\u00020\u00112\n\b\u0002\u0010\u0089\u0002\u001a\u00030\u0081\u00022\t\b\u0002\u0010\u008a\u0002\u001a\u00020\u0011J\u0011\u0010\u008d\u0002\u001a\u00020\u00172\b\u0010\u008e\u0002\u001a\u00030\u008f\u0002J\n\u0010\u0090\u0002\u001a\u00030\u00f9\u0001H\u0002J\u0015\u0010\u0091\u0002\u001a\u00030\u00f9\u00012\t\u0010\u0092\u0002\u001a\u0004\u0018\u00010FH\u0016J\b\u0010\u0093\u0002\u001a\u00030\u00f9\u0001J\u0017\u0010\u0094\u0002\u001a\u00030\u00f9\u00012\r\u0010\u0095\u0002\u001a\b\u0012\u0004\u0012\u0002050eJ\n\u0010\u0096\u0002\u001a\u00030\u00f9\u0001H\u0016J\u0011\u0010\u0097\u0002\u001a\u00030\u00f9\u00012\u0007\u0010\u0098\u0002\u001a\u000207J\u001f\u0010\u0099\u0002\u001a\u00020\u00172\u0016\b\u0002\u0010\u009a\u0002\u001a\u000f\u0012\u0004\u0012\u000205\u0012\u0004\u0012\u00020\u00170\u009b\u0002J\u0007\u0010\u009c\u0002\u001a\u000205J\u0011\u0010\u009d\u0002\u001a\u00020\u00112\b\u0010\u0085\u0002\u001a\u00030\u009e\u0002J\u0011\u0010\u009f\u0002\u001a\u00020\u00112\b\u0010\u0085\u0002\u001a\u00030\u009e\u0002J\n\u0010\u00a0\u0002\u001a\u00030\u00a1\u0002H\u0016J\u0018\u0010\u00a2\u0002\u001a\t\u0012\u0005\u0012\u00030\u00d8\u00010e2\b\u0010\u008e\u0002\u001a\u00030\u009e\u0002J\u0012\u0010\u00a3\u0002\u001a\u00030\u00f9\u00012\b\u0010\u00a4\u0002\u001a\u00030\u00a5\u0002J\u001d\u0010\u00a6\u0002\u001a\u0005\u0018\u00010\u00a7\u00022\u000f\u0010\u008e\u0002\u001a\n\u0018\u00010\u0086\u0002j\u0003`\u0087\u0002H\u0002J\u0011\u0010\u00a8\u0002\u001a\u0002052\u0006\u0010\u001c\u001a\u00020\u0011H\u0007J)\u0010\u00a9\u0002\u001a\u0004\u0018\u0001052\u0007\u0010\u00aa\u0002\u001a\u00020#2\t\b\u0002\u0010\u00ab\u0002\u001a\u00020\u0017\u00f8\u0001\u0000\u00a2\u0006\u0006\b\u00ac\u0002\u0010\u00ad\u0002J\t\u0010\u00ae\u0002\u001a\u00020\u0011H\u0016J\t\u0010\u00af\u0002\u001a\u00020`H\u0016J\u0011\u0010\u00b0\u0002\u001a\u0002072\b\u0010\u00b1\u0002\u001a\u00030\u00a5\u0002J\u0012\u0010\u00b2\u0002\u001a\u0004\u0018\u0001072\u0007\u0010\u00b3\u0002\u001a\u00020pJ\n\u0010\u00b4\u0002\u001a\u00030\u00b5\u0002H\u0016J\u0013\u0010\u00b6\u0002\u001a\u00020\u00112\n\u0010\u00b7\u0002\u001a\u0005\u0018\u00010\u00b8\u0002J\u0011\u0010\u00b6\u0002\u001a\u00020\u00112\b\u0010\u0085\u0002\u001a\u00030\u008f\u0002J\b\u0010\u00b9\u0002\u001a\u00030\u00f9\u0001J\n\u0010\u00ba\u0002\u001a\u00030\u00f9\u0001H\u0016J\n\u0010\u00bb\u0002\u001a\u00030\u00f9\u0001H\u0016J\u0013\u0010\u00bc\u0002\u001a\u00020\u00172\b\u0010\u00bd\u0002\u001a\u00030\u00be\u0002H\u0016J\u0011\u0010\u00bf\u0002\u001a\u00020\u00172\b\u0010\u00c0\u0002\u001a\u00030\u00c1\u0002J\u0007\u0010\u00c2\u0002\u001a\u00020\u0017JE\u0010\u00c3\u0002\u001a\u00030\u00f9\u00012\b\u0010\u00c4\u0002\u001a\u00030\u0086\u00012\u0007\u0010\u00c5\u0002\u001a\u00020#2\u0007\u0010\u00c6\u0002\u001a\u00020\u007f2\u0007\u0010\u00c7\u0002\u001a\u00020\u00112\n\u0010\u008e\u0002\u001a\u0005\u0018\u00010\u0086\u0002\u00f8\u0001\u0000\u00a2\u0006\u0006\b\u00c8\u0002\u0010\u00c9\u0002JF\u0010\u00c3\u0002\u001a\u00030\u00f9\u00012\b\u0010\u00c4\u0002\u001a\u00030\u0086\u00012\u0007\u0010\u00c5\u0002\u001a\u00020#2\b\u0010\u00ca\u0002\u001a\u00030\u00a0\u00012\u0007\u0010\u00c7\u0002\u001a\u00020\u00112\n\u0010\u008e\u0002\u001a\u0005\u0018\u00010\u0086\u0002\u00f8\u0001\u0000\u00a2\u0006\u0006\b\u00cb\u0002\u0010\u00cc\u0002J\b\u0010\u00cd\u0002\u001a\u00030\u00f9\u0001J\u001b\u0010\u00ce\u0002\u001a\u00030\u00f9\u00012\u000f\u0010\u00cf\u0002\u001a\n\u0012\u0005\u0012\u00030\u00f3\u00010\u00d0\u0002H\u0002J \u0010\u00d1\u0002\u001a\u00030\u00f9\u00012\n\u0010\u00d2\u0002\u001a\u0005\u0018\u00010\u00d3\u00022\b\u0010\u00d4\u0002\u001a\u00030\u00d5\u0002H\u0016J\u001e\u0010\u00d6\u0002\u001a\u00030\u00f9\u00012\b\u0010\u00d7\u0002\u001a\u00030\u0095\u00012\b\u0010\u00d8\u0002\u001a\u00030\u0095\u0001H\u0002J\u0014\u0010\u00d9\u0002\u001a\u00030\u00f9\u00012\b\u0010\u00da\u0002\u001a\u00030\u00db\u0002H\u0016J\u001e\u0010\u00dc\u0002\u001a\u00030\u00f9\u00012\b\u0010\u00b1\u0002\u001a\u00030\u00a5\u00022\b\u0010\u00c2\u0001\u001a\u00030\u0083\u0001H\u0007J\u001c\u0010\u00dc\u0002\u001a\u00030\u00f9\u00012\b\u0010\u00b1\u0002\u001a\u00030\u00a5\u00022\b\u0010\u00fb\u0001\u001a\u00030\u00a0\u0001J\b\u0010\u00dd\u0002\u001a\u00030\u00f9\u0001J\u0012\u0010\u00de\u0002\u001a\u00030\u00f9\u00012\b\u0010\u00df\u0002\u001a\u00030\u008c\u0001J\u001c\u0010\u00e0\u0002\u001a\u00030\u00f9\u00012\u0007\u0010\u00e1\u0002\u001a\u0002052\t\b\u0002\u0010\u00ab\u0002\u001a\u00020\u0017J\u0014\u0010\u00e2\u0002\u001a\u00030\u00f9\u00012\b\u0010\u00df\u0002\u001a\u00030\u008c\u0001H\u0002J\u0012\u0010\u00e3\u0002\u001a\u00030\u00f9\u00012\b\u0010\u00e4\u0002\u001a\u00030\u00b3\u0001J\u001b\u0010\u00e5\u0002\u001a\u00030\u00f9\u00012\u000e\u0010\u00e6\u0002\u001a\t\u0012\u0004\u0012\u00020#0\u00e7\u0002\u00f8\u0001\u0000J\u001c\u0010\u00e8\u0002\u001a\u00030\u00f9\u00012\u0007\u0010\u00e9\u0002\u001a\u00020`2\u0007\u0010\u00ea\u0002\u001a\u00020\u0011H\u0016J0\u0010\u00eb\u0002\u001a\u00020\u00172\u0007\u0010\u00e9\u0002\u001a\u00020`2\u0007\u0010\u00ea\u0002\u001a\u00020\u00112\n\u0010\u00ec\u0002\u001a\u0005\u0018\u00010\u00b3\u00012\u0007\u0010\u00ed\u0002\u001a\u00020\u0017H\u0016J\u0017\u0010\u00ee\u0002\u001a\u00030\u00f9\u00012\r\u0010\u00ef\u0002\u001a\b\u0012\u0004\u0012\u0002050eJ\b\u0010\u00f0\u0002\u001a\u00030\u00f9\u0001J&\u0010\u00ca\u0001\u001a\u00030\u00f9\u00012\b\u0010\u00f1\u0002\u001a\u00030\u0081\u00022\b\u0010\u00f2\u0002\u001a\u00030\u0081\u00022\b\u0010\u00f3\u0002\u001a\u00030\u0081\u0002J\u0011\u0010\u00f4\u0002\u001a\u00030\u00f9\u00012\u0007\u0010\u00f5\u0002\u001a\u00020\u007fJ\u0012\u0010\u00f6\u0002\u001a\u00030\u00f9\u00012\b\u0010\u00e4\u0002\u001a\u00030\u00b3\u0001J8\u0010\u00f7\u0002\u001a\u00020\u00172#\u0010\u00f8\u0002\u001a\u001e\u0012\u0004\u0012\u00020p\u0012\u0004\u0012\u0002070oj\u000e\u0012\u0004\u0012\u00020p\u0012\u0004\u0012\u000207`q2\b\u0010\u00b1\u0002\u001a\u00030\u00a5\u0002H\u0002J\u0012\u0010\u00f9\u0002\u001a\u00030\u00f9\u00012\b\u0010\u00b1\u0002\u001a\u00030\u00a5\u0002J\u0012\u0010\u00fa\u0002\u001a\u00030\u00f9\u00012\b\u0010\u00b1\u0002\u001a\u00030\u00a5\u0002J\u0011\u0010\u00eb\u0001\u001a\u00030\u00f9\u00012\u0007\u0010\u00fa\u0001\u001a\u000205J\n\u0010\u00fb\u0002\u001a\u00030\u00f9\u0001H\u0016J*\u0010\u00fc\u0002\u001a\u0012\u0012\u0005\u0012\u00030\u00fd\u0002\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00f6\u00012\b\u0010\u00fe\u0002\u001a\u00030\u00d8\u00012\u0007\u0010\u00c2\u0001\u001a\u00020\u007fJ'\u0010\u00ff\u0002\u001a\u00030\u00f9\u00012\u000e\u0010\u00e6\u0002\u001a\t\u0012\u0004\u0012\u00020#0\u00e7\u00022\n\u0010\u0080\u0003\u001a\u0005\u0018\u00010\u0086\u0002\u00f8\u0001\u0000J\u001b\u0010\u0081\u0003\u001a\u00030\u00f9\u00012\u000e\u0010\u00e6\u0002\u001a\t\u0012\u0004\u0012\u00020#0\u00e7\u0002\u00f8\u0001\u0000J\u001b\u0010\u0082\u0003\u001a\u00030\u00f9\u00012\u000e\u0010\u00e6\u0002\u001a\t\u0012\u0004\u0012\u00020#0\u00e7\u0002\u00f8\u0001\u0000J\u0013\u0010\u0083\u0003\u001a\u00030\u00f9\u00012\u0007\u0010\u00fa\u0001\u001a\u000205H\u0002J\u0017\u0010\u0083\u0003\u001a\u00030\u00f9\u00012\r\u0010\u00ef\u0002\u001a\b\u0012\u0004\u0012\u0002050eJ\u0012\u0010\u0084\u0003\u001a\u00030\u00f9\u00012\b\u0010\u0085\u0003\u001a\u00030\u00a5\u0002J&\u0010\u0084\u0003\u001a\u0005\u0018\u00010\u00fd\u00022\u0007\u0010\u00ff\u0001\u001a\u0002072\u0011\u0010\u0086\u0003\u001a\f\u0012\u0005\u0012\u00030\u00a5\u0002\u0018\u00010\u0087\u0003J\u0014\u0010\u0088\u0003\u001a\u00030\u00f9\u00012\b\u0010\u00da\u0002\u001a\u00030\u00db\u0002H\u0016R\u0011\u0010\u000b\u001a\u00020\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR$\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u00108\u0002X\u0083\u0004\u00a2\u0006\b\n\u0000\u0012\u0004\b\u0013\u0010\u0007R\u000e\u0010\u0014\u001a\u00020\u0011X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0011X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001e\u0010\u0016\u001a\u00020\u00178\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR&\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u00118F@FX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R+\u0010$\u001a\u00020#2\u0006\u0010\"\u001a\u00020#8F@FX\u0086\u000e\u00f8\u0001\u0000\u00a2\u0006\u0010\n\u0002\u0010'\u001a\u0004\b%\u0010\u001f\"\u0004\b&\u0010!R\u001a\u0010(\u001a\u00020)X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u001d\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u0002000/\u00a2\u0006\b\n\u0000\u001a\u0004\b1\u00102R\u0014\u00103\u001a\b\u0012\u0004\u0012\u00020504X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u00106\u001a\b\u0012\u0004\u0012\u00020704X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001d\u00108\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u0002090/\u00a2\u0006\b\n\u0000\u001a\u0004\b:\u00102R\u0011\u0010;\u001a\u00020<8F\u00a2\u0006\u0006\u001a\u0004\b=\u0010>R\u001a\u0010?\u001a\u00020\u0011X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b@\u0010\u001f\"\u0004\bA\u0010!R\u001d\u0010B\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020C0/\u00a2\u0006\b\n\u0000\u001a\u0004\bD\u00102R\u0010\u0010E\u001a\u0004\u0018\u00010FX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0011\u0010G\u001a\u00020\u00118F\u00a2\u0006\u0006\u001a\u0004\bH\u0010\u001fR\u0014\u0010I\u001a\b\u0012\u0004\u0012\u00020504X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010J\u001a\b\u0012\u0004\u0012\u00020704X\u0082\u0004\u00a2\u0006\u0002\n\u0000R$\u0010L\u001a\u00020K2\u0006\u0010\"\u001a\u00020K8V@VX\u0096\u000e\u00a2\u0006\f\u001a\u0004\bM\u0010N\"\u0004\bO\u0010PR\u0011\u0010Q\u001a\u00020R\u00a2\u0006\b\n\u0000\u001a\u0004\bS\u0010TR\u0014\u0010U\u001a\u00020VX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bW\u0010XR\u001a\u0010Y\u001a\u00020\u0017X\u0096\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\bY\u0010\u0019\"\u0004\bZ\u0010\u001bR\u0014\u0010[\u001a\u00020\u00178BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b[\u0010\u0019R\u001d\u0010\\\u001a\u000e\u0012\u0004\u0012\u000205\u0012\u0004\u0012\u00020#0]X\u0082\u0004\u00f8\u0001\u0000\u00a2\u0006\u0002\n\u0000R\u000e\u0010^\u001a\u00020\u0011X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010_\u001a\u00020`X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001d\u0010a\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020b0/\u00a2\u0006\b\n\u0000\u001a\u0004\bc\u00102R\u0017\u0010d\u001a\b\u0012\u0004\u0012\u00020f0e8F\u00a2\u0006\u0006\u001a\u0004\bg\u0010hR\u001d\u0010i\u001a\b\u0012\u0004\u0012\u0002050j8F\u00a2\u0006\f\u0012\u0004\bk\u0010\u0007\u001a\u0004\bl\u0010mR*\u0010n\u001a\u001e\u0012\u0004\u0012\u00020p\u0012\u0004\u0012\u0002070oj\u000e\u0012\u0004\u0012\u00020p\u0012\u0004\u0012\u000207`qX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010r\u001a\b\u0012\u0004\u0012\u00020s0e8F\u00a2\u0006\u0006\u001a\u0004\bt\u0010hR\u0017\u0010u\u001a\b\u0012\u0004\u0012\u00020v0e8F\u00a2\u0006\u0006\u001a\u0004\bw\u0010hR\u0019\u0010x\u001a\n\u0012\u0004\u0012\u00020y\u0018\u00010e8F\u00a2\u0006\u0006\u001a\u0004\bz\u0010hR\u001a\u0010{\u001a\b\u0012\u0004\u0012\u00020|0e8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b}\u0010hR\u001f\u0010~\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u007f0\u00108F\u00a2\u0006\b\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001R!\u0010\u0082\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u0011\u0012\u0005\u0012\u00030\u0083\u00010\u00108G\u00a2\u0006\b\u001a\u0006\b\u0084\u0001\u0010\u0081\u0001R\u001a\u0010\u0085\u0001\u001a\t\u0012\u0005\u0012\u00030\u0086\u00010e8F\u00a2\u0006\u0007\u001a\u0005\b\u0087\u0001\u0010hR\u0018\u0010\u0088\u0001\u001a\b\u0012\u0004\u0012\u00020#04X\u0082\u0004\u00f8\u0001\u0000\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0089\u0001\u001a\t\u0012\u0005\u0012\u00030\u008a\u00010eX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u008b\u0001\u001a\t\u0012\u0005\u0012\u00030\u008c\u000104X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u008d\u0001\u001a\t\u0012\u0005\u0012\u00030\u008c\u000104X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u008e\u0001\u001a\u00030\u008f\u00018BX\u0082\u0004\u00f8\u0001\u0000\u00a2\u0006\u0007\u001a\u0005\b\u0090\u0001\u0010\u001fR\u0019\u0010\u0091\u0001\u001a\u00020#8BX\u0082\u0004\u00f8\u0001\u0000\u00a2\u0006\u0007\u001a\u0005\b\u0092\u0001\u0010\u001fR\u0013\u0010\u0093\u0001\u001a\u00020\u00178F\u00a2\u0006\u0007\u001a\u0005\b\u0094\u0001\u0010\u0019R+\u0010\u0096\u0001\u001a\u00030\u0095\u00012\u0007\u0010\"\u001a\u00030\u0095\u0001@FX\u0086\u000e\u00a2\u0006\u0012\n\u0000\u001a\u0006\b\u0097\u0001\u0010\u0098\u0001\"\u0006\b\u0099\u0001\u0010\u009a\u0001R\u0018\u0010\u009b\u0001\u001a\u00030\u009c\u0001X\u0096\u0004\u00a2\u0006\n\n\u0000\u001a\u0006\b\u009d\u0001\u0010\u009e\u0001R\u0010\u0010\u009f\u0001\u001a\u00030\u00a0\u0001X\u0082.\u00a2\u0006\u0002\n\u0000R'\u0010\u00a1\u0001\u001a\u00020K2\u0006\u0010\"\u001a\u00020K8B@BX\u0082\u000e\u00a2\u0006\u000e\u001a\u0005\b\u00a2\u0001\u0010N\"\u0005\b\u00a3\u0001\u0010PR\u0013\u0010\u00a4\u0001\u001a\u00020\u00178F\u00a2\u0006\u0007\u001a\u0005\b\u00a5\u0001\u0010\u0019R\u001d\u0010\u00a6\u0001\u001a\u00020\u0017X\u0086\u000e\u00a2\u0006\u0010\n\u0000\u001a\u0005\b\u00a7\u0001\u0010\u0019\"\u0005\b\u00a8\u0001\u0010\u001bR\u0014\u0010\u00a9\u0001\u001a\u00020\t8F\u00a2\u0006\b\u001a\u0006\b\u00aa\u0001\u0010\u00ab\u0001R\u000f\u0010\u00ac\u0001\u001a\u00020\u0017X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\"\u0010\u00ad\u0001\u001a\u0010\u0012\u0005\u0012\u00030\u00af\u0001\u0012\u0004\u0012\u00020\u00000\u00ae\u0001\u00a2\u0006\n\n\u0000\u001a\u0006\b\u00b0\u0001\u0010\u00b1\u0001R\u0016\u0010\u00b2\u0001\u001a\t\u0012\u0005\u0012\u00030\u00b3\u000104X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0015\u0010\u00b4\u0001\u001a\u00030\u00b5\u00018F\u00a2\u0006\b\u001a\u0006\b\u00b6\u0001\u0010\u00b7\u0001R \u0010\u00b8\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u0000\u0012\u0005\u0012\u00030\u00b9\u00010/\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00ba\u0001\u00102R\u0013\u0010\u00bb\u0001\u001a\u00020\u00178F\u00a2\u0006\u0007\u001a\u0005\b\u00bc\u0001\u0010\u0019R\"\u0010\u00bd\u0001\u001a\u0010\u0012\u0005\u0012\u00030\u00bf\u0001\u0012\u0004\u0012\u00020\u00000\u00be\u0001\u00a2\u0006\n\n\u0000\u001a\u0006\b\u00c0\u0001\u0010\u00c1\u0001R&\u0010\u00c2\u0001\u001a\u0005\u0018\u00010\u0083\u00018\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0012\n\u0000\u001a\u0006\b\u00c3\u0001\u0010\u00c4\u0001\"\u0006\b\u00c5\u0001\u0010\u00c6\u0001R\"\u0010\u00c7\u0001\u001a\u0005\u0018\u00010\u00a0\u0001X\u0086\u000e\u00a2\u0006\u0012\n\u0000\u001a\u0006\b\u00c8\u0001\u0010\u00c9\u0001\"\u0006\b\u00ca\u0001\u0010\u00cb\u0001R\u0016\u0010\u00cc\u0001\u001a\u00020\u00178VX\u0096\u0004\u00a2\u0006\u0007\u001a\u0005\b\u00cd\u0001\u0010\u0019R\u0016\u0010\u00ce\u0001\u001a\u0004\u0018\u0001008F\u00a2\u0006\b\u001a\u0006\b\u00cf\u0001\u0010\u00d0\u0001R\u001a\u0010\u00d1\u0001\u001a\t\u0012\u0005\u0012\u00030\u00d2\u00010e8F\u00a2\u0006\u0007\u001a\u0005\b\u00d3\u0001\u0010hR\u001a\u0010\u00d4\u0001\u001a\t\u0012\u0005\u0012\u00030\u00d5\u00010e8F\u00a2\u0006\u0007\u001a\u0005\b\u00d6\u0001\u0010hR\u001a\u0010\u00d7\u0001\u001a\t\u0012\u0005\u0012\u00030\u00d8\u00010e8F\u00a2\u0006\u0007\u001a\u0005\b\u00d9\u0001\u0010hR\u0017\u0010\u00da\u0001\u001a\u0005\u0018\u00010\u00db\u00018F\u00a2\u0006\b\u001a\u0006\b\u00dc\u0001\u0010\u00dd\u0001R\u001a\u0010\u00de\u0001\u001a\t\u0012\u0005\u0012\u00030\u00df\u00010e8F\u00a2\u0006\u0007\u001a\u0005\b\u00e0\u0001\u0010hR\u0017\u0010\u00e1\u0001\u001a\u0005\u0018\u00010\u00e2\u00018F\u00a2\u0006\b\u001a\u0006\b\u00e3\u0001\u0010\u00e4\u0001R&\u0010\u00e5\u0001\u001a\t\u0012\u0004\u0012\u00020\u00110\u00e6\u0001X\u0086\u000e\u00a2\u0006\u0012\n\u0000\u001a\u0006\b\u00e7\u0001\u0010\u00e8\u0001\"\u0006\b\u00e9\u0001\u0010\u00ea\u0001R\u0015\u0010\u00eb\u0001\u001a\b\u0012\u0004\u0012\u00020504X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0015\u0010\u00ec\u0001\u001a\b\u0012\u0004\u0012\u00020704X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001d\u0010\u00ed\u0001\u001a\u00020\u0017X\u0086\u000e\u00a2\u0006\u0010\n\u0000\u001a\u0005\b\u00ee\u0001\u0010\u0019\"\u0005\b\u00ef\u0001\u0010\u001bR\u0013\u0010\u00f0\u0001\u001a\u00020\u00178F\u00a2\u0006\u0007\u001a\u0005\b\u00f1\u0001\u0010\u0019R\"\u0010\u00f2\u0001\u001a\u0010\u0012\u0005\u0012\u00030\u00f3\u0001\u0012\u0004\u0012\u00020\u00000\u00ae\u0001\u00a2\u0006\n\n\u0000\u001a\u0006\b\u00f4\u0001\u0010\u00b1\u0001\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006\u008b\u0003"}, d2={"Lcom/gitlab/minecraft_defense_force/asm/machineI/uyk43/TileUYK43_CD;", "Lcom/gitlab/minecraft_defense_force/asm/machineI/uyk43/TileUYK43;", "Lcom/gitlab/minecraft_defense_force/asm/toolStruct/IChunkLoadHandler;", "Lcom/gitlab/minecraft_defense_force/asm/toolStruct/IEntityRadarAccess;", "Lcom/gitlab/minecraft_defense_force/asm/toolStruct/IFriendIdentification;", "Lcom/gitlab/minecraft_defense_force/asm/cable/ICableUpdateTile;", "Lcom/gitlab/minecraft_defense_force/asm/datalink/ILink11Member;", "()V", "world", "Lnet/minecraft/world/World;", "(Lnet/minecraft/world/World;)V", "NormalNetworkData", "Lcom/gitlab/minecraft_defense_force/asm/toolStruct/NormalNetworkData;", "getNormalNetworkData", "()Lcom/gitlab/minecraft_defense_force/asm/toolStruct/NormalNetworkData;", "_listTargetEntity", "", "", "", "_listTargetEntity$annotations", "_nextGunLIId", "_nextMissileId", "_radarEnabledCli", "", "get_radarEnabledCli", "()Z", "set_radarEnabledCli", "(Z)V", "index", "activeLIIndex", "getActiveLIIndex", "()I", "setActiveLIIndex", "(I)V", "value", "Lcom/gitlab/minecraft_defense_force/asm/toolStruct/MissileId;", "activeLiMissileId", "getActiveLiMissileId", "setActiveLiMissileId-S630tdw", "I", "actsMode", "Lcom/gitlab/minecraft_defense_force/asm/enums/ActsMode;", "getActsMode", "()Lcom/gitlab/minecraft_defense_force/asm/enums/ActsMode;", "setActsMode", "(Lcom/gitlab/minecraft_defense_force/asm/enums/ActsMode;)V", "actsPort", "Lcom/gitlab/minecraft_defense_force/asm/cable/MasterPort;", "Lcom/gitlab/minecraft_defense_force/asm/machineI/uyk43/TileUYK43_ACTS;", "getActsPort", "()Lcom/gitlab/minecraft_defense_force/asm/cable/MasterPort;", "addLLI", "Ljava/util/ArrayList;", "Lcom/gitlab/minecraft_defense_force/asm/toolStruct/MissileLaunchingItem;", "addedList", "Lcom/gitlab/minecraft_defense_force/asm/toolStruct/MissileUpdateItem;", "adsPort", "Lcom/gitlab/minecraft_defense_force/asm/machineI/uyk43/TileUYK43_ADS;", "getAdsPort", "asmNetworkData", "Lcom/gitlab/minecraft_defense_force/asm/toolStruct/IASMNetworkData;", "getAsmNetworkData", "()Lcom/gitlab/minecraft_defense_force/asm/toolStruct/IASMNetworkData;", "autoAddTimer", "getAutoAddTimer", "setAutoAddTimer", "bmdPort", "Lcom/gitlab/minecraft_defense_force/asm/machineI/uyk43/TileUYK43_BMD;", "getBmdPort", "chunkTicket", "Lnet/minecraftforge/common/ForgeChunkManager$Ticket;", "connectedSPGSize", "getConnectedSPGSize", "delLLI", "downRequestList", "Lcom/gitlab/minecraft_defense_force/asm/radarEntity/server/ServerEntityRadarAccess;", "erAccess", "getErAccess", "()Lcom/gitlab/minecraft_defense_force/asm/radarEntity/server/ServerEntityRadarAccess;", "setErAccess", "(Lcom/gitlab/minecraft_defense_force/asm/radarEntity/server/ServerEntityRadarAccess;)V", "gunLI", "Lcom/gitlab/minecraft_defense_force/asm/machineI/uyk43/GunLIController;", "getGunLI", "()Lcom/gitlab/minecraft_defense_force/asm/machineI/uyk43/GunLIController;", "info", "Lcom/gitlab/minecraft_defense_force/asm/cable/CableConnectableInfo;", "getInfo", "()Lcom/gitlab/minecraft_defense_force/asm/cable/CableConnectableInfo;", "isJoindChannel", "setJoindChannel", "isRemote", "liContainer", "Lcom/gitlab/minecraft_defense_force/asm/machineI/uyk43/LIContainer;", "link11ChannelNum", "link11mode", "Lcom/gitlab/minecraft_defense_force/asm/toolStruct/Link11Mode;", "linkPort", "Lcom/gitlab/minecraft_defense_force/asm/machineI/uyk43/TileUYK43_LINK;", "getLinkPort", "listHML", "", "Lcom/gitlab/minecraft_defense_force/asm/weapon/mk141HMLauncher/TileHMLauncher;", "getListHML", "()Ljava/util/List;", "listLaunchingItem", "", "listLaunchingItem$annotations", "getListLaunchingItem", "()Ljava/util/Collection;", "listMissiles", "Ljava/util/HashMap;", "Ljava/util/UUID;", "Lkotlin/collections/HashMap;", "listPower", "Lcom/gitlab/minecraft_defense_force/asm/toolStruct/IPowerControlledByUser;", "getListPower", "listSPG", "Lcom/gitlab/minecraft_defense_force/asm/machineO/spg62/TileSPG62;", "getListSPG", "listSPY1D", "Lcom/gitlab/minecraft_defense_force/asm/radar/TileSPY1D;", "getListSPY1D", "listSurfaceRadar", "Lcom/gitlab/minecraft_defense_force/asm/radar/TileSurfaceRadarBase;", "getListSurfaceRadar", "listTargetEntity", "Lcom/gitlab/minecraft_defense_force/asm/radarEntity/server/ServerRadarEntityData;", "getListTargetEntity", "()Ljava/util/Map;", "listTargetEntityClient", "Lcom/gitlab/minecraft_defense_force/asm/radarEntity/client/ClientRadarEntityData;", "getListTargetEntityClient", "listVLS", "Lcom/gitlab/minecraft_defense_force/asm/weapon/vls/TileVLS;", "getListVLS", "listWaitLaunch", "missileFcsObservers", "Lcom/gitlab/minecraft_defense_force/asm/observer/Observer;", "missileLaunchMQI", "Lcom/gitlab/minecraft_defense_force/asm/missile/MissileQueItem;", "missileRemoveMQI", "nextGunLIId", "Lcom/gitlab/minecraft_defense_force/asm/toolStruct/GunLIId;", "getNextGunLIId", "nextMissileId", "getNextMissileId", "noraEnabled", "getNoraEnabled", "Lcom/gitlab/minecraft_defense_force/asm/machineI/uyk43/OperatingMode;", "operatingMode", "getOperatingMode", "()Lcom/gitlab/minecraft_defense_force/asm/machineI/uyk43/OperatingMode;", "setOperatingMode", "(Lcom/gitlab/minecraft_defense_force/asm/machineI/uyk43/OperatingMode;)V", "portContainer", "Lcom/gitlab/minecraft_defense_force/asm/cable/PortsContainer;", "getPortContainer", "()Lcom/gitlab/minecraft_defense_force/asm/cable/PortsContainer;", "posCoord", "Lcom/gitlab/minecraft_defense_force/asm/vector/Vec3D;", "radarAccess", "getRadarAccess", "setRadarAccess", "radarEnabled", "getRadarEnabled", "radarEnabledBuff", "getRadarEnabledBuff", "setRadarEnabledBuff", "radarWorld", "getRadarWorld", "()Lnet/minecraft/world/World;", "reSetSPGFlag", "satellitePort", "Lcom/gitlab/minecraft_defense_force/asm/cable/SlavePort;", "Lcom/gitlab/minecraft_defense_force/asm/machineI/uyk44/TileUYK44SatelliteTR;", "getSatellitePort", "()Lcom/gitlab/minecraft_defense_force/asm/cable/SlavePort;", "shareRequestedEPMP", "Lnet/minecraft/entity/player/EntityPlayerMP;", "spy1Dang", "Ljava/util/BitSet;", "getSpy1Dang", "()Ljava/util/BitSet;", "spyPort", "Lcom/gitlab/minecraft_defense_force/asm/machineI/uyk43/TileUYK43_SPY1D;", "getSpyPort", "surfaceRadarEnabled", "getSurfaceRadarEnabled", "surfaceRadarPorts", "Lcom/gitlab/minecraft_defense_force/asm/cable/InfinitySlavePorts;", "Lcom/gitlab/minecraft_defense_force/asm/machineI/uyk44/TileUYK44SurfaceRadar;", "getSurfaceRadarPorts", "()Lcom/gitlab/minecraft_defense_force/asm/cable/InfinitySlavePorts;", "target", "getTarget", "()Lcom/gitlab/minecraft_defense_force/asm/radarEntity/client/ClientRadarEntityData;", "setTarget", "(Lcom/gitlab/minecraft_defense_force/asm/radarEntity/client/ClientRadarEntityData;)V", "terminalPos", "getTerminalPos", "()Lcom/gitlab/minecraft_defense_force/asm/vector/Vec3D;", "setTerminalPos", "(Lcom/gitlab/minecraft_defense_force/asm/vector/Vec3D;)V", "thisRadarEnabled", "getThisRadarEnabled", "tileACTS", "getTileACTS", "()Lcom/gitlab/minecraft_defense_force/asm/machineI/uyk43/TileUYK43_ACTS;", "tileMk45mod2s", "Lcom/gitlab/minecraft_defense_force/asm/weapon/mk455inchGun/mod2/TileMk455inchGunMod2;", "getTileMk45mod2s", "tileMk45mod4s", "Lcom/gitlab/minecraft_defense_force/asm/weapon/mk455inchGun/mod4/TileMk455inchGunMod4;", "getTileMk45mod4s", "tileNavGuns", "Lcom/gitlab/minecraft_defense_force/asm/weapon/TileNavalGun;", "getTileNavGuns", "tileNora", "Lcom/gitlab/minecraft_defense_force/asm/machineO/nora1/TileNORA;", "getTileNora", "()Lcom/gitlab/minecraft_defense_force/asm/machineO/nora1/TileNORA;", "tileOtoM127mms", "Lcom/gitlab/minecraft_defense_force/asm/weapon/otoM127mm/TileOtoM127mm;", "getTileOtoM127mms", "tileUSC42", "Lcom/gitlab/minecraft_defense_force/asm/machineO/usc42/TileUSC42;", "getTileUSC42", "()Lcom/gitlab/minecraft_defense_force/asm/machineO/usc42/TileUSC42;", "tryAdded", "", "getTryAdded", "()Ljava/util/Set;", "setTryAdded", "(Ljava/util/Set;)V", "upLLI", "upRequestList", "updateLI", "getUpdateLI", "setUpdateLI", "usc42Enabled", "getUsc42Enabled", "wcsPort", "Lcom/gitlab/minecraft_defense_force/asm/machineI/uyk43/TileUYK43_WCS;", "getWcsPort", "addLaunchingItem", "Lkotlin/Pair;", "Lcom/gitlab/minecraft_defense_force/asm/machineI/uyk43/CDResult;", "targetEntity", "", "LI", "targetPos", "LLIList", "addRequestLaunch", "calcTimeToCollision", "MUI", "longTarget", "", "canHitTargetEntity", "canHitTargetEntityByMissileWhenLaunch", "pos", "msType", "Lcom/gitlab/minecraft_defense_force/asm/enums/LaunchableMissileType;", "Lcom/gitlab/minecraft_defense_force/asm/enums/NoneOrMissileType;", "age", "inSpd", "missileAgeOffset", "canHitTargetEntityByMissileWhenLaunchWithDistance", "launchPos", "canLaunch", "type", "Lcom/gitlab/minecraft_defense_force/asm/enums/MissileType;", "checkCableConnect", "chunkLoaderInit", "ticket", "cleanLaunchingItems", "deleteLaunchingItem", "deleteLaunchingItems", "doSomethingPhase", "downRequest", "mui", "fireOfCan", "fireIf", "Lkotlin/Function1;", "getActiveLaunchingItem", "getAssignableGunCount", "Lcom/gitlab/minecraft_defense_force/asm/weapon/WeaponType;", "getBulletCount", "getDescriptionPacket", "Lnet/minecraft/network/Packet;", "getGunsOf", "getLIMissile", "EM", "Lcom/gitlab/minecraft_defense_force/asm/missile/entity/EntityMissile;", "getLaunchVMC", "Lcom/gitlab/minecraft_defense_force/asm/toolStruct/VlsModuleCell;", "getLaunchingItemByIndex", "getLaunchingItemByMissileId", "missileId", "notFoundError", "getLaunchingItemByMissileId--F96kBE", "(IZ)Lcom/gitlab/minecraft_defense_force/asm/toolStruct/MissileLaunchingItem;", "getLink11ChannelNum", "getLink11mode", "getMUI", "missile", "getMUIOrNull", "uuid", "getRadarSysteminfo", "Lcom/gitlab/minecraft_defense_force/asm/datalink/RadarSystemInfo;", "getStackSize", "launchingItemWeaponType", "Lcom/gitlab/minecraft_defense_force/asm/enums/LaunchingItemWeaponType;", "handleOnOffVLS", "initEntity", "invalidate", "isFriend", "entity", "Lnet/minecraft/entity/Entity;", "isFriendMissile", "mopE", "Lcom/gitlab/minecraft_defense_force/asm/missile/entity/EntityMissileBase;", "isThereWeapon", "launchSer", "tileV", "missileID", "TargetEntity", "Cell", "launchSer-z0bKyrA", "(Lcom/gitlab/minecraft_defense_force/asm/weapon/vls/TileVLS;ILcom/gitlab/minecraft_defense_force/asm/radarEntity/server/ServerRadarEntityData;ILcom/gitlab/minecraft_defense_force/asm/enums/LaunchableMissileType;)V", "term", "launchSer-X-OsdEY", "(Lcom/gitlab/minecraft_defense_force/asm/weapon/vls/TileVLS;ILcom/gitlab/minecraft_defense_force/asm/vector/Vec3D;ILcom/gitlab/minecraft_defense_force/asm/enums/LaunchableMissileType;)V", "onChangeSpgPort", "onChangeWcsPort", "occ", "Lcom/gitlab/minecraft_defense_force/asm/cable/OnChangeConnection;", "onDataPacket", "net", "Lnet/minecraft/network/NetworkManager;", "pkt", "Lnet/minecraft/network/play/server/S35PacketUpdateTileEntity;", "onModeChange", "from", "to", "readFromNBT", "compound", "Lnet/minecraft/nbt/NBTTagCompound;", "registerMissileCli", "releaseTicket", "removeMQI", "q", "replaseLaunchingItem", "toLI", "requestLaunch", "requestShareLIData", "playerMP", "salvo", "missileIds", "", "setLink11SettingForcibly", "mode", "newNumber", "setLink11SettingWithChannelProcess", "player", "checkFree", "setListLunchingItem", "LLI", "setSPGTarget", "x", "y", "z", "tryAddTargetAuto", "radarEntity", "unRequestLIData", "unregisterMissile", "MUiL", "unregisterMissileCli", "unregisterMissileSer", "updateEntity", "updateGunTargetPoint", "Lcom/gitlab/minecraft_defense_force/asm/machineI/uyk43/PosSpeed;", "tileNavalGun", "updateLIToAssign", "missileType", "updateLIToCancel", "updateLIToDestroy", "updateLaunchingItem", "updateMissileTargetPoint", "missileEntity", "unregistlistMissiles", "", "writeToNBT", "Companion", "EntityDataMissileUpdateItemPair", "ASM-[1.7.10]"})
public final class TileUYK43_CD
extends TileUYK43
implements IChunkLoadHandler,
IEntityRadarAccess,
IFriendIdentification,
ICableUpdateTile,
ILink11Member {
    private final Map<Integer, Object> _listTargetEntity;
    private int link11ChannelNum;
    private Link11Mode link11mode;
    @NotNull
    private ActsMode actsMode;
    @NotNull
    private final NormalNetworkData NormalNetworkData;
    private ForgeChunkManager.Ticket chunkTicket;
    private final ArrayList<MissileUpdateItem> upRequestList;
    private final ArrayList<MissileUpdateItem> downRequestList;
    private final ArrayList<MissileUpdateItem> addedList;
    private final ArrayList<MissileQueItem> missileLaunchMQI;
    private final ArrayList<MissileQueItem> missileRemoveMQI;
    private final ArrayList<MissileId> listWaitLaunch;
    private final HashMap<UUID, MissileUpdateItem> listMissiles;
    private final ArrayList<MissileLaunchingItem> addLLI;
    private final ArrayList<MissileLaunchingItem> upLLI;
    private final ArrayList<MissileLaunchingItem> delLLI;
    private final ArrayList<EntityPlayerMP> shareRequestedEPMP;
    @Nullable
    private Vec3D terminalPos;
    @SideOnly(value=Side.CLIENT)
    @Nullable
    private ClientRadarEntityData target;
    private boolean updateLI;
    private boolean reSetSPGFlag;
    private Vec3D posCoord;
    private int _nextMissileId;
    private int _nextGunLIId;
    @SideOnly(value=Side.CLIENT)
    private boolean _radarEnabledCli;
    @NotNull
    private OperatingMode operatingMode;
    private final LIContainer<MissileLaunchingItem, MissileId> liContainer;
    @NotNull
    private final GunLIController gunLI;
    private int activeLIIndex;
    private int activeLiMissileId;
    @NotNull
    private final PortsContainer portContainer;
    @NotNull
    private final MasterPort<TileUYK43_CD, TileUYK43_BMD> bmdPort;
    @NotNull
    private final SlavePort<TileUYK43_WCS, TileUYK43_CD> wcsPort;
    @NotNull
    private final MasterPort<TileUYK43_CD, TileUYK43_ADS> adsPort;
    @NotNull
    private final MasterPort<TileUYK43_CD, TileUYK43_SPY1D> spyPort;
    @NotNull
    private final MasterPort<TileUYK43_CD, TileUYK43_LINK> linkPort;
    @NotNull
    private final MasterPort<TileUYK43_CD, TileUYK43_ACTS> actsPort;
    @NotNull
    private final SlavePort<TileUYK44SatelliteTR, TileUYK43_CD> satellitePort;
    @NotNull
    private final InfinitySlavePorts<TileUYK44SurfaceRadar, TileUYK43_CD> surfaceRadarPorts;
    private List<? extends Observer> missileFcsObservers;
    @NotNull
    private final CableConnectableInfo info;
    private int autoAddTimer;
    @NotNull
    private Set<Integer> tryAdded;
    private boolean radarEnabledBuff;
    private boolean isJoindChannel;
    private static final org.apache.logging.log4j.Logger logger;
    public static final int EXPLODE_TIME = 100;
    public static final Companion Companion;

    @Deprecated(message="use listTargetEntity or listTargetEntityClient", level=DeprecationLevel.ERROR)
    private static /* synthetic */ void _listTargetEntity$annotations() {
    }

    @NotNull
    public final Map<Integer, ServerRadarEntityData> getListTargetEntity() {
        boolean bl = !this.field_145850_b.field_72995_K;
        boolean bl2 = false;
        boolean bl3 = false;
        if (!bl) {
            boolean bl4 = false;
            String string = "listTargetEntity is for server side";
            throw (Throwable)new IllegalArgumentException((String)((Object)string.toString()));
        }
        Map<Integer, Object> map = this._listTargetEntity;
        if (map == null) {
            throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.Int, com.gitlab.minecraft_defense_force.asm.radarEntity.server.ServerRadarEntityData>");
        }
        return TypeIntrinsics.asMutableMap(map);
    }

    @SideOnly(value=Side.CLIENT)
    @NotNull
    public final Map<Integer, ClientRadarEntityData> getListTargetEntityClient() {
        boolean bl = !this.field_145850_b.field_72995_K;
        boolean bl2 = false;
        boolean bl3 = false;
        if (!bl) {
            boolean bl4 = false;
            String string = "listTargetEntity is for server side";
            throw (Throwable)new IllegalArgumentException((String)((Object)string.toString()));
        }
        Map<Integer, Object> map = this._listTargetEntity;
        if (map == null) {
            throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.Int, com.gitlab.minecraft_defense_force.asm.radarEntity.client.ClientRadarEntityData>");
        }
        return TypeIntrinsics.asMutableMap(map);
    }

    @Override
    public int getLink11ChannelNum() {
        return this.link11ChannelNum;
    }

    @Override
    @NotNull
    public Link11Mode getLink11mode() {
        return this.link11mode;
    }

    @Override
    public boolean setLink11SettingWithChannelProcess(@NotNull Link11Mode mode, int newNumber, @Nullable EntityPlayerMP player, boolean checkFree) {
        /* removed Intrinsics.checkParameterIsNotNull */;
        boolean flag = false;
        Link11Mode field = this.link11mode;
        int nowNum = this.link11ChannelNum;
        if (field == Link11Mode.Open) {
            Link11.Companion.removeChannel(nowNum, this);
        } else if (field == Link11Mode.Join) {
            CallSite callSite = Link11.Companion.getChannel(nowNum);
            if (callSite != null) {
                ((Object)callSite).withdrawalChannel(this);
            }
        }
        switch (TileUYK43_CD$WhenMappings.$EnumSwitchMapping$0[mode.ordinal()]) {
            case 1: {
                if (this.getUsc42Enabled() == false && !checkFree) break;
                Link11.Companion.addChannel(newNumber, this);
                flag = true;
                break;
            }
            case 2: {
                CallSite channel = Link11.Companion.getChannel(newNumber);
                if (channel != null && (this.getUsc42Enabled() != false || checkFree)) {
                    if (((Object)((Object)channel).getMasterCD()).func_145835_a(this.field_145851_c, this.field_145848_d, this.field_145849_e) < 2.209E9) {
                        ((Object)channel).joinChannel(this);
                        TickEventManager.INSTANCE.setUpdate();
                        flag = true;
                        break;
                    }
                    if (player == null) break;
                    PacketHandlerASM.sendPacketEPM(new ShowToastLink11ChannelTooFar(), player);
                    break;
                }
                if (player == null) break;
                PacketHandlerASM.sendPacketEPM(new ShowToastLink11ChannelNothing(), player);
                break;
            }
            case 3: {
                this.link11ChannelNum = 0;
                flag = true;
                break;
            }
        }
        if (flag) {
            this.link11mode = mode;
            this.link11ChannelNum = newNumber;
        }
        return flag;
    }

    @Override
    public void setLink11SettingForcibly(@NotNull Link11Mode mode, int newNumber) {
        /* removed Intrinsics.checkParameterIsNotNull */;
        this.link11mode = mode;
        this.link11ChannelNum = newNumber;
    }

    @NotNull
    public final ActsMode getActsMode() {
        return this.actsMode;
    }

    public final void setActsMode(@NotNull ActsMode actsMode) {
        /* removed Intrinsics.checkParameterIsNotNull */;
        this.actsMode = actsMode;
    }

    @NotNull
    public final NormalNetworkData getNormalNetworkData() {
        return this.NormalNetworkData;
    }

    @NotNull
    public final IASMNetworkData getAsmNetworkData() {
        switch (TileUYK43_CD$WhenMappings.$EnumSwitchMapping$1[this.actsMode.ordinal()]) {
            case 1: {
                return this.NormalNetworkData;
            }
            case 2: {
                if (this.getTileACTS() != null) {
                    CallSite callSite = this.getTileACTS();
                    if (callSite == null) {
                        Intrinsics.throwNpe();
                    }
                    CallSite callSite2 = ((Object)callSite).getActsNetworkData();
                    if (callSite2 != null) {
                        CallSite callSite3 = callSite2;
                        boolean bl = false;
                        boolean bl2 = false;
                        CallSite it = callSite3;
                        boolean bl3 = false;
                        return (IASMNetworkData)((Object)it);
                    }
                }
                this.actsMode = ActsMode.Normal;
                return this.NormalNetworkData;
            }
        }
        throw new NoWhenBranchMatchedException();
    }

    public final boolean getSurfaceRadarEnabled() {
        return (boolean)((Object)this.getAsmNetworkData()).getSurfaceRadarEnabled();
    }

    public final boolean getNoraEnabled() {
        return (boolean)((Object)this.getAsmNetworkData()).getNoraEnabled();
    }

    public final boolean getUsc42Enabled() {
        return (boolean)((Object)this.getAsmNetworkData()).getUsc42Enabled();
    }

    private final List<TileSurfaceRadarBase> getListSurfaceRadar() {
        return ((Object)this.getAsmNetworkData()).getListSurfaceRadar();
    }

    @Nullable
    public final TileNORA getTileNora() {
        return ((Object)this.getAsmNetworkData()).getTileNora();
    }

    @Nullable
    public final List<TileSPY1D> getListSPY1D() {
        return ((Object)this.getAsmNetworkData()).getListSPY1D_ON();
    }

    @Nullable
    public final TileUSC42 getTileUSC42() {
        return ((Object)this.getAsmNetworkData()).getTileUSC42();
    }

    @Nullable
    public final TileUYK43_ACTS getTileACTS() {
        return (TileUYK43_ACTS)((Object)this.actsPort.getOtherPeer());
    }

    @NotNull
    public final BitSet getSpy1Dang() {
        return ((Object)this.getAsmNetworkData()).getSpy1DAng();
    }

    private final ServerEntityRadarAccess getRadarAccess() {
        return ((Object)this.getAsmNetworkData()).getRadarAccess();
    }

    private final void setRadarAccess(ServerEntityRadarAccess value) {
        ((Object)this.getAsmNetworkData()).setRadarAccess(value);
    }

    @NotNull
    public final World getRadarWorld() {
        switch (TileUYK43_CD$WhenMappings.$EnumSwitchMapping$2[this.actsMode.ordinal()]) {
            case 1: {
                World world = this.field_145850_b;
                /* removed Intrinsics.checkExpressionValueIsNotNull */;
                return world;
            }
            case 2: {
                CallSite callSite = this.getTileACTS();
                if ((callSite != null ? ((Object)callSite).getActiveActsWorld() : null) != null) {
                    CallSite callSite2 = this.getTileACTS();
                    if (callSite2 == null) {
                        Intrinsics.throwNpe();
                    }
                    CallSite callSite3 = ((Object)callSite2).getActiveActsWorld();
                    if (callSite3 == null) {
                        Intrinsics.throwNpe();
                    }
                    return (World)callSite3;
                }
                this.actsMode = ActsMode.Normal;
                World world = this.field_145850_b;
                /* removed Intrinsics.checkExpressionValueIsNotNull */;
                return world;
            }
        }
        throw new NoWhenBranchMatchedException();
    }

    private final boolean isRemote() {
        return this.field_145850_b.field_72995_K;
    }

    @NotNull
    public final List<TileVLS> getListVLS() {
        return ((Object)this.getAsmNetworkData()).getListVLS();
    }

    @NotNull
    public final List<TileHMLauncher> getListHML() {
        return ((Object)this.getAsmNetworkData()).getListHML();
    }

    @NotNull
    public final List<TileSPG62> getListSPG() {
        return ((Object)this.getAsmNetworkData()).getListSPG();
    }

    @NotNull
    public final List<TileNavalGun> getTileNavGuns() {
        return ((Object)this.getAsmNetworkData()).getTileNavGuns();
    }

    @NotNull
    public final List<TileOtoM127mm> getTileOtoM127mms() {
        return ((Object)this.getAsmNetworkData()).getTileOtoM127mms();
    }

    @NotNull
    public final List<TileMk455inchGunMod2> getTileMk45mod2s() {
        return ((Object)this.getAsmNetworkData()).getTileMk45mod2s();
    }

    @NotNull
    public final List<TileMk455inchGunMod4> getTileMk45mod4s() {
        return ((Object)this.getAsmNetworkData()).getTileMk45mod4s();
    }

    @Nullable
    public final Vec3D getTerminalPos() {
        return this.terminalPos;
    }

    public final void setTerminalPos(@Nullable Vec3D vec3D) {
        this.terminalPos = vec3D;
    }

    @Nullable
    public final ClientRadarEntityData getTarget() {
        return this.target;
    }

    public final void setTarget(@Nullable ClientRadarEntityData clientRadarEntityData) {
        this.target = clientRadarEntityData;
    }

    public final boolean getUpdateLI() {
        return this.updateLI;
    }

    public final void setUpdateLI(boolean bl) {
        this.updateLI = bl;
    }

    private final int getNextMissileId() {
        int n = this._nextMissileId;
        this._nextMissileId = n + 1;
        return (int)MissileId.constructor-impl(n);
    }

    private final int getNextGunLIId() {
        int n = this._nextGunLIId;
        this._nextGunLIId = n + 1;
        return (int)GunLIId.constructor-impl(n);
    }

    public final int getConnectedSPGSize() {
        return (int)((Object)this.getListSPG()).size();
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public boolean getThisRadarEnabled() {
        if (this.getSurfaceRadarEnabled() != false) return true;
        CallSite callSite = this.getListSPY1D();
        if (callSite == null) return false;
        Collection collection = (Collection)((Object)callSite);
        boolean bl = false;
        if (collection.isEmpty() != false) return false;
        return true;
    }

    public final boolean get_radarEnabledCli() {
        return this._radarEnabledCli;
    }

    public final void set_radarEnabledCli(boolean bl) {
        this._radarEnabledCli = bl;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final boolean getRadarEnabled() {
        Object object;
        if (this.isRemote()) {
            switch (TileUYK43_CD$WhenMappings.$EnumSwitchMapping$3[this.actsMode.ordinal()]) {
                case 1: {
                    object = this._radarEnabledCli;
                    return object;
                }
                case 2: {
                    CallSite callSite = this.getTileACTS();
                    if ((callSite != null ? ((Object)callSite).getActiveActsWorld() : null) != null) {
                        if (((Object)this.getAsmNetworkData()).getSurfaceRadarEnabled() != false) return 1;
                        CallSite callSite2 = this.getAsmNetworkData();
                        if (callSite2 == null) {
                            throw new TypeCastException("null cannot be cast to non-null type com.gitlab.minecraft_defense_force.asm.acts.ActsNetworkData");
                        }
                        CallSite callSite3 = ((ActsNetworkData)((Object)callSite2)).getActsUYK43SPY();
                        if ((callSite3 != null ? ((Object)callSite3).getPower() : (CallSite)false) == false) return 0;
                        return 1;
                    }
                    this.actsMode = ActsMode.Normal;
                    object = this._radarEnabledCli;
                    return object;
                }
                default: {
                    throw new NoWhenBranchMatchedException();
                }
            }
        }
        switch (TileUYK43_CD$WhenMappings.$EnumSwitchMapping$4[this.link11mode.ordinal()]) {
            case 1: {
                ILink11Member it;
                CallSite callSite = Link11.Companion.getChannel(this.link11ChannelNum);
                List list = (List)((Object)(callSite != null ? ((Object)callSite).getParticipated() : null));
                boolean bl = false;
                Object object2 = list;
                if (object2 == null) {
                    object2 = CollectionsKt.emptyList();
                }
                Iterable $this$any$iv = (Iterable)object2;
                boolean $i$f$any = false;
                if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty() != false) {
                    return 0;
                }
                CallSite callSite4 = $this$any$iv.iterator();
                do {
                    if (((Object)callSite4).hasNext() == false) return 0;
                    CallSite element$iv = ((Object)callSite4).next();
                    it = (ILink11Member)((Object)element$iv);
                    boolean bl2 = false;
                } while (it.getThisRadarEnabled() == false);
                return 1;
            }
            case 2: {
                CallSite callSite5 = Link11.Companion.getChannel(this.link11ChannelNum);
                callSite5 = callSite5;
                if (callSite == null) return false;
                CallSite callSite5 = ((Object)callSite5).getMasterCD();
                callSite5 = callSite5;
                if (callSite6 == null) return false;
                object = ((Object)callSite5).getRadarEnabled();
                return object;
            }
            case 3: {
                object = this.getThisRadarEnabled();
                return object;
            }
            case 4: {
                object = this.getThisRadarEnabled();
                return object;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    @NotNull
    public final OperatingMode getOperatingMode() {
        return this.operatingMode;
    }

    public final void setOperatingMode(@NotNull OperatingMode value) {
        /* removed Intrinsics.checkParameterIsNotNull */;
        if (this.operatingMode != value) {
            this.onModeChange(this.operatingMode, value);
            this.operatingMode = value;
        }
    }

    private final boolean unregisterMissile(HashMap<UUID, MissileUpdateItem> MUiL, EntityMissile missile) {
        CallSite callSite = ((Object)MUiL.values()).iterator();
        while (((Object)callSite).hasNext() != false) {
            MissileUpdateItem missileUpdateItem;
            MissileUpdateItem MUi = (MissileUpdateItem)((Object)((Object)callSite).next());
            if (MUi.getMissile() != missile) continue;
            MissileUpdateItem missileUpdateItem2 = (MissileUpdateItem)((Object)MUiL.remove(missile.func_110124_au()));
            if (missileUpdateItem2 != null) {
                MissileUpdateItem missileUpdateItem3 = missileUpdateItem2;
                boolean bl = false;
                boolean bl2 = false;
                MissileUpdateItem $this$apply = missileUpdateItem3;
                boolean bl3 = false;
                $this$apply.destroy();
                missileUpdateItem = missileUpdateItem3;
            } else {
                missileUpdateItem = null;
            }
            return missileUpdateItem != null;
        }
        return false;
    }

    @NotNull
    public final GunLIController getGunLI() {
        return this.gunLI;
    }

    public static /* synthetic */ void listLaunchingItem$annotations() {
    }

    @NotNull
    public final Collection<MissileLaunchingItem> getListLaunchingItem() {
        return this.liContainer.getListLaunchingItem();
    }

    @Nullable
    public final MissileLaunchingItem getLaunchingItemByMissileId--F96kBE(int missileId, boolean notFoundError) {
        return (MissileLaunchingItem)((Object)this.liContainer.getLaunchingItemByItemId(MissileId.box-impl(missileId), notFoundError));
    }

    public static /* synthetic */ MissileLaunchingItem getLaunchingItemByMissileId--F96kBE$default(TileUYK43_CD tileUYK43_CD, int n, boolean bl, int n2, Object object) {
        if ((n2 & 2) != 0) {
            bl = true;
        }
        return tileUYK43_CD.getLaunchingItemByMissileId--F96kBE(n, bl);
    }

    @Deprecated(message="this is only for guis")
    @NotNull
    public final MissileLaunchingItem getLaunchingItemByIndex(int index) {
        return (MissileLaunchingItem)((Object)this.liContainer.getLaunchingItemByIndex(index));
    }

    public final int getActiveLIIndex() {
        return this.activeLIIndex;
    }

    public final void setActiveLIIndex(int index) {
        int n = index;
        n = 0 <= n && ((Object)this.getListLaunchingItem()).size() > n ? 1 : 0;
        boolean bl = false;
        boolean bl2 = false;
        if (n == 0) {
            boolean bl3 = false;
            CallSite callSite = ((Object)((Object)((Object)new StringBuilder().append("Input ")).append(index)).append(" is Out of range!")).toString();
            throw (Throwable)new IllegalArgumentException((String)((Object)callSite.toString()));
        }
        this.activeLIIndex = index;
    }

    public final int getActiveLiMissileId() {
        Object object = MissileId.box-impl(this.activeLiMissileId);
        boolean bl = false;
        boolean bl2 = false;
        CallSite it = object.unbox-impl();
        boolean bl3 = false;
        Object object2 = !(it == -1) ? object : null;
        if (object2 == null) {
            object = "not initialized";
            bl = false;
            throw (Throwable)new IllegalStateException((String)((Object)object.toString()));
        }
        return (int)object2.unbox-impl();
    }

    public final void setActiveLiMissileId-S630tdw(int value) {
        boolean bl = value == -1 || this.liContainer.getLaunchingItemByItemId(MissileId.box-impl(value), false) != null;
        boolean bl2 = false;
        boolean bl3 = false;
        if (!bl) {
            boolean bl4 = false;
            CallSite callSite = ((Object)((Object)new StringBuilder().append(((Object)MissileId.toString-impl(value)))).append(" is not valid missile id")).toString();
            throw (Throwable)new IllegalArgumentException((String)((Object)callSite.toString()));
        }
        this.activeLiMissileId = value;
    }

    @NotNull
    public final MissileLaunchingItem getActiveLaunchingItem() {
        CallSite callSite = TileUYK43_CD.getLaunchingItemByMissileId--F96kBE$default(this, this.getActiveLiMissileId(), false, 2, null);
        boolean bl = false;
        boolean bl2 = false;
        if (callSite == null) {
            boolean bl3 = false;
            CallSite callSite2 = ((Object)((Object)new StringBuilder().append("Active Launching Item Id is not valid: ")).append(((Object)MissileId.toString-impl(this.getActiveLiMissileId())))).toString();
            throw (Throwable)new IllegalStateException((String)((Object)callSite2.toString()));
        }
        return callSite;
    }

    @Override
    @NotNull
    public PortsContainer getPortContainer() {
        return this.portContainer;
    }

    @NotNull
    public final MasterPort<TileUYK43_CD, TileUYK43_BMD> getBmdPort() {
        return this.bmdPort;
    }

    @NotNull
    public final SlavePort<TileUYK43_WCS, TileUYK43_CD> getWcsPort() {
        return this.wcsPort;
    }

    @NotNull
    public final MasterPort<TileUYK43_CD, TileUYK43_ADS> getAdsPort() {
        return this.adsPort;
    }

    @NotNull
    public final MasterPort<TileUYK43_CD, TileUYK43_SPY1D> getSpyPort() {
        return this.spyPort;
    }

    @NotNull
    public final MasterPort<TileUYK43_CD, TileUYK43_LINK> getLinkPort() {
        return this.linkPort;
    }

    @NotNull
    public final MasterPort<TileUYK43_CD, TileUYK43_ACTS> getActsPort() {
        return this.actsPort;
    }

    @NotNull
    public final SlavePort<TileUYK44SatelliteTR, TileUYK43_CD> getSatellitePort() {
        return this.satellitePort;
    }

    @NotNull
    public final InfinitySlavePorts<TileUYK44SurfaceRadar, TileUYK43_CD> getSurfaceRadarPorts() {
        return this.surfaceRadarPorts;
    }

    @Override
    public void doSomethingPhase() {
        this.checkCableConnect();
    }

    /*
     * WARNING - void declaration
     */
    private final void onChangeWcsPort(OnChangeConnection<TileUYK43_WCS> occ) {
        void isAdd;
        OnChangeConnection<TileUYK43_WCS> onChangeConnection = occ;
        CallSite callSite = onChangeConnection.component1();
        TileUYK43_WCS wcs = (TileUYK43_WCS)((Object)onChangeConnection.component2());
        if (isAdd != false) {
            this.missileFcsObservers = SequencesKt.toList((Sequence)SequencesKt.map(wcs.getMissileFCSPorts(), (Function1)((Function1)new Function1<SlavePort<TileUYK44MissileFCS, TileUYK43_WCS>, Observer>(this){
                final /* synthetic */ TileUYK43_CD this$0;

                /*
                 * WARNING - void declaration
                 */
                @NotNull
                public final Observer invoke(@NotNull SlavePort<TileUYK44MissileFCS, TileUYK43_WCS> port) {
                    void spgObserver;
                    /* removed Intrinsics.checkParameterIsNotNull */;
                    Ref.ObjectRef objectRef = new Ref.ObjectRef();
                    objectRef.element = null;
                    return port.onChangeConnectionWithCall((Function1)((Function1)new Function1<OnChangeConnection<TileUYK44MissileFCS>, Unit>(this, (Ref.ObjectRef)spgObserver){
                        final /* synthetic */ onChangeWcsPort.1 this$0;
                        final /* synthetic */ Ref.ObjectRef $spgObserver;

                        /*
                         * WARNING - void declaration
                         */
                        public final void invoke(@NotNull OnChangeConnection<TileUYK44MissileFCS> $dstr$isAdd$fcs) {
                            block2: {
                                TileUYK44MissileFCS fcs;
                                block1: {
                                    void isAdd;
                                    /* removed Intrinsics.checkParameterIsNotNull */;
                                    CallSite callSite = $dstr$isAdd$fcs.component1();
                                    fcs = (TileUYK44MissileFCS)((Object)$dstr$isAdd$fcs.component2());
                                    if (isAdd == false) break block1;
                                    this.$spgObserver.element = ((Object)fcs.getSpgPort()).onChangeConnectionWithCall((Function1)((Function1)new Function1<OnChangeConnection<TileSPG62>, Unit>(this){
                                        final /* synthetic */ onChangeWcsPort.1 this$0;

                                        public final void invoke(@NotNull OnChangeConnection<TileSPG62> it) {
                                            /* removed Intrinsics.checkParameterIsNotNull */;
                                            this.this$0.this$0.this$0.onChangeSpgPort();
                                        }
                                        {
                                            this.this$0 = var1_1;
                                            super(1);
                                        }
                                    }));
                                    break block2;
                                }
                                TileSPG62 tileSPG62 = (TileSPG62)((Object)((Object)fcs.getSpgPort()).getOtherPeer());
                                if (tileSPG62 != null) {
                                    TileSPG62 tileSPG622 = tileSPG62;
                                    boolean bl = false;
                                    boolean bl2 = false;
                                    TileSPG62 it = tileSPG622;
                                    boolean bl3 = false;
                                    this.this$0.this$0.onChangeSpgPort();
                                }
                                Observer observer = (Observer)this.$spgObserver.element;
                                if (observer == null) break block2;
                                observer.unsubscribe();
                            }
                        }
                        {
                            this.this$0 = var1_1;
                            this.$spgObserver = objectRef;
                            super(1);
                        }
                    }));
                }
                {
                    this.this$0 = tileUYK43_CD;
                    super(1);
                }
            })));
        } else {
            CallSite element$iv;
            Object $this$forEach$iv = this.missileFcsObservers;
            boolean $i$f$forEach = false;
            CallSite callSite2 = $this$forEach$iv.iterator();
            while (((Object)callSite2).hasNext() != false) {
                element$iv = ((Object)callSite2).next();
                Observer p1 = (Observer)((Object)element$iv);
                boolean bl = false;
                p1.unsubscribe();
            }
            $this$forEach$iv = SequencesKt.mapNotNull(wcs.getMissileFCSPorts(), onChangeWcsPort.3.INSTANCE);
            $i$f$forEach = false;
            callSite2 = $this$forEach$iv.iterator();
            while (((Object)callSite2).hasNext() != false) {
                element$iv = ((Object)callSite2).next();
                TileSPG62 it = (TileSPG62)((Object)element$iv);
                boolean bl = false;
                this.onChangeSpgPort();
            }
        }
    }

    public final void onChangeSpgPort() {
        CallSite callSite = ((Object)this.getListSPG()).iterator();
        while (((Object)callSite).hasNext() != false) {
            TileSPG62 tile = (TileSPG62)((Object)((Object)callSite).next());
            ((Object)tile.getTargetEL()).clear();
        }
        this.upRequestList.addAll(this.addedList);
        this.addedList.clear();
        this.reSetSPGFlag = false;
    }

    @Override
    @NotNull
    public CableConnectableInfo getInfo() {
        return this.info;
    }

    /*
     * WARNING - void declaration
     */
    private final void checkCableConnect() {
        if (!this.field_145850_b.field_72995_K && this.getUsc42Enabled() == false && this.link11mode != Link11Mode.Single) {
            void number$iv;
            void mode$iv;
            void link11Member$iv;
            DefaultImpls.setLink11SettingWithChannelProcess$default(this, Link11Mode.Single, 0, null, false, 12, null);
            SetLink11SettingMessage.Companion companion = SetLink11SettingMessage.Companion;
            TileEntity tileEntity = this;
            Link11Mode link11Mode = Link11Mode.Single;
            boolean bl = false;
            PacketHandlerASM packetHandlerASM = PacketHandlerASM.INSTANCE;
            boolean $i$f$invoke = false;
            SetLink11SettingMessage setLink11SettingMessage = new SetLink11SettingMessage((ILink11Member)link11Member$iv, (Link11Mode)mode$iv, (int)number$iv, 1);
            KotlinUtilKt.sendPacketPlayersLoadingTheBlock(packetHandlerASM, setLink11SettingMessage, this);
        }
    }

    public void func_145843_s() {
        TickEventManager.INSTANCE.unRegisterCableTickUpdate(this);
        TickEventManager.INSTANCE.setUpdateAuto(this.field_145850_b.field_72995_K);
        if (this.link11mode == Link11Mode.Open) {
            Link11.Companion.removeChannel(this.link11ChannelNum, this);
        }
        super.func_145843_s();
    }

    @Override
    public void initEntity() {
        CallSite ticket;
        this.posCoord = new Vec3D((double)this.field_145851_c + 0.5, (double)this.field_145848_d, (double)this.field_145849_e + 0.5);
        TickEventManager.INSTANCE.registerCableTickUpdate(this);
        TickEventManager.INSTANCE.setUpdate();
        if (this.field_145850_b.field_72995_K) {
            PacketHandlerASM.sendPacketServer(new RequestLink11Setting(this));
            PacketHandlerASM.sendPacketServer(new RequestRadarEnabledMessage(this));
        } else if (this.chunkTicket == null && (ticket = ForgeChunkManager.requestTicket(ModAegisSystem.Companion.getInstance(), this.field_145850_b, ForgeChunkManager.Type.NORMAL)) != null) {
            CallSite tag = ticket.getModData();
            tag.func_74768_a("xCoord", this.field_145851_c);
            tag.func_74768_a("yCoord", this.field_145848_d);
            tag.func_74768_a("zCoord", this.field_145849_e);
            this.chunkLoaderInit(ticket);
        }
        this.setRadarAccess(new ServerEntityRadarAccess(this));
        super.func_145829_t();
    }

    public final int getAutoAddTimer() {
        return this.autoAddTimer;
    }

    public final void setAutoAddTimer(int n) {
        this.autoAddTimer = n;
    }

    @NotNull
    public final Set<Integer> getTryAdded() {
        return this.tryAdded;
    }

    public final void setTryAdded(@NotNull Set<Integer> set) {
        /* removed Intrinsics.checkParameterIsNotNull */;
        this.tryAdded = set;
    }

    public final boolean getRadarEnabledBuff() {
        return this.radarEnabledBuff;
    }

    public final void setRadarEnabledBuff(boolean bl) {
        this.radarEnabledBuff = bl;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Override
    public void func_145845_h() {
        block57: {
            super.func_145845_h();
            if (!this.isRemote() && this.radarEnabledBuff != this.getRadarEnabled()) {
                this.radarEnabledBuff = this.getRadarEnabled();
                this.sendToLoadingPlayers(PacketHandlerASM.INSTANCE, new RadarEnabledMessage(this, (boolean)this.getRadarEnabled()));
            }
            bCheck = TickEventManager.INSTANCE.getBCheck(this.isRemote());
            if (TickEventManager.INSTANCE.canBCheck(this.isRemote()) != false && bCheck - true > 0) {
                this.checkCableConnect();
            }
            if (!this.field_145850_b.field_72995_K && this.getRadarEnabled() != false && this.link11mode != Link11Mode.Join) {
                var3_2 = 1;
                var4_11 = new RadarSystemInfo[var3_2];
                var5_17 = 0;
                while (var5_17 < var3_2) {
                    var6_26 = var5_17;
                    var39_41 = var5_17++;
                    var38_25 /* !! */  = var4_11;
                    $i$a$-<init>-TileUYK43_CD$updateEntity$radarSysteminfos$1 = 0;
                    var40_43 = this.getRadarSysteminfo();
                    var38_25 /* !! */ [var39_41] = var40_43;
                }
                radarSysteminfos = var4_11;
                if (this.link11mode == Link11Mode.Open && (channel = Link11.Companion.getChannel(this.link11ChannelNum)) != null) {
                    var4_12 = channel.getParticipatedSize();
                    var5_18 = new RadarSystemInfo[var4_12];
                    it = 0;
                    while (it < var4_12) {
                        $i$a$-<init>-TileUYK43_CD$updateEntity$radarSysteminfos$1 = it;
                        var39_41 = it++;
                        var38_25 /* !! */  = var5_18;
                        $i$a$-<init>-TileUYK43_CD$updateEntity$1 = false;
                        var40_43 = ((ILink11Member)channel.getParticipated().get(i)).getRadarSysteminfo();
                        var38_25 /* !! */ [var39_41] = var40_43;
                    }
                    radarSysteminfos = var5_18;
                }
                EntityRadar.INSTANCE.updateRadar(this.getErAccess(), (RadarSystemInfo[])radarSysteminfos, this.getRadarWorld().func_82737_E(), this.getRadarWorld());
                timerInterval = 100;
                if (this.operatingMode.isAuto() != false) {
                    v0 = this;
                    ++v0.autoAddTimer;
                    v0.autoAddTimer;
                    $this$filterIsInstance$iv = SequencesKt.map(CollectionsKt.asSequence(((Iterable)this.liContainer.getListLaunchingItem())), updateEntity.targets.1.INSTANCE);
                    $i$f$filterIsInstance = false;
                    v1 = SequencesKt.filter($this$filterIsInstance$iv, updateEntity$$inlined$filterIsInstance$1.INSTANCE /* FIXME: 匿名类名被混淆成数字，需人工确认实际类型 */);
                    if (v1 == null) {
                        throw new TypeCastException("null cannot be cast to non-null type kotlin.sequences.Sequence<R>");
                    }
                    targets = SequencesKt.toSet(SequencesKt.map(v1, updateEntity.targets.2.INSTANCE));
                    list = this.getErAccess().getEntityList();
                    i = (double)list.size() / (double)timerInterval;
                    var9_49 = false;
                    doCount = (int)Math.ceil(i);
                    tried = SequencesKt.toList((Sequence)SequencesKt.onEach((Sequence)SequencesKt.onEach((Sequence)SequencesKt.take((Sequence)SequencesKt.filter((Sequence)SequencesKt.filter(CollectionsKt.asSequence(((Iterable)this.getErAccess().getEntityList())), (Function1)((Function1)new Function1<ServerRadarEntityData, Boolean>((Set)targets){
                        final /* synthetic */ Set $targets;

                        public final boolean invoke(@NotNull ServerRadarEntityData it) {
                            /* removed Intrinsics.checkParameterIsNotNull */;
                            return this.$targets.contains(Integer.valueOf(it.getTrNo())) == false;
                        }
                        {
                            this.$targets = set;
                            super(1);
                        }
                    })), (Function1)((Function1)new Function1<ServerRadarEntityData, Boolean>(this){
                        final /* synthetic */ TileUYK43_CD this$0;

                        public final boolean invoke(@NotNull ServerRadarEntityData it) {
                            /* removed Intrinsics.checkParameterIsNotNull */;
                            return ((Object)this.this$0.getTryAdded()).contains(Integer.valueOf(it.getTrNo())) == false;
                        }
                        {
                            this.this$0 = tileUYK43_CD;
                            super(1);
                        }
                    })), doCount), (Function1)((Function1)new Function1<ServerRadarEntityData, Unit>(this){
                        final /* synthetic */ TileUYK43_CD this$0;

                        public final void invoke(@NotNull ServerRadarEntityData it) {
                            /* removed Intrinsics.checkParameterIsNotNull */;
                            ((Object)this.this$0.getTryAdded()).add(Integer.valueOf(it.getTrNo()));
                        }
                        {
                            this.this$0 = tileUYK43_CD;
                            super(1);
                        }
                    })), (Function1)((Function1)new Function1<ServerRadarEntityData, Unit>(this){
                        final /* synthetic */ TileUYK43_CD this$0;

                        public final void invoke(@NotNull ServerRadarEntityData it) {
                            /* removed Intrinsics.checkParameterIsNotNull */;
                            this.this$0.tryAddTargetAuto(it);
                        }
                        {
                            this.this$0 = tileUYK43_CD;
                            super(1);
                        }
                    })));
                    $i$a$-<init>-TileUYK43_CD$updateEntity$1 = (Collection)tried;
                    var9_49 = false;
                    if ($i$a$-<init>-TileUYK43_CD$updateEntity$1.isEmpty() == false) {
                        TileUYK43_CD.logger.trace(new StringBuilder().append("tried add for ").append(tried.size()).append(" entities.").toString());
                    }
                    if (this.autoAddTimer == timerInterval) {
                        moreTried = SequencesKt.toList((Sequence)SequencesKt.onEach((Sequence)SequencesKt.filter((Sequence)SequencesKt.filter(CollectionsKt.asSequence(((Iterable)this.getErAccess().getEntityList())), (Function1)((Function1)new Function1<ServerRadarEntityData, Boolean>((Set)targets){
                            final /* synthetic */ Set $targets;

                            public final boolean invoke(@NotNull ServerRadarEntityData it) {
                                /* removed Intrinsics.checkParameterIsNotNull */;
                                return this.$targets.contains(Integer.valueOf(it.getTrNo())) == false;
                            }
                            {
                                this.$targets = set;
                                super(1);
                            }
                        })), (Function1)((Function1)new Function1<ServerRadarEntityData, Boolean>(this){
                            final /* synthetic */ TileUYK43_CD this$0;

                            public final boolean invoke(@NotNull ServerRadarEntityData it) {
                                /* removed Intrinsics.checkParameterIsNotNull */;
                                return ((Object)this.this$0.getTryAdded()).contains(Integer.valueOf(it.getTrNo())) == false;
                            }
                            {
                                this.this$0 = tileUYK43_CD;
                                super(1);
                            }
                        })), (Function1)((Function1)new Function1<ServerRadarEntityData, Unit>(this){
                            final /* synthetic */ TileUYK43_CD this$0;

                            public final void invoke(@NotNull ServerRadarEntityData it) {
                                /* removed Intrinsics.checkParameterIsNotNull */;
                                this.this$0.tryAddTargetAuto(it);
                            }
                            {
                                this.this$0 = tileUYK43_CD;
                                super(1);
                            }
                        })));
                        var9_50 = (Collection)moreTried;
                        var10_56 = false;
                        if (var9_50.isEmpty() == false) {
                            TileUYK43_CD.logger.trace(new StringBuilder().append("tried add for more ").append(moreTried.size()).append(" entities.").toString());
                        }
                        var38_25 /* !! */  = this;
                        var9_49 = false;
                        var38_25 /* !! */ .tryAdded = var39_42 = (Set)new LinkedHashSet<E>();
                    }
                    if ((item = (MissileLaunchingItem)CollectionsKt.getOrNull((items = CollectionsKt.toList(((Iterable)this.liContainer.getListLaunchingItem()))), (this.autoAddTimer - 1))) != null) {
                        if (item.isAddedByAuto() == false) {
                            return;
                        }
                        if (item.getLaunchingItemWeaponType() != null) {
                            return;
                        }
                        v2 = item = AddRequestTargetMessage.Companion.setMissileType(item, this);
                        if (v2 != null) {
                            v2.setAddedByAuto(true);
                        }
                    }
                    if (this.autoAddTimer == timerInterval) {
                        this.autoAddTimer = 0;
                    }
                }
            }
            if (this.field_145850_b.field_72995_K || ModAegisSystem.Companion.getAsmEnabled() == false) break block57;
            if (this.getErAccess().getDataUpdate() != false) {
                timerInterval = this.getListLaunchingItem().iterator();
                while (timerInterval.hasNext() != false) {
                    LI = (MissileLaunchingItem)timerInterval.next();
                    if (!(LI.getTarget() instanceof MissileTargetEntity) || (entityData = this.getErAccess().getEntityDataFromTrack(((MissileTargetEntity)LI.getTarget()).getTarget().getTrNo())) == null) continue;
                    LI.setTab(entityData.getAlly());
                }
                this.getErAccess().setDataUpdate(false);
            }
            this.gunLI.update(this.shareRequestedEPMP);
            if (this.updateLI) {
                addPacket = new LaunchingItemUpdateToCliMessage(this, (List<? extends MissileLaunchingItem>)this.addLLI, MissileLaunchSyncAuto.Add);
                upPacket = new LaunchingItemUpdateToCliMessage(this, (List<? extends MissileLaunchingItem>)this.upLLI, MissileLaunchSyncAuto.Update);
                delPacket = new LaunchingItemUpdateToCliMessage(this, (List<? extends MissileLaunchingItem>)this.delLLI, MissileLaunchSyncAuto.Del);
                doCount = this.shareRequestedEPMP.iterator();
                while (doCount.hasNext() != false) {
                    EPM = (EntityPlayerMP)doCount.next();
                    v3 = addPacket;
                    v4 = EPM;
                    /* removed Intrinsics.checkExpressionValueIsNotNull */;
                    PacketHandlerASM.sendPacketEPM(v3, v4);
                    PacketHandlerASM.sendPacketEPM(upPacket, EPM);
                    PacketHandlerASM.sendPacketEPM(((IMessage)delPacket), EPM);
                }
                this.addLLI.clear();
                this.upLLI.clear();
                this.delLLI.clear();
                this.updateLI = false;
            }
            unregisterListMissiles = new LinkedList<E>();
            delPacket = this.listMissiles.values().iterator();
            while (delPacket.hasNext() != false) {
                block58: {
                    block59: {
                        MUI = (MissileUpdateItem)delPacket.next();
                        missile = MUI.getMissile();
                        v5 = li = TileUYK43_CD.getLaunchingItemByMissileId--F96kBE$default(this, missile.getMissileID(), false, 2, null);
                        if ((v5 != null ? v5.getPhase() : null) == MissileLaunchItemPhase.Lost) continue;
                        v6 = li;
                        if ((v6 != null ? v6.getPhase() : null) == MissileLaunchItemPhase.Hidden) {
                            v7 = li.getLaunchingItemWeaponType();
                            if (Intrinsics.areEqual((v7 != null ? v7.getMissileType() : null), MissileType.TcTM) != false) continue;
                        }
                        if (MUI.getNeedUpdate() != false) break block58;
                        if (missile.getFlagHoming$ASM__1_7_10_() != false) break block59;
                        v8 = MUI;
                        tried = v8.getUpDateCount();
                        v8.setUpDateCount((tried + true));
                        if (tried >= MUI.getInterval()) break block58;
                    }
                    if (this.operatingMode != OperatingMode.BMD) continue;
                }
                v9 = missile.getTargettype();
                if (v9 == null) continue;
                switch (TileUYK43_CD$WhenMappings.$EnumSwitchMapping$5[v9.ordinal()]) {
                    case 1: {
                        start = System.nanoTime();
                        v10 = MUI;
                        /* removed Intrinsics.checkExpressionValueIsNotNull */;
                        if (this.updateMissileTargetPoint(v10, unregisterListMissiles) != null) {
                            var10_56 = false;
                            var11_58 = false;
                            $dstr$targetPosX$targetPosY$targetPosZ$speed = item;
                            $i$a$-let-TileUYK43_CD$updateEntity$2 = false;
                            var14_65 = $dstr$targetPosX$targetPosY$targetPosZ$speed.component1();
                            var16_66 = $dstr$targetPosX$targetPosY$targetPosZ$speed.component2();
                            var18_67 = $dstr$targetPosX$targetPosY$targetPosZ$speed.component3();
                            speed = $dstr$targetPosX$targetPosY$targetPosZ$speed.component4();
                            TileUYK43_CD.logger.info(new StringBuilder().append("(ASM) MissileItem").append(MissileId.toString-impl(missile.getMissileID())).append(" UpdateTargetPoint From WCS. ").append('[').append(((int)targetPosX)).append(", ").append(((int)targetPosY)).append(", ").append(((int)targetPosZ)).append("] ").append("CTime=").append(MUI.getTimeToCollision()).append(" Interval=").append(MUI.getInterval()).append(' ').append("MissileAge=").append(MUI.getMissile().getEntityAge()).append(" SPD:").append(speed).append("   ").append("MathTime:").append((System.nanoTime() - start)).toString());
                            v11 = Unit.INSTANCE;
                        } else {
                            v11 = null;
                        }
                        MUI.setNeedUpdate(false);
                        MUI.setUpDateCount(0);
                        break;
                    }
                    case 2: {
                        break;
                    }
                }
            }
            delPacket = unregisterListMissiles.iterator();
            while (delPacket.hasNext() != false) {
                v12 = missile = (EntityMissile)delPacket.next();
                /* removed Intrinsics.checkExpressionValueIsNotNull */;
                this.unregisterMissileSer(v12);
            }
            delPacket = false;
            removeMissileIds = new LinkedHashSet<E>();
            missile = this.listWaitLaunch.iterator();
            while (missile.hasNext() != false) {
                liID = ((MissileId)missile.next()).unbox-impl();
                LI = TileUYK43_CD.getLaunchingItemByMissileId--F96kBE$default(this, liID, false, 2, null);
                start = false;
                items = false;
                items = false;
                item = false;
                if (LI == null) {
                    var10_56 = false;
                    item = "Required value was null.";
                    throw (Throwable)new IllegalArgumentException((String)item.toString());
                }
                vmc = this.getLaunchVMC((LaunchableMissileType)LI.getMissileType());
                if (vmc == null || (cellNumber = vmc.getCellNumber()) < 0) continue;
                this.requestLaunch(new MissileQueItem((int)LI.getMissileId(), (MissileTarget)LI.getTarget(), this, (TileVLS)vmc.getTileV(), (int)cellNumber, (LaunchableMissileType)LI.getMissileType(), null));
                LI.setLaunching();
                this.upLLI(LI);
                v13 = vmc.getTileV();
                v14 = vmc.getModule();
                v15 = LI.getMissileType();
                if (v15 == null) {
                    Intrinsics.throwNpe();
                }
                message = new LaunchingMessage((TileVLS)v13, (Module)v14, (int)cellNumber, (LaunchableMissileType)v15);
                this.sendToLoadingPlayers(PacketHandlerASM.INSTANCE, message);
                v16 = vmc.getTileV();
                v17 = vmc.getModule().getModuleNum();
                v18 = LI.getMissileType();
                if (v18 == null) {
                    Intrinsics.throwNpe();
                }
                v16.launch(v17, cellNumber, v18);
                removeMissileIds.add(MissileId.box-impl(LI.getMissileId()));
            }
            this.listWaitLaunch.removeAll(removeMissileIds);
            missile = this.missileLaunchMQI.iterator();
            while (missile.hasNext() != false) {
                q = (MissileQueItem)missile.next();
                q.tick();
            }
            if (this.operatingMode != OperatingMode.BMD) ** GOTO lbl-1000
            var4_15 = this.liContainer.getListLaunchingItem();
            missile = false;
            if (var4_15.isEmpty() == false) {
                var4_15 = this;
                missile = false;
                var6_30 = false;
                $this$bmdTargetPos = (TileUYK43_CD)var4_15;
                $i$a$-run-TileUYK43_CD$updateEntity$3 = false;
                v19 = $this$bmdTargetPos.field_145850_b;
                /* removed Intrinsics.checkExpressionValueIsNotNull */;
                if (v19.func_82737_E() % (long)10 == 0L) {
                    sred = ((MissileLaunchingItem)CollectionsKt.first(((Iterable)$this$bmdTargetPos.liContainer.getListLaunchingItem()))).getTarget().asServer().getTarget();
                    v20 = sred.getCoefficientsOfNThDegreeFunctionOfY(2, $this$bmdTargetPos.getRadarWorld().func_82737_E(), 0);
                    else {
                        coefficients = v20;
                        x = null;
                        switch (Coefficients.getMinDegree-impl((double[])coefficients)) {
                            case 2: {
                                i = Coefficients.get-impl((double[])coefficients, 2);
                                j = Coefficients.get-impl((double[])coefficients, 1);
                                k = Coefficients.get-impl((double[])coefficients, 0);
                                y = false;
                                a = i;
                                b = j;
                                c = k - (double)y;
                                $this$filter$iv = (Iterable)CMath.resolveQuadraticEquation(a, b, c);
                                $i$f$filter = false;
                                var27_75 = $this$filter$iv;
                                destination$iv$iv = new ArrayList<E>();
                                $i$f$filterTo = false;
                                var30_78 = $this$filterTo$iv$iv.iterator();
                                while (var30_78.hasNext() != false) {
                                    element$iv$iv = var30_78.next();
                                    it = ((Number)element$iv$iv).doubleValue();
                                    $i$a$-filter-TileUYK43_CD$updateEntity$3$1 = false;
                                    if (!((double)false < it)) continue;
                                    destination$iv$iv.add(element$iv$iv);
                                }
                                x = CollectionsKt.min(((List)destination$iv$iv));
                                break;
                            }
                            case 1: {
                                i = Coefficients.get-impl((double[])coefficients, 1);
                                j = Coefficients.get-impl((double[])coefficients, 0);
                                y = false;
                                a = i;
                                b = j - (double)y;
                                x = Double.valueOf(CMath.resolveLinearEquation(a, b));
                                break;
                            }
                            default: {
                                x = null;
                            }
                        }
                        if (x != null && Double.compare(((double)false), x.doubleValue()) < 0) {
                            v21 = sred.getCoefficientsOfNThDegreeFunctionOfX(1, $this$bmdTargetPos.getRadarWorld().func_82737_E(), 0);
                            if (v21 == null) {
                                Intrinsics.throwNpe();
                            }
                            posX = Coefficients.calculate-impl((double[])v21, x.doubleValue());
                            v22 = sred.getCoefficientsOfNThDegreeFunctionOfZ(1, $this$bmdTargetPos.getRadarWorld().func_82737_E(), 0);
                            if (v22 == null) {
                                Intrinsics.throwNpe();
                            }
                            posZ = Coefficients.calculate-impl((double[])v22, x.doubleValue());
                            $this$bmdTargetPos.getErAccess().setDebugPoint("CD.BMD.target.targetPos", new Vec3D((double)posX, 0, (double)posZ), new StringBuilder().append("target #").append(sred.getTrNo()).toString());
                        } else {
                            $this$bmdTargetPos.getErAccess().removeDebugPoint("CD.BMD.target.targetPos");
                        }
                    }
                }
            } else lbl-1000:
            // 2 sources

            {
                this.getErAccess().removeDebugPoint("CD.BMD.target.targetPos");
            }
        }
        this.missileLaunchMQI.removeAll(this.missileRemoveMQI);
        this.missileRemoveMQI.clear();
        if (!this.field_145850_b.field_72995_K) {
            removeMissileIds = this.getListLaunchingItem().iterator();
            while (removeMissileIds.hasNext() != false) {
                launchingItem = (MissileLaunchingItem)removeMissileIds.next();
                launchingItem.serverTick(this);
            }
            this.gunLI.serverTick(this);
            if (this.operatingMode == OperatingMode.FullAuto) {
                this.fireOfCan(updateEntity.4.INSTANCE);
            }
        }
        removeList = new ArrayList<E>();
        var4_16 = this.downRequestList.iterator();
        block18: while (var4_16.hasNext() != false) {
            MUI = (MissileUpdateItem)var4_16.next();
            var6_31 = this.getListSPG().iterator();
            while (var6_31.hasNext() != false) {
                spg = (TileSPG62)var6_31.next();
                targetEntity = (ServerRadarEntityData)this.getListTargetEntity().get(Integer.valueOf(MUI.getMissile().func_145782_y()));
                if (targetEntity == null || spg.removeTerm(targetEntity) == false) continue;
                MUI.setInterval(50);
                MUI.getMissile().setFlagHoming$ASM__1_7_10_(false);
                this.addedList.remove(MUI);
                removeList.add(MUI);
                TileUYK43_CD.logger.info(new StringBuilder().append("ASM : ").append(this.field_145850_b.field_72995_K != false ? "(Cli)" : "(Ser)").append(" MissileItem ").append(MissileId.toString-impl(MUI.getMissile().getMissileID())).append(" Remove from SPG.").toString());
                continue block18;
            }
        }
        this.downRequestList.removeAll(removeList);
        removeList.clear();
        this.setSPGTarget();
        this.upRequestList.removeAll(removeList);
    }

    public final void tryAddTargetAuto(@NotNull ServerRadarEntityData radarEntity) {
        CallSite callSite;
        MissileLaunchingItem li;
        /* removed Intrinsics.checkParameterIsNotNull */;
        if (this.operatingMode.isAuto() == false) {
            return;
        }
        if (radarEntity instanceof SingleServerRadarEntityData && ((SingleServerRadarEntityData)radarEntity).getRegisterComplex() != null) {
            return;
        }
        if (radarEntity.getAlly() == Ally.Enemy && (li = (MissileLaunchingItem)((Object)(callSite = AddRequestTargetMessage.Companion.onMessage(this, new MissileTargetEntityServer(radarEntity))).component2())) != null) {
            li.setAddedByAuto(true);
        }
    }

    public final void setSPGTarget() {
        double risk;
        ServerRadarEntityData red;
        MissileUpdateItem MUI;
        TreeMap targetList = new TreeMap();
        Object longNow = 0.0;
        Object longBuff = 0.0;
        CallSite callSite = this.addedList.iterator();
        while (((Object)callSite).hasNext() != false) {
            MUI = (MissileUpdateItem)((Object)((Object)callSite).next());
            red = (ServerRadarEntityData)((Object)((Object)this.getListTargetEntity()).get(Integer.valueOf(((Object)MUI.getMissile()).func_145782_y())));
            if (red != null) {
                CallSite callSite2 = red.getEntityPos();
                Vec3D vec3D = this.posCoord;
                if (vec3D == null) {
                    /* removed Intrinsics.throwUninitializedPropertyAccessException */;
                }
                longNow = ((Object)((Object)callSite2).minus(vec3D)).getNormPow2();
                CallSite callSite3 = red.getEntityPosBuff1();
                Vec3D vec3D2 = this.posCoord;
                if (vec3D2 == null) {
                    /* removed Intrinsics.throwUninitializedPropertyAccessException */;
                }
                longBuff = ((Object)((Object)callSite3).minus(vec3D2)).getNormPow2() - 1.0;
                risk = (longNow - longBuff) / (double)MUI.getTimeToCollision();
                targetList.put(Double.valueOf(risk), new EntityDataMissileUpdateItemPair(red, MUI));
            }
            MUI.setInterval(40);
        }
        CallSite callSite4 = this.upRequestList.iterator();
        while (((Object)callSite4).hasNext() != false) {
            MUI = (MissileUpdateItem)((Object)((Object)callSite4).next());
            red = (ServerRadarEntityData)((Object)((Object)this.getListTargetEntity()).get(Integer.valueOf(((Object)MUI.getMissile()).func_145782_y())));
            if (red == null) continue;
            CallSite callSite5 = red.getEntityPos();
            Vec3D vec3D = this.posCoord;
            if (vec3D == null) {
                /* removed Intrinsics.throwUninitializedPropertyAccessException */;
            }
            longNow = ((Object)((Object)callSite5).minus(vec3D)).getNormPow2();
            CallSite callSite6 = red.getEntityPosBuff1();
            Vec3D vec3D3 = this.posCoord;
            if (vec3D3 == null) {
                /* removed Intrinsics.throwUninitializedPropertyAccessException */;
            }
            longBuff = ((Object)((Object)callSite6).minus(vec3D3)).getNormPow2() - 1.0;
            risk = (longNow - longBuff) / (double)MUI.getTimeToCollision();
            targetList.put(Double.valueOf(risk), new EntityDataMissileUpdateItemPair(red, MUI));
        }
        CallSite callSite7 = ((Object)this.getListSPG()).iterator();
        while (((Object)callSite7).hasNext() != false) {
            TileSPG62 spg62 = (TileSPG62)((Object)((Object)callSite7).next());
            ((Object)spg62.getTargetEL()).clear();
        }
        this.upRequestList.addAll(this.addedList);
        this.addedList.clear();
        TileSPG62 targetSAG = null;
        reference var7_7 = DoubleCompanionObject.INSTANCE.getMAX_VALUE();
        boolean canput = false;
        CallSite callSite8 = ((Object)targetList.entrySet()).iterator();
        while (((Object)callSite8).hasNext() != false) {
            Map.Entry entry;
            Map.Entry entry2 = entry = (Map.Entry)((Object)((Object)callSite8).next());
            boolean bl = false;
            EntityDataMissileUpdateItemPair mui = (EntityDataMissileUpdateItemPair)((Object)entry2.getValue());
            CallSite callSite9 = ((Object)this.getListSPG()).iterator();
            while (((Object)callSite9).hasNext() != false) {
                TileSPG62 spg62 = (TileSPG62)((Object)((Object)callSite9).next());
                CallSite tmpYPPair = YawPitchPair.Companion.calculateFromFromToPos(((Object)spg62.getPosCoord()), ((Object)((Object)mui.getRED()).realEntityPos(this.getRadarWorld())));
                CallSite callSite10 = ((Object)tmpYPPair).getYaw() - spg62.getAngYaw();
                boolean bl2 = false;
                CallSite tmpYaw = Math.abs(callSite10);
                reference var20_21 = ((Object)tmpYPPair).getPitch() - spg62.getAngPitch();
                boolean bl3 = false;
                callSite10 = Math.abs(var20_21);
                if (!((var20_21 = tmpYaw + callSite10) < var7_7) || spg62.canAddTarget(((Object)tmpYPPair)) == false) continue;
                var7_7 = var20_21;
                targetSAG = spg62;
                canput = true;
            }
            if (!canput || targetSAG == null || targetSAG.addTerm(((Object)mui.getRED()), ((Object)mui.getMUI())) == false) continue;
            this.addedList.add(mui.getMUI());
            this.upRequestList.remove(mui.getMUI());
            ((Object)mui.getMUI()).setInterval(0);
        }
    }

    @Override
    @NotNull
    public ServerEntityRadarAccess getErAccess() {
        if (this.field_145850_b.field_72995_K) {
            String string = "ServerEntityRadarAccess is only contains in server";
            boolean bl = false;
            throw (Throwable)new IllegalStateException((String)((Object)string.toString()));
        }
        return this.getRadarAccess();
    }

    public void setErAccess(@NotNull ServerEntityRadarAccess value) {
        /* removed Intrinsics.checkParameterIsNotNull */;
        this.setRadarAccess(value);
    }

    @Nullable
    public final MissileUpdateItem getMUIOrNull(@NotNull UUID uuid) {
        /* removed Intrinsics.checkParameterIsNotNull */;
        if (this.field_145850_b.field_72995_K) {
            logger.error("MUI is not arrival on remote");
            Unit unit = Unit.INSTANCE;
            boolean bl = false;
            boolean bl2 = false;
            Unit it = unit;
            boolean bl3 = false;
            return null;
        }
        MissileUpdateItem missileUpdateItem = (MissileUpdateItem)((Object)this.listMissiles.get(uuid));
        if (missileUpdateItem == null) {
            logger.error(((Object)((Object)((Object)((Object)new StringBuilder().append("MUI for ")).append(uuid)).append(" not found")).toString()));
            Unit unit = Unit.INSTANCE;
            boolean bl = false;
            boolean bl4 = false;
            Unit it = unit;
            boolean bl5 = false;
            missileUpdateItem = null;
        }
        return missileUpdateItem;
    }

    @NotNull
    public final MissileUpdateItem getMUI(@NotNull EntityMissile missile) {
        /* removed Intrinsics.checkParameterIsNotNull */;
        if (this.field_145850_b.field_72995_K) {
            String string = "MUI is not arrival on remote";
            boolean bl = false;
            throw (Throwable)new IllegalStateException((String)((Object)string.toString()));
        }
        CallSite callSite = this.listMissiles.get(missile.func_110124_au());
        if (callSite == null) {
            Intrinsics.throwNpe();
        }
        return (MissileUpdateItem)((Object)callSite);
    }

    @Override
    public boolean isFriend(@NotNull Entity entity) {
        /* removed Intrinsics.checkParameterIsNotNull */;
        if (this.field_145850_b.field_72995_K) {
            logger.error("MUI is not arrival on remote");
            Unit unit = Unit.INSTANCE;
            boolean bl = false;
            boolean bl2 = false;
            Unit it = unit;
            boolean bl3 = false;
            return false;
        }
        return (boolean)this.listMissiles.containsKey(entity.func_110124_au());
    }

    @Override
    public void chunkLoaderInit(@Nullable ForgeChunkManager.Ticket ticket) {
        if (!this.field_145850_b.field_72995_K && ticket != null) {
            if (this.chunkTicket == null) {
                this.chunkTicket = ticket;
            }
            reference var2_2 = MathHelper.func_76128_c(this.field_145851_c) >> 4;
            reference var3_3 = MathHelper.func_76128_c(this.field_145849_e) >> 4;
            ForgeChunkManager.forceChunk(this.chunkTicket, new ChunkCoordIntPair((int)(var2_2 + true), (int)(var3_3 + true)));
            ForgeChunkManager.forceChunk(this.chunkTicket, new ChunkCoordIntPair((int)(var2_2 + true), (int)var3_3));
            ForgeChunkManager.forceChunk(this.chunkTicket, new ChunkCoordIntPair((int)(var2_2 + true), (int)(var3_3 - true)));
            ForgeChunkManager.forceChunk(this.chunkTicket, new ChunkCoordIntPair((int)var2_2, (int)(var3_3 + true)));
            ForgeChunkManager.forceChunk(this.chunkTicket, new ChunkCoordIntPair((int)var2_2, (int)var3_3));
            ForgeChunkManager.forceChunk(this.chunkTicket, new ChunkCoordIntPair((int)var2_2, (int)(var3_3 - true)));
            ForgeChunkManager.forceChunk(this.chunkTicket, new ChunkCoordIntPair((int)(var2_2 - true), (int)(var3_3 + true)));
            ForgeChunkManager.forceChunk(this.chunkTicket, new ChunkCoordIntPair((int)(var2_2 - true), (int)var3_3));
            ForgeChunkManager.forceChunk(this.chunkTicket, new ChunkCoordIntPair((int)(var2_2 - true), (int)(var3_3 - true)));
            logger.info("Tile_Computer ChunkLoader init!");
        }
    }

    @NotNull
    public final List<TileNavalGun> getGunsOf(@NotNull WeaponType type) {
        CallSite callSite;
        /* removed Intrinsics.checkParameterIsNotNull */;
        switch (TileUYK43_CD$WhenMappings.$EnumSwitchMapping$6[type.ordinal()]) {
            case 1: {
                String string = "TileOto 76 isn't set getGunof()";
                boolean bl = false;
                throw (Throwable)new IllegalStateException((String)((Object)string.toString()));
            }
            case 2: {
                callSite = this.getTileOtoM127mms();
                break;
            }
            case 3: {
                callSite = this.getTileMk45mod2s();
                break;
            }
            case 4: {
                callSite = this.getTileMk45mod4s();
                break;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
        return callSite;
    }

    public final void releaseTicket() {
        if (this.chunkTicket != null) {
            ForgeChunkManager.releaseTicket(this.chunkTicket);
        }
    }

    public final void downRequest(@NotNull MissileUpdateItem mui) {
        /* removed Intrinsics.checkParameterIsNotNull */;
        this.downRequestList.add(mui);
    }

    /*
     * WARNING - void declaration
     */
    @NotNull
    public final List<IPowerControlledByUser> getListPower() {
        switch (TileUYK43_CD$WhenMappings.$EnumSwitchMapping$7[this.actsMode.ordinal()]) {
            case 1: {
                void $this$filterIsInstanceTo$iv$iv;
                CallSite $this$filterIsInstance$iv = ((Object)this.getPortContainer()).walk();
                boolean $i$f$filterIsInstance = false;
                CallSite callSite = $this$filterIsInstance$iv;
                Collection destination$iv$iv = new ArrayList();
                boolean $i$f$filterIsInstanceTo = false;
                CallSite callSite2 = $this$filterIsInstanceTo$iv$iv.iterator();
                while (((Object)callSite2).hasNext() != false) {
                    CallSite element$iv$iv = ((Object)callSite2).next();
                    if (!(element$iv$iv instanceof IPowerControlledByUser)) continue;
                    destination$iv$iv.add(element$iv$iv);
                }
                return (List)destination$iv$iv;
            }
            case 2: {
                CallSite callSite = this.getTileACTS();
                if ((callSite != null ? ((Object)callSite).getActiveActsWorld() : null) != null) {
                    CallSite it;
                    boolean $i$f$filterIsInstanceTo;
                    boolean destination$iv$iv;
                    CallSite $this$filterIsInstanceTo$iv$iv;
                    ArrayList ret = new ArrayList();
                    CallSite callSite3 = this.getAsmNetworkData();
                    if (callSite3 == null) {
                        throw new TypeCastException("null cannot be cast to non-null type com.gitlab.minecraft_defense_force.asm.acts.ActsNetworkData");
                    }
                    ActsNetworkData actsNet = (ActsNetworkData)((Object)callSite3);
                    ret.addAll(((Collection)((Object)actsNet.getListSurfaceRadar())));
                    CallSite callSite4 = actsNet.getActsUYK43SPY();
                    if (callSite4 != null) {
                        $this$filterIsInstanceTo$iv$iv = callSite4;
                        destination$iv$iv = false;
                        $i$f$filterIsInstanceTo = false;
                        it = $this$filterIsInstanceTo$iv$iv;
                        boolean bl = false;
                        ret.add(it);
                    }
                    CallSite callSite5 = actsNet.getTileUSC42();
                    if (callSite5 != null) {
                        $this$filterIsInstanceTo$iv$iv = callSite5;
                        destination$iv$iv = false;
                        $i$f$filterIsInstanceTo = false;
                        it = $this$filterIsInstanceTo$iv$iv;
                        boolean bl = false;
                        ret.add(it);
                    }
                    ret.addAll(((Collection)((Object)actsNet.getListVLS())));
                    ret.addAll(((Collection)((Object)actsNet.getListCIWS())));
                    ret.addAll(((Collection)((Object)actsNet.getTileNavGuns())));
                    return ret;
                }
                this.actsMode = ActsMode.Normal;
                CallSite $this$filterIsInstance$iv = ((Object)this.getPortContainer()).walk();
                boolean $i$f$filterIsInstance = false;
                CallSite $this$filterIsInstanceTo$iv$iv = $this$filterIsInstance$iv;
                Collection destination$iv$iv = new ArrayList();
                boolean $i$f$filterIsInstanceTo = false;
                CallSite callSite6 = ((Object)$this$filterIsInstanceTo$iv$iv).iterator();
                while (((Object)callSite6).hasNext() != false) {
                    CallSite element$iv$iv = ((Object)callSite6).next();
                    if (!(element$iv$iv instanceof IPowerControlledByUser)) continue;
                    destination$iv$iv.add(element$iv$iv);
                }
                return (List)destination$iv$iv;
            }
        }
        throw new NoWhenBranchMatchedException();
    }

    private final void requestLaunch(MissileQueItem q) {
        this.missileLaunchMQI.add(q);
    }

    public final void removeMQI(@NotNull MissileQueItem q) {
        /* removed Intrinsics.checkParameterIsNotNull */;
        this.missileRemoveMQI.add(q);
    }

    public final void getLIMissile(@NotNull EntityMissile EM) {
        /* removed Intrinsics.checkParameterIsNotNull */;
        MissileLaunchingItem missileLaunchingItem = (MissileLaunchingItem)((Object)LIContainer.getLaunchingItemByItemId$default(this.liContainer, MissileId.box-impl(EM.getMissileID()), false, 2, null));
        if (missileLaunchingItem == null) {
            return;
        }
        MissileLaunchingItem item = missileLaunchingItem;
        EM.setLaunchingItem$ASM__1_7_10_(item);
        item.setMissile(EM);
    }

    public final void requestShareLIData(@NotNull EntityPlayerMP playerMP) {
        /* removed Intrinsics.checkParameterIsNotNull */;
        this.shareRequestedEPMP.add(playerMP);
        this.gunLI.requestShare(playerMP);
        PacketHandlerASM.sendPacketEPM(new LaunchingItemDataNewMessage(this, (Collection<? extends MissileLaunchingItem>)((Object)this.getListLaunchingItem())), playerMP);
    }

    public final void unRequestLIData(@NotNull EntityPlayerMP playerMP) {
        /* removed Intrinsics.checkParameterIsNotNull */;
        this.shareRequestedEPMP.remove(playerMP);
    }

    public final boolean isFriendMissile(@NotNull EntityMissileBase mopE) {
        /* removed Intrinsics.checkParameterIsNotNull */;
        return (boolean)this.listMissiles.containsKey(mopE.func_110124_au());
    }

    private final VlsModuleCell getLaunchVMC(LaunchableMissileType type) {
        Object maxStackSize = false;
        CallSite $this$forEach$iv = SequencesKt.filter(SequencesKt.filter(CollectionsKt.asSequence(((Iterable)((Object)this.getListVLS()))), getLaunchVMC.1.INSTANCE), getLaunchVMC.2.INSTANCE);
        boolean $i$f$forEach = false;
        CallSite callSite = $this$forEach$iv.iterator();
        while (((Object)callSite).hasNext() != false) {
            CallSite callSite2;
            CallSite element$iv = ((Object)callSite).next();
            TileVLS vls = (TileVLS)((Object)element$iv);
            boolean bl = false;
            Iterable $this$maxBy$iv = (Iterable)((Object)vls.getCanLaunchModule(type));
            boolean $i$f$maxBy = false;
            CallSite iterator$iv = $this$maxBy$iv.iterator();
            if (((Object)iterator$iv).hasNext() == false) {
                callSite2 = null;
            } else {
                CallSite maxElem$iv = ((Object)iterator$iv).next();
                if (((Object)iterator$iv).hasNext() == false) {
                    callSite2 = maxElem$iv;
                } else {
                    Module it = (Module)((Object)maxElem$iv);
                    boolean bl2 = false;
                    CallSite maxValue$iv = it.getStackSize();
                    do {
                        CallSite e$iv = ((Object)iterator$iv).next();
                        Module it2 = (Module)((Object)e$iv);
                        $i$a$-maxBy-TileUYK43_CD$getLaunchVMC$3$1 = false;
                        CallSite v$iv = it2.getStackSize();
                        if (maxValue$iv >= v$iv) continue;
                        maxElem$iv = e$iv;
                        maxValue$iv = v$iv;
                    } while (((Object)iterator$iv).hasNext() != false);
                    callSite2 = maxElem$iv;
                }
            }
            Module module = (Module)((Object)callSite2);
            if (module == null) continue;
            Module module2 = module;
            boolean bl3 = false;
            boolean bl4 = false;
            Module module3 = module2;
            boolean bl5 = false;
            maxStackSize = module3.getStackSize();
            Module module4 = module3;
            boolean bl6 = false;
            boolean bl7 = false;
            Module it = module4;
            boolean bl8 = false;
            return new VlsModuleCell(vls, it, (int)it.getLaunchCellG());
        }
        return null;
    }

    public final boolean canLaunch(@NotNull MissileType type) {
        /* removed Intrinsics.checkParameterIsNotNull */;
        CallSite callSite = ((Object)this.getListVLS()).iterator();
        while (((Object)callSite).hasNext() != false) {
            TileVLS vls = (TileVLS)((Object)((Object)callSite).next());
            if (vls.canLaunch(type) == false) continue;
            return true;
        }
        return false;
    }

    public final int getStackSize(@NotNull MissileType msType) {
        /* removed Intrinsics.checkParameterIsNotNull */;
        int ret = 0;
        CallSite callSite = ((Object)this.getListVLS()).iterator();
        while (((Object)callSite).hasNext() != false) {
            TileVLS vls = (TileVLS)((Object)((Object)callSite).next());
            ret += vls.getStackSize(msType);
        }
        return ret;
    }

    /*
     * WARNING - void declaration
     */
    public final int getBulletCount(@NotNull WeaponType msType) {
        void $this$filterTo$iv$iv;
        /* removed Intrinsics.checkParameterIsNotNull */;
        Iterable $this$filter$iv = (Iterable)((Object)this.getGunsOf(msType));
        boolean $i$f$filter = false;
        Iterable iterable = $this$filter$iv;
        Collection destination$iv$iv = new ArrayList();
        boolean $i$f$filterTo = false;
        Object object = $this$filterTo$iv$iv.iterator();
        while (object.hasNext() != false) {
            CallSite element$iv$iv = object.next();
            TileNavalGun it = (TileNavalGun)((Object)element$iv$iv);
            boolean bl = false;
            if (it.getPower() == false) continue;
            destination$iv$iv.add(element$iv$iv);
        }
        Iterable $this$sumBy$iv = (List)destination$iv$iv;
        boolean $i$f$sumBy = false;
        int sum$iv = 0;
        CallSite callSite = $this$sumBy$iv.iterator();
        while (((Object)callSite).hasNext() != false) {
            void it;
            CallSite element$iv = ((Object)callSite).next();
            object = (TileNavalGun)((Object)element$iv);
            int n = sum$iv;
            boolean bl = false;
            CallSite callSite2 = it.getBulletStack();
            sum$iv = n + callSite2;
        }
        return sum$iv;
    }

    public final int getAssignableGunCount(@NotNull WeaponType msType) {
        TileNavalGun it;
        CallSite element$iv$iv;
        Iterable $this$filterTo$iv$iv;
        /* removed Intrinsics.checkParameterIsNotNull */;
        Iterable $this$filter$iv = (Iterable)((Object)this.getGunsOf(msType));
        boolean $i$f$filter = false;
        Iterable iterable = $this$filter$iv;
        Collection destination$iv$iv = new ArrayList();
        boolean $i$f$filterTo = false;
        CallSite callSite = $this$filterTo$iv$iv.iterator();
        while (((Object)callSite).hasNext() != false) {
            element$iv$iv = ((Object)callSite).next();
            it = (TileNavalGun)((Object)element$iv$iv);
            boolean bl = false;
            if (it.getPower() == false) continue;
            destination$iv$iv.add(element$iv$iv);
        }
        $this$filter$iv = (List)destination$iv$iv;
        $i$f$filter = false;
        $this$filterTo$iv$iv = $this$filter$iv;
        destination$iv$iv = new ArrayList();
        $i$f$filterTo = false;
        callSite = $this$filterTo$iv$iv.iterator();
        while (((Object)callSite).hasNext() != false) {
            element$iv$iv = ((Object)callSite).next();
            it = (TileNavalGun)((Object)element$iv$iv);
            boolean bl = false;
            CallSite callSite2 = it.getLi();
            if ((callSite2 != null && (callSite2 = ((Object)callSite2).getPhase()) != null ? ((Object)callSite2).isReAssignable() : true) == false) continue;
            destination$iv$iv.add(element$iv$iv);
        }
        Collection collection = (List)destination$iv$iv;
        boolean bl = false;
        return (int)collection.size();
    }

    /*
     * WARNING - void declaration
     */
    public final int getStackSize(@Nullable LaunchingItemWeaponType launchingItemWeaponType) {
        if (launchingItemWeaponType instanceof LaunchingItemWeaponMissile) {
            int ret = 0;
            CallSite callSite = ((Object)this.getListVLS()).iterator();
            while (((Object)callSite).hasNext() != false) {
                TileVLS vls = (TileVLS)((Object)((Object)callSite).next());
                ret += vls.getStackSize(((MissileType)((Object)((LaunchingItemWeaponMissile)launchingItemWeaponType).getMissileType())));
            }
            return ret;
        }
        if (launchingItemWeaponType instanceof LaunchingItemWeapon) {
            void $this$mapTo$iv$iv;
            Iterable $this$map$iv = (Iterable)((Object)this.getTileNavGuns());
            boolean $i$f$map = false;
            Iterable iterable = $this$map$iv;
            Collection destination$iv$iv = new ArrayList((int)CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            boolean $i$f$mapTo = false;
            CallSite callSite = $this$mapTo$iv$iv.iterator();
            while (((Object)callSite).hasNext() != false) {
                void it;
                CallSite item$iv$iv = ((Object)callSite).next();
                TileNavalGun tileNavalGun = (TileNavalGun)((Object)item$iv$iv);
                Collection collection = destination$iv$iv;
                boolean bl = false;
                CallSite callSite2 = Integer.valueOf(it.getBulletStack());
                collection.add(callSite2);
            }
            return (int)CollectionsKt.sumOfInt(((List)destination$iv$iv));
        }
        return -1;
    }

    @NotNull
    public final Pair<CDResult, MissileLaunchingItem> addLaunchingItem(@NotNull Vec3D targetPos) {
        /* removed Intrinsics.checkParameterIsNotNull */;
        if (this.operatingMode == OperatingMode.BMD) {
            return TuplesKt.to(((Object)CDResult.PosNotSupported), null);
        }
        if (this.liContainer.canAddLI() != false) {
            int missileId = this.getNextMissileId();
            MissileLaunchingItem li = new MissileLaunchingItem(targetPos, missileId, this.field_145850_b.field_72995_K, null);
            this.liContainer.addLaunchingItem(li);
            return TuplesKt.to(((Object)CDResult.AddedPos), li);
        }
        return TuplesKt.to(((Object)CDResult.WCSFull), null);
    }

    @NotNull
    public final Pair<CDResult, MissileLaunchingItem> addLaunchingItem(@NotNull ServerRadarEntityData targetEntity) {
        /* removed Intrinsics.checkParameterIsNotNull */;
        if (this.liContainer.canAddLI() != false) {
            int missileId = this.getNextMissileId();
            MissileLaunchingItem li = new MissileLaunchingItem(targetEntity, missileId, false, null);
            this.liContainer.addLaunchingItem(li);
            return TuplesKt.to(((Object)CDResult.AddedEntity), li);
        }
        return TuplesKt.to(((Object)CDResult.WCSFull), null);
    }

    public final void addLaunchingItem(@NotNull List<? extends MissileLaunchingItem> LLIList) {
        /* removed Intrinsics.checkParameterIsNotNull */;
        CallSite callSite = LLIList.iterator();
        while (((Object)callSite).hasNext() != false) {
            MissileLaunchingItem LLI = (MissileLaunchingItem)((Object)((Object)callSite).next());
            this.addLaunchingItem(LLI);
        }
        this.updateLI = true;
    }

    private final void addLaunchingItem(MissileLaunchingItem LI) {
        if (this.liContainer.containsLaunchingItem(LI) != false) {
            this.updateLaunchingItem(LI);
        } else {
            CallSite li = LI.setWorldSwap(this);
            this.liContainer.addLaunchingItem(li);
        }
    }

    /*
     * WARNING - void declaration
     */
    public final void deleteLaunchingItem(@NotNull List<? extends MissileLaunchingItem> deleteLaunchingItems) {
        Collection collection;
        void $this$mapTo$iv$iv;
        void $this$map$iv;
        /* removed Intrinsics.checkParameterIsNotNull */;
        Iterable iterable = deleteLaunchingItems;
        LIContainer<MissileLaunchingItem, MissileId> lIContainer = this.liContainer;
        boolean $i$f$map = false;
        void var4_5 = $this$map$iv;
        Collection destination$iv$iv = new ArrayList((int)CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        boolean $i$f$mapTo = false;
        CallSite callSite = $this$mapTo$iv$iv.iterator();
        while (((Object)callSite).hasNext() != false) {
            void receiver;
            CallSite item$iv$iv;
            CallSite callSite2 = item$iv$iv = ((Object)callSite).next();
            collection = destination$iv$iv;
            boolean bl = false;
            CallSite callSite3 = MissileId.box-impl(((MissileLaunchingItem)receiver).getMissileId());
            collection.add(callSite3);
        }
        collection = (List)destination$iv$iv;
        lIContainer.removeLaunchingItems(collection);
        this.updateLI = true;
    }

    public final void replaseLaunchingItem(@NotNull MissileLaunchingItem toLI, boolean notFoundError) {
        /* removed Intrinsics.checkParameterIsNotNull */;
        this.liContainer.replaseLaunchingItem(toLI, notFoundError);
        this.updateLI = true;
    }

    public static /* synthetic */ void replaseLaunchingItem$default(TileUYK43_CD tileUYK43_CD, MissileLaunchingItem missileLaunchingItem, boolean bl, int n, Object object) {
        if ((n & 2) != 0) {
            bl = true;
        }
        tileUYK43_CD.replaseLaunchingItem(missileLaunchingItem, bl);
    }

    public final void updateLaunchingItem(@NotNull List<? extends MissileLaunchingItem> LLI) {
        /* removed Intrinsics.checkParameterIsNotNull */;
        CallSite callSite = LLI.iterator();
        while (((Object)callSite).hasNext() != false) {
            MissileLaunchingItem aLLI = (MissileLaunchingItem)((Object)((Object)callSite).next());
            this.updateLaunchingItem(aLLI);
        }
        this.updateLI = true;
    }

    private final void updateLaunchingItem(MissileLaunchingItem LI) {
        CallSite callSite = TileUYK43_CD.getLaunchingItemByMissileId--F96kBE$default(this, LI.getMissileId(), false, 2, null);
        if (callSite == null) {
            return;
        }
        CallSite realLI = callSite;
        realLI = LI.updateToLI(((Object)realLI));
        TileUYK43_CD.replaseLaunchingItem$default(this, ((Object)realLI), false, 2, null);
        this.upLLI(((Object)realLI));
    }

    /*
     * WARNING - void declaration
     */
    public final void updateLIToAssign(@NotNull Set<MissileId> missileIds, @Nullable LaunchableMissileType missileType) {
        /* removed Intrinsics.checkParameterIsNotNull */;
        CallSite callSite = missileIds.iterator();
        while (((Object)callSite).hasNext() != false) {
            void realLI;
            CallSite missileId = ((MissileId)((Object)((Object)callSite).next())).unbox-impl();
            if (missileType != null && this.getStackSize(missileType) <= 0) continue;
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            if (TileUYK43_CD.getLaunchingItemByMissileId--F96kBE$default(this, missileId, false, 2, null) == null) {
                Object cfr_ignored_0 = objectRef.element;
                continue;
            }
            objectRef.element = objectRef.element;
            logger.trace(((Object)((Object)((Object)((Object)((Object)new StringBuilder().append("assign ")).append(missileType)).append(" for ")).append(((Object)((MissileLaunchingItem)realLI.element).idAndHash()))).toString()));
            if (missileType == null) {
                int gunLIId = this.getNextGunLIId();
                MissileLaunchingItemViewOfGunLI missileLaunchingItemViewOfGunLI = new MissileLaunchingItemViewOfGunLI((MissileTarget)((Object)((MissileLaunchingItem)realLI.element).getTarget()), (int)missileId, false, gunLIId, null);
                void var12_12 = realLI;
                boolean bl = false;
                boolean bl2 = false;
                MissileLaunchingItemViewOfGunLI it = missileLaunchingItemViewOfGunLI;
                boolean bl3 = false;
                it.setTileCD$ASM__1_7_10_(this);
                MissileLaunchingItemViewOfGunLI missileLaunchingItemViewOfGunLI2 = missileLaunchingItemViewOfGunLI;
                var12_12.element = missileLaunchingItemViewOfGunLI2;
                ((Object)this.gunLI.getContainer()).addLaunchingItem(new GunLaunchingItem((MissileTarget)((Object)((MissileLaunchingItem)realLI.element).getTarget()), gunLIId, false, null));
                ((Object)((Object)this.gunLI.getContainer()).getOnRemove()).invoke((Function1)((Function1)new Function1<GunLaunchingItem, Unit>(this, gunLIId, (Ref.ObjectRef)realLI){
                    final /* synthetic */ TileUYK43_CD this$0;
                    final /* synthetic */ int $gunLIId;
                    final /* synthetic */ Ref.ObjectRef $realLI;

                    public final void invoke(@NotNull GunLaunchingItem it) {
                        /* removed Intrinsics.checkParameterIsNotNull */;
                        if (GunLIId.equals-impl0(it.getGunLIId(), this.$gunLIId) != false) {
                            this.this$0.deleteLaunchingItem(((Object)CollectionsKt.listOf(((MissileLaunchingItem)this.$realLI.element))));
                        }
                    }
                    {
                        this.this$0 = tileUYK43_CD;
                        this.$gunLIId = n;
                        this.$realLI = objectRef;
                        super(1);
                    }
                }));
            } else {
                if (((Object)((MissileLaunchingItem)realLI.element).getPhase()).isAfter(MissileLaunchItemPhase.Standby) == false) {
                    ((MissileLaunchingItem)realLI.element).setMissile(missileType);
                }
                realLI.element = Intrinsics.areEqual(missileType, MissileType.TcTM) != false ? (MissileLaunchingItem)new MissileLaunchingItemTcTM((MissileLaunchingItem)realLI.element) : new MissileLaunchingItem((MissileLaunchingItem)realLI.element);
            }
            TileUYK43_CD.replaseLaunchingItem$default(this, ((MissileLaunchingItem)realLI.element), false, 2, null);
            this.upLLI(((MissileLaunchingItem)realLI.element));
        }
        this.updateLI = true;
    }

    public final void updateLIToCancel(@NotNull Set<MissileId> missileIds) {
        /* removed Intrinsics.checkParameterIsNotNull */;
        CallSite removeds = this.liContainer.removeLaunchingItems(missileIds);
        logger.trace(((Object)((Object)((Object)new StringBuilder().append("cancel launch: ")).append(((Object)CollectionsKt.joinToString$default(((Iterable)((Object)removeds)), null, null, null, 0, null, updateLIToCancel.1.INSTANCE, 31, null)))).toString()));
        this.updateLI = true;
    }

    public final void updateLIToDestroy(@NotNull Set<MissileId> missileIds) {
        /* removed Intrinsics.checkParameterIsNotNull */;
        CallSite callSite = missileIds.iterator();
        while (((Object)callSite).hasNext() != false) {
            CallSite item;
            CallSite missileId = ((MissileId)((Object)((Object)callSite).next())).unbox-impl();
            if (TileUYK43_CD.getLaunchingItemByMissileId--F96kBE$default(this, missileId, false, 2, null) == null) {
                continue;
            }
            logger.trace(((Object)((Object)((Object)new StringBuilder().append("manual destry: ")).append(((Object)((Object)item).idAndHash()))).toString()));
            ((Object)item).destroy();
            this.upLLI(((Object)item));
        }
    }

    public final void cleanLaunchingItems() {
        CallSite remove2 = this.liContainer.removeLaunchingItemIf(cleanLaunchingItems.remove.1.INSTANCE);
        logger.trace(((Object)((Object)((Object)new StringBuilder().append("clean: ")).append(((Object)CollectionsKt.joinToString$default(((Iterable)((Object)remove2)), null, null, null, 0, null, cleanLaunchingItems.1.INSTANCE, 31, null)))).toString()));
        this.updateLI = true;
    }

    public final void salvo(@NotNull Set<MissileId> missileIds) {
        /* removed Intrinsics.checkParameterIsNotNull */;
        CallSite callSite = missileIds.iterator();
        while (((Object)callSite).hasNext() != false) {
            CallSite item;
            CallSite missileId = ((MissileId)((Object)((Object)callSite).next())).unbox-impl();
            if (TileUYK43_CD.getLaunchingItemByMissileId--F96kBE$default(this, missileId, false, 2, null) == null) {
                continue;
            }
            this.addLaunchingItem((MissileLaunchingItem)((Object)((Object)item).salvoClone-S630tdw(this.getNextMissileId())));
        }
    }

    public final void upLLI(@NotNull MissileLaunchingItem LI) {
        /* removed Intrinsics.checkParameterIsNotNull */;
        logger.trace(((Object)((Object)((Object)new StringBuilder().append("upLLI: ")).append(((Object)LI.toStringWithHash()))).toString()));
        boolean bl = false;
        Set removeLIs = new LinkedHashSet();
        CallSite callSite = this.upLLI.iterator();
        while (((Object)callSite).hasNext() != false) {
            MissileLaunchingItem li = (MissileLaunchingItem)((Object)((Object)callSite).next());
            if (MissileId.equals-impl0(li.getMissileId(), LI.getMissileId()) == false) continue;
            MissileLaunchingItem missileLaunchingItem = li;
            /* removed Intrinsics.checkExpressionValueIsNotNull */;
            removeLIs.add(missileLaunchingItem);
        }
        this.upLLI.removeAll(removeLIs);
        this.upLLI.add(LI);
        this.updateLI = true;
    }

    public final boolean fireOfCan(@NotNull Function1<? super MissileLaunchingItem, Boolean> fireIf) {
        /* removed Intrinsics.checkParameterIsNotNull */;
        boolean isThereCannotHitTarget = false;
        CallSite callSite = ((Object)this.getListLaunchingItem()).iterator();
        while (((Object)callSite).hasNext() != false) {
            MissileLaunchingItem LI = (MissileLaunchingItem)((Object)((Object)callSite).next());
            if (LI.isTracking() == false || Intrinsics.areEqual(LI.getMissileType(), MissileType.NONE) != false || LI.getPhase() != MissileLaunchItemPhase.Standby || ((Boolean)((Object)fireIf.invoke(LI))).booleanValue() == false) continue;
            if (!this.canHitTargetEntity(LI)) {
                isThereCannotHitTarget = true;
                continue;
            }
            Logger.trace(((Object)((Object)((Object)new StringBuilder().append("request fire ")).append(((Object)LI.toStringWithHash()))).toString()));
            CallSite callSite2 = LI.getTarget();
            if (callSite2 instanceof MissileTargetEntity) {
                if (this.getRadarAccess().containsEntityByTrack(LI.getTrackNumber()) == false) continue;
                this.addRequestLaunch(LI);
                continue;
            }
            if (!(callSite2 instanceof MissileTargetPosition)) continue;
            this.addRequestLaunch(LI);
        }
        return isThereCannotHitTarget;
    }

    public static /* synthetic */ boolean fireOfCan$default(TileUYK43_CD tileUYK43_CD, Function1 function1, int n, Object object) {
        if ((n & 1) != 0) {
            function1 = fireOfCan.1.INSTANCE;
        }
        return (boolean)tileUYK43_CD.fireOfCan(function1);
    }

    private final boolean canHitTargetEntity(MissileLaunchingItem LI) {
        ASMDebug this_$iv = ASMDebug.INSTANCE;
        boolean $i$f$addTargetLimitFree = false;
        if (this_$iv.getAddTargetLimitFreeEnabled() != false) {
            boolean bl = false;
            return true;
        }
        if (!(LI.getTarget() instanceof MissileTargetEntity)) {
            return true;
        }
        CallSite callSite = ((Object)this.getErAccess()).getEntityDataFromTrack(((Object)((MissileTargetEntity)((Object)LI.getTarget())).getTarget()).getTrNo());
        if (callSite == null) {
            return false;
        }
        CallSite targetEntity = callSite;
        CallSite cdResult = this.canHitTargetEntityByMissileWhenLaunch(((Object)targetEntity), ((Object)KotlinUtil.getCenterPos(this)), ((Object)LI.getMissileType()));
        return cdResult == CDResult.OK;
    }

    public final void setListLunchingItem(@NotNull List<? extends MissileLaunchingItem> LLI) {
        /* removed Intrinsics.checkParameterIsNotNull */;
        this.liContainer.clear();
        this.addLaunchingItem(LLI);
    }

    private final boolean addRequestLaunch(MissileLaunchingItem LI) {
        if (this.getStackSize(((Object)LI.getLaunchingItemWeaponType())) > 0) {
            CallSite lri = LI.setWorldSwap(this);
            this.updateLI = true;
            return (boolean)this.listWaitLaunch.add(MissileId.box-impl(((Object)lri).getMissileId()));
        }
        return false;
    }

    public final void launchSer-X-OsdEY(@NotNull TileVLS tileV, int missileID, @NotNull Vec3D term, int Cell, @Nullable LaunchableMissileType type) {
        /* removed Intrinsics.checkParameterIsNotNull */;
        /* removed Intrinsics.checkParameterIsNotNull */;
        CallSite LI = TileUYK43_CD.getLaunchingItemByMissileId--F96kBE$default(this, missileID, false, 2, null);
        boolean bl = false;
        boolean bl2 = false;
        bl2 = false;
        boolean bl3 = false;
        if (LI == null) {
            boolean bl4 = false;
            String string = "Required value was null.";
            throw (Throwable)new IllegalArgumentException((String)((Object)string.toString()));
        }
        CallSite callSite = tileV.mqiLaunchSer-Ttx_98w(this, ((Object)LI), missileID, term, Cell, type);
        if (callSite == null) {
            Intrinsics.throwNpe();
        }
        CallSite missile = callSite;
        ((Object)LI).setLaunched(((Object)missile));
        this.upLLI(((Object)LI));
        MissileUpdateItem updateItem = new MissileUpdateItem((EntityMissile)((Object)missile), term);
        Map map = this.listMissiles;
        CallSite callSite2 = ((Object)missile).func_110124_au();
        /* removed Intrinsics.checkExpressionValueIsNotNull */;
        map.put(callSite2, updateItem);
        logger.info(((Object)((Object)((Object)((Object)((Object)new StringBuilder().append("(ser)Registered Missile(pos): MissileItem. ")).append(((Object)MissileId.toString-impl(((Object)missile).getMissileID())))).append(' ')).append(((Object)missile).func_145782_y())).toString()));
        this.sendToLoadingPlayers(PacketHandlerASM.INSTANCE, new RegDelMissileMessage(this, (EntityMissile)((Object)missile), term, true));
        this.sendToLoadingPlayers(PacketHandlerASM.INSTANCE, new MissileLaunchedMessage(tileV, missileID, (int)((Object)missile).func_145782_y(), Cell, type, null));
        this.updateLI = true;
    }

    public final void launchSer-z0bKyrA(@NotNull TileVLS tileV, int missileID, @NotNull ServerRadarEntityData TargetEntity, int Cell, @Nullable LaunchableMissileType type) {
        /* removed Intrinsics.checkParameterIsNotNull */;
        /* removed Intrinsics.checkParameterIsNotNull */;
        CallSite LI = TileUYK43_CD.getLaunchingItemByMissileId--F96kBE$default(this, missileID, false, 2, null);
        boolean bl = false;
        boolean bl2 = false;
        bl2 = false;
        boolean bl3 = false;
        if (LI == null) {
            boolean bl4 = false;
            String string = "Required value was null.";
            throw (Throwable)new IllegalArgumentException((String)((Object)string.toString()));
        }
        CallSite callSite = tileV.mqiLaunchSer-03igQTk(this, ((Object)LI), missileID, TargetEntity, Cell, type);
        if (callSite == null) {
            Intrinsics.throwNpe();
        }
        CallSite missile = callSite;
        ((Object)LI).setLaunched(((Object)missile));
        this.upLLI(((Object)LI));
        this.updateLI = true;
        MissileUpdateItem updateItem = new MissileUpdateItem((EntityMissile)((Object)missile), (Vec3D)((Object)TargetEntity.getEntityPos()));
        Map map = this.listMissiles;
        CallSite callSite2 = ((Object)missile).func_110124_au();
        /* removed Intrinsics.checkExpressionValueIsNotNull */;
        map.put(callSite2, updateItem);
        ((Object)this.getListTargetEntity()).put(Integer.valueOf(((Object)missile).func_145782_y()), TargetEntity);
        logger.info(((Object)((Object)((Object)((Object)((Object)new StringBuilder().append("(ser)Registered Missile(Tar): MissileItem. ")).append(((Object)MissileId.toString-impl(((Object)missile).getMissileID())))).append(' ')).append(((Object)missile).func_145782_y())).toString()));
        this.sendToLoadingPlayers(PacketHandlerASM.INSTANCE, new RegDelMissileMessage(this, (EntityMissile)((Object)missile), (Vec3D)((Object)TargetEntity.getEntityPos()), true));
        this.sendToLoadingPlayers(PacketHandlerASM.INSTANCE, new MissileLaunchedMessage(tileV, missileID, (int)((Object)missile).func_145782_y(), Cell, type, null));
        this.updateLI = true;
    }

    public final void registerMissileCli(@NotNull EntityMissile missile, @NotNull Vec3D targetPos) {
        /* removed Intrinsics.checkParameterIsNotNull */;
        /* removed Intrinsics.checkParameterIsNotNull */;
        MissileUpdateItem updateItem = new MissileUpdateItem(missile, targetPos);
        if (this.listMissiles.put(missile.func_110124_au(), updateItem) != null) {
            logger.info(((Object)((Object)((Object)((Object)((Object)new StringBuilder().append("(cli)Registered Missile: MissileItem. ")).append(((Object)MissileId.toString-impl(missile.getMissileID())))).append(' ')).append(missile.func_110124_au())).toString()));
        }
    }

    @SideOnly(value=Side.CLIENT)
    public final void registerMissileCli(@NotNull EntityMissile missile, @NotNull ClientRadarEntityData target) {
        /* removed Intrinsics.checkParameterIsNotNull */;
        /* removed Intrinsics.checkParameterIsNotNull */;
        MissileUpdateItem updateItem = new MissileUpdateItem(missile, (Vec3D)((Object)target.getEntityPos()));
        Map map = this.listMissiles;
        CallSite callSite = missile.func_110124_au();
        /* removed Intrinsics.checkExpressionValueIsNotNull */;
        map.put(callSite, updateItem);
        ((Object)this.getListTargetEntityClient()).put(Integer.valueOf(missile.func_145782_y()), target);
        logger.info(((Object)((Object)((Object)((Object)((Object)new StringBuilder().append("(cli)Registered Missile: MissileItem. ")).append(((Object)MissileId.toString-impl(missile.getMissileID())))).append(' ')).append(missile.func_110124_au())).toString()));
    }

    public final void unregisterMissileSer(@NotNull EntityMissile missile) {
        /* removed Intrinsics.checkParameterIsNotNull */;
        if (this.unregisterMissile(this.listMissiles, missile)) {
            ServerRadarEntityData target;
            if (missile.getTargettype() == TargetType.Entity && (target = (ServerRadarEntityData)((Object)((Object)this.getListTargetEntity()).get(Integer.valueOf(missile.func_145782_y())))) != null) {
                TileSPG62 TS;
                CallSite callSite = ((Object)this.getListSPG()).iterator();
                while (((Object)callSite).hasNext() != false && (TS = (TileSPG62)((Object)((Object)callSite).next())).removeTerm(target) == false) {
                }
            }
            ((Object)this.getListTargetEntity()).remove(Integer.valueOf(missile.func_145782_y()));
            logger.info(((Object)((Object)((Object)((Object)((Object)new StringBuilder().append("(ser)Unregistered Missile: MissileItem. ")).append(((Object)MissileId.toString-impl(missile.getMissileID())))).append(' ')).append(missile.func_110124_au())).toString()));
        }
    }

    public final void unregisterMissileCli(@NotNull EntityMissile missile) {
        /* removed Intrinsics.checkParameterIsNotNull */;
        if (this.unregisterMissile(this.listMissiles, missile)) {
            ((Object)this.getListTargetEntityClient()).remove(Integer.valueOf(missile.func_145782_y()));
            logger.info(((Object)((Object)((Object)((Object)((Object)new StringBuilder().append("(cli)Unregistered Missile: MissileItem. ")).append(((Object)MissileId.toString-impl(missile.getMissileID())))).append(' ')).append(missile.func_110124_au())).toString()));
        }
    }

    /*
     * WARNING - void declaration
     */
    public final void updateMissileTargetPoint(@NotNull EntityMissile missileEntity) {
        block1: {
            block0: {
                void targetPosZ;
                void targetPosY;
                void targetPosX;
                /* removed Intrinsics.checkParameterIsNotNull */;
                MissileUpdateItem updateItem = (MissileUpdateItem)((Object)this.listMissiles.get(missileEntity.func_110124_au()));
                if (updateItem == null) break block0;
                CallSite callSite = this.updateMissileTargetPoint(updateItem, null);
                if (callSite == null) break block1;
                CallSite callSite2 = callSite;
                boolean bl = false;
                boolean bl2 = false;
                CallSite $dstr$targetPosX$targetPosY$targetPosZ$speed = callSite2;
                boolean bl3 = false;
                CallSite callSite3 = ((Object)$dstr$targetPosX$targetPosY$targetPosZ$speed).component1();
                CallSite callSite4 = ((Object)$dstr$targetPosX$targetPosY$targetPosZ$speed).component2();
                CallSite callSite5 = ((Object)$dstr$targetPosX$targetPosY$targetPosZ$speed).component3();
                CallSite speed = ((Object)$dstr$targetPosX$targetPosY$targetPosZ$speed).component4();
                logger.info(((Object)((Object)((Object)((Object)((Object)((Object)((Object)((Object)((Object)((Object)((Object)((Object)((Object)((Object)((Object)((Object)((Object)((Object)((Object)((Object)new StringBuilder().append("(ASM) MissileItem")).append(((Object)MissileId.toString-impl(((Object)updateItem.getMissile()).getMissileID())))).append(" UpdateTargetPoint From MissileItem. ")).append('[')).append(((int)targetPosX))).append(", ")).append(((int)targetPosY))).append(", ")).append(((int)targetPosZ))).append("] ")).append("CTime=")).append(updateItem.getTimeToCollision())).append(" Interval=")).append(updateItem.getInterval())).append(' ')).append("MissileAge=")).append(((Object)updateItem.getMissile()).getEntityAge())).append(" SPD:")).append(speed)).toString()));
                break block1;
            }
            MissileUpdateItem missileUpdateItem = (MissileUpdateItem)((Object)this.listMissiles.remove(missileEntity.func_110124_au()));
            if (missileUpdateItem == null) break block1;
            MissileUpdateItem missileUpdateItem2 = missileUpdateItem;
            boolean bl = false;
            boolean bl4 = false;
            MissileUpdateItem $this$apply = missileUpdateItem2;
            boolean bl5 = false;
            $this$apply.destroy();
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * WARNING - void declaration
     */
    @Nullable
    public final PosSpeed updateMissileTargetPoint(@NotNull MissileUpdateItem MUI, @Nullable List<EntityMissile> unregistlistMissiles) {
        /* removed Intrinsics.checkParameterIsNotNull */;
        Closeable closeable = new NanBlocker((String)((Object)((Object)((Object)((Object)new StringBuilder().append("updateMissileTargetPoint(")).append(MUI)).append(')')).toString()));
        boolean bl = false;
        Throwable throwable = null;
        try {
            int elapsedTime;
            void spd;
            ServerRadarEntityData target;
            CallSite age;
            CallSite missile;
            NanBlocker nan;
            block23: {
                block22: {
                    nan = (NanBlocker)closeable;
                    boolean bl2 = false;
                    missile = MUI.getMissile();
                    age = ((Object)missile).getEntityAge();
                    target = (ServerRadarEntityData)((Object)((Object)this.getListTargetEntity()).get(Integer.valueOf(((Object)missile).func_145782_y())));
                    if (target == null) break block22;
                    if (target.getStatus() == RadarEntityStatus.Found) break block23;
                    World world = ((EntityMissile)((Object)missile)).field_70170_p;
                    /* removed Intrinsics.checkExpressionValueIsNotNull */;
                    if (world.func_82737_E() - target.getNotFoundAt() <= (long)100) break block23;
                }
                ASMDebug this_$iv = ASMDebug.INSTANCE;
                boolean $i$f$missileChatLog = false;
                if (this_$iv.getMissileChatLogEnabled() != false) {
                    boolean bl3 = false;
                    StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                    String string = "#### MissileItem.%d Exploded by WCS. Because Target is lost. At[x:%.2f,y: %.2f,z: %.2f]";
                    Object[] objectArray = new Object[]{MissileId.box-impl(((Object)missile).getMissileID()), Double.valueOf(((EntityMissile)((Object)missile)).field_70165_t), Double.valueOf(((EntityMissile)((Object)missile)).field_70163_u), Double.valueOf(((EntityMissile)((Object)missile)).field_70161_v)};
                    Tool tool = Tool.INSTANCE;
                    boolean bl4 = false;
                    CallSite callSite = String.format(string, (Object[])Arrays.copyOf((Object[])objectArray, objectArray.length));
                    /* removed Intrinsics.checkExpressionValueIsNotNull */;
                    CallSite callSite2 = callSite;
                    tool.sendChatMessage(((Object)callSite2));
                }
                if (unregistlistMissiles == null) {
                    ((Object)missile).explodeAndDeadDestroy();
                } else {
                    ((Object)missile).explodeAndDeadDestroyWithoutUnregister();
                    unregistlistMissiles.add(missile);
                }
                PosSpeed posSpeed = null;
                return posSpeed;
            }
            CallSite worldTime = this.getRadarWorld().func_82737_E();
            Function4<Integer, Vec3D, Double, Boolean, PosSpeed> $fun$createResult$2 = new Function4<Integer, Vec3D, Double, Boolean, PosSpeed>((EntityMissile)((Object)missile), nan, (long)worldTime, this, MUI, unregistlistMissiles){
                final /* synthetic */ EntityMissile $missile;
                final /* synthetic */ NanBlocker $nan;
                final /* synthetic */ long $worldTime;
                final /* synthetic */ TileUYK43_CD this$0;
                final /* synthetic */ MissileUpdateItem $MUI$inlined;
                final /* synthetic */ List $unregistlistMissiles$inlined;
                {
                    this.$missile = entityMissile;
                    this.$nan = nanBlocker;
                    this.$worldTime = l;
                    this.this$0 = tileUYK43_CD;
                    this.$MUI$inlined = missileUpdateItem;
                    this.$unregistlistMissiles$inlined = list;
                    super(4);
                }

                @Nullable
                public final PosSpeed invoke(int elapsedTime, @NotNull Vec3D distance, double spd, boolean ignoreFlag) {
                    double tY;
                    double tZ;
                    double tX;
                    block20: {
                        block19: {
                            String string;
                            NanBlocker nanBlocker;
                            double $this$nanBlocking$iv;
                            Intrinsics.checkParameterIsNotNull((Object)distance, (String)"distance");
                            this.$MUI$inlined.setTimeToCollision(elapsedTime);
                            tX = distance.x + this.$missile.field_70165_t;
                            tZ = distance.z + this.$missile.field_70161_v;
                            tY = distance.y + this.$missile.field_70163_u;
                            double d = tX;
                            NanBlocker.Companion companion = NanBlocker.Companion;
                            NanBlocker blocker$iv = this.$nan;
                            boolean $i$f$nanBlocking = false;
                            double d2 = $this$nanBlocking$iv;
                            boolean bl = false;
                            boolean bl2 = false;
                            double $this$apply$iv = d2;
                            boolean bl3 = false;
                            double d3 = $this$apply$iv;
                            boolean bl4 = false;
                            if (Double.isNaN(d3)) {
                                nanBlocker = blocker$iv;
                                boolean bl5 = false;
                                string = "tX(elapsedTime=" + elapsedTime + ')';
                                Thread thread = Thread.currentThread();
                                Intrinsics.checkExpressionValueIsNotNull((Object)thread, (String)"Thread.currentThread()");
                                StackTraceElement stackTraceElement = thread.getStackTrace()[1];
                                Intrinsics.checkExpressionValueIsNotNull((Object)stackTraceElement, (String)"Thread.currentThread().stackTrace[1]");
                                nanBlocker.nan(string, stackTraceElement);
                            }
                            $this$nanBlocking$iv = tZ;
                            companion = NanBlocker.Companion;
                            blocker$iv = this.$nan;
                            $i$f$nanBlocking = false;
                            d2 = $this$nanBlocking$iv;
                            bl = false;
                            bl2 = false;
                            $this$apply$iv = d2;
                            bl3 = false;
                            d3 = $this$apply$iv;
                            bl4 = false;
                            if (Double.isNaN(d3)) {
                                nanBlocker = blocker$iv;
                                boolean bl6 = false;
                                string = "tZ(elapsedTime=" + elapsedTime + ')';
                                Thread thread = Thread.currentThread();
                                Intrinsics.checkExpressionValueIsNotNull((Object)thread, (String)"Thread.currentThread()");
                                StackTraceElement stackTraceElement = thread.getStackTrace()[1];
                                Intrinsics.checkExpressionValueIsNotNull((Object)stackTraceElement, (String)"Thread.currentThread().stackTrace[1]");
                                nanBlocker.nan(string, stackTraceElement);
                            }
                            $this$nanBlocking$iv = tY;
                            companion = NanBlocker.Companion;
                            blocker$iv = this.$nan;
                            $i$f$nanBlocking = false;
                            d2 = $this$nanBlocking$iv;
                            bl = false;
                            bl2 = false;
                            $this$apply$iv = d2;
                            bl3 = false;
                            d3 = $this$apply$iv;
                            bl4 = false;
                            if (Double.isNaN(d3)) {
                                nanBlocker = blocker$iv;
                                boolean bl7 = false;
                                string = "tY(elapsedTime=" + elapsedTime + ')';
                                Thread thread = Thread.currentThread();
                                Intrinsics.checkExpressionValueIsNotNull((Object)thread, (String)"Thread.currentThread()");
                                StackTraceElement stackTraceElement = thread.getStackTrace()[1];
                                Intrinsics.checkExpressionValueIsNotNull((Object)stackTraceElement, (String)"Thread.currentThread().stackTrace[1]");
                                nanBlocker.nan(string, stackTraceElement);
                            }
                            if (ignoreFlag) break block19;
                            if (this.$MUI$inlined.getFlag()) break block20;
                        }
                        if (this.$MUI$inlined.getTimeToCollision() >= 300) {
                            tY += 100.0;
                        } else if (this.$MUI$inlined.getTimeToCollision() >= 150) {
                            tY += 10.0;
                        } else {
                            this.$MUI$inlined.setFlag(true);
                        }
                    }
                    if (tY <= (double)-400) {
                        if (this.$MUI$inlined.getYLessThanMinus400At() == -1L) {
                            this.$MUI$inlined.setYLessThanMinus400At(this.$worldTime);
                            TileUYK43_CD.access$getLogger$cp().info(" TargetPoint update. But tY<=-400. So canceled.");
                        } else if (this.$worldTime - this.$MUI$inlined.getYLessThanMinus400At() >= (long)100) {
                            this.$MUI$inlined.setYLessThanMinus400At(this.$worldTime);
                            if (this.$unregistlistMissiles$inlined == null) {
                                this.$missile.explodeAndDeadDestroy();
                            } else {
                                this.$missile.explodeAndDeadDestroyWithoutUnregister();
                                this.$unregistlistMissiles$inlined.add(this.$missile);
                            }
                            TileUYK43_CD.access$getLogger$cp().info(" TargetPoint update. But tY<=-400 for long time. So exploded.");
                        } else {
                            TileUYK43_CD.access$getLogger$cp().info(" TargetPoint update. But tY<=-400. So canceled.");
                        }
                        return null;
                    }
                    if (tY <= 0.0) {
                        TileUYK43_CD.access$getLogger$cp().info(" TargetPoint update. But tY<=0. So Canceled.");
                    } else {
                        this.$missile.setTargetPos(tX, tY, tZ);
                        this.$MUI$inlined.setTargetPos(new Vec3D(tX, tY, tZ), this.this$0);
                    }
                    this.$MUI$inlined.setYLessThanMinus400At(-1L);
                    this.$MUI$inlined.setSpeedAtCollision(spd);
                    return new PosSpeed(tX, tY, tZ, spd);
                }

                public static /* synthetic */ PosSpeed invoke$default(updateMissileTargetPoint$$inlined$use$lambda$1 var0, int n, Vec3D vec3D, double d, boolean bl, int n2, Object object) {
                    if ((n2 & 8) != 0) {
                        bl = false;
                    }
                    return var0.invoke(n, vec3D, d, bl);
                }
            };
            int missileAgeOffset = 0;
            CallSite msType = ((Object)missile).getMissileType();
            CallSite acceleration = ((Object)missile).getAcceleration();
            reference var24_28 = ((Object)missile).getSpeed() - MissileTypeKt.predictedSpeed(((Object)((Object)missile).getMissileType()), ((double)((Object)missile).getEntityAge()), ((Object)KotlinUtil.getPos(((Entity)missile))), ((Object)MUI.getTargetPos()));
            int timeStep = 50;
            CallSite launchPos = KotlinUtil.getPos(((Entity)missile));
            CallSite inSpd = ((Object)missile).getSpeed();
            CallSite pos = null;
            pos = MUI.getInterval() == false ? target.realEntityPos(this.getRadarWorld()) : target.getEntityPos();
            CallSite distance = ((Object)pos).minus(((Object)launchPos));
            Ref.DoubleRef doubleRef = new Ref.DoubleRef();
            doubleRef.element = (double)inSpd;
            Ref.DoubleRef spd2 = new Ref.DoubleRef();
            double longLaunch = spd.element + acceleration;
            Ref.DoubleRef longLaunchSquared = new Ref.DoubleRef();
            CallSite callSite = TargetPosCreator.Companion.invoke(target, this.getRadarWorld().func_82737_E(), ((Vec3D)((Object)pos)).x, ((Vec3D)((Object)pos)).z, ((Object)KotlinUtil.getPos(((Entity)missile))), age, nan);
            if (callSite == null) {
                throw (Throwable)new IllegalStateException("CantPredict when update missile point");
            }
            CallSite creator = callSite;
            for (elapsedTime = timeStep + missileAgeOffset; elapsedTime <= 1000; elapsedTime += timeStep) {
                distance = ((Object)creator).distanceAt(elapsedTime);
                spd2.element = (double)(MissileTypeKt.predictedSpeed(((Object)msType), ((double)(age + elapsedTime - missileAgeOffset)), ((Object)KotlinUtil.getPos(((Entity)missile))), ((Object)MUI.getTargetPos())) + var24_28);
                longLaunchSquared.element = (longLaunch += (spd.element + spd2.element) * (double)(timeStep / 2)) * longLaunch;
                if (((Object)distance).getNormPow2() < longLaunchSquared.element) {
                    Ref.IntRef intRef = new Ref.IntRef();
                    intRef.element = elapsedTime - timeStep;
                    Ref.DoubleRef doubleRef2 = new Ref.DoubleRef();
                    doubleRef2.element = longLaunch - (spd.element + spd2.element) * (double)(timeStep / 2);
                    boolean bl5 = false;
                    int n = 0;
                    n = 0;
                    int n2 = timeStep;
                    while (n < n2) {
                        void elapsedTime2;
                        void longLaunch2;
                        void elapsedTime22;
                        int it = n++;
                        boolean bl6 = false;
                        CallSite distance2 = ((Object)creator).distanceAt(elapsedTime22.element);
                        spd2.element = (double)MissileTypeKt.predictedSpeed(((Object)((Object)missile).getMissileType()), ((double)((Object)missile).getEntityAge()), ((Object)KotlinUtil.getPos(((Entity)missile))), ((Object)MUI.getTargetPos()));
                        longLaunch2.element += (spd.element + spd2.element) / (double)2;
                        longLaunchSquared.element = longLaunch2.element * longLaunch2.element;
                        if (((Object)distance2).getNormPow2() < longLaunchSquared.element) {
                            TileUYK43_CD tileUYK43_CD = this;
                            boolean bl7 = false;
                            boolean bl8 = false;
                            TileUYK43_CD $this$run = tileUYK43_CD;
                            boolean bl9 = false;
                            CallSite distance3 = ((Object)creator).distanceAt(((double)elapsedTime22.element - 0.5));
                            double longLaunch3 = longLaunch2.element - spd.element * 0.5;
                            double longLaunchSquared2 = longLaunch3 * longLaunch3;
                            boolean isRoundDown = ((Object)distance3).getNormPow2() < longLaunchSquared2;
                            if (isRoundDown) {
                                --elapsedTime22.element;
                                distance2 = ((Object)creator).distanceAt(elapsedTime22.element);
                            }
                            CallSite result = updateMissileTargetPoint$$inlined$use$lambda$1.invoke$default($fun$createResult$2, elapsedTime22.element, ((Object)distance2), spd.element, false, 8, null);
                            if (elapsedTime22.element < 200 && MUI.getInterval() > 40) {
                                if (this.addedList.contains(MUI) != false) {
                                    MUI.setInterval(0);
                                } else {
                                    this.upRequestList.add(MUI);
                                    MUI.setInterval(40);
                                }
                            }
                            CallSite callSite3 = result;
                            return callSite3;
                        }
                        spd.element = spd2.element;
                        ++elapsedTime2.element;
                    }
                }
                spd.element = spd2.element;
            }
            CallSite result = $fun$createResult$2.invoke(elapsedTime, ((Object)distance), spd.element, true);
            MUI.setInterval(50);
            CallSite callSite4 = result;
            return callSite4;
        }
        catch (Throwable throwable2) {
            throwable = throwable2;
            throw throwable2;
        }
        finally {
            CloseableKt.closeFinally(closeable, throwable);
        }
    }

    /*
     * WARNING - void declaration
     */
    public final void calcTimeToCollision(@NotNull MissileUpdateItem MUI, double longTarget) {
        /* removed Intrinsics.checkParameterIsNotNull */;
        CallSite missile = MUI.getMissile();
        Object spd = ((Object)missile).getSpeed();
        Object spd2 = 0.0;
        CallSite acceleration = ((Object)missile).getAcceleration();
        reference var11_7 = spd + acceleration;
        Object longLaunchSquared = 0.0;
        double longTargetSquared = longTarget * longTarget;
        reference var18_11 = ((Object)missile).getSpeed() - MissileTypeKt.predictedSpeed(((Object)((Object)missile).getMissileType()), ((double)((Object)missile).getEntityAge()), ((Object)KotlinUtil.getPos(((Entity)missile))), ((Object)MUI.getTargetPos()));
        int timeStep = 50;
        for (int elapsedTime = 50; elapsedTime <= 1000; elapsedTime += timeStep) {
            spd2 = MissileTypeKt.predictedSpeed(((Object)((Object)missile).getMissileType()), ((double)((Object)missile).getEntityAge()), ((Object)KotlinUtil.getPos(((Entity)missile))), ((Object)MUI.getTargetPos())) + var18_11;
            if (longTargetSquared < (longLaunchSquared = (Object)((var11_7 += (spd + spd2) * (double)25) * var11_7))) {
                elapsedTime -= timeStep;
                var11_7 -= spd * (double)timeStep;
                int n = 0;
                int n2 = timeStep;
                while (n < n2) {
                    void dTime;
                    longLaunchSquared = var11_7 * var11_7;
                    if (longTargetSquared < longLaunchSquared) {
                        MUI.setTimeToCollision((elapsedTime + dTime));
                        MUI.setYLessThanMinus400At(-1L);
                        if (elapsedTime < 200 && MUI.getInterval() > 40 && ((Object)MUI.getMissile()).getTargettype() == TargetType.Entity) {
                            MUI.setInterval(0);
                        }
                        MUI.setSpeedAtCollision(spd);
                        return;
                    }
                    var11_7 += spd;
                    ++dTime;
                }
                elapsedTime += timeStep;
                var11_7 += spd * (double)timeStep;
            }
            spd = spd2;
        }
        MUI.setInterval(50);
        MUI.setTimeToCollision(1000);
        MUI.setSpeedAtCollision(spd);
    }

    @NotNull
    public final CDResult canHitTargetEntityByMissileWhenLaunch(@NotNull ServerRadarEntityData target, @NotNull Vec3D pos, @Nullable LaunchableMissileType msType) {
        /* removed Intrinsics.checkParameterIsNotNull */;
        /* removed Intrinsics.checkParameterIsNotNull */;
        return this.canHitTargetEntityByMissileWhenLaunch(target, 0, pos, 0.0, msType, 80);
    }

    @NotNull
    public final CDResult canHitTargetEntityByMissileWhenLaunch(@NotNull ServerRadarEntityData target, int age, @NotNull Vec3D pos, double inSpd, @Nullable LaunchableMissileType msType, int missileAgeOffset) {
        /* removed Intrinsics.checkParameterIsNotNull */;
        /* removed Intrinsics.checkParameterIsNotNull */;
        return (CDResult)((Object)this.canHitTargetEntityByMissileWhenLaunchWithDistance(target, pos, msType, age, inSpd, missileAgeOffset).getFirst());
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @NotNull
    public final Pair<CDResult, Vec3D> canHitTargetEntityByMissileWhenLaunchWithDistance(@NotNull ServerRadarEntityData target, @NotNull Vec3D launchPos, @Nullable LaunchableMissileType msType, int age, double inSpd, int missileAgeOffset) {
        /* removed Intrinsics.checkParameterIsNotNull */;
        /* removed Intrinsics.checkParameterIsNotNull */;
        Closeable closeable = new NanBlocker("");
        boolean bl = false;
        Throwable throwable = null;
        try {
            CallSite callSite;
            NanBlocker nan = (NanBlocker)closeable;
            boolean bl2 = false;
            if (this.getRadarAccess().containsEntityByTrack(target.getTrNo()) == false) {
                CallSite callSite2 = TuplesKt.to(((Object)CDResult.Lost), null);
                return callSite2;
            }
            Object maxFlightLong = 0.0;
            Object minFlightLongSquare = 0.0;
            if (Intrinsics.areEqual(msType, MissileType.NONE) != false) {
                maxFlightLong = MissileType.Companion.getMissilesMaximalFlightLong();
                minFlightLongSquare = MissileType.Companion.getMissilesMinimalFlightLongSquared();
            } else {
                maxFlightLong = MissileTypeKt.getMaxFlightLong(msType);
                minFlightLongSquare = MissileTypeKt.getMinFlightLong(msType) * MissileTypeKt.getMinFlightLong(msType);
            }
            CallSite pos = target.getEntityPos();
            CallSite longTargetBuff = ((Object)((Object)pos).minus(launchPos)).getNormPow2();
            boolean acceleration = false;
            boolean speedDifference = false;
            int timeStep = 100;
            CallSite distance = null;
            Object spd = inSpd;
            Object spd2 = 0.0;
            double longLaunch = spd + (double)acceleration;
            double longLaunchSquared = 0.0;
            if (TargetPosCreator.Companion.invoke(target, this.getRadarWorld().func_82737_E(), ((Vec3D)((Object)pos)).x, ((Vec3D)((Object)pos)).z, launchPos, age, nan) == null) {
                CallSite callSite3 = TuplesKt.to(((Object)CDResult.CantPredict), null);
                return callSite3;
            }
            CallSite creator = callSite;
            double CruisingAlt = ((Vec3D)((Object)pos)).y + longTargetBuff / 50.0 + (double)600;
            for (int elapsedTime = timeStep + missileAgeOffset; longLaunch <= maxFlightLong && elapsedTime <= 1000; elapsedTime += timeStep) {
                distance = ((Object)creator).distanceAt(elapsedTime);
                spd2 = MissileTypeKt.predictedSpeed(msType, (age + elapsedTime - missileAgeOffset), launchPos, ((Object)pos)) + (double)speedDifference;
                longLaunchSquared = (longLaunch += (spd + spd2) * (double)(timeStep / 2)) * longLaunch;
                if (((Object)distance).getNormPow2() < longLaunchSquared && minFlightLongSquare < ((Object)distance).getNormPow2()) {
                    CallSite callSite4 = TuplesKt.to(((Object)CDResult.OK), new Vec3D(((Vec3D)((Object)distance)).x, ((Vec3D)((Object)distance)).y, ((Vec3D)((Object)distance)).z));
                    return callSite4;
                }
                if (longTargetBuff + (double)20 < ((Object)distance).getNormPow2() && 600 < elapsedTime) {
                    CallSite callSite5 = TuplesKt.to(((Object)CDResult.CantImpact), null);
                    return callSite5;
                }
                if (((Object)distance).getNormPow2() < longTargetBuff - (double)2) {
                    longTargetBuff = ((Object)distance).getNormPow2();
                }
                spd = spd2;
            }
            CallSite callSite6 = TuplesKt.to(((Object)CDResult.CantImpact), null);
            return callSite6;
        }
        catch (Throwable throwable2) {
            throwable = throwable2;
            throw throwable2;
        }
        finally {
            CloseableKt.closeFinally(closeable, throwable);
        }
    }

    public static /* synthetic */ Pair canHitTargetEntityByMissileWhenLaunchWithDistance$default(TileUYK43_CD tileUYK43_CD, ServerRadarEntityData serverRadarEntityData, Vec3D vec3D, LaunchableMissileType launchableMissileType, int n, double d, int n2, int n3, Object object) {
        if ((n3 & 8) != 0) {
            n = 0;
        }
        if ((n3 & 0x10) != 0) {
            d = 0.0;
        }
        if ((n3 & 0x20) != 0) {
            n2 = 80;
        }
        return tileUYK43_CD.canHitTargetEntityByMissileWhenLaunchWithDistance(serverRadarEntityData, vec3D, launchableMissileType, n, d, n2);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * WARNING - void declaration
     */
    @Nullable
    public final Pair<PosSpeed, Integer> updateGunTargetPoint(@NotNull TileNavalGun tileNavalGun, @NotNull ServerRadarEntityData target) {
        /* removed Intrinsics.checkParameterIsNotNull */;
        /* removed Intrinsics.checkParameterIsNotNull */;
        Closeable closeable = new NanBlocker((String)((Object)((Object)((Object)((Object)new StringBuilder().append("updateGunTargetPoint(")).append(tileNavalGun)).append(')')).toString()));
        boolean bl = false;
        Throwable throwable = null;
        try {
            int elapsedTime;
            void spd;
            NanBlocker nan = (NanBlocker)closeable;
            boolean bl2 = false;
            int age = 0;
            CallSite launchPos = ((Object)KotlinUtil.getVec(tileNavalGun)).plus(new Vec3D(0.5, (double)tileNavalGun.getGunHeight(), 0.5));
            Function3<Integer, Vec3D, Double, Pair<? extends PosSpeed, ? extends Integer>> $fun$createResult$1 = new Function3<Integer, Vec3D, Double, Pair<? extends PosSpeed, ? extends Integer>>((Vec3D)((Object)launchPos), nan){
                final /* synthetic */ Vec3D $launchPos;
                final /* synthetic */ NanBlocker $nan;

                @Nullable
                public final Pair<PosSpeed, Integer> invoke(int elapsedTime, @NotNull Vec3D distance, double spd) {
                    String string;
                    NanBlocker nanBlocker;
                    double $this$nanBlocking$iv;
                    Intrinsics.checkParameterIsNotNull((Object)distance, (String)"distance");
                    int timeToCollision = elapsedTime;
                    double tX = distance.x + this.$launchPos.x;
                    double tZ = distance.z + this.$launchPos.z;
                    double tY = distance.y + this.$launchPos.y;
                    double d = tX;
                    NanBlocker.Companion companion = NanBlocker.Companion;
                    NanBlocker blocker$iv = this.$nan;
                    boolean $i$f$nanBlocking = false;
                    double d2 = $this$nanBlocking$iv;
                    boolean bl = false;
                    boolean bl2 = false;
                    double $this$apply$iv = d2;
                    boolean bl3 = false;
                    double d3 = $this$apply$iv;
                    boolean bl4 = false;
                    if (Double.isNaN(d3)) {
                        nanBlocker = blocker$iv;
                        boolean bl5 = false;
                        string = "tX(elapsedTime=" + elapsedTime + ')';
                        Thread thread = Thread.currentThread();
                        Intrinsics.checkExpressionValueIsNotNull((Object)thread, (String)"Thread.currentThread()");
                        StackTraceElement stackTraceElement = thread.getStackTrace()[1];
                        Intrinsics.checkExpressionValueIsNotNull((Object)stackTraceElement, (String)"Thread.currentThread().stackTrace[1]");
                        nanBlocker.nan(string, stackTraceElement);
                    }
                    $this$nanBlocking$iv = tZ;
                    companion = NanBlocker.Companion;
                    blocker$iv = this.$nan;
                    $i$f$nanBlocking = false;
                    d2 = $this$nanBlocking$iv;
                    bl = false;
                    bl2 = false;
                    $this$apply$iv = d2;
                    bl3 = false;
                    d3 = $this$apply$iv;
                    bl4 = false;
                    if (Double.isNaN(d3)) {
                        nanBlocker = blocker$iv;
                        boolean bl6 = false;
                        string = "tZ(elapsedTime=" + elapsedTime + ')';
                        Thread thread = Thread.currentThread();
                        Intrinsics.checkExpressionValueIsNotNull((Object)thread, (String)"Thread.currentThread()");
                        StackTraceElement stackTraceElement = thread.getStackTrace()[1];
                        Intrinsics.checkExpressionValueIsNotNull((Object)stackTraceElement, (String)"Thread.currentThread().stackTrace[1]");
                        nanBlocker.nan(string, stackTraceElement);
                    }
                    $this$nanBlocking$iv = tY;
                    companion = NanBlocker.Companion;
                    blocker$iv = this.$nan;
                    $i$f$nanBlocking = false;
                    d2 = $this$nanBlocking$iv;
                    bl = false;
                    bl2 = false;
                    $this$apply$iv = d2;
                    bl3 = false;
                    d3 = $this$apply$iv;
                    bl4 = false;
                    if (Double.isNaN(d3)) {
                        nanBlocker = blocker$iv;
                        boolean bl7 = false;
                        string = "tY(elapsedTime=" + elapsedTime + ')';
                        Thread thread = Thread.currentThread();
                        Intrinsics.checkExpressionValueIsNotNull((Object)thread, (String)"Thread.currentThread()");
                        StackTraceElement stackTraceElement = thread.getStackTrace()[1];
                        Intrinsics.checkExpressionValueIsNotNull((Object)stackTraceElement, (String)"Thread.currentThread().stackTrace[1]");
                        nanBlocker.nan(string, stackTraceElement);
                    }
                    if (tY <= (double)-400) {
                        TileUYK43_CD.access$getLogger$cp().info(" TargetPoint update. But tY<=-400. So canceled.");
                        return null;
                    }
                    if (tY <= 0.0) {
                        TileUYK43_CD.access$getLogger$cp().info(" TargetPoint update. But tY<=0. So Canceled.");
                    }
                    return TuplesKt.to((Object)new PosSpeed(tX, tY, tZ, spd), (Object)timeToCollision);
                }
                {
                    this.$launchPos = vec3D;
                    this.$nan = nanBlocker;
                    super(3);
                }
            };
            int missileAgeOffset = 0;
            boolean acceleration = false;
            int timeStep = 50;
            CallSite inSpd = tileNavalGun.getBulletSpeed();
            CallSite pos = null;
            pos = target.realEntityPos(this.getRadarWorld());
            CallSite distance = ((Object)pos).minus(((Object)launchPos));
            Ref.DoubleRef doubleRef = new Ref.DoubleRef();
            doubleRef.element = (double)inSpd;
            Object spd2 = 0.0;
            double longLaunch = spd.element + (double)acceleration;
            Ref.DoubleRef longLaunchSquared = new Ref.DoubleRef();
            CallSite callSite = TargetPosCreator.Companion.invoke(target, this.getRadarWorld().func_82737_E(), ((Vec3D)((Object)pos)).x, ((Vec3D)((Object)pos)).z, ((Object)launchPos), age, nan);
            if (callSite == null) {
                throw (Throwable)new IllegalStateException("CantPredict when update missile point");
            }
            CallSite creator = callSite;
            for (elapsedTime = timeStep + missileAgeOffset; elapsedTime <= 1000; elapsedTime += timeStep) {
                distance = ((Object)creator).distanceAt(elapsedTime);
                spd2 = tileNavalGun.getBulletSpeed();
                longLaunchSquared.element = (longLaunch += (spd.element + spd2) * (double)(timeStep / 2)) * longLaunch;
                if (((Object)distance).getNormPow2() < longLaunchSquared.element) {
                    Ref.IntRef intRef = new Ref.IntRef();
                    intRef.element = elapsedTime - timeStep;
                    Ref.DoubleRef doubleRef2 = new Ref.DoubleRef();
                    doubleRef2.element = longLaunch - spd.element * (double)timeStep;
                    boolean bl3 = false;
                    int n = 0;
                    n = 0;
                    int n2 = timeStep;
                    while (n < n2) {
                        void longLaunch2;
                        void elapsedTime2;
                        int it = n++;
                        boolean bl4 = false;
                        CallSite distance2 = ((Object)creator).distanceAt(elapsedTime2.element);
                        longLaunch2.element += spd.element;
                        longLaunchSquared.element = longLaunch2.element * longLaunch2.element;
                        if (((Object)distance2).getNormPow2() < longLaunchSquared.element) {
                            TileUYK43_CD tileUYK43_CD = this;
                            boolean bl5 = false;
                            boolean bl6 = false;
                            TileUYK43_CD $this$run = tileUYK43_CD;
                            boolean bl7 = false;
                            CallSite distance3 = ((Object)creator).distanceAt(((double)elapsedTime2.element - 0.5));
                            double longLaunch3 = longLaunch2.element - spd.element * 0.5;
                            double longLaunchSquared2 = longLaunch3 * longLaunch3;
                            boolean isRoundDown = ((Object)distance3).getNormPow2() < longLaunchSquared2;
                            if (isRoundDown) {
                                --elapsedTime2.element;
                                distance2 = ((Object)creator).distanceAt(elapsedTime2.element);
                            }
                            CallSite callSite2 = $fun$createResult$1.invoke(elapsedTime2.element, ((Object)distance2), spd.element);
                            return callSite2;
                        }
                        ++elapsedTime2.element;
                    }
                }
                spd.element = spd2;
            }
            CallSite callSite3 = $fun$createResult$1.invoke(elapsedTime, ((Object)distance), spd.element);
            return callSite3;
        }
        catch (Throwable throwable2) {
            throwable = throwable2;
            throw throwable2;
        }
        finally {
            CloseableKt.closeFinally(closeable, throwable);
        }
    }

    public final void setTerminalPos(double x, double y, double z) {
        this.terminalPos = new Vec3D(x, y, z);
    }

    public final boolean isThereWeapon() {
        boolean bl;
        block3: {
            Iterable $this$any$iv = (Iterable)((Object)this.getTileNavGuns());
            boolean $i$f$any = false;
            if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty() != false) {
                bl = false;
            } else {
                CallSite callSite = $this$any$iv.iterator();
                while (((Object)callSite).hasNext() != false) {
                    CallSite element$iv = ((Object)callSite).next();
                    TileNavalGun it = (TileNavalGun)((Object)element$iv);
                    boolean bl2 = false;
                    if (it.isConectedGunFCS() == false) continue;
                    bl = true;
                    break block3;
                }
                bl = false;
            }
        }
        return bl;
    }

    /*
     * WARNING - void declaration
     */
    public final void handleOnOffVLS() {
        Object usingMissiles;
        Object $this$groupByTo$iv$iv;
        MissileLaunchingItem it;
        CallSite element$iv$iv;
        Iterable $this$filterTo$iv$iv;
        Iterable $this$filter$iv = (Iterable)((Object)this.liContainer.getListLaunchingItem());
        boolean $i$f$filter = false;
        Iterable iterable = $this$filter$iv;
        Object destination$iv$iv = new ArrayList();
        boolean $i$f$filterTo = false;
        CallSite callSite = $this$filterTo$iv$iv.iterator();
        while (((Object)callSite).hasNext() != false) {
            element$iv$iv = ((Object)callSite).next();
            it = (MissileLaunchingItem)((Object)element$iv$iv);
            boolean bl = false;
            if (!(it.getPhase() == MissileLaunchItemPhase.Standby)) continue;
            destination$iv$iv.add(element$iv$iv);
        }
        Iterable $this$groupBy$iv = (List)destination$iv$iv;
        boolean $i$f$groupBy = false;
        $this$filterTo$iv$iv = $this$groupBy$iv;
        destination$iv$iv = new LinkedHashMap();
        boolean $i$f$groupByTo2 = false;
        callSite = $this$groupByTo$iv$iv.iterator();
        while (((Object)callSite).hasNext() != false) {
            Object object;
            element$iv$iv = ((Object)callSite).next();
            it = (MissileLaunchingItem)((Object)element$iv$iv);
            boolean bl = false;
            CallSite key$iv$iv = it.getMissileType();
            Object $this$getOrPut$iv$iv$iv = destination$iv$iv;
            boolean $i$f$getOrPut = false;
            CallSite value$iv$iv$iv = $this$getOrPut$iv$iv$iv.get(key$iv$iv);
            if (value$iv$iv$iv == null) {
                boolean bl2 = false;
                ArrayList answer$iv$iv$iv = new ArrayList();
                $this$getOrPut$iv$iv$iv.put(key$iv$iv, answer$iv$iv$iv);
                object = answer$iv$iv$iv;
            } else {
                object = value$iv$iv$iv;
            }
            List list$iv$iv = (List)object;
            list$iv$iv.add(element$iv$iv);
        }
        $this$groupByTo$iv$iv = usingMissiles = destination$iv$iv;
        boolean destination$iv$iv2 = false;
        CallSite callSite2 = ((Object)$this$groupByTo$iv$iv.entrySet()).iterator();
        while (((Object)callSite2).hasNext() != false) {
            void missile;
            Map.Entry entry;
            Map.Entry $i$f$groupByTo2 = entry = (Map.Entry)((Object)((Object)callSite2).next());
            boolean bl = false;
            $this$groupByTo$iv$iv = (LaunchableMissileType)((Object)$i$f$groupByTo2.getKey());
            $i$f$groupByTo2 = entry;
            bl = false;
            List lis = (List)((Object)$i$f$groupByTo2.getValue());
            if (missile == null || this.getStackSize(((MissileType)missile)) >= lis.size()) continue;
            CallSite callSite3 = lis.iterator();
            while (((Object)callSite3).hasNext() != false) {
                MissileLaunchingItem li = (MissileLaunchingItem)((Object)((Object)callSite3).next());
                li.unsetMissile();
            }
        }
    }

    @Override
    public void func_145839_a(@NotNull NBTTagCompound compound) {
        CallSite mode;
        /* removed Intrinsics.checkParameterIsNotNull */;
        super.func_145839_a(compound);
        CallSite num = compound.func_74762_e("NetChannelNum");
        if (this.link11ChannelNum != num && ((mode = Link11Mode.Companion.getDebugTypeFromInt(compound.func_74762_e("NetMode"))) != Link11Mode.Join || Link11.Companion.addJoinWaiting(num, this) == false)) {
            this.setLink11SettingWithChannelProcess(((Object)mode), num, null, true);
        }
        this.setOperatingMode(((Object)OperatingMode.Companion.getOperatingModeFromInt(compound.func_74762_e("operatingMode"))));
    }

    @Override
    public void func_145841_b(@NotNull NBTTagCompound compound) {
        /* removed Intrinsics.checkParameterIsNotNull */;
        super.func_145841_b(compound);
        compound.func_74768_a("NetMode", this.link11mode.getDebugTypeId());
        compound.func_74768_a("NetChannelNum", this.link11ChannelNum);
        compound.func_74768_a("operatingMode", this.operatingMode.getMemberID());
    }

    @NotNull
    public Packet func_145844_m() {
        NBTTagCompound compound = new NBTTagCompound();
        this.func_145841_b(compound);
        return (Packet)new S35PacketUpdateTileEntity(this.field_145851_c, this.field_145848_d, this.field_145849_e, 1, compound);
    }

    public void onDataPacket(@Nullable NetworkManager net, @NotNull S35PacketUpdateTileEntity pkt) {
        /* removed Intrinsics.checkParameterIsNotNull */;
        CallSite callSite = pkt.func_148857_g();
        /* removed Intrinsics.checkExpressionValueIsNotNull */;
        this.func_145839_a(callSite);
    }

    @Override
    public boolean isJoindChannel() {
        return this.isJoindChannel;
    }

    @Override
    public void setJoindChannel(boolean bl) {
        this.isJoindChannel = bl;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    @NotNull
    public RadarSystemInfo getRadarSysteminfo() {
        if (this.operatingMode == OperatingMode.BMD) {
            CallSite callSite = this.liContainer.getListLaunchingItem();
            boolean bl = false;
            if (((Object)callSite).isEmpty() == false) {
                void $this$mapTo$iv$iv;
                Collection collection;
                MissileLaunchingItem item = (MissileLaunchingItem)((Object)CollectionsKt.single(((Iterable)((Object)this.liContainer.getListLaunchingItem()))));
                CallSite target = ((Object)((Object)item.getTarget()).asServer()).getTarget();
                if (target instanceof ComplexServerRadarEntityData) {
                    collection = (Collection)((Object)((ComplexServerRadarEntityData)((Object)target)).getEntityList());
                } else if (target instanceof SingleServerRadarEntityData) {
                    collection = (Collection)((Object)CollectionsKt.listOf(target));
                } else {
                    throw new NoWhenBranchMatchedException();
                }
                Object $this$map$iv = collection;
                boolean $i$f$map = false;
                Iterable iterable = $this$map$iv;
                Collection destination$iv$iv = new ArrayList((int)CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                boolean $i$f$mapTo = false;
                Object object = $this$mapTo$iv$iv.iterator();
                while (object.hasNext() != false) {
                    void it;
                    CallSite item$iv$iv = object.next();
                    SingleServerRadarEntityData singleServerRadarEntityData = (SingleServerRadarEntityData)((Object)item$iv$iv);
                    Collection collection2 = destination$iv$iv;
                    boolean bl2 = false;
                    CallSite callSite2 = Integer.valueOf(it.getEntityID());
                    collection2.add(callSite2);
                }
                CallSite targetEntityIds = CollectionsKt.toMutableSet(((List)destination$iv$iv));
                CallSite callSite3 = item.getMissile();
                if (callSite3 != null) {
                    $this$map$iv = callSite3;
                    boolean bl3 = false;
                    boolean bl4 = false;
                    Object it = $this$map$iv;
                    boolean bl5 = false;
                    object = (Collection)((Object)targetEntityIds);
                    CallSite callSite4 = Integer.valueOf(it.func_145782_y());
                    boolean bl6 = false;
                    object.add(callSite4);
                }
                IRadarAntenna bmdSPY2 = new IRadarAntenna(this, (Set)((Object)targetEntityIds)){
                    final /* synthetic */ TileUYK43_CD this$0;
                    final /* synthetic */ Set $targetEntityIds;

                    /*
                     * Enabled force condition propagation
                     * Lifted jumps to return sites
                     */
                    public boolean canSeeEntityAt(@NotNull Vec3D pos, @NotNull Entity entity) {
                        /* removed Intrinsics.checkParameterIsNotNull */;
                        /* removed Intrinsics.checkParameterIsNotNull */;
                        if (this.$targetEntityIds.contains(Integer.valueOf(entity.func_145782_y())) == false) return false;
                        TileUYK43_SPY1D tileUYK43_SPY1D = (TileUYK43_SPY1D)((Object)((Object)this.this$0.getSpyPort()).getOtherPeer());
                        if (tileUYK43_SPY1D == null) return false;
                        Object object = tileUYK43_SPY1D.canSeeEntityAt(pos, entity, 1340000.0);
                        if (!object) return false;
                        return true;
                    }
                    {
                        this.this$0 = $outer;
                        this.$targetEntityIds = $captured_local_variable$1;
                    }
                };
                World world = this.field_145850_b;
                /* removed Intrinsics.checkExpressionValueIsNotNull */;
                return new RadarSystemInfo(world, this, this, (List<? extends IRadarAntenna>)((Object)CollectionsKt.plus(this.getListSurfaceRadar(), ((Iterable)((Object)CollectionsKt.listOfNotNull(bmdSPY2))))), new BmdExtraRadarInfo((Iterable)((Object)targetEntityIds), bmdSPY2), true);
            }
        }
        World world = this.field_145850_b;
        /* removed Intrinsics.checkExpressionValueIsNotNull */;
        return new RadarSystemInfo(world, this, this, (List)((Object)CollectionsKt.plus(this.getListSurfaceRadar(), ((Iterable)((Object)CollectionsKt.listOfNotNull(this.spyPort.getOtherPeer()))))), null, false, 48, null);
    }

    /*
     * WARNING - void declaration
     */
    private final void onModeChange(OperatingMode from, OperatingMode to) {
        switch (TileUYK43_CD$WhenMappings.$EnumSwitchMapping$8[from.ordinal()]) {
            case 1: {
                this.liContainer.setLimit(32);
                break;
            }
        }
        switch (TileUYK43_CD$WhenMappings.$EnumSwitchMapping$9[to.ordinal()]) {
            case 1: {
                void destination$iv;
                void $this$mapTo$iv;
                boolean bl = this.isInited() == false || this.bmdPort.getHasConnection() != false;
                boolean bl2 = false;
                boolean bl3 = false;
                if (!bl) {
                    boolean bl4 = false;
                    String string = "client wants to change mode to BMD but not allowed because BMD is not connected";
                    throw (Throwable)new IllegalStateException((String)((Object)string.toString()));
                }
                Iterable iterable = (Iterable)((Object)this.liContainer.getListLaunchingItem());
                TileUYK43_CD tileUYK43_CD = this;
                bl2 = false;
                Set set = new LinkedHashSet();
                Collection collection = set;
                boolean $i$f$mapTo = false;
                CallSite bl4 = $this$mapTo$iv.iterator();
                while (((Object)bl4).hasNext() != false) {
                    void it;
                    CallSite item$iv = ((Object)bl4).next();
                    MissileLaunchingItem missileLaunchingItem = (MissileLaunchingItem)((Object)item$iv);
                    set = destination$iv;
                    boolean bl5 = false;
                    CallSite callSite = MissileId.box-impl(it.getMissileId());
                    set.add(callSite);
                }
                set = destination$iv;
                tileUYK43_CD.updateLIToCancel(set);
                Iterable $this$forEach$iv = (Iterable)((Object)this.getTileNavGuns());
                boolean $i$f$forEach = false;
                CallSite callSite = $this$forEach$iv.iterator();
                while (((Object)callSite).hasNext() != false) {
                    CallSite element$iv = ((Object)callSite).next();
                    TileNavalGun it = (TileNavalGun)((Object)element$iv);
                    boolean bl6 = false;
                    it.setPower(false);
                }
                this.liContainer.setLimit(1);
                break;
            }
        }
    }

    public TileUYK43_CD() {
        super(UYK43Type.CD);
        Function1 slavePortGetter$iv;
        SignalKind signalKind$iv;
        TileUYK43_CD $this$MasterPort$iv;
        this._listTargetEntity = new HashMap(120);
        this.link11mode = Link11Mode.Single;
        this.actsMode = ActsMode.Normal;
        this.NormalNetworkData = new NormalNetworkData(this);
        this.upRequestList = new ArrayList();
        this.downRequestList = new ArrayList();
        this.addedList = new ArrayList();
        this.missileLaunchMQI = new ArrayList();
        this.missileRemoveMQI = new ArrayList();
        this.listWaitLaunch = new ArrayList();
        this.listMissiles = new HashMap(120);
        this.addLLI = new ArrayList();
        this.upLLI = new ArrayList();
        this.delLLI = new ArrayList();
        this.shareRequestedEPMP = new ArrayList();
        this._nextMissileId = 1;
        this._nextGunLIId = 1;
        this.operatingMode = OperatingMode.HalfAuto;
        Object object = new LIContainer((Function1)TileUYK43_CD$liContainer$1.INSTANCE /* FIXME: 匿名类名被混淆成数字，需人工确认实际类型 */, "MissileLaunchingItem");
        TileUYK43_CD tileUYK43_CD = this;
        boolean bl = false;
        boolean bl2 = false;
        LIContainer $this$apply = object;
        boolean bl3 = false;
        $this$apply.getOnAdd().invoke((Function1)new Function1<MissileLaunchingItem, Unit>(this){
            final /* synthetic */ TileUYK43_CD this$0;
            {
                this.this$0 = tileUYK43_CD;
                super(1);
            }

            public final void invoke(@NotNull MissileLaunchingItem it) {
                /* removed Intrinsics.checkParameterIsNotNull */;
                Collection collection = (Collection)((Object)TileUYK43_CD.access$getAddLLI$p(this.this$0));
                boolean bl = false;
                collection.add(it);
                this.this$0.setUpdateLI(true);
            }
        });
        $this$apply.getOnRemove().invoke((Function1)new Function1<MissileLaunchingItem, Unit>(this){
            final /* synthetic */ TileUYK43_CD this$0;
            {
                this.this$0 = tileUYK43_CD;
                super(1);
            }

            public final void invoke(@NotNull MissileLaunchingItem it) {
                /* removed Intrinsics.checkParameterIsNotNull */;
                Collection collection = (Collection)((Object)TileUYK43_CD.access$getDelLLI$p(this.this$0));
                boolean bl = false;
                collection.add(it);
                this.this$0.setUpdateLI(true);
            }
        });
        Object object2 = object;
        tileUYK43_CD.liContainer = object2;
        this.gunLI = new GunLIController(this);
        this.activeLIIndex = -1;
        this.activeLiMissileId = MissileId.constructor-impl(-1);
        this.portContainer = new PortsContainer();
        object = this;
        SignalKind signalKind = SignalKind.Gray;
        Function1 function1 = (Function1)TileUYK43_CD$bmdPort$1.INSTANCE /* FIXME: 匿名类名被混淆成数字，需人工确认实际类型 */;
        tileUYK43_CD = this;
        boolean $i$f$MasterPort = false;
        tileUYK43_CD.bmdPort = object2 = new MasterPort<void, TileUYK43_BMD>((void)$this$MasterPort$iv, TileUYK43_BMD.class, signalKind$iv, (Function1<TileUYK43_BMD, SlavePort<void, TileUYK43_BMD>>)slavePortGetter$iv);
        this.wcsPort = ConnectionKt.SlavePort(this);
        $this$MasterPort$iv = this;
        signalKind$iv = SignalKind.Gray;
        slavePortGetter$iv = (Function1)TileUYK43_CD$adsPort$1.INSTANCE /* FIXME: 匿名类名被混淆成数字，需人工确认实际类型 */;
        tileUYK43_CD = this;
        $i$f$MasterPort = false;
        object2 = new MasterPort<TileUYK43_CD, TileUYK43_ADS>($this$MasterPort$iv, TileUYK43_ADS.class, signalKind$iv, slavePortGetter$iv);
        tileUYK43_CD.adsPort = object2;
        $this$MasterPort$iv = this;
        signalKind$iv = SignalKind.Gray;
        slavePortGetter$iv = (Function1)TileUYK43_CD$spyPort$1.INSTANCE /* FIXME: 匿名类名被混淆成数字，需人工确认实际类型 */;
        tileUYK43_CD = this;
        $i$f$MasterPort = false;
        object2 = new MasterPort<TileUYK43_CD, TileUYK43_SPY1D>($this$MasterPort$iv, TileUYK43_SPY1D.class, signalKind$iv, slavePortGetter$iv);
        tileUYK43_CD.spyPort = object2;
        $this$MasterPort$iv = this;
        signalKind$iv = SignalKind.Gray;
        slavePortGetter$iv = (Function1)TileUYK43_CD$linkPort$1.INSTANCE /* FIXME: 匿名类名被混淆成数字，需人工确认实际类型 */;
        tileUYK43_CD = this;
        $i$f$MasterPort = false;
        object2 = new MasterPort<TileUYK43_CD, TileUYK43_LINK>($this$MasterPort$iv, TileUYK43_LINK.class, signalKind$iv, slavePortGetter$iv);
        tileUYK43_CD.linkPort = object2;
        $this$MasterPort$iv = this;
        signalKind$iv = SignalKind.Gray;
        slavePortGetter$iv = (Function1)TileUYK43_CD$actsPort$1.INSTANCE /* FIXME: 匿名类名被混淆成数字，需人工确认实际类型 */;
        tileUYK43_CD = this;
        $i$f$MasterPort = false;
        object2 = new MasterPort<TileUYK43_CD, TileUYK43_ACTS>($this$MasterPort$iv, TileUYK43_ACTS.class, signalKind$iv, slavePortGetter$iv);
        tileUYK43_CD.actsPort = object2;
        this.satellitePort = ConnectionKt.SlavePort(this);
        this.surfaceRadarPorts = ConnectionKt.InfinitySlavePorts(this);
        tileUYK43_CD = this;
        boolean bl4 = false;
        tileUYK43_CD.missileFcsObservers = object2 = CollectionsKt.emptyList();
        this.wcsPort.getOnChangeConnection().invoke((Function1<OnChangeConnection<TileUYK43_WCS>, Unit>)((Function1)new Function1<OnChangeConnection<TileUYK43_WCS>, Unit>(this){

            public final void invoke(@NotNull OnChangeConnection<TileUYK43_WCS> p1) {
                /* removed Intrinsics.checkParameterIsNotNull */;
                TileUYK43_CD.access$onChangeWcsPort(((TileUYK43_CD)this.receiver), p1);
            }

            public final KDeclarationContainer getOwner() {
                return Reflection.getOrCreateKotlinClass(TileUYK43_CD.class);
            }

            public final String getName() {
                return "onChangeWcsPort";
            }

            public final String getSignature() {
                return "onChangeWcsPort(Lcom/gitlab/minecraft_defense_force/asm/cable/OnChangeConnection;)V";
            }
        }));
        this.bmdPort.getOnChangeConnection().invoke((Function1<OnChangeConnection<TileUYK43_BMD>, Unit>)((Function1)new Function1<OnChangeConnection<TileUYK43_BMD>, Unit>(this){
            final /* synthetic */ TileUYK43_CD this$0;

            public final void invoke(@NotNull OnChangeConnection<TileUYK43_BMD> $dstr$isAdd$_u24__u24) {
                /* removed Intrinsics.checkParameterIsNotNull */;
                CallSite isAdd = $dstr$isAdd$_u24__u24.component1();
                if (isAdd == false && this.this$0.getOperatingMode() == OperatingMode.BMD && !((World)TileUYK43_CD.access$getWorldObj$p(this.this$0)).field_72995_K) {
                    this.this$0.setOperatingMode(OperatingMode.Manual);
                }
            }
            {
                this.this$0 = tileUYK43_CD;
                super(1);
            }
        }));
        this.info = new CableConnectableInfo(SetsKt.setOf((Object[])new SignalKind[]{SignalKind.Gray, SignalKind.White}));
        tileUYK43_CD = this;
        bl4 = false;
        tileUYK43_CD.tryAdded = object2 = (Set)new LinkedHashSet();
    }

    public TileUYK43_CD(@NotNull World world) {
        Function1 slavePortGetter$iv;
        SignalKind signalKind$iv;
        TileUYK43_CD $this$MasterPort$iv;
        Intrinsics.checkParameterIsNotNull((Object)world, (String)"world");
        super(UYK43Type.CD);
        this._listTargetEntity = new HashMap(120);
        this.link11mode = Link11Mode.Single;
        this.actsMode = ActsMode.Normal;
        this.NormalNetworkData = new NormalNetworkData(this);
        this.upRequestList = new ArrayList();
        this.downRequestList = new ArrayList();
        this.addedList = new ArrayList();
        this.missileLaunchMQI = new ArrayList();
        this.missileRemoveMQI = new ArrayList();
        this.listWaitLaunch = new ArrayList();
        this.listMissiles = new HashMap(120);
        this.addLLI = new ArrayList();
        this.upLLI = new ArrayList();
        this.delLLI = new ArrayList();
        this.shareRequestedEPMP = new ArrayList();
        this._nextMissileId = 1;
        this._nextGunLIId = 1;
        this.operatingMode = OperatingMode.HalfAuto;
        Object object = new LIContainer((Function1)TileUYK43_CD$liContainer$1.INSTANCE /* FIXME: 匿名类名被混淆成数字，需人工确认实际类型 */, "MissileLaunchingItem");
        TileUYK43_CD tileUYK43_CD = this;
        boolean bl = false;
        boolean bl2 = false;
        LIContainer $this$apply = object;
        boolean bl3 = false;
        $this$apply.getOnAdd().invoke((Function1)new Function1<MissileLaunchingItem, Unit>(this){
            final /* synthetic */ TileUYK43_CD this$0;
            {
                this.this$0 = tileUYK43_CD;
                super(1);
            }

            public final void invoke(@NotNull MissileLaunchingItem it) {
                /* removed Intrinsics.checkParameterIsNotNull */;
                Collection collection = (Collection)((Object)TileUYK43_CD.access$getAddLLI$p(this.this$0));
                boolean bl = false;
                collection.add(it);
                this.this$0.setUpdateLI(true);
            }
        });
        $this$apply.getOnRemove().invoke((Function1)new Function1<MissileLaunchingItem, Unit>(this){
            final /* synthetic */ TileUYK43_CD this$0;
            {
                this.this$0 = tileUYK43_CD;
                super(1);
            }

            public final void invoke(@NotNull MissileLaunchingItem it) {
                /* removed Intrinsics.checkParameterIsNotNull */;
                Collection collection = (Collection)((Object)TileUYK43_CD.access$getDelLLI$p(this.this$0));
                boolean bl = false;
                collection.add(it);
                this.this$0.setUpdateLI(true);
            }
        });
        Object object2 = object;
        tileUYK43_CD.liContainer = object2;
        this.gunLI = new GunLIController(this);
        this.activeLIIndex = -1;
        this.activeLiMissileId = MissileId.constructor-impl(-1);
        this.portContainer = new PortsContainer();
        object = this;
        SignalKind signalKind = SignalKind.Gray;
        Function1 function1 = (Function1)TileUYK43_CD$bmdPort$1.INSTANCE /* FIXME: 匿名类名被混淆成数字，需人工确认实际类型 */;
        tileUYK43_CD = this;
        boolean $i$f$MasterPort = false;
        tileUYK43_CD.bmdPort = object2 = new MasterPort<void, TileUYK43_BMD>((void)$this$MasterPort$iv, TileUYK43_BMD.class, signalKind$iv, (Function1<TileUYK43_BMD, SlavePort<void, TileUYK43_BMD>>)slavePortGetter$iv);
        this.wcsPort = ConnectionKt.SlavePort(this);
        $this$MasterPort$iv = this;
        signalKind$iv = SignalKind.Gray;
        slavePortGetter$iv = (Function1)TileUYK43_CD$adsPort$1.INSTANCE /* FIXME: 匿名类名被混淆成数字，需人工确认实际类型 */;
        tileUYK43_CD = this;
        $i$f$MasterPort = false;
        object2 = new MasterPort<TileUYK43_CD, TileUYK43_ADS>($this$MasterPort$iv, TileUYK43_ADS.class, signalKind$iv, slavePortGetter$iv);
        tileUYK43_CD.adsPort = object2;
        $this$MasterPort$iv = this;
        signalKind$iv = SignalKind.Gray;
        slavePortGetter$iv = (Function1)TileUYK43_CD$spyPort$1.INSTANCE /* FIXME: 匿名类名被混淆成数字，需人工确认实际类型 */;
        tileUYK43_CD = this;
        $i$f$MasterPort = false;
        object2 = new MasterPort<TileUYK43_CD, TileUYK43_SPY1D>($this$MasterPort$iv, TileUYK43_SPY1D.class, signalKind$iv, slavePortGetter$iv);
        tileUYK43_CD.spyPort = object2;
        $this$MasterPort$iv = this;
        signalKind$iv = SignalKind.Gray;
        slavePortGetter$iv = (Function1)TileUYK43_CD$linkPort$1.INSTANCE /* FIXME: 匿名类名被混淆成数字，需人工确认实际类型 */;
        tileUYK43_CD = this;
        $i$f$MasterPort = false;
        object2 = new MasterPort<TileUYK43_CD, TileUYK43_LINK>($this$MasterPort$iv, TileUYK43_LINK.class, signalKind$iv, slavePortGetter$iv);
        tileUYK43_CD.linkPort = object2;
        $this$MasterPort$iv = this;
        signalKind$iv = SignalKind.Gray;
        slavePortGetter$iv = (Function1)TileUYK43_CD$actsPort$1.INSTANCE /* FIXME: 匿名类名被混淆成数字，需人工确认实际类型 */;
        tileUYK43_CD = this;
        $i$f$MasterPort = false;
        object2 = new MasterPort<TileUYK43_CD, TileUYK43_ACTS>($this$MasterPort$iv, TileUYK43_ACTS.class, signalKind$iv, slavePortGetter$iv);
        tileUYK43_CD.actsPort = object2;
        this.satellitePort = ConnectionKt.SlavePort(this);
        this.surfaceRadarPorts = ConnectionKt.InfinitySlavePorts(this);
        tileUYK43_CD = this;
        boolean bl4 = false;
        tileUYK43_CD.missileFcsObservers = object2 = CollectionsKt.emptyList();
        this.wcsPort.getOnChangeConnection().invoke((Function1<OnChangeConnection<TileUYK43_WCS>, Unit>)((Function1)new /* invalid duplicate definition of identical inner class */));
        this.bmdPort.getOnChangeConnection().invoke((Function1<OnChangeConnection<TileUYK43_BMD>, Unit>)((Function1)new /* invalid duplicate definition of identical inner class */));
        this.info = new CableConnectableInfo(SetsKt.setOf((Object[])new SignalKind[]{SignalKind.Gray, SignalKind.White}));
        tileUYK43_CD = this;
        bl4 = false;
        tileUYK43_CD.tryAdded = object2 = (Set)new LinkedHashSet();
        this.field_145850_b = world;
    }

    static {
        Companion = new Companion(null);
        logger = Logger.get();
    }

    public static final /* synthetic */ org.apache.logging.log4j.Logger access$getLogger$cp() {
        return logger;
    }

    public static final /* synthetic */ ArrayList access$getAddLLI$p(TileUYK43_CD $this) {
        return $this.addLLI;
    }

    public static final /* synthetic */ ArrayList access$getDelLLI$p(TileUYK43_CD $this) {
        return $this.delLLI;
    }

    public static final /* synthetic */ void access$onChangeWcsPort(TileUYK43_CD $this, OnChangeConnection occ) {
        $this.onChangeWcsPort(occ);
    }

    public static final /* synthetic */ World access$getWorldObj$p(TileUYK43_CD $this) {
        return $this.field_145850_b;
    }

    public static final /* synthetic */ void access$setWorldObj$p(TileUYK43_CD $this, World world) {
        $this.field_145850_b = world;
    }

    @Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\f\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0011\u001a\u00020\u0012H\u00d6\u0001J\t\u0010\u0013\u001a\u00020\u0014H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0015"}, d2={"Lcom/gitlab/minecraft_defense_force/asm/machineI/uyk43/TileUYK43_CD$EntityDataMissileUpdateItemPair;", "", "RED", "Lcom/gitlab/minecraft_defense_force/asm/radarEntity/server/ServerRadarEntityData;", "MUI", "Lcom/gitlab/minecraft_defense_force/asm/toolStruct/MissileUpdateItem;", "(Lcom/gitlab/minecraft_defense_force/asm/radarEntity/server/ServerRadarEntityData;Lcom/gitlab/minecraft_defense_force/asm/toolStruct/MissileUpdateItem;)V", "getMUI", "()Lcom/gitlab/minecraft_defense_force/asm/toolStruct/MissileUpdateItem;", "getRED", "()Lcom/gitlab/minecraft_defense_force/asm/radarEntity/server/ServerRadarEntityData;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "ASM-[1.7.10]"})
    private static final class EntityDataMissileUpdateItemPair {
        @NotNull
        private final ServerRadarEntityData RED;
        @NotNull
        private final MissileUpdateItem MUI;

        @NotNull
        public final ServerRadarEntityData getRED() {
            return this.RED;
        }

        @NotNull
        public final MissileUpdateItem getMUI() {
            return this.MUI;
        }

        public EntityDataMissileUpdateItemPair(@NotNull ServerRadarEntityData RED, @NotNull MissileUpdateItem MUI) {
            Intrinsics.checkParameterIsNotNull((Object)RED, (String)"RED");
            Intrinsics.checkParameterIsNotNull((Object)MUI, (String)"MUI");
            this.RED = RED;
            this.MUI = MUI;
        }

        @NotNull
        public final ServerRadarEntityData component1() {
            return this.RED;
        }

        @NotNull
        public final MissileUpdateItem component2() {
            return this.MUI;
        }

        @NotNull
        public final EntityDataMissileUpdateItemPair copy(@NotNull ServerRadarEntityData RED, @NotNull MissileUpdateItem MUI) {
            /* removed Intrinsics.checkParameterIsNotNull */;
            /* removed Intrinsics.checkParameterIsNotNull */;
            return new EntityDataMissileUpdateItemPair(RED, MUI);
        }

        public static /* synthetic */ EntityDataMissileUpdateItemPair copy$default(EntityDataMissileUpdateItemPair entityDataMissileUpdateItemPair, ServerRadarEntityData serverRadarEntityData, MissileUpdateItem missileUpdateItem, int n, Object object) {
            if ((n & 1) != 0) {
                serverRadarEntityData = entityDataMissileUpdateItemPair.RED;
            }
            if ((n & 2) != 0) {
                missileUpdateItem = entityDataMissileUpdateItemPair.MUI;
            }
            return entityDataMissileUpdateItemPair.copy(serverRadarEntityData, missileUpdateItem);
        }

        @NotNull
        public String toString() {
            return ((Object)((Object)((Object)((Object)((Object)new StringBuilder().append("EntityDataMissileUpdateItemPair(RED=")).append(this.RED)).append(", MUI=")).append(this.MUI)).append(")")).toString();
        }

        public int hashCode() {
            ServerRadarEntityData serverRadarEntityData = this.RED;
            MissileUpdateItem missileUpdateItem = this.MUI;
            return (int)((serverRadarEntityData != null ? serverRadarEntityData.hashCode() : (CallSite)false) * 31 + (missileUpdateItem != null ? missileUpdateItem.hashCode() : (CallSite)false));
        }

        public boolean equals(@Nullable Object object) {
            block3: {
                block2: {
                    if (this == object) break block2;
                    if (!(object instanceof EntityDataMissileUpdateItemPair)) break block3;
                    EntityDataMissileUpdateItemPair entityDataMissileUpdateItemPair = (EntityDataMissileUpdateItemPair)object;
                    if (Intrinsics.areEqual(this.RED, entityDataMissileUpdateItemPair.RED) == false || Intrinsics.areEqual(this.MUI, entityDataMissileUpdateItemPair.MUI) == false) break block3;
                }
                return true;
            }
            return false;
        }
    }

    @Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0007"}, d2={"Lcom/gitlab/minecraft_defense_force/asm/machineI/uyk43/TileUYK43_CD$Companion;", "", "()V", "EXPLODE_TIME", "", "logger", "Lorg/apache/logging/log4j/Logger;", "ASM-[1.7.10]"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}
