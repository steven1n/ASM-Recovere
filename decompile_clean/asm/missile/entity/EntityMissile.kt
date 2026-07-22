package com.gitlab.minecraft_defense_force.asm.missile.entity

import com.gitlab.minecraft_defense_force.asm.ASMDebug
import com.gitlab.minecraft_defense_force.asm.EntityHitEventHandler
import com.gitlab.minecraft_defense_force.asm.Logger
import com.gitlab.minecraft_defense_force.asm.UnitUtil
import com.gitlab.minecraft_defense_force.asm.enums.LaunchableMissileType
import com.gitlab.minecraft_defense_force.asm.enums.MissileLaunchItemPhase
import com.gitlab.minecraft_defense_force.asm.enums.MissileTypeKt
import com.gitlab.minecraft_defense_force.asm.enums.TargetType
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.TileUYK43_CD
import com.gitlab.minecraft_defense_force.asm.network.KotlinUtilKt
import com.gitlab.minecraft_defense_force.asm.network.PacketHandlerASM
import com.gitlab.minecraft_defense_force.asm.network.missile.MissileStareMessage
import com.gitlab.minecraft_defense_force.asm.radarEntity.UtilKt
import com.gitlab.minecraft_defense_force.asm.radarEntity.server.ServerRadarEntityData
import com.gitlab.minecraft_defense_force.asm.radarEntity.server.SingleServerRadarEntityData
import com.gitlab.minecraft_defense_force.asm.toolStruct.CMath
import com.gitlab.minecraft_defense_force.asm.toolStruct.KotlinUtil
import com.gitlab.minecraft_defense_force.asm.toolStruct.MissileId
import com.gitlab.minecraft_defense_force.asm.toolStruct.MissileLaunchingItem
import com.gitlab.minecraft_defense_force.asm.toolStruct.MissileUpdateItem
import com.gitlab.minecraft_defense_force.asm.toolStruct.Tool
import com.gitlab.minecraft_defense_force.asm.vector.Vec3D
import com.gitlab.minecraft_defense_force.asm.weapon.base.TileLauncherBase
import com.gitlab.minecraft_defense_force.asm.weapon.vls.CellMissileStatus
import com.gitlab.minecraft_defense_force.asm.weapon.vls.TileVLS
import cpw.mods.fml.common.network.simpleimpl.IMessage
import java.io.BufferedWriter
import java.io.Closeable
import java.io.File
import java.io.FileWriter
import java.io.IOException
import java.util.Arrays
import kotlin.jvm.functions.Function2
import kotlin.jvm.internal.Intrinsics
import kotlin.jvm.internal.StringCompanionObject
import kotlin.jvm.internal.Ref.ObjectRef
import net.minecraft.entity.DataWatcher
import net.minecraft.entity.Entity
import net.minecraft.nbt.NBTTagCompound
import net.minecraft.util.AxisAlignedBB
import net.minecraft.util.MathHelper
import net.minecraft.util.Vec3
import net.minecraft.world.World
import net.minecraftforge.common.DimensionManager

public abstract class EntityMissile : EntityMissileBase {
   public final var targettype: TargetType? = TargetType.XYZ
      internal set

   protected final var phase: com.gitlab.minecraft_defense_force.asm.missile.entity.EntityMissile.FlightPhase?
      internal set

   public final var mode: com.gitlab.minecraft_defense_force.asm.missile.entity.EntityMissile.FlightMode = EntityMissile.FlightMode.BUST
      protected final set(<set-?>) {
         this.mode = var1
      }


   protected final var termX: Double
      internal set

   protected final var termY: Double
      internal set

   protected final var termZ: Double
      internal set

   protected final var LLLong: Double
      internal set

   protected final var fLLong: Boolean
      internal set

   protected final var fHigh: Boolean
      internal set

   protected final var targetHeight: Double
      internal set

   protected final lateinit var vhPos: Array<Vec3D>
      internal set

   private final var _longFromVLS: Double

   internal final var flagHoming: Boolean
      internal final set(value) {
         this.flagHoming = value
         this.cntHoming = 0.0
      }


   protected final var flagTerminal: Boolean
      internal set

   protected final var cntHoming: Double
      internal set

   protected final var flagLogTick: Boolean
      internal set

   protected final var mAngPitch: Double = CMath.PI_2
      internal set

   protected final var mAngYaw: Double
      internal set

   protected final var thAngPitch: Double = CMath.PI_2
      internal set

   protected final var thAngYaw: Double
      internal set

   protected final var targetAngPitch: Double = CMath.PI_2
      internal set

   protected final var targetAngYaw: Double
      internal set

   private final var logCnt: Char
   private final var logCnt2X: Char
   private final var logCnt2Y: Char
   private final var logCnt2Z: Char

   public final var acceleration: Double
      internal set

   private final var logFile: File?
   private final var logBW: BufferedWriter?
   private final var logFile2X: File?
   private final var logFile2Y: File?
   private final var logFile2Z: File?
   private final var logBW2X: BufferedWriter?
   private final var logBW2Y: BufferedWriter?
   private final var logBW2Z: BufferedWriter?
   private final var oldAO: Double
   private final var oldAP: Double

   protected final var oldD: Double
      internal set

   @JvmStatic
   public int dataWatcherAntityAge = 23;
   @JvmStatic
   public EntityMissile.Companion Companion = EntityMissile.Companion(null);

   override fun func_70088_a() {
      super.func_70088_a()
      this.func_70096_w().func_75682_a(23, Integer.valueOf(this.getEntityAge()))
   }

   public override fun setTileSVIC(tileSC: TileUYK43_CD, tileL: TileLauncherBase, missileId: MissileId, cell: Int) {
      super.setTileSVIC_Nva2VqY/* $VF was: setTileSVIC-Nva2VqY */(tileSC, tileL, missileId, cell)
      if (this.getTileLauncher()
            != null
         && tileL is TileVLS) {
         val var10001: TileLauncherBase = this.getTileLauncher()
         if (var10001 == null) {
            throw TypeCastException("null cannot be cast to non-null type com.gitlab.minecraft_defense_force.asm.weapon.vls.TileVLS")
         }

         this.vhPos = var10001 as TileVLS.getFlueGasPosSwap(cell)
      }
   }

   public fun setTargetPos(x: Double, y: Double, z: Double) {
      this.termX = x
      this.termY = y
      this.termZ = z
   }

   protected override fun firstUpdate() {
      this.LLLong = Math.sqrt((this.termX - this.field_70165_t) * (this.termX - this.field_70165_t)
               + (this.termY - this.field_70163_u) * (this.termY - this.field_70163_u)
               + (this.termZ - this.field_70161_v) * (this.termZ - this.field_70161_v))
         - 80000
         if (this.LLLong > 0) {
         this.fLLong = true
      } else {
         this.LLLong = 0.0
      }
   }

