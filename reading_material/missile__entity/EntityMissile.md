# 精读材料: EntityMissile
> 源文件: asm/missile/entity/EntityMissile.kt  总行数: 1293

## 类声明
```
public abstract class EntityMissile : EntityMissileBase {
public final var targettype: TargetType? = TargetType.XYZ
internal set

protected final var phase: com.gitlab.minecraft_defense_force.asm.missile.entity.EntityMissile.FlightPhase?
internal set

public final var mode: com.gitlab.minecraft_defense_force.asm.missile.entity.EntityMissile.FlightMode = EntityMissile.FlightMode.BUST
```

## 算法密集方法（13个，建议逐行精读）

### `protected override fun firstUpdate() {`  (行 173-183, 11行)
```kotlin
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
```

### `protected override fun postUpdate(start: Double, targetHeight1: Double, targetPosXZ: Double): Boolean {`  (行 317-577, 261行)
```kotlin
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
```

### `override fun func_70014_b(p_70014_1_: NBTTagCompound) {`  (行 590-637, 48行)
```kotlin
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
```

### `protected fun log(str: String) {`  (行 639-711, 73行)
```kotlin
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
```

### `public override fun explodeAndDeadDestroy() {`  (行 713-736, 24行)
```kotlin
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
```

### `public fun explodeAndDeadDestroyWithoutUnregister() {`  (行 738-761, 24行)
```kotlin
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
```

### `override fun func_70106_y() {`  (行 766-799, 34行)
```kotlin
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
```

### `private fun logClose() {`  (行 806-876, 71行)
```kotlin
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
```

### `private fun addVectorWithAng(vec: Double, pitch: Double, yaw: Double) {`  (行 1087-1092, 6行)
```kotlin
   private fun addVectorWithAng(vec: Double, pitch: Double, yaw: Double) {
      val f: Double = vec * Math.cos(pitch)
      this.field_70181_x = this.field_70181_x + vec * Math.sin(pitch)
      this.field_70159_w = this.field_70159_w + f * Math.cos(yaw)
      this.field_70179_y = this.field_70179_y + f * Math.sin(yaw)
   }
```

### `private fun addVectorWithAng(vec: Double, pitch: Double, yaw: Double, roll: Double) {`  (行 1094-1102, 9行)
```kotlin
   private fun addVectorWithAng(vec: Double, pitch: Double, yaw: Double, roll: Double) {
      val var17: Double = pitch
         * Math.abs(Math.sin(roll))
         val f: Double = vec * Math.cos(var17)
      this.field_70181_x = this.field_70181_x + vec * Math.sin(var17)
      val var18: Double = yaw + CMath.PI_2 * Math.cos(roll)
      this.field_70159_w = this.field_70159_w + f * Math.cos(var18)
      this.field_70179_y = this.field_70179_y + f * Math.sin(var18)
   }
```

### `protected fun getDensity(h: Double): Double {`  (行 1195-1230, 36行)
```kotlin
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
```

### `public enum class FlightMode(modeID: Int) {`  (行 1233-1259, 27行)
```kotlin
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
```

### `protected enum class FlightPhase(value: Int) {`  (行 1261-1291, 31行)
```kotlin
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
```

## 简单方法（11个，getter/setter/短方法，折叠）
- `protected final set(<set-?>) {` (行56)
- `public EntityMissile.Companion Companion = EntityMissile.Companion(null);` (行146)
- `public override fun setTileSVIC(tileSC: TileUYK43_CD, tileL: TileLauncherBase, missileId: MissileId, cell: Int) {` (行153)
- `public fun setTargetPos(x: Double, y: Double, z: Double) {` (行167)
- `override fun func_70037_a(p_70037_1_: NBTTagCompound) {` (行579)
- `protected override fun explode(explosionEntity: Entity) {` (行763)
- `private fun setDeadWithoutUnregister() {` (行801)
- `public fun missileUnregisterFromCD() {` (行878)
- `public abstract fun getLaunchingSound(): String {` (行1104)
- `open fun EntityMissile(world: World) {` (行1107)
- `protected fun logTarget(entity: Entity?) {` (行1189)
