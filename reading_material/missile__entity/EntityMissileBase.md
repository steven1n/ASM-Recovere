# 精读材料: EntityMissileBase
> 源文件: asm/missile/entity/EntityMissileBase.kt  总行数: 858

## 类声明
```
public abstract class EntityMissileBase : Entity, IChunkLoadHandler {
internal final val loadedChunks: MutableList<ChunkCoordIntPair> = ArrayList() as java.util.List

public final var tileLauncher: TileLauncherBase?
```

## 算法密集方法（11个，建议逐行精读）

### `open fun func_70016_h(motionX: Double, motionY: Double, motionZ: Double) {`  (行 149-167, 19行)
```kotlin
   open fun func_70016_h(motionX: Double, motionY: Double, motionZ: Double) {
      this.field_70159_w = motionX
      this.field_70181_x = motionY
      this.field_70179_y = motionZ
      if (this.field_70127_C == 0.0F && this.field_70126_B == 0.0F) {
         val f: Float = MathHelper.func_76133_a(motionX * motionX + motionZ * motionZ)
         this.field_70177_z = (float)(Math.atan2(motionZ, motionX) * 180.0 / Math.PI)
         this.field_70126_B = this.field_70177_z
         this.field_70125_A = (float)(
            Math.atan2(motionY, (double)f) * 180.0 / Math.PI
         )
         this.field_70127_C = this.field_70125_A
         if (this.field_70177_z == 0.0F && this.field_70125_A == 0.0F) {
            this.field_70125_A = 90.0F
         }

         this.func_70012_b(this.field_70165_t, this.field_70163_u, this.field_70161_v, this.field_70177_z, this.field_70125_A)
      }
   }
```

### `protected fun preUpdate(): Boolean {`  (行 201-330, 130行)
```kotlin
   protected fun preUpdate(): Boolean {
      System.arraycopy(this.spdBUff, 0, this.spdBUff, 1, 39)
      this.spdBUff[0] = Math.sqrt(this.field_70159_w * this.field_70159_w + this.field_70181_x * this.field_70181_x + this.field_70179_y * this.field_70179_y)
      this.speed = this.spdBUff[0]
      if (this.isTileNullCheck && (this.tileCD == null || this.tileLauncher == null)) {
         if (this.posTileW == null || this.posTileV == null) {
            if (this.entityAge == 15) {
               PacketHandlerASM.sendPacketServer(MissileRequestSyncMessage(this.func_145782_y()))
            } else if (this.entityAge >= 100) {
               Logger.warn(StringBuilder().append("Missile initialize too late. So setDead at: [x:").append(this.field_70165_t).append(" y:").append(this.field_70163_u).append(" z:").append(this.field_70161_v).append("]  Missile ID:").append(MissileId.toString-impl(this.missileID)).toString())
               this.func_70106_y()
            }

            return true
         }

         if (this.posTileW != null) {
            if (this.posTileW == null) {
               Intrinsics.throwNpe()
            }

            if (this.posTileW == null) {
               Intrinsics.throwNpe()
            }

            if (this.posTileW == null) {
               Intrinsics.throwNpe()
            }

            val tileEntity: TileEntity = this.field_70170_p.func_147438_o(this.posTileW.x, this.posTileW.y, this.posTileW.z)
            if (tileEntity is TileUYK43_CD) {
               this.tileCD = tileEntity as TileUYK43_CD
               if (this is EntityMissile) {
                  if (this.tileCD == null) {
                     Intrinsics.throwNpe()
                  }

                  this.tileCD.getLIMissile(this as EntityMissile)
               }
            }
         }

         if (this.posTileV != null) {
            if (this.posTileV == null) {
               Intrinsics.throwNpe()
            }

            if (this.posTileV == null) {
               Intrinsics.throwNpe()
            }

            if (this.posTileV == null) {
               Intrinsics.throwNpe()
            }

            val var2: TileEntity = this.field_70170_p.func_147438_o(this.posTileV.x, this.posTileV.y, this.posTileV.z)
            if (var2 is TileLauncherBase) {
               this.tileLauncher = var2 as TileLauncherBase
            }
         }
      }

      if (!this.isTileNullCheck || this.tileCD != null && this.tileLauncher != null) {
         if (!this.field_70170_p.field_72995_K && this.isTileNullCheck) {
            val var10000: TileUYK43_CD = this.tileCD
            val var3: MissileUpdateItem
            if (this.tileCD != null) {
               val var10001: UUID = this.func_110124_au()
               var3 = var10000.getMUIOrNull(var10001)
            } else {
               var3 = null
            }

            if (var3 == null) {
               Logger.info(StringBuilder().append("Missile don't have MUI. So setDead at: [x:").append(this.field_70165_t).append(" y:").append(this.field_70163_u).append(" z:").append(this.field_70161_v).append("]  Missile ID:").append(MissileId.toString-impl(this.missileID)).toString())
               this.func_70106_y()
               if (this.launchingItem != null) {
                  if (this.launchingItem == null) {
                     Intrinsics.throwNpe()
                  }

                  this.launchingItem.setPhaseDestroy()
                  if (this.tileCD != null) {
                     if (this.tileCD == null) {
                        Intrinsics.throwNpe()
                     }

                     if (this.launchingItem == null) {
                        Intrinsics.throwNpe()
                     }

                     this.tileCD.upLLI(this.launchingItem)
                  }
               }

               return true
            }
         }

         if (this.isFirstUpdate && this.tileLauncher != null) {
            this.firstUpdate()
            this.isFirstUpdate = false
         }

         return false
      } else {
         Logger.info(StringBuilder().append("Missile don't have tileV or tileW. So setDead at: [x:").append(this.field_70165_t).append(" y:").append(this.field_70163_u).append(" z:").append(this.field_70161_v).append("]  Missile ID:").append(MissileId.toString-impl(this.missileID)).toString())
         this.func_70106_y()
         if (this.launchingItem != null) {
            if (this.launchingItem == null) {
               Intrinsics.throwNpe()
            }

            this.launchingItem.setPhaseDestroy()
            if (this.tileCD != null) {
               if (this.tileCD == null) {
                  Intrinsics.throwNpe()
               }

               if (this.launchingItem == null) {
                  Intrinsics.throwNpe()
               }

               this.tileCD.upLLI(this.launchingItem)
            }
         }

         return true
      }
   }
```