   public override fun checkTouchTargetPos(
      vecN: Vec3,
      vecM: Vec3,
      targetEntity: Entity?,
      targetPosX: Double,
      targetPosY: Double,
      targetPosZ: Double,
      targetPosXZ: Double
   ): Boolean {
      val targetEntityx: ObjectRef = ObjectRef()
      targetEntityx.element = (T)targetEntity
      var tX: Double = this.termX
      var tY: Double = this.termY
      var tZ: Double = this.termZ
      if (this.targettype === TargetType.Entity
         && this.getTileCD()
            != null) {
         val var10000: TileUYK43_CD = this.getTileCD()
         if (var10000 == null) {
            Intrinsics.throwNpe()
         }

         val axisAlignedBBT: ServerRadarEntityData = var10000.getListTargetEntity().get(Integer.valueOf(this.func_145782_y())) as ServerRadarEntityData
         if (axisAlignedBBT != null) {
            if (axisAlignedBBT is SingleServerRadarEntityData) {
               targetEntityx.element = (T)this.field_70170_p.func_73045_a(axisAlignedBBT as SingleServerRadarEntityData.getEntityID())
            }

            val var49: World = this.field_70170_p
            if (UtilKt.isLiving(var49, axisAlignedBBT)) {
               val var10001: World = this.field_70170_p
               val mop: Vec3D = axisAlignedBBT.realEntityPos(var10001)
               tX = mop.x
               tY = mop.y
               tZ = mop.z
            }
         }
      }

      var var29: AxisAlignedBB = AxisAlignedBB.func_72330_a(tX - (double)10, tY - (double)10, tZ - (double)10, tX + (double)10, tY + (double)10, tZ + (double)10)
      if (targetEntityx.element as Entity != null) {
         val var30: Vec3D = KotlinUtil.getPos(targetEntityx.element as Entity).plus(KotlinUtil.getMotion(targetEntityx.element as Entity))
         val hitClass: Vec3D = Vec3D(10, 10, 10)
         var29 = var29.func_111270_a(KotlinUtil.AxisAlignedBB(var30.minus(hitClass), var30.plus(hitClass)))
      }

      if (var29.func_72327_a(vecN, vecM)
         == null) {
         return false
      } else {
         this.field_70159_w = 0.0
         this.field_70181_x = 0.0
         this.field_70179_y = 0.0
         val vecR: Any = Vec3D(tX, tY, tZ)
         if (ASMDebug.INSTANCE.getMissileChatLogEnabled()) {
            Tool.INSTANCE.sendChatMessage(StringBuilder().append("#### MissileItem.").append(MissileId.toString-impl(this.getMissileID())).append(" Exploded at Target.  Type:ABB.  SPD:").append(this.getSpeed()).toString())
            Tool.INSTANCE.sendChatMessage(StringBuilder().append("   Hit Class:").append("B").append("  At [x:").append(((Vec3D)vecR).x).append(" y:").append(((Vec3D)vecR).y).append(" z:").append(((Vec3D)vecR).z).append(']').toString())
         }

         Logger.info(StringBuilder().append("#### MissileItem.").append(MissileId.toString-impl(this.getMissileID())).append(" Exploded at Target.  Type:ABB.  SPD:").append(this.getSpeed()).toString())
         var var50: StringBuilder = StringBuilder().append("   Hit Class:").append("B").append("  At [x:").append(((Vec3D)vecR).x).append(" y:").append(((Vec3D)vecR).y).append(" z:").append(((Vec3D)vecR).z).append("] ").append("pos [x:")
         var var33: StringCompanionObject = StringCompanionObject.INSTANCE
         var var40: Array<Any> = arrayOf(
            Double.valueOf(this.field_70165_t)
         )
         val var51: java.lang.String = String.format("%9.2f", Arrays.copyOf(var40, var40.length))
         var50 = var50.append(var51).append(", y:")
         var33 = StringCompanionObject.INSTANCE
         var40 = arrayOf(Double.valueOf(this.field_70163_u))
         val var53: java.lang.String = String.format("%9.2f", Arrays.copyOf(var40, var40.length))
         var50 = var50.append(var53).append(", z:")
         var33 = StringCompanionObject.INSTANCE
         var40 = arrayOf(Double.valueOf(this.field_70161_v))
         val var55: java.lang.String = String.format("%9.2f", Arrays.copyOf(var40, var40.length))
         Logger.info(var50.append(var55).append(']').toString())
         this.func_70107_b(tX, (double)((float)tY), tZ)
         Logger.info(StringBuilder().append(" ####ExplodePos = [").append(tX).append(", ").append(tY).append(", ").append(tZ).append(']').toString())
         val var10002: World = this.field_70170_p
         val var36: EntityMissileExplosionEntity = EntityMissileExplosionEntity(var10002)
         if (targetEntityx.element as Entity != null) {
            val var56: MissileLaunchingItem = this.getLaunchingItem$ASM__1_7_10_()
            if (var56 == null) {
               Intrinsics.throwNpe()
            }

            var56.setPhaseDestroy()
            EntityHitEventHandler.INSTANCE.addHandler(var36 as Entity, { target: Entity ->
                  Logger.info(StringBuilder().append("EntityHitEventHandler called for: ").append(target).toString())
                  if (Intrinsics.areEqual(target, targetEntity.element)) {
                     val var10000: MissileLaunchingItem = EntityMissile.this.getLaunchingItem$ASM__1_7_10_()
                     if (var10000 == null) {
                        Intrinsics.throwNpe()
                     }

                     var10000.sePhaseHit()
                  }

                  `$this$addHandler`.close()
               } as Function2)
         }

         Companion.logTarget(targetEntityx.element as Entity)
         this.explode(var36 as Entity)
         this.func_70106_y()
         if (this.getLaunchingItem$ASM__1_7_10_()
            != null) {
            if (this.targettype != TargetType.Entity || targetEntityx.element as Entity == null) {
               val var57: MissileLaunchingItem = this.getLaunchingItem$ASM__1_7_10_()
               if (var57 == null) {
                  Intrinsics.throwNpe()
               }

               var57.sePhaseHit()
            }

            val var58: TileUYK43_CD = this.getTileCD()
            if (var58 == null) {
               Intrinsics.throwNpe()
            }

            val var59: MissileLaunchingItem = this.getLaunchingItem$ASM__1_7_10_()
            if (var59 == null) {
               Intrinsics.throwNpe()
            }

            var58.upLLI(var59)
         }

         return true
      }
   }

