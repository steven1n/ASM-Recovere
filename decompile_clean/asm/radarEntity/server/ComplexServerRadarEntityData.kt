package com.gitlab.minecraft_defense_force.asm.radarEntity.server

import com.gitlab.minecraft_defense_force.asm.CommonVars
import com.gitlab.minecraft_defense_force.asm.network.KotlinUtilKt
import com.gitlab.minecraft_defense_force.asm.network.PacketHandlerASM
import com.gitlab.minecraft_defense_force.asm.network.radar.AllyShareMessage
import com.gitlab.minecraft_defense_force.asm.radarEntity.Ally
import com.gitlab.minecraft_defense_force.asm.toolStruct.EntityBasicInfo
import com.gitlab.minecraft_defense_force.asm.toolStruct.KotlinUtil
import com.gitlab.minecraft_defense_force.asm.vector.UtilKt
import com.gitlab.minecraft_defense_force.asm.vector.Vec3D
import java.util.ArrayList
import java.util.LinkedHashMap
import java.util.LinkedHashSet
import java.util.Map.Entry
import kotlin.jvm.functions.Function1
import kotlin.jvm.internal.DoubleCompanionObject
import kotlin.jvm.internal.Intrinsics
import net.minecraft.entity.Entity
import net.minecraft.world.World

public class ComplexServerRadarEntityData(era: ServerEntityRadarAccess, entities: Iterable<SingleServerRadarEntityData>) : ServerRadarEntityData {
   private final var _entityList: MutableSet<SingleServerRadarEntityData>

   public open var ally: Ally
      public open set(value) {
         val var4: java.util.Iterator = this.getEntityList().iterator()

         while (var4.hasNext()) {
            var4.next() as SingleServerRadarEntityData.setAlly(value)
         }

         this.ally = value
      }


   @JvmStatic
   public ComplexServerRadarEntityData.Companion Companion = ComplexServerRadarEntityData.Companion(null);

   public final val entityList: Set<SingleServerRadarEntityData>
      public final get() {
         return this._entityList
      }


   public open val entityHeight: Float
      public open get() {
         var var10000: java.lang.Double = SequencesKt.max(SequencesKt.map(CollectionsKt.asSequence(this.getEntityList()), { it ->
                  it.getEntityPos()
                        .y
                     + it.getEntityHeight()
                  }))
         if (var10000 == null) {
            Intrinsics.throwNpe()
         }

         val highest: Double = var10000.doubleValue()
         var10000 = SequencesKt.min(SequencesKt.map(CollectionsKt.asSequence(this.getEntityList()), { it ->
                  it.getEntityPos()
                     .y
               }))
         if (var10000 == null) {
            Intrinsics.throwNpe()
         }

         return (float)(highest - var10000.doubleValue())
      }


   public fun registerEntity(entityData: SingleServerRadarEntityData) {
      val var10000: ComplexServerRadarEntityData = entityData.getRegisterComplex()
      if (var10000 != null) {
         var10000.unregisterEntity(entityData)
      }

      this._entityList.add(entityData)
      entityData.setRegisterComplex$ASM__1_7_10_(this)
      entityData.setAlly(this.getAlly())
      KotlinUtilKt.sendPacketPlayers(PacketHandlerASM.INSTANCE, AllyShareMessage(
            this.getEntityRadarAccess(),
            entityData.getTrNo(),
            this.getAlly()
         ), this.getEntityRadarAccess().getShareRequestedEDP())
   }

   public fun tryRegisterEntity(singleRadarEntityData: SingleServerRadarEntityData) {
      val `$this$any$iv`: java.lang.Iterable = this.getEntityList()
      var var10000: Boolean
      if (`$this$any$iv` is java.util.Collection
         && `$this$any$iv` as java.util.Collection.isEmpty()) {
         var10000 = false
      } else {
         run label43@{
            val var4: java.util.Iterator = `$this$any$iv`.iterator()

            while (var4.hasNext()) {
               if (var4.next() as SingleServerRadarEntityData.getEntityPos().minus(singleRadarEntityData.getEntityPos()).getNorm()
                  < 5) {
                  var10000 = true
                  return@label43
               }
            }

            var10000 = false
         }
      }

      if (var10000) {
         this.registerEntity(singleRadarEntityData)
      }
   }

   public fun unregisterEntity(entityData: SingleServerRadarEntityData) {
      this._entityList.remove(entityData)
      entityData.setRegisterComplex$ASM__1_7_10_(null as ComplexServerRadarEntityData)
   }

   public fun unregisterAllEntity() {
      val `iterator$iv`: java.util.Iterator = this._entityList.iterator()

      while (`iterator$iv`.hasNext()) {
         val entityData: SingleServerRadarEntityData = `iterator$iv`.next() as SingleServerRadarEntityData
         `iterator$iv`.remove()
         entityData.setRegisterComplex$ASM__1_7_10_(null as ComplexServerRadarEntityData)
      }
   }

   public fun isValidComplex(): Boolean {
      return !this.isNotValidComplex()
   }

   public fun isNotValidComplex(): Boolean {
      return this._entityList.size() == 0
         || this._entityList.size() == 1
      }

   public fun update(worldTime: Long, config: SREDUpdateConfig) {
      val `$this$map$iv`: java.lang.Iterable = this.getEntityList()
      val `destination$iv$iv`: java.util.Collection = ArrayList(
         CollectionsKt.collectionSizeOrDefault(`$this$map$iv`, 10)
      )
      val var9: java.util.Iterator = `$this$map$iv`.iterator()

      while (var9.hasNext()) {
         `destination$iv$iv`.add(var9.next() as SingleServerRadarEntityData.getEntityPos())
      }

      this.update(UtilKt.average(`destination$iv$iv` as java.util.List), worldTime, config)
      this.resetVisibleSystems()
   }

   private fun resetVisibleSystems() {
      val `$this$flatMapTo$iv`: java.lang.Iterable = this.getEntityList()
      val var10: java.util.Collection = LinkedHashSet()
      val var4: java.util.Iterator = `$this$flatMapTo$iv`.iterator()

      while (var4.hasNext()) {
         CollectionsKt.addAll(var10, var4.next() as SingleServerRadarEntityData.getVisibleSystems())
      }

      this.setVisibleSystems(var10 as java.util.Set)
   }