### `public fun checkTouchTargetPos(targetPosX: Double, targetPosY: Double, targetPosZ: Double, targetPosXZ: Double): Boolean {`  (行 347-512, 166行)
```kotlin
   public fun checkTouchTargetPos(targetPosX: Double, targetPosY: Double, targetPosZ: Double, targetPosXZ: Double): Boolean {
      var vecN: Vec3 = Vec3.func_72443_a(this.field_70165_t, this.field_70163_u, this.field_70161_v)
      var vecM: Vec3 = Vec3.func_72443_a(this.field_70165_t + this.field_70159_w, this.field_70163_u + this.field_70181_x, this.field_70161_v + this.field_70179_y)
      val targetEntity: Entity = null as Entity
      if (this.checkTouchTargetPos(vecN, vecM, targetEntity, targetPosX, targetPosY, targetPosZ, targetPosXZ)) {
         return true
      } else {
         var movingobjectposition: MovingObjectPosition = null as MovingObjectPosition
         if (this.field_70163_u < 260) {
            movingobjectposition = this.field_70170_p.func_72933_a(vecN, vecM)
            vecN = Vec3.func_72443_a(this.field_70165_t, this.field_70163_u, this.field_70161_v)
            vecM = if (movingobjectposition != null)
               movingobjectposition.field_72307_f
               else
               Vec3.func_72443_a(this.field_70165_t + this.field_70159_w, this.field_70163_u + this.field_70181_x, this.field_70161_v + this.field_70179_y)
            }

         val list: java.util.List = this.field_70170_p.func_72839_b(this, this.field_70121_D.func_72321_a(this.field_70159_w, this.field_70181_x, this.field_70179_y).func_72314_b(1.0, 1.0, 1.0))
         var d0: Double = 0.0
         val f1: Float = 0.0F
         var d1: Double = 0.0
         var entity: Entity = null as Entity
         if (list == null) {
            throw TypeCastException("null cannot be cast to non-null type kotlin.collections.List<net.minecraft.entity.Entity>")
         } else {
            val `$i$f$missileChatLog`: java.util.Iterator = list.iterator()

            while (`$i$f$missileChatLog`.hasNext()) {
               val vec: Entity = `$i$f$missileChatLog`.next() as Entity
               if (vec.func_70067_L()) {
                  val var23: MovingObjectPosition = vec.field_70121_D.func_72314_b((double)0.2F, (double)0.2F, (double)0.2F).func_72327_a(vecN, vecM)
                  if (var23 != null) {
                     d1 = vecN.func_72438_d(var23.field_72307_f)
                     if (d1 < d0 || d0 == 0.0) {
                        entity = vec
                        d0 = d1
                     }
                  }
               }
            }

            if (entity != null) {
               movingobjectposition = MovingObjectPosition(entity)
            }

            if (movingobjectposition != null && movingobjectposition.field_72308_g is EntityPlayer) {
               if (movingobjectposition.field_72308_g == null) {
                  throw TypeCastException("null cannot be cast to non-null type net.minecraft.entity.player.EntityPlayer")
               }

               if ((movingobjectposition.field_72308_g as EntityPlayer).field_71075_bZ.field_75102_a) {
                  movingobjectposition = null as MovingObjectPosition
               }
            }

            var var28: Entity
            run label189@{
               if (movingobjectposition != null) {
                  if (movingobjectposition.field_72308_g == null) {
                     this.func_70107_b(movingobjectposition.field_72307_f.field_72450_a, movingobjectposition.field_72307_f.field_72448_b, movingobjectposition.field_72307_f.field_72449_c)
                     EntityMissileBase.explode$default(this, null, 1, null)
                     if (ASMDebug.INSTANCE.getMissileChatLogEnabled()) {
                        Tool.INSTANCE.sendChatMessage(StringBuilder().append("Exploded because of Block Collision MissileItem: ").append(MissileId.toString-impl(this.missileID)).append(' ').append("at: [x:").append(MathHelper.func_76143_f(this.field_70165_t)).append(" y:").append(MathHelper.func_76143_f(this.field_70163_u)).append(" z:").append(MathHelper.func_76143_f(this.field_70161_v)).append("]  ").append("SPD:").append(this.speed).toString())
                     }

                     Logger.info(StringBuilder().append("Exploded because of Block Collision MissileItem: ").append(MissileId.toString-impl(this.missileID)).append(' ').append("at: [x:").append(MathHelper.func_76143_f(this.field_70165_t)).append(" y:").append(MathHelper.func_76143_f(this.field_70163_u)).append(" z:").append(MathHelper.func_76143_f(this.field_70161_v)).append("]  ").append("SPD:").append(this.speed).toString())
                     this.func_70106_y()
                     if (this.launchingItem != null) {
                        if (this.launchingItem == null) {
                           Intrinsics.throwNpe()
                        }

                        this.launchingItem.setPhaseDestroy()
                        if (this.tileCD == null) {
                           Intrinsics.throwNpe()
                        }

                        if (this.launchingItem == null) {
                           Intrinsics.throwNpe()
                        }

                        this.tileCD.upLLI(this.launchingItem)
                     }

                     Companion.logTarget(targetEntity)
                     return true
                  }

                  var28 = movingobjectposition.field_72308_g
                  if (movingobjectposition.field_72308_g !is EntityEnderman) {
                     if (movingobjectposition.field_72308_g !is EntityMissileBase) {
                        return@label189
                     }

                     if (this.tileCD == null) {
                        Intrinsics.throwNpe()
                     }

                     if (!this.tileCD.isFriendMissile(movingobjectposition.field_72308_g as EntityMissileBase)) {
                        return@label189
                     }
                  }
               }

               if (this.field_70132_H) {
                  EntityMissileBase.explode$default(this, null, 1, null)
                  if (ASMDebug.INSTANCE.getMissileChatLogEnabled()) {
                     Tool.INSTANCE.sendChatMessage(StringBuilder().append("Exploded because of Block Collision MissileItem: ").append(MissileId.toString-impl(this.missileID)).append(' ').append("at: [x:").append(MathHelper.func_76143_f(this.field_70165_t)).append(" y:").append(MathHelper.func_76143_f(this.field_70163_u)).append(" z:").append(MathHelper.func_76143_f(this.field_70161_v)).append("]  ").append("SPD:").append(this.speed).toString())
                  }

                  this.func_70106_y()
                  if (this.launchingItem != null) {
                     if (this.launchingItem == null) {
                        Intrinsics.throwNpe()
                     }

                     this.launchingItem.setPhaseDestroy()
                     if (this.tileCD == null) {
                        Intrinsics.throwNpe()
                     }

                     if (this.launchingItem == null) {
                        Intrinsics.throwNpe()
                     }

                     this.tileCD.upLLI(this.launchingItem)
                  }

                  Companion.logTarget(targetEntity)
                  return true
               }

               return false
            }

            this.func_70107_b(movingobjectposition.field_72307_f.field_72450_a, movingobjectposition.field_72307_f.field_72448_b, movingobjectposition.field_72307_f.field_72449_c)
            EntityMissileBase.explode$default(this, null, 1, null)
            if (ASMDebug.INSTANCE.getMissileChatLogEnabled()) {
               Tool.INSTANCE.sendChatMessage(StringBuilder().append("Exploded because of Entity Collision MissileItem: ").append(MissileId.toString-impl(this.missileID)).append(' ').append("at: [x:").append(MathHelper.func_76143_f(this.field_70165_t)).append(" y:").append(MathHelper.func_76143_f(this.field_70163_u)).append(" z:").append(MathHelper.func_76143_f(this.field_70161_v)).append("]  ").append("SPD:").append(this.speed).toString())
            }

            this.func_70106_y()
            var28.func_70097_a(EntityDamageSource("hitMissile", this) as DamageSource, 100.0F)
            var28.func_70106_y()
            if (this.launchingItem != null) {
               if (this.launchingItem == null) {
                  Intrinsics.throwNpe()
               }

               this.launchingItem.setPhaseDestroy()
               if (this.tileCD == null) {
                  Intrinsics.throwNpe()
               }

               if (this.launchingItem == null) {
                  Intrinsics.throwNpe()
               }

               this.tileCD.upLLI(this.launchingItem)
            }

            Companion.logTarget(targetEntity)
            return true
         }
      }
   }
```

