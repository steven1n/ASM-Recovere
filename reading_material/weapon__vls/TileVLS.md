# 精读材料: TileVLS
> 源文件: asm/weapon/vls/TileVLS.kt  总行数: 1130

## 类声明
```
public abstract class TileVLS : TileLauncherBase, ISidedInventory, ICableUpdateTile, IPowerControlledByUser, IChunkLoadHandler {
public final lateinit var list: IntArray
```

## 算法密集方法（12个，建议逐行精读）

### `public TileVLS.Companion Companion = TileVLS.Companion(null);`  (行 116-347, 232行)
```kotlin
   public TileVLS.Companion Companion = TileVLS.Companion(null);

   protected fun init(vlsData: IVLSData, maxStackSize: Int, name: String) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IndexOutOfBoundsException: Index 1 out of bounds for length 1
      //   at java.base/jdk.internal.util.Preconditions.outOfBounds(Preconditions.java:100)
      //   at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Preconditions.java:106)
      //   at java.base/jdk.internal.util.Preconditions.checkIndex(Preconditions.java:302)
      //   at java.base/java.util.Objects.checkIndex(Objects.java:365)
      //   at java.base/java.util.ArrayList.get(ArrayList.java:428)
      //   at org.vineflower.kotlin.expr.KNewExprent.toJava(KNewExprent.java:257)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1054)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.AssignmentExprent.toJava(AssignmentExprent.java:161)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:925)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:87)
      //
      // Bytecode:
      // 000: aload 1
      // 001: ldc_w "vlsData"
      // 004: invokedynamic no mName method (Ljava/lang/Object;Ljava/lang/String;)V bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 1, kotlin/jvm/internal/Intrinsics, (Ljava/lang/Object;Ljava/lang/String;)V, "checkParameterIsNotNull" ]
      // 009: aload 3
      // 00a: ldc_w "name"
      // 00d: invokedynamic no mName method (Ljava/lang/Object;Ljava/lang/String;)V bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 1, kotlin/jvm/internal/Intrinsics, (Ljava/lang/Object;Ljava/lang/String;)V, "checkParameterIsNotNull" ]
      // 012: iload 2
      // 013: istore 4
      // 015: aload 0
      // 016: aload 1
      // 017: putfield com/gitlab/minecraft_defense_force/asm/weapon/vls/TileVLS.ivlsData Lcom/gitlab/minecraft_defense_force/asm/weapon/vls/IVLSData;
      // 01a: iload 4
      // 01c: bipush 8
      // 01e: idiv
      // 01f: istore 4
      // 021: iload 4
      // 023: bipush 8
      // 025: imul
      // 026: istore 4
      // 028: iload 4
      // 02a: bipush 8
      // 02c: idiv
      // 02d: istore 5
      // 02f: aload 0
      // 030: astore 10
      // 032: iload 5
      // 034: anewarray 272
      // 037: astore 6
      // 039: bipush 0
      // 03a: istore 7
      // 03c: iload 7
      // 03e: iload 5
      // 040: if_icmpge 066
      // 043: aload 6
      // 045: iload 7
      // 047: iload 7
      // 049: istore 8
      // 04b: istore 12
      // 04d: astore 11
      // 04f: bipush 0
      // 050: istore 9
      // 052: bipush 8
      // 054: anewarray 278
      // 057: astore 13
      // 059: aload 11
      // 05b: iload 12
      // 05d: aload 13
      // 05f: aastore
      // 060: iinc 7 1
      // 063: goto 03c
      // 066: aload 6
      // 068: astore 11
      // 06a: aload 10
      // 06c: aload 11
      // 06e: checkcast [[Lnet/minecraft/item/ItemStack;
      // 071: putfield com/gitlab/minecraft_defense_force/asm/weapon/vls/TileVLS.itemStack [[Lnet/minecraft/item/ItemStack;
      // 074: bipush 0
      // 075: istore 6
      // 077: aload 0
      // 078: getfield com/gitlab/minecraft_defense_force/asm/weapon/vls/TileVLS.inventorySize I
      // 07b: istore 7
      // 07d: iload 6
      // 07f: iload 7
      // 081: if_icmpge 0df
      // 084: aload 0
      // 085: getfield com/gitlab/minecraft_defense_force/asm/weapon/vls/TileVLS.itemStack [[Lnet/minecraft/item/ItemStack;
      // 088: dup
      // 089: ifnonnull 094
      // 08c: ldc_w "itemStack"
      // 08f: invokedynamic no mName method (Ljava/lang/String;)V bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 1, kotlin/jvm/internal/Intrinsics, (Ljava/lang/String;)V, "throwUninitializedPropertyAccessException" ]
      // 094: iload 6
      // 096: bipush 8
      // 098: idiv
      // 099: aaload
      // 09a: iload 6
      // 09c: bipush 8
      // 09e: irem
      // 09f: aaload
      // 0a0: astore 8
      // 0a2: nop
      // 0a3: aload 8
      // 0a5: ifnull 0c2
      // 0a8: getstatic com/gitlab/minecraft_defense_force/asm/enums/MissileType.Companion Lcom/gitlab/minecraft_defense_force/asm/enums/MissileType$Companion;
      // 0ab: getstatic com/gitlab/minecraft_defense_force/asm/missile/item/MissileItem.Companion Lcom/gitlab/minecraft_defense_force/asm/missile/item/MissileItem$Companion;
      // 0ae: aload 8
      // 0b0: invokedynamic no mName method (Lnet/minecraft/item/ItemStack;)Lnet/minecraft/item/Item; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, net/minecraft/item/ItemStack, ()Lnet/minecraft/item/Item;, "func_77973_b" ]
      // 0b5: invokedynamic no mName method (Lcom/gitlab/minecraft_defense_force/asm/missile/item/MissileItem$Companion;Lnet/minecraft/item/Item;)Lcom/gitlab/minecraft_defense_force/asm/enums/MissileType; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, com/gitlab/minecraft_defense_force/asm/missile/item/MissileItem$Companion, (Lnet/minecraft/item/Item;)Lcom/gitlab/minecraft_defense_force/asm/enums/MissileType;, "getMSType" ]
      // 0ba: invokedynamic no mName method (Lcom/gitlab/minecraft_defense_force/asm/enums/MissileType$Companion;Lcom/gitlab/minecraft_defense_force/asm/enums/MissileType;)Z bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, com/gitlab/minecraft_defense_force/asm/enums/MissileType$Companion, (Lcom/gitlab/minecraft_defense_force/asm/enums/MissileType;)Z, "isNotCanister" ]
      // 0bf: ifeq 0cf
      // 0c2: aload 0
      // 0c3: getfield com/gitlab/minecraft_defense_force/asm/weapon/vls/TileVLS.cellMissileStatus [Lcom/gitlab/minecraft_defense_force/asm/weapon/vls/CellMissileStatus;
      // 0c6: iload 6
      // 0c8: getstatic com/gitlab/minecraft_defense_force/asm/weapon/vls/CellMissileStatus.NONE Lcom/gitlab/minecraft_defense_force/asm/weapon/vls/CellMissileStatus;
      // 0cb: aastore
      // 0cc: goto 0d9
      // 0cf: aload 0
      // 0d0: getfield com/gitlab/minecraft_defense_force/asm/weapon/vls/TileVLS.cellMissileStatus [Lcom/gitlab/minecraft_defense_force/asm/weapon/vls/CellMissileStatus;
      // 0d3: iload 6
      // 0d5: getstatic com/gitlab/minecraft_defense_force/asm/weapon/vls/CellMissileStatus.STARE Lcom/gitlab/minecraft_defense_force/asm/weapon/vls/CellMissileStatus;
      // 0d8: aastore
      // 0d9: iinc 6 1
      // 0dc: goto 07d
      // 0df: aload 0
      // 0e0: iload 4
      // 0e2: iload 5
      // 0e4: iadd
      // 0e5: newarray 6
      // 0e7: putfield com/gitlab/minecraft_defense_force/asm/weapon/vls/TileVLS.cellAngleList [F
      // 0ea: aload 0
      // 0eb: getstatic com/gitlab/minecraft_defense_force/asm/weapon/vls/CellOpen.Companion Lcom/gitlab/minecraft_defense_force/asm/weapon/vls/CellOpen$Companion;
      // 0ee: iload 4
      // 0f0: iload 5
      // 0f2: iadd
      // 0f3: newarray 8
      // 0f5: invokedynamic no mName method (Lcom/gitlab/minecraft_defense_force/asm/weapon/vls/CellOpen$Companion;[B)[Lcom/gitlab/minecraft_defense_force/asm/weapon/vls/CellOpen; bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, com/gitlab/minecraft_defense_force/asm/weapon/vls/CellOpen$Companion, ([B)[Lcom/gitlab/minecraft_defense_force/asm/weapon/vls/CellOpen;, "getTypeList" ]
      // 0fa: putfield com/gitlab/minecraft_defense_force/asm/weapon/vls/TileVLS.cellOpenList [Lcom/gitlab/minecraft_defense_force/asm/weapon/vls/CellOpen;
      // 0fd: aload 0
      // 0fe: iload 4
      // 100: iload 5
      // 102: iadd
      // 103: newarray 10
      // 105: putfield com/gitlab/minecraft_defense_force/asm/weapon/vls/TileVLS.cellOpenTimeList [I
      // 108: aload 0
      // 109: astore 10
      // 10b: iload 4
      // 10d: anewarray 319
      // 110: astore 6
      // 112: bipush 0
      // 113: istore 7
      // 115: iload 7
      // 117: iload 4
      // 119: if_icmpge 13d
      // 11c: aload 6
      // 11e: iload 7
      // 120: iload 7
      // 122: istore 8
      // 124: istore 12
      // 126: astore 11
      // 128: bipush 0
      // 129: istore 9
      // 12b: getstatic com/gitlab/minecraft_defense_force/asm/weapon/vls/CellMissileStatus.NONE Lcom/gitlab/minecraft_defense_force/asm/weapon/vls/CellMissileStatus;
      // 12e: astore 13
      // 130: aload 11
      // 132: iload 12
      // 134: aload 13
      // 136: aastore
      // 137: iinc 7 1
      // 13a: goto 115
      // 13d: aload 6
      // 13f: astore 11
      // 141: aload 10
      // 143: aload 11
      // 145: putfield com/gitlab/minecraft_defense_force/asm/weapon/vls/TileVLS.cellMissileStatus [Lcom/gitlab/minecraft_defense_force/asm/weapon/vls/CellMissileStatus;
      // 148: iload 5
      // 14a: anewarray 350
      // 14d: astore 6
      // 14f: bipush 0
      // 150: istore 7
      // 152: iload 5
      // 154: istore 8
      // 156: iload 7
      // 158: iload 8
      // 15a: if_icmpge 184
      // 15d: aload 6
      // 15f: iload 7
      // 161: new com/gitlab/minecraft_defense_force/asm/weapon/vls/Module
      // 164: dup
      // 165: aload 0
      // 166: getfield com/gitlab/minecraft_defense_force/asm/weapon/vls/TileVLS.itemStack [[Lnet/minecraft/item/ItemStack;
      // 169: dup
      // 16a: ifnonnull 175
      // 16d: ldc_w "itemStack"
      // 170: invokedynamic no mName method (Ljava/lang/String;)V bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 1, kotlin/jvm/internal/Intrinsics, (Ljava/lang/String;)V, "throwUninitializedPropertyAccessException" ]
      // 175: iload 7
      // 177: aaload
      // 178: iload 7
      // 17a: invokespecial com/gitlab/minecraft_defense_force/asm/weapon/vls/Module.<init> ([Lnet/minecraft/item/ItemStack;I)V
      // 17d: aastore
      // 17e: iinc 7 1
      // 181: goto 156
      // 184: aload 0
      // 185: aload 6
      // 187: putfield com/gitlab/minecraft_defense_force/asm/weapon/vls/TileVLS.modules [Lcom/gitlab/minecraft_defense_force/asm/weapon/vls/Module;
      // 18a: aload 0
      // 18b: invokedynamic no mName method (Lcom/gitlab/minecraft_defense_force/asm/weapon/vls/TileVLS;)V bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 0, com/gitlab/minecraft_defense_force/asm/weapon/vls/TileVLS, ()V, "initModule" ]
      // 190: aload 0
      // 191: aload 3
      // 192: putfield com/gitlab/minecraft_defense_force/asm/weapon/vls/TileVLS.customName Ljava/lang/String;
      // 195: aload 0
      // 196: iload 4
      // 198: putfield com/gitlab/minecraft_defense_force/asm/weapon/vls/TileVLS.inventorySize I
      // 19b: aload 0
      // 19c: iload 4
      // 19e: newarray 10
      // 1a0: putfield com/gitlab/minecraft_defense_force/asm/weapon/vls/TileVLS.accessibleSlotsFromSide [I
      // 1a3: bipush 0
      // 1a4: istore 7
      // 1a6: iload 4
      // 1a8: istore 8
      // 1aa: iload 7
      // 1ac: iload 8
      // 1ae: if_icmpge 1c9
      // 1b1: aload 0
      // 1b2: getfield com/gitlab/minecraft_defense_force/asm/weapon/vls/TileVLS.accessibleSlotsFromSide [I
      // 1b5: dup
      // 1b6: ifnonnull 1be
      // 1b9: invokedynamic no mName method ()V bsm=com/gitlab/minecraft_defense_force/asm/CallSite_ASM.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;ILjava/lang/Class;Ljava/lang/invoke/MethodType;Ljava/lang/String;)Ljava/lang/invoke/CallSite; args=[ 1, kotlin/jvm/internal/Intrinsics, ()V, "throwNpe" ]
      // 1be: iload 7
      // 1c0: iload 7
      // 1c2: iastore
      // 1c3: iinc 7 1
      // 1c6: goto 1aa
      // 1c9: return
   }
```

