package com.gitlab.minecraft_defense_force.asm.radar.lsd

import com.gitlab.minecraft_defense_force.asm.Logger
import com.gitlab.minecraft_defense_force.asm.TickEventManager
import com.gitlab.minecraft_defense_force.asm.block.seat.EntitySeat
import com.gitlab.minecraft_defense_force.asm.cable.CableConnectableInfo
import com.gitlab.minecraft_defense_force.asm.cable.ICableUpdateTile
import com.gitlab.minecraft_defense_force.asm.cable.MasterPort
import com.gitlab.minecraft_defense_force.asm.cable.PortsContainer
import com.gitlab.minecraft_defense_force.asm.cable.SignalKind
import com.gitlab.minecraft_defense_force.asm.cable.SlavePort
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.TileUYK43_ADS
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.TileUYK43_CD
import com.gitlab.minecraft_defense_force.asm.network.PacketHandlerASM
import com.gitlab.minecraft_defense_force.asm.network.radar.RadarDataUpdateMessage
import com.gitlab.minecraft_defense_force.asm.network.tileSync.LSDGuiOperationMessage
import com.gitlab.minecraft_defense_force.asm.network.tileSync.PowerMessage
import com.gitlab.minecraft_defense_force.asm.observer.Observable
import com.gitlab.minecraft_defense_force.asm.radarEntity.client.ClientEntityRadarAccess
import com.gitlab.minecraft_defense_force.asm.radarEntity.recording.RadarDataRecorder
import com.gitlab.minecraft_defense_force.asm.radarEntity.recording.RecordingData
import com.gitlab.minecraft_defense_force.asm.radarEntity.recording.RecordingDataPlayer
import com.gitlab.minecraft_defense_force.asm.radarEntity.recording.RecordingFrame
import com.gitlab.minecraft_defense_force.asm.radarEntity.recording.RecordingPoint
import com.gitlab.minecraft_defense_force.asm.radarEntity.recording.RecordingRadarEntity
import com.gitlab.minecraft_defense_force.asm.radarEntity.server.ServerEntityRadarAccess
import com.gitlab.minecraft_defense_force.asm.toolStruct.CustomTileEntity
import com.gitlab.minecraft_defense_force.asm.toolStruct.IASMNetworkData
import com.gitlab.minecraft_defense_force.asm.toolStruct.IPower
import com.gitlab.minecraft_defense_force.asm.toolStruct.ISeat
import com.gitlab.minecraft_defense_force.asm.toolStruct.KotlinUtil
import com.gitlab.minecraft_defense_force.asm.toolStruct.RadarViewer
import com.gitlab.minecraft_defense_force.asm.vector.Vec2D
import cpw.mods.fml.relauncher.Side
import cpw.mods.fml.relauncher.SideOnly
import java.util.ArrayList
import kotlin.jvm.functions.Function1
import kotlin.jvm.internal.Intrinsics
import net.minecraft.nbt.NBTTagCompound
import net.minecraft.tileentity.TileEntity
import net.minecraft.util.AxisAlignedBB
import net.minecraft.util.EnumFacing
import net.minecraft.world.World
import net.minecraft.world.WorldServer

public class TileLSD : CustomTileEntity, RadarViewer, IPower, ISeat, ICableUpdateTile {
   private final var seatsBacked: Array<EntitySeat?>

   public open val erAccess: ServerEntityRadarAccess = ServerEntityRadarAccess()
      public open get() {
         var var2: ServerEntityRadarAccess
         if (!this.field_145850_b.field_72995_K) {
            val var10000: TileUYK43_CD = CallSite_ASM.m<"no_mName_method/* $VF was: no mName method */",0,TileLSD,()Lcom/gitlab/minecraft_defense_force/asm/machineI/uyk43/TileUYK43_CD;,"getTileCD">(
               this
            )
            if (var10000 != null) {
               var2 = CallSite_ASM.m<"no_mName_method/* $VF was: no mName method */",0,TileUYK43_CD,()Lcom/gitlab/minecraft_defense_force/asm/radarEntity/server/ServerEntityRadarAccess;,"getErAccess">(
                  var10000
               )
               if (var2 != null) {
                  return var2
               }
            }

            var2 = this.erAccess
         } else {
            var2 = this.erAccess
         }

         return var2
      }


   public open var viewRadarScale: Int = 6000
      internal final set

   public open var viewCenter: Vec2D = Vec2D.Companion.ORIGIN
      internal final set

   public open var power: Boolean
      internal final set

   private final var init: Boolean = true
   private final val controller: RecordedVideoSaveController = RecordedVideoSaveController()

   public final var mode: LSDMode = LSDMode.ShowRadarOnly.INSTANCE as LSDMode
      public final set(value) {
         CallSite_ASM.m<"no_mName_method/* $VF was: no mName method */",1,Intrinsics,(Ljava/lang/Object;Ljava/lang/String;)V,"checkParameterIsNotNull">(
            value, "value"
         )
         val old: LSDMode = this.mode
         this.mode = value
         this.onChangeMode(old)
      }


   public open val portContainer: PortsContainer = PortsContainer()
   public final val adsPort: MasterPort<TileLSD, TileUYK43_ADS> = MasterPort(this, TileUYK43_ADS::class.java, SignalKind.Gray, TileLSD$adsPort$1.INSTANCE /* FIXME: 匿名类名被混淆成数字，需人工确认实际类型 */)

   public final val netChannelNum: Int
      public final get() {
         val var10000: TileUYK43_CD = CallSite_ASM.m<"no_mName_method/* $VF was: no mName method */",0,TileLSD,()Lcom/gitlab/minecraft_defense_force/asm/machineI/uyk43/TileUYK43_CD;,"getTileCD">(
            this
         )
         return if (var10000 != null) CallSite_ASM.m<"no_mName_method/* $VF was: no mName method */",0,TileUYK43_CD,()I,"getLink11ChannelNum">(var10000) else 0
      }


   public open val tileCD: TileUYK43_CD?
      public open get() {
         val var10000: TileUYK43_ADS = CallSite_ASM.m<"no_mName_method/* $VF was: no mName method */",0,MasterPort,()Lnet/minecraft/tileentity/TileEntity;,"getOtherPeer">(
            this.adsPort
         ) as TileUYK43_ADS
         if (var10000 != null) {
            val var1: SlavePort = CallSite_ASM.m<"no_mName_method/* $VF was: no mName method */",0,TileUYK43_ADS,()Lcom/gitlab/minecraft_defense_force/asm/cable/SlavePort;,"getCdPort">(
               var10000
            )
            if (var1 != null) {
               return CallSite_ASM.m<"no_mName_method/* $VF was: no mName method */",0,SlavePort,()Lnet/minecraft/tileentity/TileEntity;,"getOtherPeer">(var1) as TileUYK43_CD
            }
         }

         return null
      }