### `protected open fun postUpdate(start: Double, targetHeight1: Double, targetPosXZ: Double): Boolean {`  (行 514-544, 31行)
```kotlin
   protected open fun postUpdate(start: Double, targetHeight1: Double, targetPosXZ: Double): Boolean {
      this.func_70091_d(this.field_70159_w, this.field_70181_x, this.field_70179_y)
      val nX: Int = MathHelper.func_76128_c(this.field_70165_t)
      val nZ: Int = MathHelper.func_76128_c(this.field_70161_v)
      val newX: Int = nX shr 4
      val newZ: Int = nZ shr 4
      if (this.loadChunkX != newX || this.loadChunkZ != nZ shr 4) {
         if (!this.field_70170_p.func_72873_a(nX, 0, nZ, 0)) {
            val var10000: World = this.field_70170_p
            var10000.func_72863_F().func_73158_c(newX, newZ)
         }

         if (this.chunkTicket != null) {
            val var12: java.util.Iterator = this.loadedChunks.iterator()

            while (var12.hasNext()) {
               ForgeChunkManager.unforceChunk(this.chunkTicket, var12.next() as ChunkCoordIntPair)
            }

            this.loadedChunks.clear()
            val var14: ChunkCoordIntPair = ChunkCoordIntPair(newX, newZ)
            this.loadedChunks.add(var14)
            ForgeChunkManager.forceChunk(this.chunkTicket, var14)
         }

         this.loadChunkX = newX
         this.loadChunkZ = newZ
      }

      return false
   }
```

