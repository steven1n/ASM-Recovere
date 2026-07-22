package com.gitlab.minecraft_defense_force.asm.radarEntity.server

import com.gitlab.minecraft_defense_force.asm.ASMConfigCore
import com.gitlab.minecraft_defense_force.asm.ModAegisSystem
import com.gitlab.minecraft_defense_force.asm.radar.EntityRadar
import com.gitlab.minecraft_defense_force.asm.radarEntity.Ally
import com.gitlab.minecraft_defense_force.asm.toolStruct.EntityBasicInfo
import com.gitlab.minecraft_defense_force.asm.toolStruct.KotlinUtil
import com.gitlab.minecraft_defense_force.asm.vector.Vec3D
import java.util.ArrayList
import kotlin.jvm.internal.Intrinsics
import net.minecraft.entity.Entity
import net.minecraft.world.World

public class SingleServerRadarEntityData(trAlly: EntityBasicInfo,
      riders: ArrayList<EntityBasicInfo>,
      entity: Entity,
      era: ServerEntityRadarAccess,
      entityName: String = EntityRadar.INSTANCE.getEntityNameForAssign(entity)
   )
   : ServerRadarEntityData {
   public final val entityID: Int

   public open var ally: Ally
      public open set(value) {
         this.ally = value
         val var3: java.util.Iterator = this.rider.iterator()

         while (var3.hasNext()) {
            var3.next() as EntityBasicInfo.setAlly(this.getAlly())
         }
      }


   public final var spd: Double
      private set

   public open var entityHeight: Float
      private set

   public final var rider: MutableList<EntityBasicInfo>
      internal set

   public final var registerComplex: ComplexServerRadarEntityData?
      internal final set(value) {
         this.registerComplex = value
         val var3: java.util.Iterator = this.rider.iterator()

         while (var3.hasNext()) {
            var3.next() as EntityBasicInfo.setComplexTrackNo(if (this.registerComplex != null)
                  Integer.valueOf(this.registerComplex.getTrNo())
                  else
                  null)
         }
      }


   public final var nearEntities: Set<SingleServerRadarEntityData>
      private set

   public final val trAlly: EntityBasicInfo

   public fun update(update: SingleServerRadarEntityData, radarData: ServerEntityRadarAccess) {
      this.setAlly(update.getAlly())
      this.spd = update.spd
      this.rider = update.rider
      this.entityHeight = update.getEntityHeight()
      var var9: ComplexServerRadarEntityData
      if (update.registerComplex != null) {
         var9 = radarData.getEntityDataFromTrack(update.registerComplex.getTrNo())
         if (var9 !is ComplexServerRadarEntityData) {
            var9 = null
         }

         var9 = var9
      } else {
         var9 = null
      }

      if (var9 != null) {
         var9.registerEntity(this)
      }
   }

   public fun checkCanInComplex(
      era: ServerEntityRadarAccess,
      firstUpdate: Boolean,
      createComplex: (Iterable<SingleServerRadarEntityData>) -> ComplexServerRadarEntityData
   ) {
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
      // 001: ldc "era"
      // 003: invokedynamic no mName method (Ljava/lang/Object;Ljava/lang/String;)V bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 1, kotlin/jvm/internal/Intrinsics, (Ljava/lang/Object;Ljava/lang/String;)V, "checkParameterIsNotNull" ]
      // 008: aload 3
      // 009: ldc "createComplex"
      // 00b: invokedynamic no mName method (Ljava/lang/Object;Ljava/lang/String;)V bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 1, kotlin/jvm/internal/Intrinsics, (Ljava/lang/Object;Ljava/lang/String;)V, "checkParameterIsNotNull" ]
      // 010: aload 1
      // 011: invokedynamic no mName method (Lcom/gitlab/minecraft_defense_force/asm/radarEntity/server/ServerEntityRadarAccess;)Ljava/util/Collection; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, com/gitlab/minecraft_defense_force/asm/radarEntity/server/ServerEntityRadarAccess, ()Ljava/util/Collection;, "getEntityList" ]
      // 016: checkcast java/lang/Iterable
      // 019: invokedynamic no mName method (Ljava/lang/Iterable;)Lkotlin/sequences/Sequence; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 1, kotlin/collections/CollectionsKt, (Ljava/lang/Iterable;)Lkotlin/sequences/Sequence;, "asSequence" ]
      // 01e: astore 5
      // 020: bipush 0
      // 021: istore 6
      // 023: aload 5
      // 025: getstatic com/gitlab/minecraft_defense_force/asm/radarEntity/server/SingleServerRadarEntityData$checkCanInComplex$$inlined$filterIsInstance$1.INSTANCE /* FIXME: 匿名类名被混淆成数字，需人工确认实际类型 */ Lcom/gitlab/minecraft_defense_force/asm/radarEntity/server/SingleServerRadarEntityData$checkCanInComplex$$inlined$filterIsInstance$1;
      // 028: checkcast kotlin/jvm/functions/Function1
      // 02b: invokedynamic no mName method (Lkotlin/sequences/Sequence;Lkotlin/jvm/functions/Function1;)Lkotlin/sequences/Sequence; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 1, kotlin/sequences/SequencesKt, (Lkotlin/sequences/Sequence;Lkotlin/jvm/functions/Function1;)Lkotlin/sequences/Sequence;, "filter" ]
      // 030: dup
      // 031: ifnonnull 03f
      // 034: new kotlin/TypeCastException
      // 037: dup
      // 038: ldc_w "null cannot be cast to non-null type kotlin.sequences.Sequence<R>"
      // 03b: invokespecial kotlin/TypeCastException.<init> (Ljava/lang/String;)V
      // 03e: athrow
      // 03f: getstatic com/gitlab/minecraft_defense_force/asm/radarEntity/server/SingleServerRadarEntityData$checkCanInComplex$entityData$1.INSTANCE /* FIXME: 匿名类名被混淆成数字，需人工确认实际类型 */ Lcom/gitlab/minecraft_defense_force/asm/radarEntity/server/SingleServerRadarEntityData$checkCanInComplex$entityData$1;
      // 042: checkcast kotlin/jvm/functions/Function1
      // 045: invokedynamic no mName method (Lkotlin/sequences/Sequence;Lkotlin/jvm/functions/Function1;)Lkotlin/sequences/Sequence; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 1, kotlin/sequences/SequencesKt, (Lkotlin/sequences/Sequence;Lkotlin/jvm/functions/Function1;)Lkotlin/sequences/Sequence;, "filter" ]
      // 04a: new com/gitlab/minecraft_defense_force/asm/radarEntity/server/SingleServerRadarEntityData$checkCanInComplex$entityData$2
      // 04d: dup
      // 04e: aload 0
      // 04f: invokespecial com/gitlab/minecraft_defense_force/asm/radarEntity/server/SingleServerRadarEntityData$checkCanInComplex$entityData$2.<init> (Lcom/gitlab/minecraft_defense_force/asm/radarEntity/server/SingleServerRadarEntityData;)V
      // 052: checkcast kotlin/jvm/functions/Function1
      // 055: invokedynamic no mName method (Lkotlin/sequences/Sequence;Lkotlin/jvm/functions/Function1;)Lkotlin/sequences/Sequence; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 1, kotlin/sequences/SequencesKt, (Lkotlin/sequences/Sequence;Lkotlin/jvm/functions/Function1;)Lkotlin/sequences/Sequence;, "filterNot" ]
      // 05a: new com/gitlab/minecraft_defense_force/asm/radarEntity/server/SingleServerRadarEntityData$checkCanInComplex$entityData$3
      // 05d: dup
      // 05e: aload 0
      // 05f: invokespecial com/gitlab/minecraft_defense_force/asm/radarEntity/server/SingleServerRadarEntityData$checkCanInComplex$entityData$3.<init> (Lcom/gitlab/minecraft_defense_force/asm/radarEntity/server/SingleServerRadarEntityData;)V
      // 062: checkcast kotlin/jvm/functions/Function1
      // 065: invokedynamic no mName method (Lkotlin/sequences/Sequence;Lkotlin/jvm/functions/Function1;)Lkotlin/sequences/Sequence; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 1, kotlin/sequences/SequencesKt, (Lkotlin/sequences/Sequence;Lkotlin/jvm/functions/Function1;)Lkotlin/sequences/Sequence;, "filter" ]
      // 06a: invokedynamic no mName method (Lkotlin/sequences/Sequence;)Ljava/util/Set; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 1, kotlin/sequences/SequencesKt, (Lkotlin/sequences/Sequence;)Ljava/util/Set;, "toSet" ]
      // 06f: astore 4
      // 071: aload 0
      // 072: aload 4
      // 074: putfield com/gitlab/minecraft_defense_force/asm/radarEntity/server/SingleServerRadarEntityData.nearEntities Ljava/util/Set;
      // 077: aload 0
      // 078: getfield com/gitlab/minecraft_defense_force/asm/radarEntity/server/SingleServerRadarEntityData.nearEntities Ljava/util/Set;
      // 07b: checkcast java/lang/Iterable
      // 07e: astore 5
      // 080: bipush 0
      // 081: istore 6
      // 083: aload 5
      // 085: invokedynamic no mName method (Ljava/lang/Iterable;)Ljava/util/Iterator; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, java/lang/Iterable, ()Ljava/util/Iterator;, "iterator" ]
      // 08a: astore 7
      // 08c: aload 7
      // 08e: invokedynamic no mName method (Ljava/util/Iterator;)Z bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, java/util/Iterator, ()Z, "hasNext" ]
      // 093: ifeq 0bd
      // 096: aload 7
      // 098: invokedynamic no mName method (Ljava/util/Iterator;)Ljava/lang/Object; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, java/util/Iterator, ()Ljava/lang/Object;, "next" ]
      // 09d: astore 8
      // 09f: aload 8
      // 0a1: checkcast com/gitlab/minecraft_defense_force/asm/radarEntity/server/SingleServerRadarEntityData
      // 0a4: astore 9
      // 0a6: bipush 0
      // 0a7: istore 10
      // 0a9: aload 9
      // 0ab: aload 9
      // 0ad: getfield com/gitlab/minecraft_defense_force/asm/radarEntity/server/SingleServerRadarEntityData.nearEntities Ljava/util/Set;
      // 0b0: aload 0
      // 0b1: invokedynamic no mName method (Ljava/util/Set;Ljava/lang/Object;)Ljava/util/Set; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 1, kotlin/collections/SetsKt, (Ljava/util/Set;Ljava/lang/Object;)Ljava/util/Set;, "plus" ]
      // 0b6: putfield com/gitlab/minecraft_defense_force/asm/radarEntity/server/SingleServerRadarEntityData.nearEntities Ljava/util/Set;
      // 0b9: nop
      // 0ba: goto 08c
      // 0bd: nop
      // 0be: iload 2
      // 0bf: ifeq 20f
      // 0c2: aload 0
      // 0c3: getfield com/gitlab/minecraft_defense_force/asm/radarEntity/server/SingleServerRadarEntityData.registerComplex Lcom/gitlab/minecraft_defense_force/asm/radarEntity/server/ComplexServerRadarEntityData;
      // 0c6: ifnonnull 20f
      // 0c9: aload 4
      // 0cb: checkcast java/lang/Iterable
      // 0ce: astore 6
      // 0d0: bipush 0
      // 0d1: istore 7
      // 0d3: aload 6
      // 0d5: invokedynamic no mName method (Ljava/lang/Iterable;)Ljava/util/Iterator; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, java/lang/Iterable, ()Ljava/util/Iterator;, "iterator" ]
      // 0da: astore 8
      // 0dc: aload 8
      // 0de: invokedynamic no mName method (Ljava/util/Iterator;)Z bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, java/util/Iterator, ()Z, "hasNext" ]
      // 0e3: ifne 0ea
      // 0e6: aconst_null
      // 0e7: goto 171
      // 0ea: aload 8
      // 0ec: invokedynamic no mName method (Ljava/util/Iterator;)Ljava/lang/Object; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, java/util/Iterator, ()Ljava/lang/Object;, "next" ]
      // 0f1: astore 9
      // 0f3: aload 8
      // 0f5: invokedynamic no mName method (Ljava/util/Iterator;)Z bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, java/util/Iterator, ()Z, "hasNext" ]
      // 0fa: ifne 102
      // 0fd: aload 9
      // 0ff: goto 171
      // 102: aload 9
      // 104: checkcast com/gitlab/minecraft_defense_force/asm/radarEntity/server/SingleServerRadarEntityData
      // 107: astore 10
      // 109: bipush 0
      // 10a: istore 12
      // 10c: aload 10
      // 10e: invokedynamic no mName method (Lcom/gitlab/minecraft_defense_force/asm/radarEntity/server/SingleServerRadarEntityData;)Lcom/gitlab/minecraft_defense_force/asm/vector/Vec3D; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, com/gitlab/minecraft_defense_force/asm/radarEntity/server/SingleServerRadarEntityData, ()Lcom/gitlab/minecraft_defense_force/asm/vector/Vec3D;, "getEntityPos" ]
      // 113: aload 0
      // 114: invokedynamic no mName method (Lcom/gitlab/minecraft_defense_force/asm/radarEntity/server/SingleServerRadarEntityData;)Lcom/gitlab/minecraft_defense_force/asm/vector/Vec3D; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, com/gitlab/minecraft_defense_force/asm/radarEntity/server/SingleServerRadarEntityData, ()Lcom/gitlab/minecraft_defense_force/asm/vector/Vec3D;, "getEntityPos" ]
      // 119: invokedynamic no mName method (Lcom/gitlab/minecraft_defense_force/asm/vector/Vec3D;Lcom/gitlab/minecraft_defense_force/asm/vector/Vec3D;)Lcom/gitlab/minecraft_defense_force/asm/vector/Vec3D; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, com/gitlab/minecraft_defense_force/asm/vector/Vec3D, (Lcom/gitlab/minecraft_defense_force/asm/vector/Vec3D;)Lcom/gitlab/minecraft_defense_force/asm/vector/Vec3D;, "minus" ]
      // 11e: invokedynamic no mName method (Lcom/gitlab/minecraft_defense_force/asm/vector/Vec3D;)D bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, com/gitlab/minecraft_defense_force/asm/vector/Vec3D, ()D, "getNormPow2" ]
      // 123: dstore 10
      // 125: aload 8
      // 127: invokedynamic no mName method (Ljava/util/Iterator;)Ljava/lang/Object; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, java/util/Iterator, ()Ljava/lang/Object;, "next" ]
      // 12c: astore 12
      // 12e: aload 12
      // 130: checkcast com/gitlab/minecraft_defense_force/asm/radarEntity/server/SingleServerRadarEntityData
      // 133: astore 13
      // 135: bipush 0
      // 136: istore 15
      // 138: aload 13
      // 13a: invokedynamic no mName method (Lcom/gitlab/minecraft_defense_force/asm/radarEntity/server/SingleServerRadarEntityData;)Lcom/gitlab/minecraft_defense_force/asm/vector/Vec3D; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, com/gitlab/minecraft_defense_force/asm/radarEntity/server/SingleServerRadarEntityData, ()Lcom/gitlab/minecraft_defense_force/asm/vector/Vec3D;, "getEntityPos" ]
      // 13f: aload 0
      // 140: invokedynamic no mName method (Lcom/gitlab/minecraft_defense_force/asm/radarEntity/server/SingleServerRadarEntityData;)Lcom/gitlab/minecraft_defense_force/asm/vector/Vec3D; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, com/gitlab/minecraft_defense_force/asm/radarEntity/server/SingleServerRadarEntityData, ()Lcom/gitlab/minecraft_defense_force/asm/vector/Vec3D;, "getEntityPos" ]
      // 145: invokedynamic no mName method (Lcom/gitlab/minecraft_defense_force/asm/vector/Vec3D;Lcom/gitlab/minecraft_defense_force/asm/vector/Vec3D;)Lcom/gitlab/minecraft_defense_force/asm/vector/Vec3D; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, com/gitlab/minecraft_defense_force/asm/vector/Vec3D, (Lcom/gitlab/minecraft_defense_force/asm/vector/Vec3D;)Lcom/gitlab/minecraft_defense_force/asm/vector/Vec3D;, "minus" ]
      // 14a: invokedynamic no mName method (Lcom/gitlab/minecraft_defense_force/asm/vector/Vec3D;)D bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, com/gitlab/minecraft_defense_force/asm/vector/Vec3D, ()D, "getNormPow2" ]
      // 14f: dstore 13
      // 151: dload 10
      // 153: dload 13
      // 155: invokedynamic no mName method (DD)I bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 1, java/lang/Double, (DD)I, "compare" ]
      // 15a: ifle 165
      // 15d: aload 12
      // 15f: astore 9
      // 161: dload 13
      // 163: dstore 10
      // 165: aload 8
      // 167: invokedynamic no mName method (Ljava/util/Iterator;)Z bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, java/util/Iterator, ()Z, "hasNext" ]
      // 16c: ifne 125
      // 16f: aload 9
      // 171: checkcast com/gitlab/minecraft_defense_force/asm/radarEntity/server/SingleServerRadarEntityData
      // 174: dup
      // 175: ifnull 17b
      // 178: goto 17d
      // 17b: pop
      // 17c: return
      // 17d: astore 5
      // 17f: aload 5
      // 181: getfield com/gitlab/minecraft_defense_force/asm/radarEntity/server/SingleServerRadarEntityData.registerComplex Lcom/gitlab/minecraft_defense_force/asm/radarEntity/server/ComplexServerRadarEntityData;
      // 184: astore 6
      // 186: aload 6
      // 188: ifnonnull 207
      // 18b: aload 4
      // 18d: checkcast java/lang/Iterable
      // 190: astore 8
      // 192: bipush 0
      // 193: istore 9
      // 195: aload 8
      // 197: astore 10
      // 199: new java/util/ArrayList
      // 19c: dup
      // 19d: invokespecial java/util/ArrayList.<init> ()V
      // 1a0: checkcast java/util/Collection
      // 1a3: astore 12
      // 1a5: bipush 0
      // 1a6: istore 13
      // 1a8: aload 10
      // 1aa: invokedynamic no mName method (Ljava/lang/Iterable;)Ljava/util/Iterator; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, java/lang/Iterable, ()Ljava/util/Iterator;, "iterator" ]
      // 1af: astore 15
      // 1b1: aload 15
      // 1b3: invokedynamic no mName method (Ljava/util/Iterator;)Z bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, java/util/Iterator, ()Z, "hasNext" ]
      // 1b8: ifeq 1eb
      // 1bb: aload 15
      // 1bd: invokedynamic no mName method (Ljava/util/Iterator;)Ljava/lang/Object; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, java/util/Iterator, ()Ljava/lang/Object;, "next" ]
      // 1c2: astore 16
      // 1c4: aload 16
      // 1c6: checkcast com/gitlab/minecraft_defense_force/asm/radarEntity/server/SingleServerRadarEntityData
      // 1c9: astore 17
      // 1cb: bipush 0
      // 1cc: istore 18
      // 1ce: aload 17
      // 1d0: getfield com/gitlab/minecraft_defense_force/asm/radarEntity/server/SingleServerRadarEntityData.registerComplex Lcom/gitlab/minecraft_defense_force/asm/radarEntity/server/ComplexServerRadarEntityData;
      // 1d3: ifnonnull 1da
      // 1d6: bipush 1
      // 1d7: goto 1db
      // 1da: bipush 0
      // 1db: ifeq 1b1
      // 1de: aload 12
      // 1e0: aload 16
      // 1e2: invokedynamic no mName method (Ljava/util/Collection;Ljava/lang/Object;)Z bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, java/util/Collection, (Ljava/lang/Object;)Z, "add" ]
      // 1e7: pop
      // 1e8: goto 1b1
      // 1eb: aload 12
      // 1ed: checkcast java/util/List
      // 1f0: astore 7
      // 1f2: aload 3
      // 1f3: aload 7
      // 1f5: checkcast java/util/Collection
      // 1f8: aload 0
      // 1f9: invokedynamic no mName method (Ljava/util/Collection;Ljava/lang/Object;)Ljava/util/List; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 1, kotlin/collections/CollectionsKt, (Ljava/util/Collection;Ljava/lang/Object;)Ljava/util/List;, "plus" ]
      // 1fe: invokedynamic no mName method (Lkotlin/jvm/functions/Function1;Ljava/lang/Object;)Ljava/lang/Object; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, kotlin/jvm/functions/Function1, (Ljava/lang/Object;)Ljava/lang/Object;, "invoke" ]
      // 203: pop
      // 204: goto 20f
      // 207: aload 6
      // 209: aload 0
      // 20a: invokedynamic no mName method (Lcom/gitlab/minecraft_defense_force/asm/radarEntity/server/ComplexServerRadarEntityData;Lcom/gitlab/minecraft_defense_force/asm/radarEntity/server/SingleServerRadarEntityData;)V bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, com/gitlab/minecraft_defense_force/asm/radarEntity/server/ComplexServerRadarEntityData, (Lcom/gitlab/minecraft_defense_force/asm/radarEntity/server/SingleServerRadarEntityData;)V, "registerEntity" ]
      // 20f: return
   }

   public fun isLost(): Boolean {
      return this.getLostCnt()
         >= ASMConfigCore.INSTANCE.getRsLost()
      }

   public fun updateRiders(rider1: List<EntityBasicInfo>, time: Long) {
      if (this.getLastUpdateTime() == time) {
         this.rider.addAll(rider1)
      } else {
         this.rider = CollectionsKt.toMutableList(rider1)
      }
   }

   public override fun toString(): String {
      return StringBuilder().append(this.getEntityName()).append(" ( id=").append(this.entityID).append(", TrNo=").append(this.getTrNo()).append(", status=").append(this.getStatus()).append(" )").toString()
   }

   public override fun realEntityPos(world: World): Vec3D {
      val var10000: Entity = world.func_73045_a(this.entityID)
      if (var10000 != null) {
         val var2: Vec3D = KotlinUtil.getPos(var10000)
         if (var2 != null) {
            return var2
         }
      }

      return this.getEntityPos()
   }

   public override fun realEntityMotion(world: World): Vec3D {
      val var10000: Entity = world.func_73045_a(this.entityID)
      if (var10000 != null) {
         val var2: Vec3D = KotlinUtil.getMotion(var10000)
         if (var2 != null) {
            return var2
         }
      }

      return this.getMotion()
   }

   public override fun realEntities(world: World): List<Entity> {
      return CollectionsKt.listOf(world.func_73045_a(this.entityID))
   }

   public override fun sync(radarData: ServerEntityRadarAccess) {
   }

   init {
      Intrinsics.checkParameterIsNotNull(trAlly, "trAlly")
      Intrinsics.checkParameterIsNotNull(riders, "riders")
      Intrinsics.checkParameterIsNotNull(entity, "entity")
      Intrinsics.checkParameterIsNotNull(era, "era")
      Intrinsics.checkParameterIsNotNull(entityName, "entityName")
      val var10001: Int = trAlly.trackNo
      val var10003: Vec3D = pos
      val var10004: World = entity.field_70170_p
      Intrinsics.checkExpressionValueIsNotNull(entity.field_70170_p, "entity.worldObj")
      super(var10001, entityName, var10003, var10004.func_82737_E(), era, null)
      this.trAlly = trAlly
      this.entityID = entity.func_145782_y()
      this.ally = Ally.Unknown
      this.rider = riders
      this.ally = Ally.Unknown
      ModAegisSystem.Companion.proxy.dataAddUPIDTr.put(this.entityID, this.trAlly)
      riders.add(this.trAlly)
      this.entityHeight = this.entityHeight
      riders.add(this.trAlly)
      this.ally = this.trAlly.ally
      if (ModAegisSystem.Companion.proxy.noneAssignEntityType.contains(entityName)) {
         ModAegisSystem.Companion.proxy.dataAddUPIDTr.put(this.entityID, this.trAlly)
      }

      val var10000: Int = this.trAlly.complexTrackNo
      if (var10000 != null) {
         var var15: ServerRadarEntityData = this.getEntityRadarAccess().getEntityDataFromTrack(var10000.intValue())
         if (var15 !is ComplexServerRadarEntityData) {
            var15 = null
         }

         val var16: ComplexServerRadarEntityData = var15 as ComplexServerRadarEntityData
         if (var15 as ComplexServerRadarEntityData != null) {
            var16.tryRegisterEntity(this)
         }
      }

      this.nearEntities = SetsKt.emptySet()
   }
}