   public final val noraEnabled: Boolean
      public final get() {
         val var10000: TileUYK43_CD = CallSite_ASM.m<"no_mName_method/* $VF was: no mName method */",0,TileLSD,()Lcom/gitlab/minecraft_defense_force/asm/machineI/uyk43/TileUYK43_CD;,"getTileCD">(
            this
         )
         if (var10000 != null) {
            val var1: IASMNetworkData = CallSite_ASM.m<"no_mName_method/* $VF was: no mName method */",0,TileUYK43_CD,()Lcom/gitlab/minecraft_defense_force/asm/toolStruct/IASMNetworkData;,"getAsmNetworkData">(
               var10000
            )
            if (var1 != null) {
               return CallSite_ASM.m<"no_mName_method/* $VF was: no mName method */",0,IASMNetworkData,()Z,"getNoraEnabled">(var1)
            }
         }

         return false
      }


   public open val radarEnabled: Boolean
      public open get() {
         if (CallSite_ASM.m<"no_mName_method/* $VF was: no mName method */",0,TileLSD,()Lcom/gitlab/minecraft_defense_force/asm/machineI/uyk43/TileUYK43_CD;,"getTileCD">(
               this
            )
            != null) {
            val var10000: TileUYK43_CD = CallSite_ASM.m<"no_mName_method/* $VF was: no mName method */",0,TileLSD,()Lcom/gitlab/minecraft_defense_force/asm/machineI/uyk43/TileUYK43_CD;,"getTileCD">(
               this
            )
            if (var10000 == null) {
               CallSite_ASM.m<"no_mName_method/* $VF was: no mName method */",1,Intrinsics,()V,"throwNpe">()
            }

            if (CallSite_ASM.m<"no_mName_method/* $VF was: no mName method */",0,TileUYK43_CD,()Z,"getRadarEnabled">(var10000)) {
               return true
            }
         }

         return false
      }


   public open val info: CableConnectableInfo
      public open get() {
         return CallSite_ASM.m<"no_mName_method/* $VF was: no mName method */",1,KotlinUtil,(Lcom/gitlab/minecraft_defense_force/asm/cable/ICableConnectableBlock;Lnet/minecraft/tileentity/TileEntity;)Lcom/gitlab/minecraft_defense_force/asm/cable/CableConnectableInfo;,"getInfo">(
            BlockLSD.INSTANCE, this
         )
      }


   public override fun initEntity() {
      CallSite_ASM.m<"no_mName_method/* $VF was: no mName method */",0,TickEventManager,(Lcom/gitlab/minecraft_defense_force/asm/cable/ICableUpdateTile;)V,"registerCableTickUpdate">(
         TickEventManager.INSTANCE, this
      )
      super.initEntity()
   }

   fun func_145843_s() {
      CallSite_ASM.m<"no_mName_method/* $VF was: no mName method */",0,TickEventManager,(Lcom/gitlab/minecraft_defense_force/asm/cable/ICableUpdateTile;)V,"unRegisterCableTickUpdate">(
         TickEventManager.INSTANCE, this
      )
      super.func_145843_s()
   }

   public fun showRadarOnly() {
      CallSite_ASM.m<"no_mName_method/* $VF was: no mName method */",0,TileLSD,(Lcom/gitlab/minecraft_defense_force/asm/radar/lsd/LSDMode;)V,"setMode">(
         this, LSDMode.ShowRadarOnly.INSTANCE
      )
   }

   public fun recordingRadar() {
      val var10000: TileUYK43_CD = CallSite_ASM.m<"no_mName_method/* $VF was: no mName method */",0,TileLSD,()Lcom/gitlab/minecraft_defense_force/asm/machineI/uyk43/TileUYK43_CD;,"getTileCD">(
         this
      )
      if (var10000 != null) {
         val var3: ServerEntityRadarAccess = CallSite_ASM.m<"no_mName_method/* $VF was: no mName method */",0,TileUYK43_CD,()Lcom/gitlab/minecraft_defense_force/asm/radarEntity/server/ServerEntityRadarAccess;,"getErAccess">(
            var10000
         )
         if (var3 != null) {
            val recorder: RadarDataRecorder = RadarDataRecorder()
            CallSite_ASM.m<"no_mName_method/* $VF was: no mName method */",0,ServerEntityRadarAccess,(Lcom/gitlab/minecraft_defense_force/asm/radarEntity/recording/RadarDataRecorder;)V,"addRecorder">(
               var3, recorder
            )
            CallSite_ASM.m<"no_mName_method/* $VF was: no mName method */",0,TileLSD,(Lcom/gitlab/minecraft_defense_force/asm/radar/lsd/LSDMode;)V,"setMode">(
               this, LSDMode.RecordingRadar(recorder)
            )
            return
         }
      }
   }