   public fun checkIsSpited(createComplex: (Iterable<SingleServerRadarEntityData>) -> ComplexServerRadarEntityData) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot invoke "org.jetbrains.java.decompiler.main.rels.ClassWrapper.getMethodWrapper(String, String)" because "wrapper" is null
      //   at org.vineflower.kotlin.struct.KFunction.lambda$parse$9(KFunction.java:196)
      //   at org.vineflower.kotlin.expr.KFieldExprent.toJava(KFieldExprent.java:56)
      //   at org.vineflower.kotlin.expr.KFunctionExprent.toJava(KFunctionExprent.java:196)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1054)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.InvocationExprent.appendParamList(InvocationExprent.java:1151)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.InvocationExprent.toJava(InvocationExprent.java:921)
      //
      // Bytecode:
      // 000: aload 1
      // 001: ldc_w "createComplex"
      // 004: invokedynamic no mName method (Ljava/lang/Object;Ljava/lang/String;)V bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 1, kotlin/jvm/internal/Intrinsics, (Ljava/lang/Object;Ljava/lang/String;)V, "checkParameterIsNotNull" ]
      // 009: bipush 0
      // 00a: istore 3
      // 00b: new java/util/LinkedHashSet
      // 00e: dup
      // 00f: invokespecial java/util/LinkedHashSet.<init> ()V
      // 012: checkcast java/util/Set
      // 015: astore 2
      // 016: aload 0
      // 017: invokedynamic no mName method (Lcom/gitlab/minecraft_defense_force/asm/radarEntity/server/ComplexServerRadarEntityData;)Ljava/util/Set; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, com/gitlab/minecraft_defense_force/asm/radarEntity/server/ComplexServerRadarEntityData, ()Ljava/util/Set;, "getEntityList" ]
      // 01c: checkcast java/lang/Iterable
      // 01f: invokedynamic no mName method (Ljava/lang/Iterable;)Ljava/util/Set; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 1, kotlin/collections/CollectionsKt, (Ljava/lang/Iterable;)Ljava/util/Set;, "toMutableSet" ]
      // 024: astore 4
      // 026: bipush 0
      // 027: istore 5
      // 029: bipush 0
      // 02a: istore 6
      // 02c: aload 4
      // 02e: astore 7
      // 030: bipush 0
      // 031: istore 8
      // 033: aload 7
      // 035: getstatic com/gitlab/minecraft_defense_force/asm/radarEntity/server/ComplexServerRadarEntityData$checkIsSpited$entitySet$1$1.INSTANCE /* FIXME: 匿名类名被混淆成数字，需人工确认实际类型 */ Lcom/gitlab/minecraft_defense_force/asm/radarEntity/server/ComplexServerRadarEntityData$checkIsSpited$entitySet$1$1;
      // 038: checkcast java/util/function/Predicate
      // 03b: invokedynamic no mName method (Ljava/util/Set;Ljava/util/function/Predicate;)Z bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, java/util/Set, (Ljava/util/function/Predicate;)Z, "removeIf" ]
      // 040: pop
      // 041: aload 4
      // 043: astore 3
      // 044: aload 3
      // 045: checkcast java/util/Collection
      // 048: astore 4
      // 04a: bipush 0
      // 04b: istore 5
      // 04d: aload 4
      // 04f: invokedynamic no mName method (Ljava/util/Collection;)Z bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, java/util/Collection, ()Z, "isEmpty" ]
      // 054: ifne 05b
      // 057: bipush 1
      // 058: goto 05c
      // 05b: bipush 0
      // 05c: ifeq 1d0
      // 05f: aload 3
      // 060: checkcast java/lang/Iterable
      // 063: invokedynamic no mName method (Ljava/lang/Iterable;)Ljava/lang/Object; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 1, kotlin/collections/CollectionsKt, (Ljava/lang/Iterable;)Ljava/lang/Object;, "first" ]
      // 068: checkcast com/gitlab/minecraft_defense_force/asm/radarEntity/server/SingleServerRadarEntityData
      // 06b: astore 4
      // 06d: bipush 0
      // 06e: istore 6
      // 070: new java/util/LinkedHashSet
      // 073: dup
      // 074: invokespecial java/util/LinkedHashSet.<init> ()V
      // 077: checkcast java/util/Set
      // 07a: astore 5
      // 07c: bipush 1
      // 07d: anewarray 196
      // 080: dup
      // 081: bipush 0
      // 082: aload 4
      // 084: aastore
      // 085: invokedynamic no mName method ([Ljava/lang/Object;)Ljava/util/List; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 1, kotlin/collections/CollectionsKt, ([Ljava/lang/Object;)Ljava/util/List;, "mutableListOf" ]
      // 08a: astore 6
      // 08c: bipush 0
      // 08d: istore 7
      // 08f: bipush 0
      // 090: istore 8
      // 092: getstatic com/gitlab/minecraft_defense_force/asm/toolStruct/NextOp.Next Lcom/gitlab/minecraft_defense_force/asm/toolStruct/NextOp;
      // 095: astore 9
      // 097: aload 6
      // 099: iload 7
      // 09b: invokedynamic no mName method (Ljava/util/List;I)Ljava/util/ListIterator; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, java/util/List, (I)Ljava/util/ListIterator;, "listIterator" ]
      // 0a0: astore 10
      // 0a2: aload 9
      // 0a4: aload 10
      // 0a6: invokedynamic no mName method (Lcom/gitlab/minecraft_defense_force/asm/toolStruct/NextOp;Ljava/util/ListIterator;)Z bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, com/gitlab/minecraft_defense_force/asm/toolStruct/NextOp, (Ljava/util/ListIterator;)Z, "has" ]
      // 0ab: ifeq 19b
      // 0ae: aload 10
      // 0b0: aload 9
      // 0b2: aload 10
      // 0b4: invokedynamic no mName method (Lcom/gitlab/minecraft_defense_force/asm/toolStruct/NextOp;Ljava/util/ListIterator;)Ljava/lang/Object; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, com/gitlab/minecraft_defense_force/asm/toolStruct/NextOp, (Ljava/util/ListIterator;)Ljava/lang/Object;, "get" ]
      // 0b9: checkcast com/gitlab/minecraft_defense_force/asm/radarEntity/server/SingleServerRadarEntityData
      // 0bc: astore 11
      // 0be: astore 12
      // 0c0: bipush 0
      // 0c1: istore 13
      // 0c3: aload 12
      // 0c5: invokedynamic no mName method (Ljava/util/ListIterator;)V bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, java/util/ListIterator, ()V, "remove" ]
      // 0ca: aload 3
      // 0cb: aload 11
      // 0cd: invokedynamic no mName method (Ljava/util/Set;Ljava/lang/Object;)Z bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, java/util/Set, (Ljava/lang/Object;)Z, "contains" ]
      // 0d2: ifeq 193
      // 0d5: aload 3
      // 0d6: aload 11
      // 0d8: invokedynamic no mName method (Ljava/util/Set;Ljava/lang/Object;)Z bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, java/util/Set, (Ljava/lang/Object;)Z, "remove" ]
      // 0dd: pop
      // 0de: aload 5
      // 0e0: aload 11
      // 0e2: invokedynamic no mName method (Ljava/util/Set;Ljava/lang/Object;)Z bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, java/util/Set, (Ljava/lang/Object;)Z, "contains" ]
      // 0e7: ifne 193
      // 0ea: aload 2
      // 0eb: checkcast java/lang/Iterable
      // 0ee: astore 14
      // 0f0: bipush 0
      // 0f1: istore 15
      // 0f3: aload 14
      // 0f5: instanceof java/util/Collection
      // 0f8: ifeq 10c
      // 0fb: aload 14
      // 0fd: checkcast java/util/Collection
      // 100: invokedynamic no mName method (Ljava/util/Collection;)Z bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, java/util/Collection, ()Z, "isEmpty" ]
      // 105: ifeq 10c
      // 108: bipush 0
      // 109: goto 143
      // 10c: aload 14
      // 10e: invokedynamic no mName method (Ljava/lang/Iterable;)Ljava/util/Iterator; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, java/lang/Iterable, ()Ljava/util/Iterator;, "iterator" ]
      // 113: astore 16
      // 115: aload 16
      // 117: invokedynamic no mName method (Ljava/util/Iterator;)Z bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, java/util/Iterator, ()Z, "hasNext" ]
      // 11c: ifeq 142
      // 11f: aload 16
      // 121: invokedynamic no mName method (Ljava/util/Iterator;)Ljava/lang/Object; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, java/util/Iterator, ()Ljava/lang/Object;, "next" ]
      // 126: astore 17
      // 128: aload 17
      // 12a: checkcast java/util/Set
      // 12d: astore 18
      // 12f: bipush 0
      // 130: istore 19
      // 132: aload 18
      // 134: aload 11
      // 136: invokedynamic no mName method (Ljava/util/Set;Ljava/lang/Object;)Z bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, java/util/Set, (Ljava/lang/Object;)Z, "contains" ]
      // 13b: ifeq 115
      // 13e: bipush 1
      // 13f: goto 143
      // 142: bipush 0
      // 143: ifne 193
      // 146: aload 5
      // 148: aload 11
      // 14a: invokedynamic no mName method (Ljava/util/Set;Ljava/lang/Object;)Z bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, java/util/Set, (Ljava/lang/Object;)Z, "add" ]
      // 14f: pop
      // 150: aload 11
      // 152: invokedynamic no mName method (Lcom/gitlab/minecraft_defense_force/asm/radarEntity/server/SingleServerRadarEntityData;)Ljava/util/Set; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, com/gitlab/minecraft_defense_force/asm/radarEntity/server/SingleServerRadarEntityData, ()Ljava/util/Set;, "getNearEntities" ]
      // 157: checkcast java/lang/Iterable
      // 15a: astore 14
      // 15c: bipush 0
      // 15d: istore 15
      // 15f: aload 14
      // 161: invokedynamic no mName method (Ljava/lang/Iterable;)Ljava/util/Iterator; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, java/lang/Iterable, ()Ljava/util/Iterator;, "iterator" ]
      // 166: astore 16
      // 168: aload 16
      // 16a: invokedynamic no mName method (Ljava/util/Iterator;)Z bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, java/util/Iterator, ()Z, "hasNext" ]
      // 16f: ifeq 192
      // 172: aload 16
      // 174: invokedynamic no mName method (Ljava/util/Iterator;)Ljava/lang/Object; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, java/util/Iterator, ()Ljava/lang/Object;, "next" ]
      // 179: astore 17
      // 17b: aload 17
      // 17d: checkcast com/gitlab/minecraft_defense_force/asm/radarEntity/server/SingleServerRadarEntityData
      // 180: astore 18
      // 182: bipush 0
      // 183: istore 19
      // 185: aload 12
      // 187: aload 18
      // 189: invokedynamic no mName method (Ljava/util/ListIterator;Ljava/lang/Object;)V bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, java/util/ListIterator, (Ljava/lang/Object;)V, "add" ]
      // 18e: nop
      // 18f: goto 168
      // 192: nop
      // 193: getstatic com/gitlab/minecraft_defense_force/asm/toolStruct/NextOp.Previous Lcom/gitlab/minecraft_defense_force/asm/toolStruct/NextOp;
      // 196: astore 9
      // 198: goto 0a2
      // 19b: nop
      // 19c: aload 5
      // 19e: checkcast java/util/Collection
      // 1a1: astore 6
      // 1a3: bipush 0
      // 1a4: istore 7
      // 1a6: aload 6
      // 1a8: invokedynamic no mName method (Ljava/util/Collection;)Z bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, java/util/Collection, ()Z, "isEmpty" ]
      // 1ad: ifne 1b4
      // 1b0: bipush 1
      // 1b1: goto 1b5
      // 1b4: bipush 0
      // 1b5: ifeq 1c1
      // 1b8: aload 2
      // 1b9: aload 5
      // 1bb: invokedynamic no mName method (Ljava/util/Set;Ljava/lang/Object;)Z bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, java/util/Set, (Ljava/lang/Object;)Z, "add" ]
      // 1c0: pop
      // 1c1: aload 3
      // 1c2: aload 5
      // 1c4: checkcast java/util/Collection
      // 1c7: invokedynamic no mName method (Ljava/util/Set;Ljava/util/Collection;)Z bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, java/util/Set, (Ljava/util/Collection;)Z, "removeAll" ]
      // 1cc: pop
      // 1cd: goto 044
      // 1d0: aload 2
      // 1d1: invokedynamic no mName method (Ljava/util/Set;)I bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, java/util/Set, ()I, "size" ]
      // 1d6: bipush 1
      // 1d7: if_icmpne 2f5
      // 1da: aload 0
      // 1db: invokedynamic no mName method (Lcom/gitlab/minecraft_defense_force/asm/radarEntity/server/ComplexServerRadarEntityData;)V bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, com/gitlab/minecraft_defense_force/asm/radarEntity/server/ComplexServerRadarEntityData, ()V, "unregisterAllEntity" ]
      // 1e0: aload 2
      // 1e1: checkcast java/lang/Iterable
      // 1e4: invokedynamic no mName method (Ljava/lang/Iterable;)Ljava/lang/Object; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 1, kotlin/collections/CollectionsKt, (Ljava/lang/Iterable;)Ljava/lang/Object;, "single" ]
      // 1e9: checkcast java/util/Set
      // 1ec: invokedynamic no mName method (Ljava/util/Set;)I bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, java/util/Set, ()I, "size" ]
      // 1f1: bipush 1
      // 1f2: if_icmple 242
      // 1f5: aload 2
      // 1f6: checkcast java/lang/Iterable
      // 1f9: invokedynamic no mName method (Ljava/lang/Iterable;)Ljava/lang/Object; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 1, kotlin/collections/CollectionsKt, (Ljava/lang/Iterable;)Ljava/lang/Object;, "single" ]
      // 1fe: checkcast java/lang/Iterable
      // 201: astore 4
      // 203: aload 0
      // 204: astore 5
      // 206: bipush 0
      // 207: istore 6
      // 209: aload 4
      // 20b: invokedynamic no mName method (Ljava/lang/Iterable;)Ljava/util/Iterator; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, java/lang/Iterable, ()Ljava/util/Iterator;, "iterator" ]
      // 210: astore 7
      // 212: aload 7
      // 214: invokedynamic no mName method (Ljava/util/Iterator;)Z bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, java/util/Iterator, ()Z, "hasNext" ]
      // 219: ifeq 23f
      // 21c: aload 7
      // 21e: invokedynamic no mName method (Ljava/util/Iterator;)Ljava/lang/Object; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, java/util/Iterator, ()Ljava/lang/Object;, "next" ]
      // 223: astore 8
      // 225: aload 8
      // 227: checkcast com/gitlab/minecraft_defense_force/asm/radarEntity/server/SingleServerRadarEntityData
      // 22a: astore 9
      // 22c: bipush 0
      // 22d: istore 10
      // 22f: aload 5
      // 231: checkcast com/gitlab/minecraft_defense_force/asm/radarEntity/server/ComplexServerRadarEntityData
      // 234: aload 9
      // 236: invokedynamic no mName method (Lcom/gitlab/minecraft_defense_force/asm/radarEntity/server/ComplexServerRadarEntityData;Lcom/gitlab/minecraft_defense_force/asm/radarEntity/server/SingleServerRadarEntityData;)V bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, com/gitlab/minecraft_defense_force/asm/radarEntity/server/ComplexServerRadarEntityData, (Lcom/gitlab/minecraft_defense_force/asm/radarEntity/server/SingleServerRadarEntityData;)V, "registerEntity" ]
      // 23b: nop
      // 23c: goto 212
      // 23f: goto 588
      // 242: new java/lang/StringBuilder
      // 245: dup
      // 246: invokespecial java/lang/StringBuilder.<init> ()V
      // 249: ldc_w "complex #"
      // 24c: invokedynamic no mName method (Ljava/lang/StringBuilder;Ljava/lang/String;)Ljava/lang/StringBuilder; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, java/lang/StringBuilder, (Ljava/lang/String;)Ljava/lang/StringBuilder;, "append" ]
      // 251: aload 0
      // 252: invokedynamic no mName method (Lcom/gitlab/minecraft_defense_force/asm/radarEntity/server/ComplexServerRadarEntityData;)I bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, com/gitlab/minecraft_defense_force/asm/radarEntity/server/ComplexServerRadarEntityData, ()I, "getTrNo" ]
      // 257: invokedynamic no mName method (Ljava/lang/StringBuilder;I)Ljava/lang/StringBuilder; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, java/lang/StringBuilder, (I)Ljava/lang/StringBuilder;, "append" ]
      // 25c: ldc_w " is empty: "
      // 25f: invokedynamic no mName method (Ljava/lang/StringBuilder;Ljava/lang/String;)Ljava/lang/StringBuilder; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, java/lang/StringBuilder, (Ljava/lang/String;)Ljava/lang/StringBuilder;, "append" ]
      // 264: aload 2
      // 265: checkcast java/lang/Iterable
      // 268: invokedynamic no mName method (Ljava/lang/Iterable;)Ljava/lang/Object; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 1, kotlin/collections/CollectionsKt, (Ljava/lang/Iterable;)Ljava/lang/Object;, "single" ]
      // 26d: checkcast java/lang/Iterable
      // 270: astore 4
      // 272: astore 22
      // 274: bipush 0
      // 275: istore 5
      // 277: aload 4
      // 279: astore 6
      // 27b: new java/util/ArrayList
      // 27e: dup
      // 27f: aload 4
      // 281: bipush 10
      // 283: invokedynamic no mName method (Ljava/lang/Iterable;I)I bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 1, kotlin/collections/CollectionsKt, (Ljava/lang/Iterable;I)I, "collectionSizeOrDefault" ]
      // 288: invokespecial java/util/ArrayList.<init> (I)V
      // 28b: checkcast java/util/Collection
      // 28e: astore 7
      // 290: bipush 0
      // 291: istore 8
      // 293: aload 6
      // 295: invokedynamic no mName method (Ljava/lang/Iterable;)Ljava/util/Iterator; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, java/lang/Iterable, ()Ljava/util/Iterator;, "iterator" ]
      // 29a: astore 9
      // 29c: aload 9
      // 29e: invokedynamic no mName method (Ljava/util/Iterator;)Z bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, java/util/Iterator, ()Z, "hasNext" ]
      // 2a3: ifeq 2d8
      // 2a6: aload 9
      // 2a8: invokedynamic no mName method (Ljava/util/Iterator;)Ljava/lang/Object; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, java/util/Iterator, ()Ljava/lang/Object;, "next" ]
      // 2ad: astore 10
      // 2af: aload 7
      // 2b1: aload 10
      // 2b3: checkcast com/gitlab/minecraft_defense_force/asm/radarEntity/server/SingleServerRadarEntityData
      // 2b6: astore 11
      // 2b8: astore 23
      // 2ba: bipush 0
      // 2bb: istore 12
      // 2bd: aload 11
      // 2bf: invokedynamic no mName method (Lcom/gitlab/minecraft_defense_force/asm/radarEntity/server/SingleServerRadarEntityData;)I bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, com/gitlab/minecraft_defense_force/asm/radarEntity/server/SingleServerRadarEntityData, ()I, "getTrNo" ]
      // 2c4: invokedynamic no mName method (I)Ljava/lang/Integer; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 1, java/lang/Integer, (I)Ljava/lang/Integer;, "valueOf" ]
      // 2c9: astore 24
      // 2cb: aload 23
      // 2cd: aload 24
      // 2cf: invokedynamic no mName method (Ljava/util/Collection;Ljava/lang/Object;)Z bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, java/util/Collection, (Ljava/lang/Object;)Z, "add" ]
      // 2d4: pop
      // 2d5: goto 29c
      // 2d8: aload 7
      // 2da: checkcast java/util/List
      // 2dd: astore 23
      // 2df: aload 22
      // 2e1: aload 23
      // 2e3: invokedynamic no mName method (Ljava/lang/StringBuilder;Ljava/lang/Object;)Ljava/lang/StringBuilder; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, java/lang/StringBuilder, (Ljava/lang/Object;)Ljava/lang/StringBuilder;, "append" ]
      // 2e8: invokedynamic no mName method (Ljava/lang/StringBuilder;)Ljava/lang/String; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, java/lang/StringBuilder, ()Ljava/lang/String;, "toString" ]
      // 2ed: invokedynamic no mName method (Ljava/lang/String;)V bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 1, com/gitlab/minecraft_defense_force/asm/Logger, (Ljava/lang/String;)V, "info" ]
      // 2f2: goto 588
      // 2f5: aload 2
      // 2f6: checkcast java/lang/Iterable
      // 2f9: astore 5
      // 2fb: bipush 0
      // 2fc: istore 6
      // 2fe: aload 5
      // 300: astore 7
      // 302: bipush 0
      // 303: istore 8
      // 305: new com/gitlab/minecraft_defense_force/asm/radarEntity/server/ComplexServerRadarEntityData$checkIsSpited$$inlined$sortedByDescending$1
      // 308: dup
      // 309: invokespecial com/gitlab/minecraft_defense_force/asm/radarEntity/server/ComplexServerRadarEntityData$checkIsSpited$$inlined$sortedByDescending$1.<init> ()V
      // 30c: checkcast java/util/Comparator
      // 30f: astore 9
      // 311: aload 7
      // 313: aload 9
      // 315: invokedynamic no mName method (Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/util/List; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 1, kotlin/collections/CollectionsKt, (Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/util/List;, "sortedWith" ]
      // 31a: astore 4
      // 31c: new java/lang/StringBuilder
      // 31f: dup
      // 320: invokespecial java/lang/StringBuilder.<init> ()V
      // 323: ldc_w "gropups: "
      // 326: invokedynamic no mName method (Ljava/lang/StringBuilder;Ljava/lang/String;)Ljava/lang/StringBuilder; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, java/lang/StringBuilder, (Ljava/lang/String;)Ljava/lang/StringBuilder;, "append" ]
      // 32b: aload 4
      // 32d: checkcast java/lang/Iterable
      // 330: aconst_null
      // 331: aconst_null
      // 332: aconst_null
      // 333: bipush 0
      // 334: aconst_null
      // 335: getstatic com/gitlab/minecraft_defense_force/asm/radarEntity/server/ComplexServerRadarEntityData$checkIsSpited$4.INSTANCE /* FIXME: 匿名类名被混淆成数字，需人工确认实际类型 */ Lcom/gitlab/minecraft_defense_force/asm/radarEntity/server/ComplexServerRadarEntityData$checkIsSpited$4;
      // 338: checkcast kotlin/jvm/functions/Function1
      // 33b: bipush 31
      // 33d: aconst_null
      // 33e: invokedynamic no mName method (Ljava/lang/Iterable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/String; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 1, kotlin/collections/CollectionsKt, (Ljava/lang/Iterable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/String;, "joinToString$default" ]
      // 343: invokedynamic no mName method (Ljava/lang/StringBuilder;Ljava/lang/String;)Ljava/lang/StringBuilder; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, java/lang/StringBuilder, (Ljava/lang/String;)Ljava/lang/StringBuilder;, "append" ]
      // 348: invokedynamic no mName method (Ljava/lang/StringBuilder;)Ljava/lang/String; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, java/lang/StringBuilder, ()Ljava/lang/String;, "toString" ]
      // 34d: invokedynamic no mName method (Ljava/lang/String;)V bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 1, com/gitlab/minecraft_defense_force/asm/Logger, (Ljava/lang/String;)V, "trace" ]
      // 352: aload 4
      // 354: invokedynamic no mName method (Ljava/util/List;)I bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, java/util/List, ()I, "size" ]
      // 359: bipush 1
      // 35a: if_icmpgt 366
      // 35d: aload 0
      // 35e: invokedynamic no mName method (Lcom/gitlab/minecraft_defense_force/asm/radarEntity/server/ComplexServerRadarEntityData;)V bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, com/gitlab/minecraft_defense_force/asm/radarEntity/server/ComplexServerRadarEntityData, ()V, "unregisterAllEntity" ]
      // 363: goto 588
      // 366: aload 0
      // 367: invokedynamic no mName method (Lcom/gitlab/minecraft_defense_force/asm/radarEntity/server/ComplexServerRadarEntityData;)V bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, com/gitlab/minecraft_defense_force/asm/radarEntity/server/ComplexServerRadarEntityData, ()V, "unregisterAllEntity" ]
      // 36c: aload 4
      // 36e: invokedynamic no mName method (Ljava/util/List;)Ljava/lang/Object; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 1, kotlin/collections/CollectionsKt, (Ljava/util/List;)Ljava/lang/Object;, "first" ]
      // 373: checkcast java/lang/Iterable
      // 376: astore 5
      // 378: aload 0
      // 379: astore 6
      // 37b: bipush 0
      // 37c: istore 7
      // 37e: aload 5
      // 380: invokedynamic no mName method (Ljava/lang/Iterable;)Ljava/util/Iterator; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, java/lang/Iterable, ()Ljava/util/Iterator;, "iterator" ]
      // 385: astore 8
      // 387: aload 8
      // 389: invokedynamic no mName method (Ljava/util/Iterator;)Z bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, java/util/Iterator, ()Z, "hasNext" ]
      // 38e: ifeq 3b4
      // 391: aload 8
      // 393: invokedynamic no mName method (Ljava/util/Iterator;)Ljava/lang/Object; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, java/util/Iterator, ()Ljava/lang/Object;, "next" ]
      // 398: astore 9
      // 39a: aload 9
      // 39c: checkcast com/gitlab/minecraft_defense_force/asm/radarEntity/server/SingleServerRadarEntityData
      // 39f: astore 10
      // 3a1: bipush 0
      // 3a2: istore 11
      // 3a4: aload 6
      // 3a6: checkcast com/gitlab/minecraft_defense_force/asm/radarEntity/server/ComplexServerRadarEntityData
      // 3a9: aload 10
      // 3ab: invokedynamic no mName method (Lcom/gitlab/minecraft_defense_force/asm/radarEntity/server/ComplexServerRadarEntityData;Lcom/gitlab/minecraft_defense_force/asm/radarEntity/server/SingleServerRadarEntityData;)V bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, com/gitlab/minecraft_defense_force/asm/radarEntity/server/ComplexServerRadarEntityData, (Lcom/gitlab/minecraft_defense_force/asm/radarEntity/server/SingleServerRadarEntityData;)V, "registerEntity" ]
      // 3b0: nop
      // 3b1: goto 387
      // 3b4: nop
      // 3b5: aload 4
      // 3b7: checkcast java/lang/Iterable
      // 3ba: bipush 1
      // 3bb: invokedynamic no mName method (Ljava/lang/Iterable;I)Ljava/util/List; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 1, kotlin/collections/CollectionsKt, (Ljava/lang/Iterable;I)Ljava/util/List;, "drop" ]
      // 3c0: invokedynamic no mName method (Ljava/util/List;)Ljava/util/Iterator; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, java/util/List, ()Ljava/util/Iterator;, "iterator" ]
      // 3c5: astore 6
      // 3c7: aload 6
      // 3c9: invokedynamic no mName method (Ljava/util/Iterator;)Z bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, java/util/Iterator, ()Z, "hasNext" ]
      // 3ce: ifeq 588
      // 3d1: aload 6
      // 3d3: invokedynamic no mName method (Ljava/util/Iterator;)Ljava/lang/Object; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, java/util/Iterator, ()Ljava/lang/Object;, "next" ]
      // 3d8: checkcast java/util/Set
      // 3db: astore 5
      // 3dd: aload 5
      // 3df: invokedynamic no mName method (Ljava/util/Set;)I bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, java/util/Set, ()I, "size" ]
      // 3e4: bipush 1
      // 3e5: if_icmpne 3eb
      // 3e8: goto 588
      // 3eb: aload 5
      // 3ed: checkcast java/lang/Iterable
      // 3f0: astore 8
      // 3f2: bipush 0
      // 3f3: istore 9
      // 3f5: aload 8
      // 3f7: astore 10
      // 3f9: new java/util/LinkedHashMap
      // 3fc: dup
      // 3fd: invokespecial java/util/LinkedHashMap.<init> ()V
      // 400: checkcast java/util/Map
      // 403: astore 11
      // 405: bipush 0
      // 406: istore 12
      // 408: aload 10
      // 40a: invokedynamic no mName method (Ljava/lang/Iterable;)Ljava/util/Iterator; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, java/lang/Iterable, ()Ljava/util/Iterator;, "iterator" ]
      // 40f: astore 13
      // 411: aload 13
      // 413: invokedynamic no mName method (Ljava/util/Iterator;)Z bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, java/util/Iterator, ()Z, "hasNext" ]
      // 418: ifeq 480
      // 41b: aload 13
      // 41d: invokedynamic no mName method (Ljava/util/Iterator;)Ljava/lang/Object; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, java/util/Iterator, ()Ljava/lang/Object;, "next" ]
      // 422: astore 14
      // 424: aload 14
      // 426: checkcast com/gitlab/minecraft_defense_force/asm/radarEntity/server/SingleServerRadarEntityData
      // 429: astore 15
      // 42b: bipush 0
      // 42c: istore 16
      // 42e: aload 15
      // 430: invokedynamic no mName method (Lcom/gitlab/minecraft_defense_force/asm/radarEntity/server/SingleServerRadarEntityData;)Lcom/gitlab/minecraft_defense_force/asm/radarEntity/server/ComplexServerRadarEntityData; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, com/gitlab/minecraft_defense_force/asm/radarEntity/server/SingleServerRadarEntityData, ()Lcom/gitlab/minecraft_defense_force/asm/radarEntity/server/ComplexServerRadarEntityData;, "getRegisterComplex" ]
      // 435: astore 17
      // 437: aload 11
      // 439: astore 18
      // 43b: bipush 0
      // 43c: istore 19
      // 43e: aload 18
      // 440: aload 17
      // 442: invokedynamic no mName method (Ljava/util/Map;Ljava/lang/Object;)Ljava/lang/Object; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, java/util/Map, (Ljava/lang/Object;)Ljava/lang/Object;, "get" ]
      // 447: astore 20
      // 449: aload 20
      // 44b: ifnonnull 46b
      // 44e: bipush 0
      // 44f: istore 21
      // 451: new java/util/ArrayList
      // 454: dup
      // 455: invokespecial java/util/ArrayList.<init> ()V
      // 458: astore 21
      // 45a: aload 18
      // 45c: aload 17
      // 45e: aload 21
      // 460: invokedynamic no mName method (Ljava/util/Map;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, java/util/Map, (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;, "put" ]
      // 465: pop
      // 466: aload 21
      // 468: goto 46e
      // 46b: aload 20
      // 46d: nop
      // 46e: checkcast java/util/List
      // 471: astore 15
      // 473: aload 15
      // 475: aload 14
      // 477: invokedynamic no mName method (Ljava/util/List;Ljava/lang/Object;)Z bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, java/util/List, (Ljava/lang/Object;)Z, "add" ]
      // 47c: pop
      // 47d: goto 411
      // 480: aload 11
      // 482: nop
      // 483: astore 7
      // 485: aload 7
      // 487: invokedynamic no mName method (Ljava/util/Map;)Lkotlin/sequences/Sequence; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 1, kotlin/collections/MapsKt, (Ljava/util/Map;)Lkotlin/sequences/Sequence;, "asSequence" ]
      // 48c: getstatic com/gitlab/minecraft_defense_force/asm/radarEntity/server/ComplexServerRadarEntityData$checkIsSpited$complex$1.INSTANCE /* FIXME: 匿名类名被混淆成数字，需人工确认实际类型 */ Lcom/gitlab/minecraft_defense_force/asm/radarEntity/server/ComplexServerRadarEntityData$checkIsSpited$complex$1;
      // 48f: checkcast kotlin/jvm/functions/Function1
      // 492: invokedynamic no mName method (Lkotlin/sequences/Sequence;Lkotlin/jvm/functions/Function1;)Lkotlin/sequences/Sequence; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 1, kotlin/sequences/SequencesKt, (Lkotlin/sequences/Sequence;Lkotlin/jvm/functions/Function1;)Lkotlin/sequences/Sequence;, "mapNotNull" ]
      // 497: new com/gitlab/minecraft_defense_force/asm/radarEntity/server/ComplexServerRadarEntityData$checkIsSpited$complex$2
      // 49a: dup
      // 49b: aload 0
      // 49c: invokespecial com/gitlab/minecraft_defense_force/asm/radarEntity/server/ComplexServerRadarEntityData$checkIsSpited$complex$2.<init> (Lcom/gitlab/minecraft_defense_force/asm/radarEntity/server/ComplexServerRadarEntityData;)V
      // 49f: checkcast kotlin/jvm/functions/Function1
      // 4a2: invokedynamic no mName method (Lkotlin/sequences/Sequence;Lkotlin/jvm/functions/Function1;)Lkotlin/sequences/Sequence; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 1, kotlin/sequences/SequencesKt, (Lkotlin/sequences/Sequence;Lkotlin/jvm/functions/Function1;)Lkotlin/sequences/Sequence;, "filterNot" ]
      // 4a7: astore 9
      // 4a9: bipush 0
      // 4aa: istore 10
      // 4ac: aload 9
      // 4ae: invokedynamic no mName method (Lkotlin/sequences/Sequence;)Ljava/util/Iterator; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, kotlin/sequences/Sequence, ()Ljava/util/Iterator;, "iterator" ]
      // 4b3: astore 11
      // 4b5: aload 11
      // 4b7: invokedynamic no mName method (Ljava/util/Iterator;)Z bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, java/util/Iterator, ()Z, "hasNext" ]
      // 4bc: ifne 4c3
      // 4bf: aconst_null
      // 4c0: goto 52f
      // 4c3: aload 11
      // 4c5: invokedynamic no mName method (Ljava/util/Iterator;)Ljava/lang/Object; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, java/util/Iterator, ()Ljava/lang/Object;, "next" ]
      // 4ca: astore 12
      // 4cc: aload 11
      // 4ce: invokedynamic no mName method (Ljava/util/Iterator;)Z bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, java/util/Iterator, ()Z, "hasNext" ]
      // 4d3: ifne 4db
      // 4d6: aload 12
      // 4d8: goto 52f
      // 4db: aload 12
      // 4dd: checkcast com/gitlab/minecraft_defense_force/asm/radarEntity/server/ComplexServerRadarEntityData
      // 4e0: astore 13
      // 4e2: bipush 0
      // 4e3: istore 14
      // 4e5: aload 13
      // 4e7: invokedynamic no mName method (Lcom/gitlab/minecraft_defense_force/asm/radarEntity/server/ComplexServerRadarEntityData;)Ljava/util/Set; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, com/gitlab/minecraft_defense_force/asm/radarEntity/server/ComplexServerRadarEntityData, ()Ljava/util/Set;, "getEntityList" ]
      // 4ec: invokedynamic no mName method (Ljava/util/Set;)I bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, java/util/Set, ()I, "size" ]
      // 4f1: istore 13
      // 4f3: aload 11
      // 4f5: invokedynamic no mName method (Ljava/util/Iterator;)Ljava/lang/Object; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, java/util/Iterator, ()Ljava/lang/Object;, "next" ]
      // 4fa: astore 14
      // 4fc: aload 14
      // 4fe: checkcast com/gitlab/minecraft_defense_force/asm/radarEntity/server/ComplexServerRadarEntityData
      // 501: astore 15
      // 503: bipush 0
      // 504: istore 16
      // 506: aload 15
      // 508: invokedynamic no mName method (Lcom/gitlab/minecraft_defense_force/asm/radarEntity/server/ComplexServerRadarEntityData;)Ljava/util/Set; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, com/gitlab/minecraft_defense_force/asm/radarEntity/server/ComplexServerRadarEntityData, ()Ljava/util/Set;, "getEntityList" ]
      // 50d: invokedynamic no mName method (Ljava/util/Set;)I bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, java/util/Set, ()I, "size" ]
      // 512: istore 15
      // 514: iload 13
      // 516: iload 15
      // 518: if_icmpge 523
      // 51b: aload 14
      // 51d: astore 12
      // 51f: iload 15
      // 521: istore 13
      // 523: aload 11
      // 525: invokedynamic no mName method (Ljava/util/Iterator;)Z bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, java/util/Iterator, ()Z, "hasNext" ]
      // 52a: ifne 4f3
      // 52d: aload 12
      // 52f: checkcast com/gitlab/minecraft_defense_force/asm/radarEntity/server/ComplexServerRadarEntityData
      // 532: dup
      // 533: ifnull 539
      // 536: goto 545
      // 539: pop
      // 53a: aload 1
      // 53b: aload 5
      // 53d: invokedynamic no mName method (Lkotlin/jvm/functions/Function1;Ljava/lang/Object;)Ljava/lang/Object; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, kotlin/jvm/functions/Function1, (Ljava/lang/Object;)Ljava/lang/Object;, "invoke" ]
      // 542: checkcast com/gitlab/minecraft_defense_force/asm/radarEntity/server/ComplexServerRadarEntityData
      // 545: astore 8
      // 547: aload 5
      // 549: checkcast java/lang/Iterable
      // 54c: astore 9
      // 54e: bipush 0
      // 54f: istore 10
      // 551: aload 9
      // 553: invokedynamic no mName method (Ljava/lang/Iterable;)Ljava/util/Iterator; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, java/lang/Iterable, ()Ljava/util/Iterator;, "iterator" ]
      // 558: astore 11
      // 55a: aload 11
      // 55c: invokedynamic no mName method (Ljava/util/Iterator;)Z bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, java/util/Iterator, ()Z, "hasNext" ]
      // 561: ifeq 584
      // 564: aload 11
      // 566: invokedynamic no mName method (Ljava/util/Iterator;)Ljava/lang/Object; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, java/util/Iterator, ()Ljava/lang/Object;, "next" ]
      // 56b: astore 12
      // 56d: aload 12
      // 56f: checkcast com/gitlab/minecraft_defense_force/asm/radarEntity/server/SingleServerRadarEntityData
      // 572: astore 13
      // 574: bipush 0
      // 575: istore 14
      // 577: aload 8
      // 579: aload 13
      // 57b: invokedynamic no mName method (Lcom/gitlab/minecraft_defense_force/asm/radarEntity/server/ComplexServerRadarEntityData;Lcom/gitlab/minecraft_defense_force/asm/radarEntity/server/SingleServerRadarEntityData;)V bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, com/gitlab/minecraft_defense_force/asm/radarEntity/server/ComplexServerRadarEntityData, (Lcom/gitlab/minecraft_defense_force/asm/radarEntity/server/SingleServerRadarEntityData;)V, "registerEntity" ]
      // 580: nop
      // 581: goto 55a
      // 584: nop
      // 585: goto 3c7
      // 588: return
   }

   public override fun realEntityPos(world: World): Vec3D {
      return UtilKt.average(SequencesKt.toList(SequencesKt.map(SequencesKt.filterNotNull(SequencesKt.map(CollectionsKt.asSequence(this._entityList), { it: SingleServerRadarEntityData ->
                        return world.func_73045_a(it.getEntityID())
                     } as Function1)),
               { it ->
                  KotlinUtil.getPos(it)
               })))
   }

   public override fun realEntityMotion(world: World): Vec3D {
      return UtilKt.average(SequencesKt.toList(SequencesKt.map(SequencesKt.filterNotNull(SequencesKt.map(CollectionsKt.asSequence(this._entityList), { it: SingleServerRadarEntityData ->
                        return world.func_73045_a(it.getEntityID())
                     } as Function1)),
               { it ->
                  KotlinUtil.getMotion(it)
               })))
   }

   public override fun realEntities(world: World): List<Entity> {
      val `$this$flatMapTo$iv$iv`: java.lang.Iterable = this._entityList
      val `destination$iv$iv`: java.util.Collection = ArrayList()
      val var7: java.util.Iterator = `$this$flatMapTo$iv$iv`.iterator()

      while (var7.hasNext()) {
         CollectionsKt.addAll(`destination$iv$iv`, var7.next() as SingleServerRadarEntityData.realEntities(world))
      }

      return `destination$iv$iv` as MutableList<Entity>
   }

   public override fun onRemove() {
      this.unregisterAllEntity()
   }

   public override fun sync(radarData: ServerEntityRadarAccess) {
      val var3: java.util.Iterator = CollectionsKt.toSet(this.getEntityList()).iterator()

      while (var3.hasNext()) {
         val singleRadarEntityData: SingleServerRadarEntityData = var3.next() as SingleServerRadarEntityData
         val var10000: SingleServerRadarEntityData = ServerEntityRadarAccess.getEntityDataFromEntity$default(radarData, singleRadarEntityData.getEntityID(), false, 2, null)
         if (var10000 != null) {
            this.registerEntity(var10000)
            var10000.update(singleRadarEntityData, radarData)
         }
      }
   }

   init {
      Intrinsics.checkParameterIsNotNull(era, "era")
      Intrinsics.checkParameterIsNotNull(entities, "entities")
      super(
         Companion.newComplexId(era, entities),
         "Complex",
         Vec3D(DoubleCompanionObject.INSTANCE.getNaN(), DoubleCompanionObject.INSTANCE.getNaN(), DoubleCompanionObject.INSTANCE.getNaN()),
         0L,
         era,
         null
      )
      this._entityList = LinkedHashSet<>()
      this.ally = Ally.Unknown
      val `maxElem$iv`: java.util.Map = LinkedHashMap()

      for (`v$iv` in entities) {
         val `key$iv$iv`: Any = (`v$iv` as SingleServerRadarEntityData).ally
         val `value$iv$iv$iv`: Any = `maxElem$iv`.get(`key$iv$iv`)
         val var10000: Any
         if (`value$iv$iv$iv` == null) {
            val var32: Any = ArrayList()
            `maxElem$iv`.put(`key$iv$iv`, var32)
            var10000 = var32
         } else {
            var10000 = `value$iv$iv$iv`
         }

         (var10000 as java.util.List).add(`v$iv`)
      }

      val var22: java.util.Iterator = `maxElem$iv`.values().iterator()
      val var37: Any
      if (!var22.hasNext()) {
         var37 = null
      } else {
         var var23: Any = var22.next()
         if (!var22.hasNext()) {
            var37 = var23
         } else {
            var var25: Int = (var23 as java.util.List).size()

            do {
               val var27: Any = var22.next()
               val var29: Int = (var27 as java.util.List).size()
               if (var25 < var29) {
                  var23 = var27
                  var25 = var29
               }
            } while (var22.hasNext())

            var37 = var23
         }
      }

      var var39: Ally
      run label66@{
         val var10001: java.util.List = var37 as java.util.List
         if (var37 as java.util.List != null) {
            val var38: SingleServerRadarEntityData = CollectionsKt.first(var10001)
            if (var38 != null) {
               var39 = var38.ally
               if (var39 != null) {
                  return@label66
               }
            }
         }

         var39 = Ally.Unknown
      }

      this.ally = var39
      this.resetVisibleSystems()
   }

   public companion object {
      private fun newComplexId(era: ServerEntityRadarAccess, entities: Iterable<SingleServerRadarEntityData>): Int {
         val `destination$iv$iv`: java.util.Map = LinkedHashMap()
         var var9: java.util.Iterator = entities.iterator()

         while (var9.hasNext()) {
            val it: Any = var9.next()
            val var13: Any = it as SingleServerRadarEntityData.getTrAlly().getComplexTrackNo()
            val `value$iv$iv$iv`: Any = `destination$iv$iv`.get(var13)
            val var10000: Any
            if (`value$iv$iv$iv` == null) {
               val var43: Any = ArrayList()
               `destination$iv$iv`.put(var13, var43)
               var10000 = var43
            } else {
               var10000 = `value$iv$iv$iv`
            }

            var10000 as java.util.List.add(it)
         }

         val var24: LinkedHashMap = LinkedHashMap()
         var9 = `destination$iv$iv`.entrySet().iterator()

         while (var9.hasNext()) {
            val var32: Entry = var9.next() as Entry
            if (var32.getKey() as Int != null) {
               var24.put(var32.getKey(), var32.getValue())
            }
         }

         val var29: java.util.Iterator = var24.entrySet().iterator()
         val var44: Any
         if (!var29.hasNext()) {
            var44 = null
         } else {
            var var31: Any = var29.next()
            if (!var29.hasNext()) {
               var44 = var31
            } else {
               var var34: Int = var31 as Entry.getValue() as java.util.List.size()

               do {
                  val var38: Any = var29.next()
                  val var41: Int = var38 as Entry.getValue() as java.util.List.size()
                  if (var34 < var41) {
                     var31 = var38
                     var34 = var41
                  }
               } while (var29.hasNext())

               var44 = var31
            }
         }

         val newId: Int = if (var44 as Entry != null)
            var44 as Entry.getKey() as Int
            else
            null
            if (newId == null) {
            val var21: Int
            CommonVars.INSTANCE.setTrNoMax((var21 = CommonVars.INSTANCE.getTrNoMax()) + 1)
            return var21
         } else if (era.containsEntityByTrack(newId.intValue())) {
            val var20: Int
            CommonVars.INSTANCE.setTrNoMax((var20 = CommonVars.INSTANCE.getTrNoMax()) + 1)
            return var20
         } else {
            return newId.intValue()
         }
      }
   }
}