### `public final get() {`  (行 350-366, 17行)
```kotlin
      public final get() {
         val var10000: TileUYK44MissileVLS = this.uykPort.getOtherPeer() as TileUYK44MissileVLS
         if (var10000 != null) {
            val var1: MasterPort = var10000.getWcsPort()
            if (var1 != null) {
               val var2: TileUYK43_WCS = var1.getOtherPeer() as TileUYK43_WCS
               if (var2 != null) {
                  val var3: MasterPort = var2.getCdPort()
                  if (var3 != null) {
                     return var3.getOtherPeer() as TileUYK43_CD
                  }
               }
            }
         }

         return null
      }
```

### `private fun lunchFireParticle(type: ParticleType, xyz: Array<Vec3D>, cnt: Int, moveXZ: Double, moveY: Double, opy: Double) {`  (行 396-480, 85行)
```kotlin
   private fun lunchFireParticle(type: ParticleType, xyz: Array<Vec3D>, cnt: Int, moveXZ: Double, moveY: Double, opy: Double) {
      var fx: Double = 0.0
      var fy: Double = 0.0
      var fz: Double = 0.0
      var rx: Double = 0.0
      var rX: Double = 0.0
      var rz: Double = 0.0
      var rZ: Double = 0.0
      var vx: Double = 0.0
      var vy: Double = 0.0
      var vz: Double = 0.0
      var k: Double = 0.0
      val c: Double = 0.0
      var i: Int = cnt

      // $VF: Unable to resugar Kotlin loop from Java for loop
      val var37: Byte = 1
      while (true) {
         if (i >= var37) break
         val var51: Boolean = random.nextBoolean()
         val var52: Boolean = random.nextBoolean()
         if (moveXZ > moveY) {
            vx = TileVLS.Companion.access$getRandomDouble(Companion, moveXZ, 0.0)
            vz = TileVLS.Companion.access$getRandomDouble(Companion, moveXZ, 0.0)
            vy = TileVLS.Companion.access$getRandomDouble(Companion, moveY * ((vx + vz) / (moveXZ + moveXZ)) * 1.5, moveY * ((vx + vz) / (moveXZ + moveXZ)) * 0.5)
            if (var51) {
               vx = -vx
            }

            if (var52) {
               vz = -vz
            }
         } else {
            vy = TileVLS.Companion.access$getRandomDouble(Companion, moveY, 0.0)
            k = vy / moveY
            vx = TileVLS.Companion.access$getRandomDouble(Companion, moveXZ * 1.5 * (vy / moveY), 0.0)
            if (var51) {
               vx = -vx
            }

            vz = TileVLS.Companion.access$getRandomDouble(Companion, moveXZ * 1.5 * k, 0.0)
            if (var52) {
               vz = -vz
            }
         }

         rx = TileVLS.Companion.access$getRandomDouble(Companion, 0.14, 0.0)
         if (var51) {
            rx = -rx
         }

         rX = TileVLS.Companion.access$getRandomDouble(Companion, 1.45, 0.0)
         if (var51) {
            rX = -rX
         }

         rz = TileVLS.Companion.access$getRandomDouble(Companion, 0.14, 0.0)
         if (var52) {
            rz = -rz
         }

         rZ = TileVLS.Companion.access$getRandomDouble(Companion, 1.45, 0.0)
         if (var52) {
            rZ = -rZ
         }

         fx = xyz[1].x + rx
         fy = xyz[1].y
         fz = xyz[1].z + rz
         CustomParticle.INSTANCE.spawnParticle(Tool.INSTANCE.getClientWorld(), type, fx, fy, fz, vx, vy, vz, opy)
         if (this.func_145832_p() % 2 == 0) {
            fx = xyz[0].x + rX
            fy = xyz[0].y
            fz = xyz[0].z + rz
         } else {
            fx = xyz[0].x + rx
            fy = xyz[0].y
            fz = xyz[0].z + rZ
         }

         CustomParticle.INSTANCE.spawnParticle(Tool.INSTANCE.getClientWorld(), type, fx, fy, fz, vx, vy, vz, opy)

         i--
      }
   }
```