   protected override fun postUpdate(start: Double, targetHeight1: Double, targetPosXZ: Double): Boolean {
      if (this.phase != null) {
         this.targetHeight = targetHeight1
         super.postUpdate(start, targetHeight1, targetPosXZ)
      }

      if (this.getEntityAge() == 0) {
         this.field_70170_p.func_72956_a(this, this.getLaunchingSound(), 300.0F, 1.0F)
      }

      if ((this.getEntityAge() % 5 == 0 || this.flagLogTick)
         && this.getTileLauncher()
            != null) {
         var var10000: Double = this.field_70165_t
         var var10001: TileLauncherBase = this.getTileLauncher()
         if (var10001 == null) {
            Intrinsics.throwNpe()
         }

         val x: Double = var10000 - var10001.field_145851_c
         var10000 = this.field_70161_v
         var10001 = this.getTileLauncher()
         if (var10001 == null) {
            Intrinsics.throwNpe()
         }

         this._longFromVLS = Math.sqrt(x * x + (var10000 - (double)var10001.field_145849_e) * (var10000 - (double)var10001.field_145849_e))
         if (!this.isCruising() && this._longFromVLS > 500) {
            val var151: TileLauncherBase = this.getTileLauncher()
            if (var151 == null) {
               Intrinsics.throwNpe()
            }

            var151.setCellMissileStatus(this.getCell(), CellMissileStatus.STARE)
            val var152: PacketHandlerASM = PacketHandlerASM.INSTANCE
            val var179: MissileStareMessage = MissileStareMessage
            val var10003: TileLauncherBase = this.getTileLauncher()
            if (var10003 == null) {
               Intrinsics.throwNpe()
            }

            var179./* $VF: Unable to resugar constructor */<init>(
               var10003,
               this.getCell(),
               this.getMissileID(),
               null
            )
            val var180: IMessage = var179
            val var10002: World = this.field_70170_p
            KotlinUtilKt.sendPacketPlayersLoadingThePos(var152, var180, var10002, this.field_70165_t, this.field_70161_v)
            this.setCruising(true)
            if (this.getLaunchingItem$ASM__1_7_10_()
               != null) {
               val var153: MissileLaunchingItem = this.getLaunchingItem$ASM__1_7_10_()
               if (var153 == null) {
                  Intrinsics.throwNpe()
               }

               var153.setSTARE()
               val var154: TileUYK43_CD = this.getTileCD()
               if (var154 == null) {
                  Intrinsics.throwNpe()
               }

               val var181: MissileLaunchingItem = this.getLaunchingItem$ASM__1_7_10_()
               if (var181 == null) {
                  Intrinsics.throwNpe()
               }

               var154.upLLI(var181)
            }
         }

         val end: Long = System.nanoTime()
         if (!this.field_70170_p.field_72995_K) {
            val var155: TileUYK43_CD = this.getTileCD()
            if (var155 == null) {
               Intrinsics.throwNpe()
            }

            val target: ServerRadarEntityData = var155.getListTargetEntity().get(Integer.valueOf(this.func_145782_y())) as ServerRadarEntityData
            if (target == null) {
               if (ASMDebug.INSTANCE.getMissileFlightLogEnabled()) {
                  val var182: StringBuilder = StringBuilder()
                  if (this.phase == null) {
                     Intrinsics.throwNpe()
                  }

                  val var183: StringBuilder = var182.append(this.phase.toString()).append(",").append(this.mode).append(",").append(this.getEntityAge()).append(",").append((double)end - start).append(",").append(",").append(Integer.toString(MathHelper.func_76143_f(this._longFromVLS))).append(",").append(",")
                  var var17: StringCompanionObject = StringCompanionObject.INSTANCE
                  var var19: Array<Any> = arrayOf(
                     Double.valueOf(this.targetAngPitch * (double)180 / Math.PI)
                  )
                  val var156: java.lang.String = String.format("%.2f", Arrays.copyOf(var19, var19.length))
                  val var184: StringBuilder = var183.append(var156).append(",")
                  var17 = StringCompanionObject.INSTANCE
                  var19 = arrayOf(
                     Double.valueOf(this.thAngPitch * (double)180 / Math.PI)
                  )
                  val var157: java.lang.String = String.format("%.2f", Arrays.copyOf(var19, var19.length))
                  val var185: StringBuilder = var184.append(var157).append(",")
                  var17 = StringCompanionObject.INSTANCE
                  var19 = arrayOf(
                     Double.valueOf(this.mAngPitch * (double)180 / Math.PI)
                  )
                  val var158: java.lang.String = String.format("%.2f", Arrays.copyOf(var19, var19.length))
                  val var186: StringBuilder = var185.append(var158).append(",").append(",")
                  var17 = StringCompanionObject.INSTANCE
                  var19 = arrayOf(
                     Double.valueOf(this.targetAngYaw * (double)180 / Math.PI)
                  )
                  val var159: java.lang.String = String.format("%.2f", Arrays.copyOf(var19, var19.length))
                  val var187: StringBuilder = var186.append(var159).append(",")
                  var17 = StringCompanionObject.INSTANCE
                  var19 = arrayOf(
                     Double.valueOf(this.mAngYaw * (double)180 / Math.PI)
                  )
                  val var160: java.lang.String = String.format("%.2f", Arrays.copyOf(var19, var19.length))
                  val var188: StringBuilder = var187.append(var160).append(",")
                  var17 = StringCompanionObject.INSTANCE
                  var19 = arrayOf(
                     Double.valueOf(this.thAngPitch - this.mAngPitch)
                  )
                  val var161: java.lang.String = String.format("%.2f", Arrays.copyOf(var19, var19.length))
                  val var189: StringBuilder = var188.append(var161).append(",").append(",")
                  var17 = StringCompanionObject.INSTANCE
                  var19 = arrayOf(
                     Double.valueOf((this.thAngPitch - this.mAngPitch) * (double)100)
                  )
                  val var162: java.lang.String = String.format("%.2f", Arrays.copyOf(var19, var19.length))
                  val var190: StringBuilder = var189.append(var162).append(",")
                  var17 = StringCompanionObject.INSTANCE
                  var19 = arrayOf(
                     Double.valueOf(this.thAngYaw - this.mAngYaw)
                  )
                  val var163: java.lang.String = String.format("%.2f", Arrays.copyOf(var19, var19.length))
                  val var191: StringBuilder = var190.append(var163).append(",").append(",").append(Integer.toString(MathHelper.func_76143_f(this.field_70165_t))).append(",").append(Integer.toString(MathHelper.func_76143_f(this.field_70163_u))).append(",").append(Integer.toString(MathHelper.func_76143_f(this.field_70161_v))).append(",").append(",").append(Integer.toString(MathHelper.func_76143_f(targetHeight1))).append(",")
                  var17 = StringCompanionObject.INSTANCE
                  var19 = arrayOf(
                     Double.valueOf(this.getSpeed())
                  )
                  val var164: java.lang.String = String.format("%.2f", Arrays.copyOf(var19, var19.length))
                  this.log(var191.append(var164).append(",").append(Integer.toString(MathHelper.func_76143_f(targetPosXZ))).toString())
               }
            } else {
               val var165: TileUYK43_CD = this.getTileCD()
               if (var165 == null) {
                  Intrinsics.throwNpe()
               }

               val var28: MissileUpdateItem = var165.getMUI(this)
               if (ASMDebug.INSTANCE.getMissileFlightLogEnabled()) {
                  val var192: World = this.field_70170_p
                  val var48: Vec3D = target.realEntityPos(var192)
                  val var193: StringBuilder = StringBuilder()
                  if (this.phase == null) {
                     Intrinsics.throwNpe()
                  }

                  val var194: StringBuilder = var193.append(this.phase.toString()).append(",").append(this.mode).append(",").append(this.getEntityAge()).append(",").append((double)end - start).append(",").append(",").append(Integer.toString(MathHelper.func_76143_f(this._longFromVLS))).append(",").append(",")
                  var var57: StringCompanionObject = StringCompanionObject.INSTANCE
                  var var91: Array<Any> = arrayOf(
                     Double.valueOf(this.targetAngPitch * (double)180 / Math.PI)
                  )
                  val var166: java.lang.String = String.format("%.2f", Arrays.copyOf(var91, var91.length))
                  val var195: StringBuilder = var194.append(var166).append(",")
                  var57 = StringCompanionObject.INSTANCE
                  var91 = arrayOf(
                     Double.valueOf(this.thAngPitch * (double)180 / Math.PI)
                  )
                  val var167: java.lang.String = String.format("%.2f", Arrays.copyOf(var91, var91.length))
                  val var196: StringBuilder = var195.append(var167).append(",")
                  var57 = StringCompanionObject.INSTANCE
                  var91 = arrayOf(
                     Double.valueOf(this.mAngPitch * (double)180 / Math.PI)
                  )
                  val var168: java.lang.String = String.format("%.2f", Arrays.copyOf(var91, var91.length))
                  val var197: StringBuilder = var196.append(var168).append(",").append(",")
                  var57 = StringCompanionObject.INSTANCE
                  var91 = arrayOf(
                     Double.valueOf(this.targetAngYaw * (double)180 / Math.PI)
                  )
                  val var169: java.lang.String = String.format("%.2f", Arrays.copyOf(var91, var91.length))
                  val var198: StringBuilder = var197.append(var169).append(",")
                  var57 = StringCompanionObject.INSTANCE
                  var91 = arrayOf(
                     Double.valueOf(this.mAngYaw * (double)180 / Math.PI)
                  )
                  val var170: java.lang.String = String.format("%.2f", Arrays.copyOf(var91, var91.length))
                  val var199: StringBuilder = var198.append(var170).append(",").append(",")
                  var57 = StringCompanionObject.INSTANCE
                  var91 = arrayOf(
                     Double.valueOf(this.thAngPitch - this.mAngPitch)
                  )
                  val var171: java.lang.String = String.format("%.2f", Arrays.copyOf(var91, var91.length))
                  val var200: StringBuilder = var199.append(var171).append(",")
                  var57 = StringCompanionObject.INSTANCE
                  var91 = arrayOf(
                     Double.valueOf((this.thAngPitch - this.mAngPitch) * (double)100)
                  )
                  val var172: java.lang.String = String.format("%.2f", Arrays.copyOf(var91, var91.length))
                  val var201: StringBuilder = var200.append(var172).append(",")
                  var57 = StringCompanionObject.INSTANCE
                  var91 = arrayOf(
                     Double.valueOf(this.thAngYaw - this.mAngYaw)
                  )
                  val var173: java.lang.String = String.format("%.2f", Arrays.copyOf(var91, var91.length))
                  val var202: StringBuilder = var201.append(var173).append(",").append(",").append(Integer.toString(MathHelper.func_76143_f(this.field_70165_t))).append(",").append(Integer.toString(MathHelper.func_76143_f(this.field_70163_u))).append(",").append(Integer.toString(MathHelper.func_76143_f(this.field_70161_v))).append(",").append(",").append(Integer.toString(MathHelper.func_76143_f(targetHeight1))).append(",")
                  var57 = StringCompanionObject.INSTANCE
                  var91 = arrayOf(
                     Double.valueOf(this.getSpeed())
                  )
                  val var174: java.lang.String = String.format("%.2f", Arrays.copyOf(var91, var91.length))
                  this.log(var202.append(var174).append(",").append(Integer.toString(MathHelper.func_76143_f(targetPosXZ))).append(",").append(",").append(Integer.toString(MathHelper.func_76143_f(var48.x))).append(",").append(Integer.toString(MathHelper.func_76143_f(var48.y))).append(",").append(Integer.toString(MathHelper.func_76143_f(var48.z))).append(",").append(",").append(Integer.toString(MathHelper.func_76143_f(this.termX))).append(",").append(Integer.toString(MathHelper.func_76143_f(this.termY))).append(",").append(Integer.toString(MathHelper.func_76143_f(this.termZ))).append(",").append(",").append(var28.getTimeToCollision()).append(",").append(var28.getSpeedAtCollision()).toString())
               }
            }
         }
      }

      if (this.phase === EntityMissile.FlightPhase.STARE
         && this.getEntityAge() > 200) {
         val var175: Double = this.getSpeed()
         val var203: LaunchableMissileType = this.getMissileType()
         if (var203 == null) {
            Intrinsics.throwNpe()
         }

         if (var175 < var203.getDestroySPD()) {
            if (ASMDebug.INSTANCE.getMissileChatLogEnabled()) {
               Tool.INSTANCE.sendChatMessage(StringBuilder().append("MissileItem ").append(MissileId.toString-impl(this.getMissileID())).append(if (this.field_70170_p.field_72995_K) "(client) " else "(server) ").append(" is slower. So dead!!  ").append("At: [x:").append(MathHelper.func_76143_f(this.field_70165_t)).append(" ,y: ").append(MathHelper.func_76143_f(this.field_70163_u)).append(" ,z: ").append(MathHelper.func_76143_f(this.field_70161_v)).append(']').toString())
            }

            Logger.info(StringBuilder().append("MissileItem ").append(MissileId.toString-impl(this.getMissileID())).append(if (this.field_70170_p.field_72995_K) "(client) " else "(server) ").append(" is slower. So dead!!  ").append("At: [x:").append(MathHelper.func_76143_f(this.field_70165_t)).append(" ,y: ").append(MathHelper.func_76143_f(this.field_70163_u)).append(" ,z: ").append(MathHelper.func_76143_f(this.field_70161_v)).append(']').toString())
            this.func_70106_y()
            if (this.getLaunchingItem$ASM__1_7_10_()
               != null) {
               val var176: MissileLaunchingItem = this.getLaunchingItem$ASM__1_7_10_()
               if (var176 == null) {
                  Intrinsics.throwNpe()
               }

               var176.setPhaseDestroy()
               val var177: TileUYK43_CD = this.getTileCD()
               if (var177 == null) {
                  Intrinsics.throwNpe()
               }

               val var204: MissileLaunchingItem = this.getLaunchingItem$ASM__1_7_10_()
               if (var204 == null) {
                  Intrinsics.throwNpe()
               }

               var177.upLLI(var204)
            }

            return true
         }
      }

      return false
   }

