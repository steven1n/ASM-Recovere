package com.gitlab.minecraft_defense_force.asm.weapon.vls

import com.gitlab.minecraft_defense_force.asm.Logger
import com.gitlab.minecraft_defense_force.asm.ModAegisSystem
import com.gitlab.minecraft_defense_force.asm.TickEventManager
import com.gitlab.minecraft_defense_force.asm.cable.CableConnectableInfo
import com.gitlab.minecraft_defense_force.asm.cable.ICableUpdateTile
import com.gitlab.minecraft_defense_force.asm.cable.MasterPort
import com.gitlab.minecraft_defense_force.asm.cable.PortsContainer
import com.gitlab.minecraft_defense_force.asm.cable.SignalKind
import com.gitlab.minecraft_defense_force.asm.enums.LaunchableMissileType
import com.gitlab.minecraft_defense_force.asm.enums.MissileType
import com.gitlab.minecraft_defense_force.asm.enums.MissileTypeKt
import com.gitlab.minecraft_defense_force.asm.enums.PowerCategory
import com.gitlab.minecraft_defense_force.asm.enums.TargetType
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.TileUYK43_CD
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.TileUYK43_WCS
import com.gitlab.minecraft_defense_force.asm.machineI.uyk44.TileUYK44MissileVLS
import com.gitlab.minecraft_defense_force.asm.missile.entity.EntityMissile
import com.gitlab.minecraft_defense_force.asm.missile.entity.EntitySM2
import com.gitlab.minecraft_defense_force.asm.missile.entity.EntityTcTM
import com.gitlab.minecraft_defense_force.asm.missile.item.MissileCanisterItem
import com.gitlab.minecraft_defense_force.asm.missile.item.MissileItem
import com.gitlab.minecraft_defense_force.asm.particle.CustomParticle
import com.gitlab.minecraft_defense_force.asm.particle.ParticleType
import com.gitlab.minecraft_defense_force.asm.radarEntity.server.ServerRadarEntityData
import com.gitlab.minecraft_defense_force.asm.toolStruct.IChunkLoadHandler
import com.gitlab.minecraft_defense_force.asm.toolStruct.IPowerControlledByUser
import com.gitlab.minecraft_defense_force.asm.toolStruct.KotlinUtil
import com.gitlab.minecraft_defense_force.asm.toolStruct.MissileId
import com.gitlab.minecraft_defense_force.asm.toolStruct.MissileLaunchingItem
import com.gitlab.minecraft_defense_force.asm.toolStruct.Tool
import com.gitlab.minecraft_defense_force.asm.vector.CastKt
import com.gitlab.minecraft_defense_force.asm.vector.Vec3D
import com.gitlab.minecraft_defense_force.asm.weapon.base.TileLauncherBase
import java.util.ArrayList
import java.util.Random
import kotlin.jvm.functions.Function1
import kotlin.jvm.internal.Intrinsics
import net.minecraft.entity.player.EntityPlayer
import net.minecraft.inventory.ISidedInventory
import net.minecraft.item.Item
import net.minecraft.item.ItemStack
import net.minecraft.nbt.NBTBase
import net.minecraft.nbt.NBTTagCompound
import net.minecraft.nbt.NBTTagList
import net.minecraft.network.NetworkManager
import net.minecraft.network.Packet
import net.minecraft.network.play.server.S35PacketUpdateTileEntity
import net.minecraft.util.Vec3
import net.minecraft.world.ChunkCoordIntPair
import net.minecraft.world.World
import net.minecraftforge.common.ForgeChunkManager
import net.minecraftforge.common.ForgeChunkManager.Ticket
import net.minecraftforge.common.ForgeChunkManager.Type

public abstract class TileVLS : TileLauncherBase, ISidedInventory, ICableUpdateTile, IPowerControlledByUser, IChunkLoadHandler {
   public final lateinit var list: IntArray
      protected final set(<set-?>) {
         this.list = var1
      }


   public final lateinit var deList: IntArray
      protected final set(<set-?>) {
         this.deList = var1
      }


   private final var ivlsData: IVLSData?

   public final lateinit var itemStack: Array<Array<ItemStack?>>
      private set