### `open fun func_70037_a(p_70037_1_: NBTTagCompound) {`  (行 555-575, 21行)
```kotlin
   open fun func_70037_a(p_70037_1_: NBTTagCompound) {
      this.missileID = MissileId.constructor-impl(p_70037_1_.func_74762_e("missileID"))
      this.cell = p_70037_1_.func_74762_e("Cell")
      this.entityAge = p_70037_1_.func_74762_e("fireworkAge")
      this.posTileW = Vec3I(
         p_70037_1_.func_74762_e("WX"),
         p_70037_1_.func_74762_e("WY"),
         p_70037_1_.func_74762_e("WZ")
      )
      this.posTileV = Vec3I(
         p_70037_1_.func_74762_e("VX"),
         p_70037_1_.func_74762_e("VY"),
         p_70037_1_.func_74762_e("VZ")
      )
      this.field_70159_w = p_70037_1_.func_74769_h("motionX")
      this.field_70181_x = p_70037_1_.func_74769_h("motionY")
      this.field_70179_y = p_70037_1_.func_74769_h("motionZ")
      this.setHealth(p_70037_1_.func_74760_g("health"))
      this.isFirstUpdate = true
      Logger.info(StringBuilder().append("Minecraft read MissileItem.").append(MissileId.toString-impl(this.missileID)).append(" From NBT at: [x:").append(this.field_70165_t).append(" ,y: ").append(this.field_70163_u).append(",z: ").append(this.field_70161_v).append("]!!").toString())
   }
```