### `public override fun chunkLoaderInit(ticket: Ticket?) {`  (行 523-556, 34行)
```kotlin
   public override fun chunkLoaderInit(ticket: Ticket?) {
      if (!this.field_145850_b.field_72995_K && ticket != null) {
         if (this.chunkTicket == null) {
            this.chunkTicket = ticket
         }

         val var4: java.util.Iterator = SequencesKt.toSet(SequencesKt.map(SequencesKt.map(SequencesKt.map(SequencesKt.flatMap(SequencesKt.map(ArraysKt.asSequence(this.modules), { it ->
                                 it.getModuleNum() * 8
                              }),
                           { it ->
                              CollectionsKt.asSequence(IntRange(it, it + 7))
                           }),
                        { it: Int ->
                           val var10000: IVLSData = TileVLS.access$getIvlsData$p(TileVLS.this)
                           if (var10000 == null) {
                              Intrinsics.throwNpe()
                           }

                           return var10000.getCellPos(it)
                        } as Function1),
                     { it ->
                        CastKt.toVec3I(CastKt.floor(it))
                     }),
                  { it ->
                     ChunkCoordIntPair(it.x shr 4, it.z shr 4)
                  })).iterator()

         while (var4.hasNext()) {
            ForgeChunkManager.forceChunk(ticket, var4.next() as ChunkCoordIntPair)
         }

         Logger.info("VLS ChunkLoader init!")
      }
   }
```