   private final var cellAngleList: FloatArray = FloatArray(36)
   private final var cellOpenList: Array<CellOpen>
   private final var cellOpenTimeList: IntArray = IntArray(36)
   private final var cellMissileStatus: Array<CellMissileStatus>
   private final lateinit var modules: Array<Module>
   private final var customName: String = "VLS"
   private final var inventorySize: Int
   private final var launcherTimer: Int
   private final var accessibleSlotsFromSide: IntArray?
   public open val portContainer: PortsContainer = PortsContainer()
   public final val uykPort: MasterPort<TileVLS, TileUYK44MissileVLS> =
      MasterPort(this, TileUYK44MissileVLS::class.java, SignalKind.White, TileVLS$uykPort$1.INSTANCE /* FIXME: 匿名类名被混淆成数字，需人工确认实际类型 */)
      private final var chunkTicket: Ticket?
   private final var changeTimer: Int

   public open var power: Boolean
      public open set(power) {
         if (this.changeTimer == 0) {
            if (this.getPower() != power) {
               this.power = power
               this.changeTimer = 600
               val var10000: TileUYK43_CD = this.getTileCD()
               if (var10000 != null) {
                  var10000.handleOnOffVLS()
               }
            }
         }
      }


   @JvmStatic
   private double AngleSPD = 2.25;
   @JvmStatic
   private double AngleSPD2 = 4.5;
   @JvmStatic
   private int OnLong = 600;
   @JvmStatic
   private ParticleType CPHS = ParticleType.CPHS;
   @JvmStatic
   private Random random = Random();
   @JvmStatic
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

   public final val tileCD: TileUYK43_CD?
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


   public open val info: CableConnectableInfo
      public open get() {
         return KotlinUtil.getInfo(BlockVLS.Companion, this)
      }


   public fun getFlueGasPosSwap(cell: Int): Array<Vec3D> {
      if (this.ivlsData == null) {
         Intrinsics.throwNpe()
      }

      return this.ivlsData.getFlueGasPos(cell)
   }

   protected override fun update() {
      this.func_70296_d()
      this.field_145850_b.func_147471_g(this.field_145851_c, this.field_145848_d, this.field_145849_e)
   }

   public override fun setCellMissileStatus(cell: Int, status: CellMissileStatus) {
      this.cellMissileStatus[cell] = status
   }

   public fun getAngle(cell: Int): Float {
      return this.cellAngleList[cell]
   }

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

   public fun getCellItemSwap(id: Int): MissileType? {
      run label22@{
         val cell: Int = this.list[id]
         return if (this.itemStack[cell / 8][cell % 8] != null)
            MissileItem.Companion.getMSType(this.itemStack[cell / 8][cell % 8].func_77973_b())
            else
            MissileType.NONE
         }
   }

   public override fun setCellItem(Cell: Int, type: MissileType?) {
      this.itemStack[Cell / 8][Cell % 8] = Tool.INSTANCE.getMSItemStack(type)
   }

   open fun func_145843_s() {
      TickEventManager.INSTANCE.unRegisterCableTickUpdate(this)
      this.releaseTicket()
      super.func_145843_s()
   }

   public override fun initEntity() {
      TickEventManager.INSTANCE.registerCableTickUpdate(this)
      TickEventManager.INSTANCE.setUpdate()
      if (!this.field_145850_b.field_72995_K && this.chunkTicket == null) {
         val ticket: Ticket = ForgeChunkManager.requestTicket(ModAegisSystem.Companion.getInstance(), this.field_145850_b, Type.NORMAL)
         if (ticket != null) {
            val tag: NBTTagCompound = ticket.getModData()
            tag.func_74768_a("xCoord", this.field_145851_c)
            tag.func_74768_a("yCoord", this.field_145848_d)
            tag.func_74768_a("zCoord", this.field_145849_e)
            this.chunkLoaderInit(ticket)
         }
      }
   }

   private fun releaseTicket() {
      if (this.chunkTicket != null) {
         ForgeChunkManager.releaseTicket(this.chunkTicket)
      }
   }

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

   public fun initModule() {
      val var3: Array<Module> = this.modules
      val var4: Int = this.modules.length

      repeat(var4) { var2 ->
         var3[var2].init()
      }
   }

   public fun initModuleCell(cell: Int) {
      this.modules[cell / 8].init()
   }