### `open fun func_70014_b(p_70014_1_: NBTTagCompound) {`  (行 577-672, 96行)
```kotlin
   open fun func_70014_b(p_70014_1_: NBTTagCompound) {
      p_70014_1_.func_74768_a("missileID", this.missileID)
      p_70014_1_.func_74768_a("Cell", this.cell)
      p_70014_1_.func_74768_a("fireworkAge", this.entityAge)
      if (this.tileCD != null && this.posTileW == null) {
         val var10001: Vec3I = Vec3I
         if (this.tileCD == null) {
            Intrinsics.throwNpe()
         }

         if (this.tileCD == null) {
            Intrinsics.throwNpe()
         }

         if (this.tileCD == null) {
            Intrinsics.throwNpe()
         }

         var10001./* $VF: Unable to resugar constructor */<init>(this.tileCD.field_145851_c, this.tileCD.field_145848_d, this.tileCD.field_145849_e)
         this.posTileW = var10001
      }

      if (this.posTileW == null) {
         Intrinsics.throwNpe()
      }

      p_70014_1_.func_74768_a("WX", this.posTileW.x)
      if (this.posTileW == null) {
         Intrinsics.throwNpe()
      }

      p_70014_1_.func_74768_a("WY", this.posTileW.y)
      if (this.posTileW == null) {
         Intrinsics.throwNpe()
      }

      p_70014_1_.func_74768_a("WZ", this.posTileW.z)
      if (this.tileLauncher != null && this.posTileV == null) {
         val var33: Vec3I = Vec3I
         if (this.tileLauncher == null) {
            Intrinsics.throwNpe()
         }

         if (this.tileLauncher == null) {
            Intrinsics.throwNpe()
         }

         if (this.tileLauncher == null) {
            Intrinsics.throwNpe()
         }

         var33./* $VF: Unable to resugar constructor */<init>(
            this.tileLauncher.field_145851_c, this.tileLauncher.field_145848_d, this.tileLauncher.field_145849_e
         )
         this.posTileV = var33
      }

      if (this.posTileV == null) {
         Intrinsics.throwNpe()
      }

      p_70014_1_.func_74768_a("VX", this.posTileV.x)
      if (this.posTileV == null) {
         Intrinsics.throwNpe()
      }

      p_70014_1_.func_74768_a("VY", this.posTileV.y)
      if (this.posTileV == null) {
         Intrinsics.throwNpe()
      }

      p_70014_1_.func_74768_a("VZ", this.posTileV.z)
      p_70014_1_.func_74780_a("motionX", this.field_70159_w)
      p_70014_1_.func_74780_a("motionY", this.field_70181_x)
      p_70014_1_.func_74780_a("motionZ", this.field_70179_y)
      p_70014_1_.func_74776_a("health", this.getHealth())
      var var10000: StringBuilder = StringBuilder().append('(').append(if (this.field_70170_p.field_72995_K) "Cli" else "Ser").append(")Minecraft wrote MissileItem.").append(MissileId.toString-impl(this.missileID)).append(" to NBT ").append("at: [x:")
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
      var4 = arrayOf(Double.valueOf(this.speed))
      val var32: java.lang.String = String.format("%8.2f", Arrays.copyOf(var4, var4.length))
      Logger.info(var10000.append(var32).toString())
   }
```