### `override fun func_145845_h() {`  (行 558-676, 119行)
```kotlin
   override fun func_145845_h() {
      super.func_145845_h()
      if (this.changeTimer != 0) {
         val countI: Int = this.changeTimer
         this.changeTimer += -1
      }

      var i: Int = 0

      for (m in this.cellOpenList.length..i) {
         when (TileVLS$WhenMappings.$EnumSwitchMapping$0[this.cellOpenList[i].ordinal()]) {
            1 -> {
               val var19: Int
               this.cellOpenTimeList[i] = (var19 = this.cellOpenTimeList[i]) + 1
               if (var19 >= 15) {
                  if (i > 31) {
                     this.cellAngleList[i] = this.cellAngleList[i] - (float)4.5
                  } else {
                     this.cellAngleList[i] = this.cellAngleList[i] - (float)2.25
                  }
               }

               if (this.cellAngleList[i] <= -90) {
                  this.cellOpenList[i] = CellOpen.Opened
                  this.cellAngleList[i] = -90.0F
               }
               continue
            }
            2 -> {
               if (i > 31) {
                  this.cellAngleList[i] = this.cellAngleList[i] + (float)4.5
               } else {
                  this.cellAngleList[i] = this.cellAngleList[i] + (float)2.25
               }

               if (this.cellAngleList[i] >= 0) {
                  this.cellOpenList[i] = CellOpen.Closed
                  this.cellAngleList[i] = 0.0F
                  this.cellOpenTimeList[i] = 0
               }
               continue
            }
            3 -> {
               val module: Int
               this.cellOpenTimeList[i] = (module = this.cellOpenTimeList[i]) + 1
               if (i >= this.inventorySize) {
                  if (module >= 620) {
                     var var18: Boolean = true
                     val i2: Int = if (i >= this.inventorySize) i - this.inventorySize else i
                     val end: Int = (if (i >= this.inventorySize) i - this.inventorySize else i) * 8 + 8
                     val co: Int = CellOpen.Close.getMemberID()

                     for (var22 in i2 * 8..end) {
                        if (this.cellOpenList[var22].getMemberID() > co) {
                           var18 = false
                        }
                     }

                     if (var18) {
                        this.cellOpenList[i] = CellOpen.Close
                     }
                  }
               } else {
                  val var17: CellMissileStatus = this.cellMissileStatus[i]
                  if (module >= 600) {
                     this.cellOpenList[i] = CellOpen.Close
                     if (var17 === CellMissileStatus.Lunched) {
                        this.cellMissileStatus[i] = CellMissileStatus.STARE
                     } else if (var17 === CellMissileStatus.Lunch) {
                        Tool.INSTANCE.sendChatMessage("ASM: I Can't Connect Server! Please ReStart!")
                     }
                  } else if (var17.getMemberID()
                        > CellMissileStatus.Lunch.getMemberID()
                     && var17.getMemberID()
                        < CellMissileStatus.Explode.getMemberID()
                     && this.field_145850_b.field_72995_K) {
                     if (this.ivlsData == null) {
                        Intrinsics.throwNpe()
                     }

                     val var14: Array<Vec3D> = this.ivlsData.getFlueGasPos(i)
                     if (module < 440) {
                        if (module >= 140) {
                           val var15: Int = 3 - (module - 140) / 100
                           this.lunchFireParticle(CPHS, var14, 3 - (module - 140) / 100, 0.4, 0.2, 18.0)
                           this.lunchFireParticle(CPHS, var14, var15, 0.15, 0.1, 18.0)
                           this.lunchFireParticle(CPHS, var14, var15, 0.01, 0.05, 12.0)
                        } else if (module >= 120) {
                           this.lunchFireParticle(CPHS, var14, 3, 0.5, 0.3, 18.0)
                           this.lunchFireParticle(CPHS, var14, 3, 0.1, 0.05, 15.0)
                           this.lunchFireParticle(CPHS, var14, 3, 0.01, 0.05, 12.0)
                        }
                     }
                  }
               }
               continue
            }
            4 -> {
               if (this.cellAngleList[i] < 0) {
                  this.cellOpenList[i] = CellOpen.Close
               }
               continue
            }
            else -> throw NoWhenBranchMatchedException()
         }
      }

      val var24: Array<Module> = this.modules
      val var25: Int = this.modules.length

      repeat(var25) { var23 ->
         var24[var23].tick()
      }

      if (this.launcherTimer > 0) {
         val var21: Int = this.launcherTimer
         this.launcherTimer += -1
      }
   }
```