   public fun canPutItemFromType(item: Item, cell: Int): Boolean {
      val type: MissileType = this.modules[cell / 8].getMsType()
      return Intrinsics.areEqual(type, MissileType.NONE)
         || Intrinsics.areEqual(type, MissileItem.Companion.getMSType(item))
      }

   public override fun canLaunchTime(): Boolean {
      return this.launcherTimer <= 0
   }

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

   public fun setLaunched(cell: Int) {
      this.modules[cell / 8].setLaunched(cell % 8)
   }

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

   public override fun mqiLaunchSer(
      uyk43Cd: TileUYK43_CD,
      launchingItem: MissileLaunchingItem,
      missileID: MissileId,
      term: Vec3D,
      cell: Int,
      type: LaunchableMissileType?
   ): EntityMissile? {
      if (this.ivlsData == null) {
         Intrinsics.throwNpe()
      }

      val pos: Vec3D = this.ivlsData.getCellPos(cell)
      val launchX: Double = pos.x
      val launchY: Double = pos.y
      val launchZ: Double = pos.z
      var k: EntityMissile = null as EntityMissile
      if (Intrinsics.areEqual(type, MissileType.SM2)
         )
       {
         k = EntitySM2(uyk43Cd, this, cell, launchingItem, launchX, launchY, launchZ, term.x, term.y, term.z, missileID, TargetType.XYZ, MissileType.SM2, null)
      } else if (Intrinsics.areEqual(type, MissileType.TcTM)) {
         k = EntityTcTM(
            uyk43Cd, this, cell, launchingItem, launchX, launchY, launchZ, term.x, term.y, term.z, missileID, TargetType.XYZ, MissileType.TcTM, null
         )
      } else {
         Logger.error(StringBuilder().append("TileVLS mqiLaunchSer() ").append(type).append(" isn't set!").toString())
      }

      this.field_145850_b.func_72838_d(k)
      val var17: Int = cell / 8
      val cellNum: Int = cell % 8
      this.itemStack[var17][cellNum] = Tool.INSTANCE.getMSItemStack(MissileType.Companion.getCanister(type))
      this.modules[var17].setLaunched(cellNum)
      Logger.info(StringBuilder().append("(ser)Launched Missile From: ").append(Vec3.func_72443_a(launchX, launchY, launchZ)).append(' ').append("to: ").append(Vec3.func_72443_a(term.x, term.y, term.z)).toString())
      return k
   }

   public override fun mqiLaunchSer(
      uyk43Cd: TileUYK43_CD,
      launchingItem: MissileLaunchingItem,
      missileID: MissileId,
      target: ServerRadarEntityData,
      cell: Int,
      type: LaunchableMissileType?
   ): EntityMissile? {
      if (this.ivlsData == null) {
         Intrinsics.throwNpe()
      }

      val pos: Vec3D = this.ivlsData.getCellPos(cell)
      val launchX: Double = pos.x
      val launchY: Double = pos.y
      val launchZ: Double = pos.z
      var k: EntityMissile = null as EntityMissile
      if (Intrinsics.areEqual(type, MissileType.SM2)
         )
       {
         k = EntitySM2(
            uyk43Cd,
            this,
            cell,
            launchingItem,
            launchX,
            launchY,
            launchZ,
            target.getEntityX(),
            target.getEntityY(),
            target.getEntityZ(),
            missileID,
            TargetType.Entity,
            type,
            null
         )
      } else if (Intrinsics.areEqual(type, MissileType.TcTM)) {
         k = EntityTcTM(
            uyk43Cd,
            this,
            cell,
            launchingItem,
            launchX,
            launchY,
            launchZ,
            target.getEntityX(),
            target.getEntityY(),
            target.getEntityZ(),
            missileID,
            TargetType.Entity,
            type,
            null
         )
      } else {
         Logger.error(StringBuilder().append("TileVLS mqiLaunchSer() ").append(type).append(" isn't set!").toString())
      }

      this.field_145850_b.func_72838_d(k)
      val var17: Int = cell / 8
      val lCell: Int = cell % 8
      this.itemStack[var17][lCell] = Tool.INSTANCE.getMSItemStack(MissileType.Companion.getCanister(type))
      this.modules[var17].setLaunched(lCell)
      Logger.info(StringBuilder().append("(ser)Launched Missile From: ").append(Vec3.func_72443_a(launchX, launchY, launchZ)).append("to target: Tr.").append(target.getTrNo()).toString())
      return k
   }