   public fun recordedRadar(name: String) {
      CallSite_ASM.m<"no_mName_method/* $VF was: no mName method */",1,Intrinsics,(Ljava/lang/Object;Ljava/lang/String;)V,"checkParameterIsNotNull">(
         name, "name"
      )
      val var10000: RecordingData = CallSite_ASM.m<"no_mName_method/* $VF was: no mName method */",0,RecordedVideoSaveController,(Ljava/lang/String;)Lcom/gitlab/minecraft_defense_force/asm/radarEntity/recording/RecordingData;,"getRecorded">(
         this.controller, name
      )
      if (var10000 != null) {
         val var6: RecordingDataPlayer = RecordingDataPlayer(ClientEntityRadarAccess(), var10000)
         CallSite_ASM.m<"no_mName_method/* $VF was: no mName method */",0,Observable,(Lkotlin/jvm/functions/Function1;)Lcom/gitlab/minecraft_defense_force/asm/observer/Observer;,"invoke">(
            var6.getOnFrame(),
            { frame: RecordingFrame ->
               // $VF: Couldn't be decompiled
               // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
               // java.lang.NullPointerException: Cannot read field "decompileError" because "method" is null
               //   at org.vineflower.kotlin.expr.KFieldExprent.toJava(KFieldExprent.java:79)
               //   at org.vineflower.kotlin.expr.KFunctionExprent.toJava(KFunctionExprent.java:196)
               //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1054)
               //   at org.jetbrains.java.decompiler.modules.decompiler.exps.InvocationExprent.appendParamList(InvocationExprent.java:1151)
               //   at org.jetbrains.java.decompiler.modules.decompiler.exps.InvocationExprent.toJava(InvocationExprent.java:921)
               //
               // Bytecode:
               // 000: aload 1
               // 001: ldc "frame"
               // 003: invokedynamic no mName method (Ljava/lang/Object;Ljava/lang/String;)V bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 1, kotlin/jvm/internal/Intrinsics, (Ljava/lang/Object;Ljava/lang/String;)V, "checkParameterIsNotNull" ]
               // 008: aload 1
               // 009: invokedynamic no mName method (Lcom/gitlab/minecraft_defense_force/asm/radarEntity/recording/RecordingFrame;)Ljava/util/List; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, com/gitlab/minecraft_defense_force/asm/radarEntity/recording/RecordingFrame, ()Ljava/util/List;, "getAddEntities" ]
               // 00e: checkcast java/lang/Iterable
               // 011: astore 3
               // 012: bipush 0
               // 013: istore 4
               // 015: aload 3
               // 016: astore 5
               // 018: new java/util/ArrayList
               // 01b: dup
               // 01c: aload 3
               // 01d: bipush 10
               // 01f: invokedynamic no mName method (Ljava/lang/Iterable;I)I bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 1, kotlin/collections/CollectionsKt, (Ljava/lang/Iterable;I)I, "collectionSizeOrDefault" ]
               // 024: invokespecial java/util/ArrayList.<init> (I)V
               // 027: checkcast java/util/Collection
               // 02a: astore 6
               // 02c: bipush 0
               // 02d: istore 7
               // 02f: aload 5
               // 031: invokedynamic no mName method (Ljava/lang/Iterable;)Ljava/util/Iterator; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, java/lang/Iterable, ()Ljava/util/Iterator;, "iterator" ]
               // 036: astore 8
               // 038: aload 8
               // 03a: invokedynamic no mName method (Ljava/util/Iterator;)Z bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, java/util/Iterator, ()Z, "hasNext" ]
               // 03f: ifeq 06f
               // 042: aload 8
               // 044: invokedynamic no mName method (Ljava/util/Iterator;)Ljava/lang/Object; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, java/util/Iterator, ()Ljava/lang/Object;, "next" ]
               // 049: astore 9
               // 04b: aload 6
               // 04d: aload 9
               // 04f: checkcast com/gitlab/minecraft_defense_force/asm/radarEntity/recording/RecordingRadarEntity
               // 052: astore 10
               // 054: astore 14
               // 056: bipush 0
               // 057: istore 11
               // 059: aload 10
               // 05b: invokedynamic no mName method (Lcom/gitlab/minecraft_defense_force/asm/radarEntity/recording/RecordingRadarEntity;)Lcom/gitlab/minecraft_defense_force/asm/radarEntity/client/ClientRadarEntityData; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, com/gitlab/minecraft_defense_force/asm/radarEntity/recording/RecordingRadarEntity, ()Lcom/gitlab/minecraft_defense_force/asm/radarEntity/client/ClientRadarEntityData;, "toRadarEntity" ]
               // 060: astore 15
               // 062: aload 14
               // 064: aload 15
               // 066: invokedynamic no mName method (Ljava/util/Collection;Ljava/lang/Object;)Z bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, java/util/Collection, (Ljava/lang/Object;)Z, "add" ]
               // 06b: pop
               // 06c: goto 038
               // 06f: aload 6
               // 071: checkcast java/util/List
               // 074: astore 14
               // 076: aload 14
               // 078: aload 1
               // 079: invokedynamic no mName method (Lcom/gitlab/minecraft_defense_force/asm/radarEntity/recording/RecordingFrame;)Ljava/util/List; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, com/gitlab/minecraft_defense_force/asm/radarEntity/recording/RecordingFrame, ()Ljava/util/List;, "getUpdateEntities" ]
               // 07e: checkcast java/lang/Iterable
               // 081: astore 3
               // 082: astore 14
               // 084: bipush 0
               // 085: istore 4
               // 087: aload 3
               // 088: astore 5
               // 08a: new java/util/ArrayList
               // 08d: dup
               // 08e: aload 3
               // 08f: bipush 10
               // 091: invokedynamic no mName method (Ljava/lang/Iterable;I)I bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 1, kotlin/collections/CollectionsKt, (Ljava/lang/Iterable;I)I, "collectionSizeOrDefault" ]
               // 096: invokespecial java/util/ArrayList.<init> (I)V
               // 099: checkcast java/util/Collection
               // 09c: astore 6
               // 09e: bipush 0
               // 09f: istore 7
               // 0a1: aload 5
               // 0a3: invokedynamic no mName method (Ljava/lang/Iterable;)Ljava/util/Iterator; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, java/lang/Iterable, ()Ljava/util/Iterator;, "iterator" ]
               // 0a8: astore 8
               // 0aa: aload 8
               // 0ac: invokedynamic no mName method (Ljava/util/Iterator;)Z bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, java/util/Iterator, ()Z, "hasNext" ]
               // 0b1: ifeq 0e1
               // 0b4: aload 8
               // 0b6: invokedynamic no mName method (Ljava/util/Iterator;)Ljava/lang/Object; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, java/util/Iterator, ()Ljava/lang/Object;, "next" ]
               // 0bb: astore 9
               // 0bd: aload 6
               // 0bf: aload 9
               // 0c1: checkcast com/gitlab/minecraft_defense_force/asm/radarEntity/recording/RecordingRadarEntity
               // 0c4: astore 10
               // 0c6: astore 15
               // 0c8: bipush 0
               // 0c9: istore 11
               // 0cb: aload 10
               // 0cd: invokedynamic no mName method (Lcom/gitlab/minecraft_defense_force/asm/radarEntity/recording/RecordingRadarEntity;)Lcom/gitlab/minecraft_defense_force/asm/radarEntity/client/ClientRadarEntityData; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, com/gitlab/minecraft_defense_force/asm/radarEntity/recording/RecordingRadarEntity, ()Lcom/gitlab/minecraft_defense_force/asm/radarEntity/client/ClientRadarEntityData;, "toRadarEntity" ]
               // 0d2: astore 16
               // 0d4: aload 15
               // 0d6: aload 16
               // 0d8: invokedynamic no mName method (Ljava/util/Collection;Ljava/lang/Object;)Z bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, java/util/Collection, (Ljava/lang/Object;)Z, "add" ]
               // 0dd: pop
               // 0de: goto 0aa
               // 0e1: aload 6
               // 0e3: checkcast java/util/List
               // 0e6: astore 15
               // 0e8: aload 14
               // 0ea: aload 15
               // 0ec: aload 1
               // 0ed: invokedynamic no mName method (Lcom/gitlab/minecraft_defense_force/asm/radarEntity/recording/RecordingFrame;)Ljava/util/List; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, com/gitlab/minecraft_defense_force/asm/radarEntity/recording/RecordingFrame, ()Ljava/util/List;, "getRemoveEntities" ]
               // 0f2: aload 1
               // 0f3: invokedynamic no mName method (Lcom/gitlab/minecraft_defense_force/asm/radarEntity/recording/RecordingFrame;)Ljava/util/List; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, com/gitlab/minecraft_defense_force/asm/radarEntity/recording/RecordingFrame, ()Ljava/util/List;, "getUpdatePoints" ]
               // 0f8: checkcast java/lang/Iterable
               // 0fb: astore 3
               // 0fc: astore 16
               // 0fe: astore 15
               // 100: astore 14
               // 102: bipush 0
               // 103: istore 4
               // 105: aload 3
               // 106: astore 5
               // 108: new java/util/ArrayList
               // 10b: dup
               // 10c: aload 3
               // 10d: bipush 10
               // 10f: invokedynamic no mName method (Ljava/lang/Iterable;I)I bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 1, kotlin/collections/CollectionsKt, (Ljava/lang/Iterable;I)I, "collectionSizeOrDefault" ]
               // 114: invokespecial java/util/ArrayList.<init> (I)V
               // 117: checkcast java/util/Collection
               // 11a: astore 6
               // 11c: bipush 0
               // 11d: istore 7
               // 11f: aload 5
               // 121: invokedynamic no mName method (Ljava/lang/Iterable;)Ljava/util/Iterator; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, java/lang/Iterable, ()Ljava/util/Iterator;, "iterator" ]
               // 126: astore 8
               // 128: aload 8
               // 12a: invokedynamic no mName method (Ljava/util/Iterator;)Z bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, java/util/Iterator, ()Z, "hasNext" ]
               // 12f: ifeq 16b
               // 132: aload 8
               // 134: invokedynamic no mName method (Ljava/util/Iterator;)Ljava/lang/Object; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, java/util/Iterator, ()Ljava/lang/Object;, "next" ]
               // 139: astore 9
               // 13b: aload 6
               // 13d: aload 9
               // 13f: checkcast com/gitlab/minecraft_defense_force/asm/radarEntity/recording/RecordingPoint
               // 142: astore 10
               // 144: astore 17
               // 146: bipush 0
               // 147: istore 11
               // 149: aload 10
               // 14b: invokedynamic no mName method (Lcom/gitlab/minecraft_defense_force/asm/radarEntity/recording/RecordingPoint;)Ljava/lang/String; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, com/gitlab/minecraft_defense_force/asm/radarEntity/recording/RecordingPoint, ()Ljava/lang/String;, "getPointId" ]
               // 150: aload 10
               // 152: invokedynamic no mName method (Lcom/gitlab/minecraft_defense_force/asm/radarEntity/recording/RecordingPoint;)Lcom/gitlab/minecraft_defense_force/asm/radarEntity/debugPoint/DebugPointData; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, com/gitlab/minecraft_defense_force/asm/radarEntity/recording/RecordingPoint, ()Lcom/gitlab/minecraft_defense_force/asm/radarEntity/debugPoint/DebugPointData;, "toDebugPoint" ]
               // 157: invokedynamic no mName method (Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 1, kotlin/TuplesKt, (Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;, "to" ]
               // 15c: astore 18
               // 15e: aload 17
               // 160: aload 18
               // 162: invokedynamic no mName method (Ljava/util/Collection;Ljava/lang/Object;)Z bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, java/util/Collection, (Ljava/lang/Object;)Z, "add" ]
               // 167: pop
               // 168: goto 128
               // 16b: aload 6
               // 16d: checkcast java/util/List
               // 170: astore 17
               // 172: aload 14
               // 174: aload 15
               // 176: aload 16
               // 178: aload 17
               // 17a: checkcast java/lang/Iterable
               // 17d: invokedynamic no mName method (Ljava/lang/Iterable;)Ljava/util/Map; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 1, kotlin/collections/MapsKt, (Ljava/lang/Iterable;)Ljava/util/Map;, "toMap" ]
               // 182: aload 1
               // 183: invokedynamic no mName method (Lcom/gitlab/minecraft_defense_force/asm/radarEntity/recording/RecordingFrame;)Ljava/util/List; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, com/gitlab/minecraft_defense_force/asm/radarEntity/recording/RecordingFrame, ()Ljava/util/List;, "getRemovePoints" ]
               // 188: checkcast java/lang/Iterable
               // 18b: astore 3
               // 18c: astore 17
               // 18e: astore 16
               // 190: astore 15
               // 192: astore 14
               // 194: bipush 0
               // 195: istore 4
               // 197: aload 3
               // 198: astore 5
               // 19a: new java/util/ArrayList
               // 19d: dup
               // 19e: aload 3
               // 19f: bipush 10
               // 1a1: invokedynamic no mName method (Ljava/lang/Iterable;I)I bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 1, kotlin/collections/CollectionsKt, (Ljava/lang/Iterable;I)I, "collectionSizeOrDefault" ]
               // 1a6: invokespecial java/util/ArrayList.<init> (I)V
               // 1a9: checkcast java/util/Collection
               // 1ac: astore 6
               // 1ae: bipush 0
               // 1af: istore 7
               // 1b1: aload 5
               // 1b3: invokedynamic no mName method (Ljava/lang/Iterable;)Ljava/util/Iterator; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, java/lang/Iterable, ()Ljava/util/Iterator;, "iterator" ]
               // 1b8: astore 8
               // 1ba: aload 8
               // 1bc: invokedynamic no mName method (Ljava/util/Iterator;)Z bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, java/util/Iterator, ()Z, "hasNext" ]
               // 1c1: ifeq 1f2
               // 1c4: aload 8
               // 1c6: invokedynamic no mName method (Ljava/util/Iterator;)Ljava/lang/Object; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, java/util/Iterator, ()Ljava/lang/Object;, "next" ]
               // 1cb: astore 9
               // 1cd: aload 6
               // 1cf: aload 9
               // 1d1: checkcast java/lang/String
               // 1d4: astore 10
               // 1d6: astore 18
               // 1d8: bipush 0
               // 1d9: istore 11
               // 1db: aload 10
               // 1dd: aconst_null
               // 1de: invokedynamic no mName method (Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 1, kotlin/TuplesKt, (Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;, "to" ]
               // 1e3: astore 19
               // 1e5: aload 18
               // 1e7: aload 19
               // 1e9: invokedynamic no mName method (Ljava/util/Collection;Ljava/lang/Object;)Z bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, java/util/Collection, (Ljava/lang/Object;)Z, "add" ]
               // 1ee: pop
               // 1ef: goto 1ba
               // 1f2: aload 6
               // 1f4: checkcast java/util/List
               // 1f7: astore 18
               // 1f9: aload 14
               // 1fb: aload 15
               // 1fd: aload 16
               // 1ff: aload 17
               // 201: aload 18
               // 203: checkcast java/lang/Iterable
               // 206: invokedynamic no mName method (Ljava/util/Map;Ljava/lang/Iterable;)Ljava/util/Map; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 1, kotlin/collections/MapsKt, (Ljava/util/Map;Ljava/lang/Iterable;)Ljava/util/Map;, "plus" ]
               // 20b: astore 20
               // 20d: astore 21
               // 20f: astore 22
               // 211: astore 23
               // 213: new com/gitlab/minecraft_defense_force/asm/network/radar/RadarDataUpdateMessage
               // 216: dup
               // 217: aload 23
               // 219: aload 22
               // 21b: aload 21
               // 21d: aload 20
               // 21f: invokespecial com/gitlab/minecraft_defense_force/asm/network/radar/RadarDataUpdateMessage.<init> (Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/Map;)V
               // 222: astore 2
               // 223: aload 0
               // 224: getfield com/gitlab/minecraft_defense_force/asm/radar/lsd/TileLSD$recordedRadar$1.this$0 Lcom/gitlab/minecraft_defense_force/asm/radar/lsd/TileLSD;
               // 227: invokedynamic no mName method (Lcom/gitlab/minecraft_defense_force/asm/radar/lsd/TileLSD;)Lnet/minecraft/world/World; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 1, com/gitlab/minecraft_defense_force/asm/radar/lsd/TileLSD, (Lcom/gitlab/minecraft_defense_force/asm/radar/lsd/TileLSD;)Lnet/minecraft/world/World;, "access$getWorldObj$p" ]
               // 22c: getfield net/minecraft/world/World.field_73010_i Ljava/util/List;
               // 22f: dup
               // 230: ldc "worldObj.playerEntities"
               // 232: invokedynamic no mName method (Ljava/lang/Object;Ljava/lang/String;)V bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 1, kotlin/jvm/internal/Intrinsics, (Ljava/lang/Object;Ljava/lang/String;)V, "checkExpressionValueIsNotNull" ]
               // 237: checkcast java/lang/Iterable
               // 23a: invokedynamic no mName method (Ljava/lang/Iterable;)Lkotlin/sequences/Sequence; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 1, kotlin/collections/CollectionsKt, (Ljava/lang/Iterable;)Lkotlin/sequences/Sequence;, "asSequence" ]
               // 23f: astore 3
               // 240: bipush 0
               // 241: istore 4
               // 243: aload 3
               // 244: getstatic com/gitlab/minecraft_defense_force/asm/radar/lsd/TileLSD$recordedRadar$1$$special$$inlined$filterIsInstance$1.INSTANCE /* FIXME: 匿名类名被混淆成数字，需人工确认实际类型 */ Lcom/gitlab/minecraft_defense_force/asm/radar/lsd/TileLSD$recordedRadar$1$$special$$inlined$filterIsInstance$1;
               // 247: checkcast kotlin/jvm/functions/Function1
               // 24a: invokedynamic no mName method (Lkotlin/sequences/Sequence;Lkotlin/jvm/functions/Function1;)Lkotlin/sequences/Sequence; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 1, kotlin/sequences/SequencesKt, (Lkotlin/sequences/Sequence;Lkotlin/jvm/functions/Function1;)Lkotlin/sequences/Sequence;, "filter" ]
               // 24f: dup
               // 250: ifnonnull 25d
               // 253: new kotlin/TypeCastException
               // 256: dup
               // 257: ldc "null cannot be cast to non-null type kotlin.sequences.Sequence<R>"
               // 259: invokespecial kotlin/TypeCastException.<init> (Ljava/lang/String;)V
               // 25c: athrow
               // 25d: new com/gitlab/minecraft_defense_force/asm/radar/lsd/TileLSD$recordedRadar$1$1
               // 260: dup
               // 261: aload 0
               // 262: invokespecial com/gitlab/minecraft_defense_force/asm/radar/lsd/TileLSD$recordedRadar$1$1.<init> (Lcom/gitlab/minecraft_defense_force/asm/radar/lsd/TileLSD$recordedRadar$1;)V
               // 265: checkcast kotlin/jvm/functions/Function1
               // 268: invokedynamic no mName method (Lkotlin/sequences/Sequence;Lkotlin/jvm/functions/Function1;)Lkotlin/sequences/Sequence; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 1, kotlin/sequences/SequencesKt, (Lkotlin/sequences/Sequence;Lkotlin/jvm/functions/Function1;)Lkotlin/sequences/Sequence;, "filter" ]
               // 26d: astore 3
               // 26e: bipush 0
               // 26f: istore 4
               // 271: aload 3
               // 272: invokedynamic no mName method (Lkotlin/sequences/Sequence;)Ljava/util/Iterator; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, kotlin/sequences/Sequence, ()Ljava/util/Iterator;, "iterator" ]
               // 277: astore 5
               // 279: aload 5
               // 27b: invokedynamic no mName method (Ljava/util/Iterator;)Z bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, java/util/Iterator, ()Z, "hasNext" ]
               // 280: ifeq 2a5
               // 283: aload 5
               // 285: invokedynamic no mName method (Ljava/util/Iterator;)Ljava/lang/Object; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, java/util/Iterator, ()Ljava/lang/Object;, "next" ]
               // 28a: astore 6
               // 28c: aload 6
               // 28e: checkcast net/minecraft/entity/player/EntityPlayerMP
               // 291: astore 7
               // 293: bipush 0
               // 294: istore 8
               // 296: aload 2
               // 297: checkcast cpw/mods/fml/common/network/simpleimpl/IMessage
               // 29a: aload 7
               // 29c: invokedynamic no mName method (Lcpw/mods/fml/common/network/simpleimpl/IMessage;Lnet/minecraft/entity/player/EntityPlayerMP;)V bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 1, com/gitlab/minecraft_defense_force/asm/network/PacketHandlerASM, (Lcpw/mods/fml/common/network/simpleimpl/IMessage;Lnet/minecraft/entity/player/EntityPlayerMP;)V, "sendPacketEPM" ]
               // 2a1: nop
               // 2a2: goto 279
               // 2a5: nop
               // 2a6: return
            } as Function1
         )
         this.setMode(LSDMode.RecordedRadar(var6))
      } else {
         Logger.info(StringBuilder().append("recording file not found: ").append(name).toString())
      }
   }