   override fun func_70037_a(p_70037_1_: NBTTagCompound) {
      super.func_70037_a(p_70037_1_)
      this.targettype = TargetType.Companion.getType(p_70037_1_.func_74762_e("FollowMode"))
      this.termX = p_70037_1_.func_74769_h("TermX")
      this.termY = p_70037_1_.func_74769_h("TermY")
      this.termZ = p_70037_1_.func_74769_h("TermZ")
      this.phase = EntityMissile.FlightPhase.Companion.getType(p_70037_1_.func_74771_c("Phase"))
      this.setMissileType(LaunchableMissileType.Companion.getType(p_70037_1_.func_74762_e("MSType")))
      Logger.info(StringBuilder().append("Minecraft read MissileItem.").append(MissileId.toString-impl(this.getMissileID())).append(" From NBT at: [x:").append(this.field_70165_t).append(" ,y: ").append(this.field_70163_u).append(",z: ").append(this.field_70161_v).append("]!!").toString())
   }

   override fun func_70014_b(p_70014_1_: NBTTagCompound) {
      if (this.targettype != null) {
         if (this.targettype == null) {
            Intrinsics.throwNpe()
         }

         p_70014_1_.func_74768_a("FollowMode", this.targettype.getMemberID())
         p_70014_1_.func_74780_a("TermX", this.termX)
         p_70014_1_.func_74780_a("TermY", this.termY)
         p_70014_1_.func_74780_a("TermZ", this.termZ)
      } else {
         p_70014_1_.func_74768_a("FollowMode", TargetType.XYZ.getMemberID())
      }

      if (this.phase != null) {
         if (this.phase == null) {
            Intrinsics.throwNpe()
         }

         p_70014_1_.func_74774_a("Phase", this.phase.getOrdinaly())
      } else {
         p_70014_1_.func_74774_a("Phase", EntityMissile.FlightPhase.UP.getOrdinaly())
      }

      p_70014_1_.func_74768_a("MSType", MissileTypeKt.getMemberID(this.getMissileType()))
      super.func_70014_b(p_70014_1_)
      var var10000: StringBuilder = StringBuilder().append('(').append(if (this.field_70170_p.field_72995_K) "Cli" else "Ser").append(")Minecraft wrote MissileItem.").append(MissileId.toString-impl(this.getMissileID())).append(" to NBT ").append("at: [x:")
      var var2: StringCompanionObject = StringCompanionObject.INSTANCE
      var var4: Array<Any> = arrayOf(
         Double.valueOf(this.field_70165_t)
      )
      val var26: java.lang.String = String.format("%.2f", Arrays.copyOf(var4, var4.length))
      var10000 = var10000.append(var26).append(" ,y: ")
      var2 = StringCompanionObject.INSTANCE
      var4 = arrayOf(Double.valueOf(this.field_70163_u))
      val var28: java.lang.String = String.format("%.2f", Arrays.copyOf(var4, var4.length))
      var10000 = var10000.append(var28).append(",z: ")
      var2 = StringCompanionObject.INSTANCE
      var4 = arrayOf(Double.valueOf(this.field_70161_v))
      val var30: java.lang.String = String.format("%.2f", Arrays.copyOf(var4, var4.length))
      var10000 = var10000.append(var30).append("]!!  ").append("SPD:")
      var2 = StringCompanionObject.INSTANCE
      var4 = arrayOf(
         Double.valueOf(this.getSpeed())
      )
      val var32: java.lang.String = String.format("%8.2f", Arrays.copyOf(var4, var4.length))
      Logger.info(var10000.append(var32).toString())
   }