### `public override fun canLaunch(type: MissileType): Boolean {`  (行 701-717, 17行)
```kotlin
   public override fun canLaunch(type: MissileType): Boolean {
      if (this.launcherTimer > 0) {
         return false
      } else {
         val var4: Array<Module> = this.modules
         val var5: Int = this.modules.length

         repeat(var5) { var3 ->
            if (var4[var3].canLaunch()
               && Intrinsics.areEqual(var4[var3].getMsType(), type)) {
               return true
            }
         }

         return false
      }
   }
```

### `public fun getStackSize(type: MissileType?): Int {`  (行 719-736, 18行)
```kotlin
   public fun getStackSize(type: MissileType?): Int {
      if (!this.getPower()) {
         return 0
      } else {
         var ret: Int = 0
         val var5: Array<Module> = this.modules
         val var6: Int = this.modules.length

         repeat(var6) { var4 ->
            val module: Module = var5[var4]
            if (Intrinsics.areEqual(var5[var4].getMsType(), type)) {
               ret += module.getStackSize()
            }
         }

         return ret
      }
   }
```

### `public fun getCanLaunchModule(MT: LaunchableMissileType?): ArrayList<Module> {`  (行 742-756, 15行)
```kotlin
   public fun getCanLaunchModule(MT: LaunchableMissileType?): ArrayList<Module> {
      val ret: ArrayList = ArrayList(4)
      val var5: Array<Module> = this.modules
      val var6: Int = this.modules.length

      repeat(var6) { var4 ->
         val module: Module = var5[var4]
         if (var5[var4].canLaunch()
            && Intrinsics.areEqual(var5[var4].getMsType(), MT)) {
            ret.add(module)
         }
      }

      return ret
   }
```