   public override fun launch() {
   }

   public fun launch(MoNum: Int, cell: Int, msType: LaunchableMissileType) {
      this.modules[MoNum].moduleLaunch(cell % 8, msType.getLaunchCoolTimeModule())
      this.launchCellOpen(cell)
      this.launcherTimer = msType.getLaunchCoolTimeVLS()
   }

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

   open fun func_145844_m(): Packet {
      val nbtTagCompound: NBTTagCompound = NBTTagCompound()
      this.func_145841_b(nbtTagCompound)
      S35PacketUpdateTileEntity(this.field_145851_c, this.field_145848_d, this.field_145849_e, 1, nbtTagCompound) as Packet
   }

   public open fun onDataPacket(net: NetworkManager?, pkt: S35PacketUpdateTileEntity?) {
      if (pkt == null) {
         Intrinsics.throwNpe()
      }

      val var10001: NBTTagCompound = pkt.func_148857_g()
      this.func_145839_a(var10001)
   }

   open fun func_70302_i_(): Int {
      this.inventorySize
   }

   open fun func_70301_a(num: Int): ItemStack? {
      this.itemStack[num / 8][num % 8]
   }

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

   open fun func_70304_b(cell: Int): ItemStack? {
      val cw: Int = cell / 8
      val cp: Int = cell % 8
      if (this.itemStack[cw][cp] != null) {
         val itemstack: ItemStack = this.itemStack[cw][cp]
         this.itemStack[cw][cp] = null as ItemStack
         this.modules[cw].init()
         itemstack
      } else {
         null
      }
   }

   open fun func_70299_a(cell: Int, p_70299_2_: ItemStack?) {
      this.itemStack[cell / 8][cell % 8] = p_70299_2_
      if (p_70299_2_ != null && p_70299_2_.field_77994_a > this.func_70297_j_()) {
         p_70299_2_.field_77994_a = this.func_70297_j_()
      }

      this.modules[cell / 8].init()
      this.update()
   }

   open fun func_145825_b(): java.lang.String {
      this.customName
   }

   open fun func_145818_k_(): Boolean {
      true
   }

   open fun func_70297_j_(): Int {
      1
   }

   open fun func_70300_a(p_70300_1_: EntityPlayer): Boolean {
      this.field_145850_b.func_147438_o(this.field_145851_c, this.field_145848_d, this.field_145849_e) === this as TileVLS
         && p_70300_1_.func_70092_e((double)this.field_145851_c + 0.5, (double)this.field_145848_d + 0.5, (double)this.field_145849_e + 0.5)
            <= 64.0
         }

   open fun func_70295_k_() {
   }

   open fun func_70305_f() {
   }

   open fun func_94041_b(id: Int, `is`: ItemStack): Boolean {
      id >= this.inventorySize
         || `is`.func_77973_b() is MissileItem
      }

   open fun func_102008_b(id: Int, `is`: ItemStack, side: Int): Boolean {
      id >= this.inventorySize
         || `is`.func_77973_b() is MissileCanisterItem
      }

   open fun func_94128_d(p_94128_1_: Int): IntArray? {
      this.accessibleSlotsFromSide
   }

   open fun func_102007_a(p_102007_1_: Int, p_102007_2_: ItemStack, p_102007_3_: Int): Boolean {
      this.func_94041_b(p_102007_1_, p_102007_2_)
   }

   public open val powerCategory: PowerCategory
      public open get() {
         return PowerCategory.WeaponMissile
      }


   public override fun canChangePower(): Boolean {
      return this.changeTimer == 0
   }

   public fun remainingTime(): Int {
      return this.changeTimer
   }

   override fun doSomethingPhase() {
      DefaultImpls.doSomethingPhase(this)
   }

   override fun getPowerName(): java.lang.String {
      DefaultImpls.getPowerName(this)
   }

   public companion object {
      private fun getRandomDouble(inMax: Double, inMin: Double): Double {
         var max: Double = inMax
         var min: Double = inMin
         if (inMax < inMin) {
            min = inMax
            max = inMin
         }

         return TileVLS.access$getRandom$cp().nextDouble()
               * (max - min)
            + min
         }
   }
}