   protected fun log(str: String) {
      if (ASMDebug.INSTANCE.getMissileFlightLogEnabled()) {
         try {
            if (this.logBW == null) {
               try {
                  run label81@{
                     if (this.logFile != null) {
                        if (this.logFile == null) {
                           Intrinsics.throwNpe()
                        }

                        if (this.logFile.exists()) {
                           return@label81
                        }
                     }

                     val e: File = File(
                        DimensionManager.getCurrentSaveRootDirectory(),
                        "AegisSystemMod/MissileLog"
                     )
                     if (e.exists()
                        || e.mkdirs()) {
                        this.logFile = File(
                           e,
                           StringBuilder().append("MissileItem").append(MissileId.toString-impl(this.getMissileID())).append('_').append(this.func_145782_y()).append(".csv").toString()
                        )
                        if (this.logFile == null) {
                           Intrinsics.throwNpe()
                        }

                        this.logFile.createNewFile()
                        val var10001: BufferedWriter = BufferedWriter
                        val var10003: FileWriter = FileWriter
                        if (this.logFile == null) {
                           Intrinsics.throwNpe()
                        }

                        var10003./* $VF: Unable to resugar constructor */<init>(this.logFile)
                        var10001./* $VF: Unable to resugar constructor */<init>(var10003)
                        this.logBW = var10001
                     }
                  }
               } catch (var6: IOException) {
                  var6.printStackTrace()
               }
            }

            if (!this.field_70170_p.field_72995_K && this.logBW != null) {
               if (this.logBW == null) {
                  Intrinsics.throwNpe()
               }

               this.logBW.write(str)
               if (this.logBW == null) {
                  Intrinsics.throwNpe()
               }

               this.logBW.newLine()
               val var8: Char = this.logCnt++
               if (this.logCnt >= '\n') {
                  if (this.logBW == null) {
                     Intrinsics.throwNpe()
                  }

                  this.logBW.flush()
                  this.logCnt = (char)0
               }
            }
         } catch (var7: IOException) {
            var7.printStackTrace()
         }
      }
   }

   public override fun explodeAndDeadDestroy() {
      EntityMissileBase.explode$default(this, null, 1, null)
      this.func_70106_y()
      if (this.getLaunchingItem$ASM__1_7_10_()
         != null) {
         val var10000: MissileLaunchingItem = this.getLaunchingItem$ASM__1_7_10_()
         if (var10000 == null) {
            Intrinsics.throwNpe()
         }

         var10000.setPhaseDestroy()
         val var1: TileUYK43_CD = this.getTileCD()
         if (var1 == null) {
            Intrinsics.throwNpe()
         }

         val var10001: MissileLaunchingItem = this.getLaunchingItem$ASM__1_7_10_()
         if (var10001 == null) {
            Intrinsics.throwNpe()
         }

         var1.upLLI(var10001)
      }
   }