### `public override fun chunkLoaderInit(ticket: Ticket?) {`  (行 674-692, 19行)
```kotlin
   public override fun chunkLoaderInit(ticket: Ticket?) {
      if (!this.field_70170_p.field_72995_K && ticket != null) {
         if (this.chunkTicket == null) {
            this.chunkTicket = ticket
            if (this.chunkTicket == null) {
               Intrinsics.throwNpe()
            }

            this.chunkTicket.bindEntity(this)
            if (this.chunkTicket == null) {
               Intrinsics.throwNpe()
            }

            this.chunkTicket.getModData()
         }

         ForgeChunkManager.forceChunk(this.chunkTicket, ChunkCoordIntPair(this.field_70176_ah, this.field_70164_aj))
      }
   }
```

### `public open fun explodeAndDeadDestroy() {`  (行 699-718, 20行)
```kotlin
   public open fun explodeAndDeadDestroy() {
      EntityMissileBase.explode$default(this, null, 1, null)
      this.func_70106_y()
      if (this.launchingItem != null) {
         if (this.launchingItem == null) {
            Intrinsics.throwNpe()
         }

         this.launchingItem.setPhaseDestroy()
         if (this.tileCD == null) {
            Intrinsics.throwNpe()
         }

         if (this.launchingItem == null) {
            Intrinsics.throwNpe()
         }

         this.tileCD.upLLI(this.launchingItem)
      }
   }
```

### `open fun func_70106_y() {`  (行 723-764, 42行)
```kotlin
   open fun func_70106_y() {
      if (this.field_70170_p.field_72995_K) {
         Logger.info(StringBuilder().append("(client) MissileItem ").append(MissileId.toString-impl(this.missileID)).append(" set dead!!").toString())
      } else {
         if (this.tileLauncher != null) {
            if (this.tileLauncher == null) {
               Intrinsics.throwNpe()
            }

            this.tileLauncher.setCellMissileStatus(this.cell, CellMissileStatus.Explode)
            val var10000: PacketHandlerASM = PacketHandlerASM.INSTANCE
            val var10001: MissileExplodeMessage = MissileExplodeMessage
            if (this.tileLauncher == null) {
               Intrinsics.throwNpe()
            }

            var10001./* $VF: Unable to resugar constructor */<init>(this.tileLauncher, this.missileID, this.cell, null)
            val var7: IMessage = var10001
            val var10002: World = this.field_70170_p
            KotlinUtilKt.sendPacketPlayersLoadingThePos(var10000, var7, var10002, this.field_70165_t, this.field_70161_v)
         }

         val var4: Array<StackTraceElement> = java.lang.Throwable().getStackTrace()
         val var5: Int = var4.length

         repeat(var5) { var3 ->
            val trace: StackTraceElement = var4[var3]
            val var6: PrintStream = System.out
            val var8: Array<Any> = arrayOfNulls(3)
            var8[0] = trace.getClassName()
            var8[1] = trace.getMethodName()
            var8[2] = Integer.valueOf(trace.getLineNumber())
            var6.format("%60s, %30s, %5s\n", var8)
         }
      }

      if (this.chunkTicket != null) {
         ForgeChunkManager.releaseTicket(this.chunkTicket)
      }

      super.func_70106_y()
   }
```