### `private fun launchCellOpen(inCellNum: Int) {`  (行 758-779, 22行)
```kotlin
   private fun launchCellOpen(inCellNum: Int) {
      val var4: Int = this.deList[inCellNum]
      if (this.cellOpenList[this.deList[inCellNum]] != CellOpen.Opened) {
         this.cellOpenList[var4] = CellOpen.Open
         this.cellOpenTimeList[var4] = 0
      }

      if (this.ivlsData == null) {
         Intrinsics.throwNpe()
      }

      var ret: Int = this.ivlsData.getCellFlueGasNam(var4)
      if (ret != -1) {
         ret = ret + this.inventorySize
         if (this.cellOpenList[ret + this.inventorySize] != CellOpen.Opened) {
            this.cellOpenList[ret] = CellOpen.Open
            this.cellOpenTimeList[ret] = -10
         } else {
            this.cellOpenTimeList[ret] = -10
         }
      }
   }
```

### `open fun func_145839_a(compound: NBTTagCompound) {`  (行 894-944, 51行)
```kotlin
   open fun func_145839_a(compound: NBTTagCompound) {
      super.func_145839_a(compound)
      val p: Boolean = compound.func_74767_n("power")
      if (this.getPower() != p) {
         this.setPower(p)
         this.changeTimer = 0
      }

      var var10000: NBTBase = compound.func_74781_a("cellAngleList")
      if (var10000 !is NBTTagList) {
         var10000 = null
      }

      val tagList: NBTTagList = var10000 as NBTTagList
      if (var10000 as NBTTagList != null) {
         var byteArray: Int = 0

         for (intArray in tagList.func_74745_c()..byteArray) {
            val intArray2: NBTTagCompound = tagList.func_150305_b(byteArray)
            this.cellAngleList[byteArray] = intArray2.func_74762_e("a0")
               + intArray2.func_74762_e("a1")
                  / 100.0F
               }
      }

      var var10: ByteArray = compound.func_74770_j("cellOpenList")
      if (var10 != null && var10.length == this.cellOpenList.length) {
         this.cellOpenList = CellOpen.Companion.getTypeList(var10)
      }

      val var12: IntArray = compound.func_74759_k("cellOpenTimeList")
      if (var12 != null && var12.length == this.cellOpenList.length) {
         this.cellOpenTimeList = var12
      }

      val var13: IntArray = compound.func_74759_k("itemStacks")
      if (var13 != null && var13.length == this.inventorySize) {
         var var14: Int = 0

         for (var15 in var13.length..var14) {
            this.setCellItem(var14, MissileType.Companion.getType(var13[var14]))
         }
      }

      var10 = compound.func_74770_j("MissileState")
      if (var10 != null && var10.length == this.cellMissileStatus.length) {
         this.cellMissileStatus = Tool.INSTANCE.getCMSTArrayFromByteArray(var10)
      }

      this.initModule()
   }
```