   public fun explodeAndDeadDestroyWithoutUnregister() {
      EntityMissileBase.explode$default(this, null, 1, null)
      this.setDeadWithoutUnregister()
      if (this.getLaunchingItem$ASM__1_7_10_()
         != null) {
         val var10000: MissileLaunchingItem = this.getLaunchingItem$ASM__1_7_10_()
         if (var10000 == null) {
            Intrinsics.throwNpe()
         }

         var10000.setPhaseDestroy()
         val var1: TileUYK43_CD = this.getTileCD()
         if (var1 == null) {
            Intrinsics.throwNpe()
         }

         val var10001: MissileLaunchingItem = this.getLaunchingItem$ASM__1_7_10_()
         if (var10001 == null) {
            Intrinsics.throwNpe()
         }

         var1.upLLI(var10001)
      }
   }

   protected override fun explode(explosionEntity: Entity) {
   }

   override fun func_70106_y() {
      this.logClose()
      this.missileUnregisterFromCD()
      if (this.getLaunchingItem$ASM__1_7_10_()
         != null) {
         var var10000: MissileLaunchingItem = this.getLaunchingItem$ASM__1_7_10_()
         if (var10000 == null) {
            Intrinsics.throwNpe()
         }

         val phase: MissileLaunchItemPhase = var10000.getPhase()
         if (phase != MissileLaunchItemPhase.hit && phase != MissileLaunchItemPhase.destroyed) {
            var10000 = this.getLaunchingItem$ASM__1_7_10_()
            if (var10000 == null) {
               Intrinsics.throwNpe()
            }

            var10000.setPhaseDestroy()
            val var3: TileUYK43_CD = this.getTileCD()
            if (var3 == null) {
               Intrinsics.throwNpe()
            }

            val var10001: MissileLaunchingItem = this.getLaunchingItem$ASM__1_7_10_()
            if (var10001 == null) {
               Intrinsics.throwNpe()
            }

            var3.upLLI(var10001)
         }
      }

      super.func_70106_y()
   }

   private fun setDeadWithoutUnregister() {
      this.logClose()
      super.func_70106_y()
   }

   private fun logClose() {
      if (!this.field_70170_p.field_72995_K) {
         if (this.logBW != null) {
            try {
               if (this.logBW == null) {
                  Intrinsics.throwNpe()
               }

               this.logBW.flush()
               if (this.logBW == null) {
                  Intrinsics.throwNpe()
               }

               this.logBW.close()
            } catch (var5: IOException) {
               var5.printStackTrace()
            }
         }

         if (this.logBW2X != null) {
            try {
               if (this.logBW2X == null) {
                  Intrinsics.throwNpe()
               }

               this.logBW2X.flush()
               if (this.logBW2X == null) {
                  Intrinsics.throwNpe()
               }

               this.logBW2X.close()
            } catch (var4: IOException) {
               var4.printStackTrace()
            }
         }

         if (this.logBW2Y != null) {
            try {
               if (this.logBW2Y == null) {
                  Intrinsics.throwNpe()
               }

               this.logBW2Y.flush()
               if (this.logBW2Y == null) {
                  Intrinsics.throwNpe()
               }

               this.logBW2Y.close()
            } catch (var3: IOException) {
               var3.printStackTrace()
            }
         }

         if (this.logBW2Z != null) {
            try {
               if (this.logBW2Z == null) {
                  Intrinsics.throwNpe()
               }

               this.logBW2Z.flush()
               if (this.logBW2Z == null) {
                  Intrinsics.throwNpe()
               }

               this.logBW2Z.close()
            } catch (var2: IOException) {
               var2.printStackTrace()
            }
         }
      }
   }

   public fun missileUnregisterFromCD() {
      if (this.getTileLauncher()
            != null
         && !this.field_70170_p.field_72995_K) {
         val var10000: TileUYK43_CD = this.getTileCD()
         if (var10000 == null) {
            Intrinsics.throwNpe()
         }

         var10000.unregisterMissileSer(this)
      }
   }