### `open fun EntityMissileBase(world: World) {`  (行 797-820, 24行)
```kotlin
   open fun EntityMissileBase(world: World) {
      Intrinsics.checkParameterIsNotNull(world, "world")
      super(world)
      this.loadedChunks = ArrayList<>()
      this.missileID = MissileId.constructor_impl/* $VF was: constructor-impl */(0)
      this.isFirstUpdate = true
      this.spdBUff = DoubleArray(40)
      this.random = ASMRandom()
      this.isTileNullCheck = true
      this.func_70105_a(0.4F, 0.4F)
      this.field_70155_l = 4.0
      this.field_70125_A = 90.0F
      this.field_70127_C = 90.0F
      if (world.field_72995_K) {
         val var10001: EntityPlayer = ModAegisSystem.Companion.proxy.player
         if (var10001 == null) {
            Intrinsics.throwNpe()
         }

         this.playerEntity = var10001 as Entity
      }

      this.field_70145_X = true
   }
```

### `fun EntityMissileBase(tileSC: TileUYK43_CD, tileLauncherBase: TileLauncherBase, Cell: Int, x: Double, y: Double, z: Double, missileID: Int) {`  (行 828-848, 21行)
```kotlin
   fun EntityMissileBase(tileSC: TileUYK43_CD, tileLauncherBase: TileLauncherBase, Cell: Int, x: Double, y: Double, z: Double, missileID: Int) {
      super(tileLauncherBase.func_145831_w())
      this.tileCD = tileSC
      this.tileLauncher = tileLauncherBase
      this.cell = Cell
      if (this.tileLauncher == null) {
         Intrinsics.throwNpe()
      }

      this.isTileMeta2 = this.tileLauncher.func_145832_p() % 2 == 0
      this.field_70125_A = 90.0F
      this.field_70127_C = 90.0F
      this.entityAge = 0
      this.func_70105_a(0.4F, 0.4F)
      this.func_70107_b(x, y, z)
      this.loadChunkX = (int)x / 16
      this.loadChunkZ = (int)z / 16
      this.field_70129_M = 0.0F
      this.missileID = missileID
      this.field_70145_X = true
   }
```

## 简单方法（26个，getter/setter/短方法，折叠）
- `protected final set(<set-?>) {` (行53)
- `protected final set(<set-?>) {` (行59)
- `protected final set(<set-?>) {` (行68)
- `protected final set(<set-?>) {` (行74)
- `protected final set(<set-?>) {` (行83)
- `protected final set(<set-?>) {` (行89)
- `protected final val random: ASMRandom = ASMRandom()` (行100)
- `public EntityMissileBase.Companion Companion = EntityMissileBase.Companion(null);` (行127)
- `open fun func_70112_a(p_70112_1_: Double): Boolean {` (行138)
- `open fun func_70056_a(p_70056_1_: Double, p_70056_3_: Double, p_70056_5_: Double, p_70056_7_: Float, p_70056_8_: Float, p_70056_9_: Int) {` (行143)
- `public open fun setTileSVIC(tileSC: TileUYK43_CD, tileL: TileLauncherBase, missileId: MissileId, cell: Int) {` (行169)
- `open fun func_70114_g(p_70114_1_: Entity?): AxisAlignedBB {` (行183)
- `open fun func_70046_E(): AxisAlignedBB {` (行192)
- `open fun func_70067_L(): Boolean {` (行197)
- `protected open fun firstUpdate() {` (行332)
- `open fun func_70070_b(p_70070_1_: Float): Int {` (行547)
- `open fun func_70013_c(p_70070_1_: Float): Float {` (行551)
- `open fun func_70053_R(): Float {` (行695)
- `protected open fun explode(explosionEntity: Entity = this as Entity) {` (行720)
- `open fun func_70075_an(): Boolean {` (行766)
- `open fun func_70097_a(source: DamageSource?, damage: Float): Boolean {` (行770)
- `public final get() {` (行784)
- `public final set(health) {` (行788)
- `public open fun getMaxHealth(): Float {` (行793)
- `open fun EntityMissileBase(world: World, isTileNullCheck: Boolean) {` (行822)
- `protected fun logTarget(entity: Entity?) {` (行851)