### `open fun func_145841_b(compound: NBTTagCompound) {`  (行 946-978, 33行)
```kotlin
   open fun func_145841_b(compound: NBTTagCompound) {
      super.func_145841_b(compound)
      compound.func_74757_a("power", this.getPower())
      val tagList: NBTTagList = NBTTagList()
      val i: FloatArray = this.cellAngleList
      val var6: Int = this.cellAngleList.length

      repeat(var6) { `is` ->
         val intArray: Float = i[`is`]
         val cellAngleCompound: NBTTagCompound = NBTTagCompound()
         cellAngleCompound.func_74768_a("a0", (int)Math.floor((double)intArray))
         cellAngleCompound.func_74768_a("a1", (int)(intArray % (float)1) * 100)
         tagList.func_74742_a(cellAngleCompound as NBTBase)
      }

      compound.func_74782_a("cellAngleList", tagList as NBTBase)
      compound.func_74773_a("cellOpenList", CellOpen.Companion.getByteArray(this.cellOpenList))
      compound.func_74783_a("cellOpenTimeList", this.cellOpenTimeList)
      val var9: IntArray = IntArray(this.inventorySize)
      var var12: Int = 0

      for (var13 in this.inventorySize..var12) {
         val var11: ItemStack = this.itemStack[var12 / 8][var12 % 8]
         if (this.itemStack[var12 / 8][var12 % 8] == null) {
            var9[var12] = MissileTypeKt.getMemberID(MissileType.NONE)
         } else {
            var9[var12] = MissileTypeKt.getMemberID(MissileItem.Companion.getMSType(var11.func_77973_b()))
         }
      }

      compound.func_74783_a("itemStacks", var9)
      compound.func_74773_a("MissileState", Tool.INSTANCE.getByteArrayFromCMSTArray(this.cellMissileStatus))
   }
```