   public fun motion(
      Sp: Double,
      Sc: Double,
      m: Double,
      Th: Double,
      CD0: Double,
      tAngPitch: Double,
      tAngYaw: Double,
      aAO: Double,
      maxAP: Double,
      mAO: Double,
      fY: Boolean,
      f: Boolean,
      limitsAccPitch: Double,
      maxG: Double = 20.0,
      wing: Boolean = false,
      mqo: Boolean = false
   ) {
      val h: Double = this.field_70163_u
      var ro: Double = 0.0
      ro = Companion.getDensity(this.field_70163_u)
      val vecXYZ: Double = this.getSpeed()
      val Mn: Double = UnitUtil.INSTANCE.meterPerTick2Mach(h, vecXYZ)
      val OP: Double = tAngPitch - this.mAngPitch
      val d0: Double = tAngYaw - this.mAngYaw
      val d1: Double = tAngYaw - this.mAngYaw + 360
      val d2: Double = tAngYaw - this.mAngYaw - 360.0
      val ad1: Double = Math.abs(d1)
      val var132: Double = Math.abs(d0)
      val var133: Double = Math.abs(d2)
      var var134: Double = if (var132 < ad1) (if (var132 < var133) d0 else d2) else (if (ad1 < var133) d1 else d2)
      val O: Double = Math.sqrt(OP * OP
            + (if (var132 < ad1) (if (var132 < var133) d0 else d2) else (if (ad1 < var133) d1 else d2))
               * (if (var132 < ad1) (if (var132 < var133) d0 else d2) else (if (ad1 < var133) d1 else d2)))
      val mP: Double = Math.signum(OP)
      val var135: Double = Math.signum(var134)
      if (0.01 > var134 && var134 > -0.01) {
         var134 = 0.0
      }

      val B: Double = Math.sqrt(Math.abs(Mn * Mn - (double)1))
      val B2: Double = B * B
      val B3: Double = B * (B * B)
      val K: Double = 0.5 * m * vecXYZ * vecXYZ
      val CLA: Double = 4.39 * B2 + 22 * B + 34.3
      val CDA: Double = -0.627 * B2 + 2.56 * B - 0.585
      val SprV2: Double = Sp * ro * vecXYZ * vecXYZ
      val ScrV2: Double = Sc * ro * vecXYZ * vecXYZ
      val tanO: Double = Math.tan(O)
      val CL2: Double = -9.07 * B2 + 38.8 * B - 25.5
      val CL1: Double = 3.18 * B2 - 14.7 * B + 22.7
      val CL0: Double = 0.0187 * B2 - 0.11 * B + 0.168
      val CD2: Double = -1 * B2 + 3.48 * B + 6.78
      val CD1: Double = 0.462 * B2 - 2.15 * B + 4.48
      val CDi0: Double = -0.0114 * B2 + 0.0513 * B - 0.0118 - 0.0495
      val CLCD2: Double = CL2 + CD2 * tanO
      val CLCD1: Double = CL1 + CD1 * tanO
      val L0: Double = 0.5 * CL0 * SprV2
      val D0: Double = 0.5 * CD0 * ScrV2
      val Di0: Double = 0.5 * CDi0 * SprV2
      var AO: Double = 0.0
      if (O > 0.218) {
         AO = mAO
      } else if (O < 1.0E-4) {
         AO = 0.0
      } else {
         AO = tanO * (K - D0 + Th) / (Th + (CLA + CDA * tanO) * SprV2 / 2)
         if (tanO * (K - D0 + Th) / (Th + (CLA + CDA * tanO) * SprV2 / 2) > 0.014) {
            if (Th == 0.0) {
               val var139: Double = -0.5 * CLCD1 / CLCD2
                  + Math.sqrt(CLCD1 * CLCD1 / CLCD2 * CLCD2 - (CL0 - (double)2 * tanO * (K - D0 - Di0) / SprV2) / CLCD2)
                  AO = if (var139 > 0) var139 else 0.0
            } else {
               val OPO: Double = tanO + SprV2 * (CL2 + CD2 * tanO) / Th
               val AP: Double = 2 + SprV2 * (CL1 + CD1 * tanO) / Th
               val OYO: Double = (L0 - (Th + K - D0) * tanO) / Th
               val AY: Double = 3 * OPO * ((L0 - (Th + K - D0) * tanO) / Th) * (2 * OPO * OPO + 3 * AP)
                  + 3 * ((L0 - (Th + K - D0) * tanO) / Th * ((L0 - (Th + K - D0) * tanO) / Th) - OPO * OPO * AP * AP) / 4
                  - AP * AP * AP
                  val var10000: Double
               if (3 * OPO * ((L0 - (Th + K - D0) * tanO) / Th) * (2 * OPO * OPO + 3 * AP)
                     + 3 * ((L0 - (Th + K - D0) * tanO) / Th * ((L0 - (Th + K - D0) * tanO) / Th) - OPO * OPO * AP * AP) / 4
                     - AP * AP * AP
                  < 0) {
                  var10000 = if (0.002 < O && mqo) O / 16 else 0.0
               } else {
                  val OPY: Double = OPO * OPO * OPO + 3 * OPO * AP / 2 + 3 * OYO
                  val L: Double = Math.sqrt(AY)
                  var10000 = OPO
                     - Math.cbrt(-OPY + L)
                     + Math.cbrt(OPY + L)
                  }

               AO = var10000
            }
         }

         if (AO < 0) {
            if (wing) {
               AO = Math.abs(OP)
            } else {
               AO = 0.0
            }
         } else if (AO > mAO) {
            AO = mAO
         }

         var var140: Double = 0.5 * (CL2 * AO * AO + CL1 * AO + CL0) * SprV2 / m
         if (AO < 0.014) {
            var140 = 0.5 * (CLA * AO) * SprV2 / m
         }

         val var143: Double = 0.024515 * maxG
         if (0.024515 * maxG < var140) {
            if (AO < 0.014) {
               AO = 2 * var143 * m / (CLA * SprV2)
            } else {
               AO = (
                     -0.5 * CL1
                        + Math.sqrt(CL1 * CL1 / (double)4 - CL2 * CL0 + (double)2 * var143 * m * CL2 / SprV2)
                  )
                  / CL2
                  if (AO < 0.014) {
                  AO = 2 * var143 * m / (CLA * SprV2)
               }
            }
         }
      }

      var var144: Double = (if (OP == 0.0) 0.0 else OP / O) * AO
      if ((if (OP == 0.0) 0.0 else OP / O) * AO > maxAP) {
         var144 = maxAP
      }

      val var150: Double = (if (var134 == 0.0) 0.0 else var134 / O) * AO
      this.thAngPitch = this.mAngPitch + var144
      if (limitsAccPitch > 0) {
         val var151: Double = this.thAngPitch
            - Math.toRadians((double)this.field_70125_A)
            if (var151 > limitsAccPitch) {
            this.thAngPitch = Math.toRadians((double)this.field_70125_A)
               + limitsAccPitch
            } else if (var151 < -limitsAccPitch) {
            this.thAngPitch = Math.toRadians((double)this.field_70125_A)
               - limitsAccPitch
            }
      }

      this.thAngYaw = this.mAngYaw + var150
      var144 = this.thAngPitch - this.mAngPitch
      AO = Math.sqrt((this.thAngPitch - this.mAngPitch) * (this.thAngPitch - this.mAngPitch) + var150 * var150)
      if (0.01 > var134 && var134 > -0.01) {
         var134 = 0.0
      }

      val var152: Double = Math.atan2(if (OP >= (double)0) OP else -OP, var134)
      var var153: Double = 0.0
      var153 = if (AO > 0.014)
         (if (f) 0.5 * (CL2 * AO * AO + CL1 * AO + CL0) * SprV2 else 0.5 * (CL2 * AO * AO + CL1 * AO) * SprV2)
         else
         (if (AO < 1.0E-4) 0.0 else 0.5 * CLA * AO * SprV2)
         val Di: Double = 0.0
      val D: Double = D0 + (if (AO > 0.014) 0.5 * (CD2 * AO * AO + CD1 * AO + CDi0) * SprV2 else 0.5 * CDA * AO * SprV2)
      this.field_70159_w = 0.0
      this.field_70181_x = 0.0
      this.field_70179_y = 0.0
      this.addVectorWithAng(vecXYZ - D / m, this.mAngPitch, this.mAngYaw)
      this.addVectorWithAng(Th / m, this.thAngPitch, this.thAngYaw)
      val KCD: Double = var153 / m
      if (var153 / m != 0.0) {
         if (var144 >= 0) {
            this.addVectorWithAng(KCD, this.mAngPitch + CMath.PI_2, this.mAngYaw, var152)
         } else {
            this.addVectorWithAng(KCD, this.mAngPitch - CMath.PI_2, this.mAngYaw, var152)
         }
      }

      if (!wing) {
         this.field_70181_x -= 0.024515
      }

      if (fY) {
         this.mAngYaw = Math.atan2(this.field_70179_y, this.field_70159_w)
      }

      val motionXZ2: Double = this.field_70159_w * this.field_70159_w + this.field_70179_y * this.field_70179_y
      this.mAngPitch = Math.atan2(this.field_70181_x, Math.sqrt(this.field_70159_w * this.field_70159_w + this.field_70179_y * this.field_70179_y))
      this.field_70125_A = (float)Math.toDegrees(this.thAngPitch)
      this.field_70177_z = (float)Math.toDegrees(this.thAngYaw)
      this.setSpeed(Math.sqrt(motionXZ2 + this.field_70181_x * this.field_70181_x))
      this.acceleration = this.getSpeed() - vecXYZ
      this.oldAO = AO
      this.oldAP = var144
      this.oldD = D
   }

   private fun addVectorWithAng(vec: Double, pitch: Double, yaw: Double) {
      val f: Double = vec * Math.cos(pitch)
      this.field_70181_x = this.field_70181_x + vec * Math.sin(pitch)
      this.field_70159_w = this.field_70159_w + f * Math.cos(yaw)
      this.field_70179_y = this.field_70179_y + f * Math.sin(yaw)
   }