   public fun pause() {
      var var10000: LSDMode.RecordedRadar = this.mode
      if (this.mode !is LSDMode.RecordedRadar) {
         var10000 = null
      }

      var10000 = var10000
      if (var10000 != null) {
         var10000.setPaused(true)
      } else {
         Logger.error(StringBuilder().append("try to purse on ").append(this.mode.getName()).append(" mode.").toString())
      }
   }

   public fun restart() {
      var var10000: LSDMode.RecordedRadar = this.mode
      if (this.mode !is LSDMode.RecordedRadar) {
         var10000 = null
      }

      var10000 = var10000
      if (var10000 != null) {
         var10000.setPaused(false)
      } else {
         Logger.error(StringBuilder().append("try to purse on ").append(this.mode.getName()).append(" mode.").toString())
      }
   }

   public fun playingSpeed(speed: Int) {
      var var10000: LSDMode.RecordedRadar = this.mode
      if (this.mode !is LSDMode.RecordedRadar) {
         var10000 = null
      }

      var10000 = var10000
      if (var10000 != null) {
         var10000.getPlayer().setSpeed(speed)
      } else {
         Logger.error(StringBuilder().append("try to purse on ").append(this.mode.getName()).append(" mode.").toString())
      }
   }

   public fun showRecordedDataNames() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot read field "decompileError" because "method" is null
      //   at org.vineflower.kotlin.expr.KFieldExprent.toJava(KFieldExprent.java:79)
      //   at org.vineflower.kotlin.expr.KFunctionExprent.toJava(KFunctionExprent.java:196)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1054)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.InvocationExprent.appendParamList(InvocationExprent.java:1151)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.InvocationExprent.toJava(InvocationExprent.java:921)
      //
      // Bytecode:
      // 00: getstatic com/gitlab/minecraft_defense_force/asm/network/tileSync/LSDGuiOperationMessage.Companion Lcom/gitlab/minecraft_defense_force/asm/network/tileSync/LSDGuiOperationMessage$Companion;
      // 03: aload 0
      // 04: getfield com/gitlab/minecraft_defense_force/asm/radar/lsd/TileLSD.controller Lcom/gitlab/minecraft_defense_force/asm/radar/lsd/RecordedVideoSaveController;
      // 07: invokedynamic no mName method (Lcom/gitlab/minecraft_defense_force/asm/radar/lsd/RecordedVideoSaveController;)Ljava/util/List; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, com/gitlab/minecraft_defense_force/asm/radar/lsd/RecordedVideoSaveController, ()Ljava/util/List;, "getAllRecordedDataNames" ]
      // 0c: invokedynamic no mName method (Lcom/gitlab/minecraft_defense_force/asm/network/tileSync/LSDGuiOperationMessage$Companion;Ljava/util/List;)Lcom/gitlab/minecraft_defense_force/asm/network/tileSync/LSDGuiOperationMessage; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, com/gitlab/minecraft_defense_force/asm/network/tileSync/LSDGuiOperationMessage$Companion, (Ljava/util/List;)Lcom/gitlab/minecraft_defense_force/asm/network/tileSync/LSDGuiOperationMessage;, "recordedDataNames" ]
      // 11: astore 1
      // 12: aload 0
      // 13: getfield com/gitlab/minecraft_defense_force/asm/radar/lsd/TileLSD.field_145850_b Lnet/minecraft/world/World;
      // 16: getfield net/minecraft/world/World.field_73010_i Ljava/util/List;
      // 19: dup
      // 1a: ldc_w "worldObj.playerEntities"
      // 1d: invokedynamic no mName method (Ljava/lang/Object;Ljava/lang/String;)V bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 1, kotlin/jvm/internal/Intrinsics, (Ljava/lang/Object;Ljava/lang/String;)V, "checkExpressionValueIsNotNull" ]
      // 22: checkcast java/lang/Iterable
      // 25: invokedynamic no mName method (Ljava/lang/Iterable;)Lkotlin/sequences/Sequence; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 1, kotlin/collections/CollectionsKt, (Ljava/lang/Iterable;)Lkotlin/sequences/Sequence;, "asSequence" ]
      // 2a: astore 2
      // 2b: bipush 0
      // 2c: istore 3
      // 2d: aload 2
      // 2e: getstatic com/gitlab/minecraft_defense_force/asm/radar/lsd/TileLSD$showRecordedDataNames$$inlined$filterIsInstance$1.INSTANCE /* FIXME: 匿名类名被混淆成数字，需人工确认实际类型 */ Lcom/gitlab/minecraft_defense_force/asm/radar/lsd/TileLSD$showRecordedDataNames$$inlined$filterIsInstance$1;
      // 31: checkcast kotlin/jvm/functions/Function1
      // 34: invokedynamic no mName method (Lkotlin/sequences/Sequence;Lkotlin/jvm/functions/Function1;)Lkotlin/sequences/Sequence; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 1, kotlin/sequences/SequencesKt, (Lkotlin/sequences/Sequence;Lkotlin/jvm/functions/Function1;)Lkotlin/sequences/Sequence;, "filter" ]
      // 39: dup
      // 3a: ifnonnull 48
      // 3d: new kotlin/TypeCastException
      // 40: dup
      // 41: ldc_w "null cannot be cast to non-null type kotlin.sequences.Sequence<R>"
      // 44: invokespecial kotlin/TypeCastException.<init> (Ljava/lang/String;)V
      // 47: athrow
      // 48: new com/gitlab/minecraft_defense_force/asm/radar/lsd/TileLSD$showRecordedDataNames$1
      // 4b: dup
      // 4c: aload 0
      // 4d: invokespecial com/gitlab/minecraft_defense_force/asm/radar/lsd/TileLSD$showRecordedDataNames$1.<init> (Lcom/gitlab/minecraft_defense_force/asm/radar/lsd/TileLSD;)V
      // 50: checkcast kotlin/jvm/functions/Function1
      // 53: invokedynamic no mName method (Lkotlin/sequences/Sequence;Lkotlin/jvm/functions/Function1;)Lkotlin/sequences/Sequence; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 1, kotlin/sequences/SequencesKt, (Lkotlin/sequences/Sequence;Lkotlin/jvm/functions/Function1;)Lkotlin/sequences/Sequence;, "filter" ]
      // 58: astore 2
      // 59: bipush 0
      // 5a: istore 3
      // 5b: aload 2
      // 5c: invokedynamic no mName method (Lkotlin/sequences/Sequence;)Ljava/util/Iterator; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, kotlin/sequences/Sequence, ()Ljava/util/Iterator;, "iterator" ]
      // 61: astore 4
      // 63: aload 4
      // 65: invokedynamic no mName method (Ljava/util/Iterator;)Z bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, java/util/Iterator, ()Z, "hasNext" ]
      // 6a: ifeq 8f
      // 6d: aload 4
      // 6f: invokedynamic no mName method (Ljava/util/Iterator;)Ljava/lang/Object; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, java/util/Iterator, ()Ljava/lang/Object;, "next" ]
      // 74: astore 5
      // 76: aload 5
      // 78: checkcast net/minecraft/entity/player/EntityPlayerMP
      // 7b: astore 6
      // 7d: bipush 0
      // 7e: istore 7
      // 80: aload 1
      // 81: checkcast cpw/mods/fml/common/network/simpleimpl/IMessage
      // 84: aload 6
      // 86: invokedynamic no mName method (Lcpw/mods/fml/common/network/simpleimpl/IMessage;Lnet/minecraft/entity/player/EntityPlayerMP;)V bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 1, com/gitlab/minecraft_defense_force/asm/network/PacketHandlerASM, (Lcpw/mods/fml/common/network/simpleimpl/IMessage;Lnet/minecraft/entity/player/EntityPlayerMP;)V, "sendPacketEPM" ]
      // 8b: nop
      // 8c: goto 63
      // 8f: nop
      // 90: return
   }

   private fun onChangeMode(before: LSDMode) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot read field "decompileError" because "method" is null
      //   at org.vineflower.kotlin.expr.KFieldExprent.toJava(KFieldExprent.java:79)
      //   at org.vineflower.kotlin.expr.KFunctionExprent.toJava(KFunctionExprent.java:196)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1054)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.InvocationExprent.appendParamList(InvocationExprent.java:1151)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.InvocationExprent.toJava(InvocationExprent.java:921)
      //
      // Bytecode:
      // 000: aload 1
      // 001: astore 2
      // 002: aload 2
      // 003: getstatic com/gitlab/minecraft_defense_force/asm/radar/lsd/LSDMode$ShowRadarOnly.INSTANCE Lcom/gitlab/minecraft_defense_force/asm/radar/lsd/LSDMode$ShowRadarOnly;
      // 006: invokedynamic no mName method (Ljava/lang/Object;Ljava/lang/Object;)Z bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 1, kotlin/jvm/internal/Intrinsics, (Ljava/lang/Object;Ljava/lang/Object;)Z, "areEqual" ]
      // 00b: ifeq 011
      // 00e: goto 06d
      // 011: aload 2
      // 012: instanceof com/gitlab/minecraft_defense_force/asm/radar/lsd/LSDMode$RecordingRadar
      // 015: ifeq 063
      // 018: aload 1
      // 019: checkcast com/gitlab/minecraft_defense_force/asm/radar/lsd/LSDMode$RecordingRadar
      // 01c: invokedynamic no mName method (Lcom/gitlab/minecraft_defense_force/asm/radar/lsd/LSDMode$RecordingRadar;)Lcom/gitlab/minecraft_defense_force/asm/radarEntity/recording/RadarDataRecorder; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, com/gitlab/minecraft_defense_force/asm/radar/lsd/LSDMode$RecordingRadar, ()Lcom/gitlab/minecraft_defense_force/asm/radarEntity/recording/RadarDataRecorder;, "getRecorder" ]
      // 021: invokedynamic no mName method (Lcom/gitlab/minecraft_defense_force/asm/radarEntity/recording/RadarDataRecorder;)Lcom/gitlab/minecraft_defense_force/asm/radarEntity/recording/RecordingData; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, com/gitlab/minecraft_defense_force/asm/radarEntity/recording/RadarDataRecorder, ()Lcom/gitlab/minecraft_defense_force/asm/radarEntity/recording/RecordingData;, "saveRecordingData" ]
      // 026: astore 3
      // 027: aload 0
      // 028: getfield com/gitlab/minecraft_defense_force/asm/radar/lsd/TileLSD.controller Lcom/gitlab/minecraft_defense_force/asm/radar/lsd/RecordedVideoSaveController;
      // 02b: aload 1
      // 02c: checkcast com/gitlab/minecraft_defense_force/asm/radar/lsd/LSDMode$RecordingRadar
      // 02f: invokedynamic no mName method (Lcom/gitlab/minecraft_defense_force/asm/radar/lsd/LSDMode$RecordingRadar;)Ljava/util/Date; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, com/gitlab/minecraft_defense_force/asm/radar/lsd/LSDMode$RecordingRadar, ()Ljava/util/Date;, "getStartAt" ]
      // 034: aload 3
      // 035: invokedynamic no mName method (Lcom/gitlab/minecraft_defense_force/asm/radar/lsd/RecordedVideoSaveController;Ljava/util/Date;Lcom/gitlab/minecraft_defense_force/asm/radarEntity/recording/RecordingData;)Ljava/lang/String; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, com/gitlab/minecraft_defense_force/asm/radar/lsd/RecordedVideoSaveController, (Ljava/util/Date;Lcom/gitlab/minecraft_defense_force/asm/radarEntity/recording/RecordingData;)Ljava/lang/String;, "saveRecorded" ]
      // 03a: pop
      // 03b: aload 0
      // 03c: invokedynamic no mName method (Lcom/gitlab/minecraft_defense_force/asm/radar/lsd/TileLSD;)Lcom/gitlab/minecraft_defense_force/asm/machineI/uyk43/TileUYK43_CD; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, com/gitlab/minecraft_defense_force/asm/radar/lsd/TileLSD, ()Lcom/gitlab/minecraft_defense_force/asm/machineI/uyk43/TileUYK43_CD;, "getTileCD" ]
      // 041: dup
      // 042: ifnull 05f
      // 045: invokedynamic no mName method (Lcom/gitlab/minecraft_defense_force/asm/machineI/uyk43/TileUYK43_CD;)Lcom/gitlab/minecraft_defense_force/asm/radarEntity/server/ServerEntityRadarAccess; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, com/gitlab/minecraft_defense_force/asm/machineI/uyk43/TileUYK43_CD, ()Lcom/gitlab/minecraft_defense_force/asm/radarEntity/server/ServerEntityRadarAccess;, "getErAccess" ]
      // 04a: dup
      // 04b: ifnull 05f
      // 04e: aload 1
      // 04f: checkcast com/gitlab/minecraft_defense_force/asm/radar/lsd/LSDMode$RecordingRadar
      // 052: invokedynamic no mName method (Lcom/gitlab/minecraft_defense_force/asm/radar/lsd/LSDMode$RecordingRadar;)Lcom/gitlab/minecraft_defense_force/asm/radarEntity/recording/RadarDataRecorder; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, com/gitlab/minecraft_defense_force/asm/radar/lsd/LSDMode$RecordingRadar, ()Lcom/gitlab/minecraft_defense_force/asm/radarEntity/recording/RadarDataRecorder;, "getRecorder" ]
      // 057: invokedynamic no mName method (Lcom/gitlab/minecraft_defense_force/asm/radarEntity/server/ServerEntityRadarAccess;Lcom/gitlab/minecraft_defense_force/asm/radarEntity/recording/RadarDataRecorder;)V bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, com/gitlab/minecraft_defense_force/asm/radarEntity/server/ServerEntityRadarAccess, (Lcom/gitlab/minecraft_defense_force/asm/radarEntity/recording/RadarDataRecorder;)V, "removeRecorder" ]
      // 05c: goto 06d
      // 05f: pop
      // 060: goto 06d
      // 063: aload 2
      // 064: instanceof com/gitlab/minecraft_defense_force/asm/radar/lsd/LSDMode$RecordedRadar
      // 067: ifeq 06d
      // 06a: goto 06d
      // 06d: aload 0
      // 06e: getfield com/gitlab/minecraft_defense_force/asm/radar/lsd/TileLSD.field_145850_b Lnet/minecraft/world/World;
      // 071: instanceof net/minecraft/world/WorldServer
      // 074: ifeq 116
      // 077: aload 0
      // 078: getfield com/gitlab/minecraft_defense_force/asm/radar/lsd/TileLSD.field_145850_b Lnet/minecraft/world/World;
      // 07b: getfield net/minecraft/world/World.field_73010_i Ljava/util/List;
      // 07e: dup
      // 07f: ldc_w "worldObj.playerEntities"
      // 082: invokedynamic no mName method (Ljava/lang/Object;Ljava/lang/String;)V bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 1, kotlin/jvm/internal/Intrinsics, (Ljava/lang/Object;Ljava/lang/String;)V, "checkExpressionValueIsNotNull" ]
      // 087: checkcast java/lang/Iterable
      // 08a: invokedynamic no mName method (Ljava/lang/Iterable;)Lkotlin/sequences/Sequence; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 1, kotlin/collections/CollectionsKt, (Ljava/lang/Iterable;)Lkotlin/sequences/Sequence;, "asSequence" ]
      // 08f: astore 2
      // 090: bipush 0
      // 091: istore 3
      // 092: aload 2
      // 093: getstatic com/gitlab/minecraft_defense_force/asm/radar/lsd/TileLSD$onChangeMode$$inlined$filterIsInstance$1.INSTANCE /* FIXME: 匿名类名被混淆成数字，需人工确认实际类型 */ Lcom/gitlab/minecraft_defense_force/asm/radar/lsd/TileLSD$onChangeMode$$inlined$filterIsInstance$1;
      // 096: checkcast kotlin/jvm/functions/Function1
      // 099: invokedynamic no mName method (Lkotlin/sequences/Sequence;Lkotlin/jvm/functions/Function1;)Lkotlin/sequences/Sequence; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 1, kotlin/sequences/SequencesKt, (Lkotlin/sequences/Sequence;Lkotlin/jvm/functions/Function1;)Lkotlin/sequences/Sequence;, "filter" ]
      // 09e: dup
      // 09f: ifnonnull 0ad
      // 0a2: new kotlin/TypeCastException
      // 0a5: dup
      // 0a6: ldc_w "null cannot be cast to non-null type kotlin.sequences.Sequence<R>"
      // 0a9: invokespecial kotlin/TypeCastException.<init> (Ljava/lang/String;)V
      // 0ac: athrow
      // 0ad: new com/gitlab/minecraft_defense_force/asm/radar/lsd/TileLSD$onChangeMode$1
      // 0b0: dup
      // 0b1: aload 0
      // 0b2: invokespecial com/gitlab/minecraft_defense_force/asm/radar/lsd/TileLSD$onChangeMode$1.<init> (Lcom/gitlab/minecraft_defense_force/asm/radar/lsd/TileLSD;)V
      // 0b5: checkcast kotlin/jvm/functions/Function1
      // 0b8: invokedynamic no mName method (Lkotlin/sequences/Sequence;Lkotlin/jvm/functions/Function1;)Lkotlin/sequences/Sequence; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 1, kotlin/sequences/SequencesKt, (Lkotlin/sequences/Sequence;Lkotlin/jvm/functions/Function1;)Lkotlin/sequences/Sequence;, "filter" ]
      // 0bd: astore 2
      // 0be: bipush 0
      // 0bf: istore 3
      // 0c0: aload 2
      // 0c1: invokedynamic no mName method (Lkotlin/sequences/Sequence;)Ljava/util/Iterator; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, kotlin/sequences/Sequence, ()Ljava/util/Iterator;, "iterator" ]
      // 0c6: astore 4
      // 0c8: aload 4
      // 0ca: invokedynamic no mName method (Ljava/util/Iterator;)Z bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, java/util/Iterator, ()Z, "hasNext" ]
      // 0cf: ifeq 115
      // 0d2: aload 4
      // 0d4: invokedynamic no mName method (Ljava/util/Iterator;)Ljava/lang/Object; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, java/util/Iterator, ()Ljava/lang/Object;, "next" ]
      // 0d9: astore 5
      // 0db: aload 5
      // 0dd: checkcast net/minecraft/entity/player/EntityPlayerMP
      // 0e0: astore 6
      // 0e2: bipush 0
      // 0e3: istore 7
      // 0e5: aload 6
      // 0e7: checkcast net/minecraft/entity/player/EntityPlayer
      // 0ea: aload 0
      // 0eb: getfield com/gitlab/minecraft_defense_force/asm/radar/lsd/TileLSD.mode Lcom/gitlab/minecraft_defense_force/asm/radar/lsd/LSDMode;
      // 0ee: invokedynamic no mName method (Lcom/gitlab/minecraft_defense_force/asm/radar/lsd/LSDMode;)Lcom/gitlab/minecraft_defense_force/asm/gui/GuiId; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, com/gitlab/minecraft_defense_force/asm/radar/lsd/LSDMode, ()Lcom/gitlab/minecraft_defense_force/asm/gui/GuiId;, "getGuiId" ]
      // 0f3: aload 0
      // 0f4: getfield com/gitlab/minecraft_defense_force/asm/radar/lsd/TileLSD.field_145850_b Lnet/minecraft/world/World;
      // 0f7: dup
      // 0f8: ldc_w "worldObj"
      // 0fb: invokedynamic no mName method (Ljava/lang/Object;Ljava/lang/String;)V bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 1, kotlin/jvm/internal/Intrinsics, (Ljava/lang/Object;Ljava/lang/String;)V, "checkExpressionValueIsNotNull" ]
      // 100: aload 0
      // 101: getfield com/gitlab/minecraft_defense_force/asm/radar/lsd/TileLSD.field_145851_c I
      // 104: aload 0
      // 105: getfield com/gitlab/minecraft_defense_force/asm/radar/lsd/TileLSD.field_145848_d I
      // 108: aload 0
      // 109: getfield com/gitlab/minecraft_defense_force/asm/radar/lsd/TileLSD.field_145849_e I
      // 10c: invokedynamic no mName method (Lnet/minecraft/entity/player/EntityPlayer;Lcom/gitlab/minecraft_defense_force/asm/gui/GuiId;Lnet/minecraft/world/World;III)V bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 1, com/gitlab/minecraft_defense_force/asm/toolStruct/KotlinUtil, (Lnet/minecraft/entity/player/EntityPlayer;Lcom/gitlab/minecraft_defense_force/asm/gui/GuiId;Lnet/minecraft/world/World;III)V, "openGui" ]
      // 111: nop
      // 112: goto 0c8
      // 115: nop
      // 116: return
   }

   @SideOnly(Side.CLIENT)
   public open fun getRenderBoundingBox(): AxisAlignedBB {
      val var10000: AxisAlignedBB = AxisAlignedBB.func_72330_a((double)(this.field_145851_c - 3), (double)this.field_145848_d - 0.5, (double)(this.field_145849_e - 3), (double)(this.field_145851_c + 4), (double)this.field_145848_d + 2.5, (double)(this.field_145849_e + 4))
      return var10000
   }

   public open val tileEntity: TileEntity
      public open get() {
         return this
      }


   public open var seat: EntitySeat?
      public open get() {
         return null
      }

      public open set(seat) {
      }


   public open val seats: Array<EntitySeat>?
      public open get() {
         val var3: Array<Any> = this.seatsBacked
         val var4: Int = this.seatsBacked.length
         var var5: Int = 0

         var var10000: Boolean
         while (true) {
            if (var5 >= var4) {
               var10000 = false
               break
            }

            if (var3[var5] == null) {
               var10000 = true
               break
            }

            var5++
         }

         if (var10000) {
            return null
         } else if (this.seatsBacked == null) {
            throw TypeCastException("null cannot be cast to non-null type kotlin.Array<com.gitlab.minecraft_defense_force.asm.block.seat.EntitySeat>")
         } else {
            return this.seatsBacked
         }
      }


   public override fun setSeat(id: Int, seat: EntitySeat) {
      if (this.seatsBacked[id] != seat) {
         val var10000: EntitySeat = this.seatsBacked[id]
         if (this.seatsBacked[id] != null) {
            var10000.func_70106_y()
         }
      }

      this.seatsBacked[id] = seat
   }

   fun func_145839_a(nbt: NBTTagCompound) {
      super.func_145839_a(nbt)
      val p: Boolean = nbt.func_74767_n("power")
      if (this.getPower() != p) {
         this.setPower(p)
         PacketHandlerASM.sendPacketAll(PowerMessage(this, p))
      }
   }

   fun func_145841_b(nbt: NBTTagCompound) {
      super.func_145841_b(nbt)
      nbt.func_74757_a("power", this.getPower())
   }

   override fun getViewCenterX(): Double {
      DefaultImpls.getViewCenterX(this)
   }

   override fun getViewCenterZ(): Double {
      DefaultImpls.getViewCenterZ(this)
   }

   override fun doSomethingPhase() {
      DefaultImpls.doSomethingPhase(this)
   }

   override fun getCableExtendedLong(side: EnumFacing): Double {
      DefaultImpls.getCableExtendedLong(this, side)
   }
}