### `open fun func_70298_a(cell: Int, p_70298_2_: Int): ItemStack? {`  (行 1003-1026, 24行)
```kotlin
   open fun func_70298_a(cell: Int, p_70298_2_: Int): ItemStack? {
      val cw: Int = cell / 8
      val cp: Int = cell % 8
      val var10000: ItemStack = this.itemStack[cw][cp]
      if (this.itemStack[cw][cp] != null) {
         if (var10000.field_77994_a <= p_70298_2_) {
            this.itemStack[cw][cp] = null as ItemStack
            this.modules[cw].init()
            this.update()
            var10000
         } else {
            val splitItemStack: ItemStack = var10000.func_77979_a(p_70298_2_)
            if (var10000.field_77994_a == 0) {
               this.itemStack[cw][cp] = null as ItemStack
               this.modules[cw].init()
            }

            this.update()
            splitItemStack
         }
      } else {
         null
      }
   }
```

## 简单方法（42个，getter/setter/短方法，折叠）
- `protected final set(<set-?>) {` (行59)
- `protected final set(<set-?>) {` (行65)
- `public open set(power) {` (行91)
- `public open get() {` (行370)
- `public fun getFlueGasPosSwap(cell: Int): Array<Vec3D> {` (行375)
- `protected override fun update() {` (行383)
- `public override fun setCellMissileStatus(cell: Int, status: CellMissileStatus) {` (行388)
- `public fun getAngle(cell: Int): Float {` (行392)
- `public fun getCellItemSwap(id: Int): MissileType? {` (行482)
- `public override fun setCellItem(Cell: Int, type: MissileType?) {` (行492)
- `open fun func_145843_s() {` (行496)
- `public override fun initEntity() {` (行502)
- `private fun releaseTicket() {` (行517)
- `public fun initModule() {` (行678)
- `public fun initModuleCell(cell: Int) {` (行687)
- `public fun canPutItemFromType(item: Item, cell: Int): Boolean {` (行691)
- `public override fun canLaunchTime(): Boolean {` (行697)
- `public fun setLaunched(cell: Int) {` (行738)
- `public override fun launch() {` (行885)
- `public fun launch(MoNum: Int, cell: Int, msType: LaunchableMissileType) {` (行888)
- `open fun func_145844_m(): Packet {` (行980)
- `public open fun onDataPacket(net: NetworkManager?, pkt: S35PacketUpdateTileEntity?) {` (行986)
- `open fun func_70302_i_(): Int {` (行995)
- `open fun func_70301_a(num: Int): ItemStack? {` (行999)
- `open fun func_70304_b(cell: Int): ItemStack? {` (行1028)
- `open fun func_70299_a(cell: Int, p_70299_2_: ItemStack?) {` (行1041)
- `open fun func_145825_b(): java.lang.String {` (行1051)
- `open fun func_145818_k_(): Boolean {` (行1055)
- `open fun func_70297_j_(): Int {` (行1059)
- `open fun func_70300_a(p_70300_1_: EntityPlayer): Boolean {` (行1063)
- `open fun func_70295_k_() {` (行1069)
- `open fun func_70305_f() {` (行1072)
- `open fun func_94041_b(id: Int, `is`: ItemStack): Boolean {` (行1075)
- `open fun func_102008_b(id: Int, `is`: ItemStack, side: Int): Boolean {` (行1080)
- `open fun func_94128_d(p_94128_1_: Int): IntArray? {` (行1085)
- `open fun func_102007_a(p_102007_1_: Int, p_102007_2_: ItemStack, p_102007_3_: Int): Boolean {` (行1089)
- `public open get() {` (行1094)
- `public override fun canChangePower(): Boolean {` (行1099)
- `public fun remainingTime(): Int {` (行1103)
- `override fun doSomethingPhase() {` (行1107)
- `override fun getPowerName(): java.lang.String {` (行1111)
- `private fun getRandomDouble(inMax: Double, inMin: Double): Double {` (行1116)