   private fun addVectorWithAng(vec: Double, pitch: Double, yaw: Double, roll: Double) {
      val var17: Double = pitch
         * Math.abs(Math.sin(roll))
         val f: Double = vec * Math.cos(var17)
      this.field_70181_x = this.field_70181_x + vec * Math.sin(var17)
      val var18: Double = yaw + CMath.PI_2 * Math.cos(roll)
      this.field_70159_w = this.field_70159_w + f * Math.cos(var18)
      this.field_70179_y = this.field_70179_y + f * Math.sin(var18)
   }

   public abstract fun getLaunchingSound(): String {
   }

   open fun EntityMissile(world: World) {
      Intrinsics.checkParameterIsNotNull(world, "world")
      super(world)
      this.targettype = TargetType.XYZ
      this.mode = EntityMissile.FlightMode.BUST
      this.mAngPitch = CMath.PI_2
      this.thAngPitch = CMath.PI_2
      this.targetAngPitch = CMath.PI_2
      this.phase = EntityMissile.FlightPhase.LIFT
   }

   fun EntityMissile(
      tileSC: TileUYK43_CD,
      tileLauncherBase: TileLauncherBase,
      Cell: Int,
      LI: MissileLaunchingItem,
      x: Double,
      y: Double,
      z: Double,
      termX: Double,
      termY: Double,
      termZ: Double,
      missileID: Int,
      TT: TargetType,
      missileType: LaunchableMissileType
   ) {
      super(tileSC, tileLauncherBase, Cell, x, y, z, missileID, null)
      this.setLaunchingItem$ASM__1_7_10_(LI)
      this.termX = termX
      this.termY = termY
      this.termZ = termZ
      this.phase = EntityMissile.FlightPhase.LIFT
      this.targettype = TT
      this.setMissileType(missileType)
      var var10000: Double = this.termX
      var var10001: TileLauncherBase = this.getTileLauncher()
      if (var10001 == null) {
         Intrinsics.throwNpe()
      }

      var d0: Double = var10000 - var10001.field_145851_c
      var10000 = this.termZ
      var10001 = this.getTileLauncher()
      if (var10001 == null) {
         Intrinsics.throwNpe()
      }

      d0 = Math.sqrt(d0 * d0 + (var10000 - (double)var10001.field_145849_e) * (var10000 - (double)var10001.field_145849_e))
      var10000 = this.termY
      var10001 = this.getTileLauncher()
      if (var10001 == null) {
         Intrinsics.throwNpe()
      }

      this.fHigh = (var10000 - var10001.field_145848_d) * 1.5 > d0 || var10000 - var10001.field_145848_d + 2000 > d0

      try {
         if (ASMDebug.INSTANCE.missileFlightLogEnabled) {
            val saveDir: File = File(DimensionManager.getCurrentSaveRootDirectory(), "AegisSystemMod/MissileLog/")
            saveDir.mkdirs()
            this.logFile = File(saveDir, "MissileItem${MissileId.toString_impl/* $VF was: toString-impl */(this.getMissileID())}_${this.func_145782_y()}.csv")
            if (this.logFile == null) {
               Intrinsics.throwNpe()
            }

            this.logFile.createNewFile()
            val var35: BufferedWriter = BufferedWriter
            val var10003: FileWriter = FileWriter
            if (this.logFile == null) {
               Intrinsics.throwNpe()
            }

            var10003./* $VF: Unable to resugar constructor */<init>(this.logFile)
            var35./* $VF: Unable to resugar constructor */<init>(var10003)
            this.logBW = var35
         }
      } catch (var28: IOException) {
         var28.printStackTrace()
      }
   }

   public companion object {
      protected fun logTarget(entity: Entity?) {
         if (entity != null) {
            Logger.info(StringBuilder().append(" ####TargetPos = [").append(entity.field_70165_t).append(", ").append(entity.field_70163_u).append(", ").append(entity.field_70161_v).append(']').toString())
         }
      }

      protected fun getDensity(h: Double): Double {
         return if (h < 11019)
            1.225 * Math.exp(-1.102E-4 * h)
            else
            (
               if (h < 20063)
                  2.051 * Math.exp(-1.569E-4 * h)
                  else
                  (
                     if (h < 32162)
                        2.041 * Math.exp(-1.567E-4 * h)
                        else
                        (
                           if (h < 47350)
                              1.475 * Math.exp(-1.466E-4 * h)
                              else
                              (
                                 if (h < 51412)
                                    0.513 * Math.exp(-1.243E-4 * h)
                                    else
                                    (
                                       if (h < 71802)
                                          0.601 * Math.exp(-1.274E-4 * h)
                                          else
                                          (
                                             if (h < 84852)
                                                4.88 * Math.exp(-1.565E-4 * h)
                                                else
                                                0.0
                                          )
                                    )
                              )
                        )
                  )
            )
         }
   }

   public enum class FlightMode(modeID: Int) {
      BUST,
      SUSTAIN,
      INERTIA;

      public final val modeID: Int
      @JvmStatic
      public EntityMissile.FlightMode.Companion Companion = EntityMissile.FlightMode.Companion(null);

      init {
         this.modeID = modeID
      }

      public companion object {
         public fun getType(value: Int): com.gitlab.minecraft_defense_force.asm.missile.entity.EntityMissile.FlightMode {
            var var10000: EntityMissile.FlightMode
            when (value) {
               0 -> var10000 = EntityMissile.FlightMode.BUST
               1 -> var10000 = EntityMissile.FlightMode.SUSTAIN
               2 -> var10000 = EntityMissile.FlightMode.INERTIA
               else -> var10000 = EntityMissile.FlightMode.BUST
            }

            return var10000
         }
      }
   }

   protected enum class FlightPhase(value: Int) {
      LIFT,
      TURN,
      UP,
      FALL,
      STARE;

      public final val ordinaly: Byte
      @JvmStatic
      public EntityMissile.FlightPhase.Companion Companion = EntityMissile.FlightPhase.Companion(null);

      init {
         this.ordinaly = (byte)value
      }

      public companion object {
         public fun getType(value: Int): com.gitlab.minecraft_defense_force.asm.missile.entity.EntityMissile.FlightPhase {
            var var10000: EntityMissile.FlightPhase
            when (value) {
               0 -> var10000 = EntityMissile.FlightPhase.LIFT
               1 -> var10000 = EntityMissile.FlightPhase.TURN
               2 -> var10000 = EntityMissile.FlightPhase.UP
               3 -> var10000 = EntityMissile.FlightPhase.FALL
               4 -> var10000 = EntityMissile.FlightPhase.STARE
               else -> var10000 = EntityMissile.FlightPhase.STARE
            }

            return var10000
         }
      }
   }
}
