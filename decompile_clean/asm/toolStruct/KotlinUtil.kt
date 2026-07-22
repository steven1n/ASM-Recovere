@file:JvmName(name = "KotlinUtil")

package com.gitlab.minecraft_defense_force.asm.toolStruct

import com.gitlab.minecraft_defense_force.asm.ModAegisSystem
import com.gitlab.minecraft_defense_force.asm.block.cable.TileCable
import com.gitlab.minecraft_defense_force.asm.cable.CableConnectableInfo
import com.gitlab.minecraft_defense_force.asm.cable.ICableConnectableBlock
import com.gitlab.minecraft_defense_force.asm.cable.ICableConnectableTile
import com.gitlab.minecraft_defense_force.asm.cable.SignalKind
import com.gitlab.minecraft_defense_force.asm.gui.GuiId
import com.gitlab.minecraft_defense_force.asm.vector.UtilKt
import com.gitlab.minecraft_defense_force.asm.vector.Vec3D
import com.gitlab.minecraft_defense_force.asm.vector.Vec3I
import cpw.mods.fml.common.network.simpleimpl.MessageContext
import cpw.mods.fml.relauncher.Side
import java.util.Arrays
import java.util.BitSet
import kotlin.coroutines.Continuation
import kotlin.jvm.functions.Function2
import kotlin.jvm.internal.Intrinsics
import net.minecraft.block.Block
import net.minecraft.client.Minecraft
import net.minecraft.client.gui.FontRenderer
import net.minecraft.client.multiplayer.WorldClient
import net.minecraft.entity.Entity
import net.minecraft.entity.player.EntityPlayer
import net.minecraft.tileentity.TileEntity
import net.minecraft.util.AxisAlignedBB
import net.minecraft.util.EnumFacing
import net.minecraft.world.IBlockAccess
import net.minecraft.world.World
import org.lwjgl.opengl.GL11

public final val isDebugRun: Boolean

public fun World.getEntitiesWithinAABBExcludingTheEntity(theEntity: Entity, box: AxisAlignedBB): List<Entity> {
   val var10000: java.util.List = `$this$getEntitiesWithinAABBExcludingTheEntity`.func_72839_b(theEntity, box)
   if (var10000 == null) {
      throw TypeCastException("null cannot be cast to non-null type kotlin.collections.List<net.minecraft.entity.Entity>")
   } else {
      return var10000
   }
}

public fun World.getLoadedEntitiesList(): List<Entity> {
   if (`$this$getLoadedEntitiesList`.field_72996_f == null) {
      throw TypeCastException("null cannot be cast to non-null type kotlin.collections.List<net.minecraft.entity.Entity>")
   } else {
      return `$this$getLoadedEntitiesList`.field_72996_f
   }
}

public fun AxisAlignedBB.expand(size: Double): AxisAlignedBB {
   val var10000: AxisAlignedBB = `$this$expand`.func_72314_b(size, size, size)
   return var10000
}

public final val vec: Vec3I
   public final get() {
      return Vec3I(`$this$vec`.field_145851_c, `$this$vec`.field_145848_d, `$this$vec`.field_145849_e)
   }


public final val centerPos: Vec3D
   public final get() {
      return Vec3D(`$this$centerPos`.field_145851_c + 0.5, `$this$centerPos`.field_145848_d + 0.5, `$this$centerPos`.field_145849_e + 0.5)
   }


public final val pos: Vec3D
   public final get() {
      return Vec3D(`$this$pos`.field_70165_t, `$this$pos`.field_70163_u, `$this$pos`.field_70161_v)
   }


public final val motion: Vec3D
   public final get() {
      return Vec3D(`$this$motion`.field_70159_w, `$this$motion`.field_70181_x, `$this$motion`.field_70179_y)
   }


public fun IBlockAccess.getTileEntity(vec: Vec3I): TileEntity? {
   return `$this$getTileEntity`.func_147438_o(vec.x, vec.y, vec.z)
}

public fun IBlockAccess.getBlock(vec: Vec3I): Block {
   val var10000: Block = `$this$getBlock`.func_147439_a(vec.x, vec.y, vec.z)
   return var10000
}

public fun World.setTileEntity(vec: Vec3I, te: TileEntity?) {
   `$this$setTileEntity`.func_147455_a(vec.x, vec.y, vec.z, te)
}

public fun World.setBlock(vec: Vec3I, block: Block): Boolean {
   return `$this$setBlock`.func_147449_b(vec.x, vec.y, vec.z, block)
}

public fun <T> T.getNearCable(): Sequence<TileCable> where T : TileEntity, T : ICableConnectableTile {
   return SequencesKt.sequence({
         return this.create(var1, var2 as Continuation) as <unrepresentable>.invokeSuspend(Unit.INSTANCE)
      } as Function2)
}

public fun ICableConnectableTile.canConnect(update: ICableConnectableTile): Boolean {
   return SequencesKt.firstOrNull(KotlinUtil.getConnectableSignal(`$this$canConnect`, update))
      != null
   }

public fun ICableConnectableTile.getConnectableSignal(update: ICableConnectableTile): Sequence<SignalKind> {
   return SequencesKt.sequence({
         return this.create(var1, var2 as Continuation) as <unrepresentable>.invokeSuspend(Unit.INSTANCE)
      } as Function2)
}

public final val front: Vec3I
   public final get() {
      return Vec3I(
         `$this$front`.func_82601_c(),
         `$this$front`.func_96559_d(),
         `$this$front`.func_82599_e()
      )
   }


public fun ICableConnectableBlock.getInfo(tileEntity: TileEntity): CableConnectableInfo {
   val var10001: World = tileEntity.func_145831_w()
   return `$this$getInfo`.getInfo(var10001 as IBlockAccess, tileEntity.field_145851_c, tileEntity.field_145848_d, tileEntity.field_145849_e)
}

public fun AxisAlignedBB.convertSouthFrontAABBWithFetchingForBlockCollision(facing: EnumFacing): AxisAlignedBB {
   var minVec: Vec3D = Vec3D(
      `$this$convertSouthFrontAABBWithFetchingForBlockCollision`.field_72340_a,
      `$this$convertSouthFrontAABBWithFetchingForBlockCollision`.field_72338_b,
      `$this$convertSouthFrontAABBWithFetchingForBlockCollision`.field_72339_c
   )
   var maxVec: Vec3D = Vec3D(
      `$this$convertSouthFrontAABBWithFetchingForBlockCollision`.field_72336_d,
      `$this$convertSouthFrontAABBWithFetchingForBlockCollision`.field_72337_e,
      `$this$convertSouthFrontAABBWithFetchingForBlockCollision`.field_72334_f
   )
   minVec = UtilKt.rotateFromSouthAroundBlockCenter(minVec, facing)
   maxVec = UtilKt.rotateFromSouthAroundBlockCenter(maxVec, facing)
   val var10000: AxisAlignedBB = AxisAlignedBB.func_72330_a(minVec.x, minVec.y, minVec.z, maxVec.x, maxVec.y, maxVec.z)
   return KotlinUtil.normalization(var10000)
}

public fun AxisAlignedBB.normalization(): AxisAlignedBB {
   var mintemp: Double = 0.0
   if (`$this$normalization`.field_72336_d < `$this$normalization`.field_72340_a) {
      mintemp = `$this$normalization`.field_72336_d
      `$this$normalization`.field_72336_d = `$this$normalization`.field_72340_a
      `$this$normalization`.field_72340_a = mintemp
   }

   if (`$this$normalization`.field_72337_e < `$this$normalization`.field_72338_b) {
      mintemp = `$this$normalization`.field_72337_e
      `$this$normalization`.field_72337_e = `$this$normalization`.field_72338_b
      `$this$normalization`.field_72338_b = mintemp
   }

   if (`$this$normalization`.field_72334_f < `$this$normalization`.field_72339_c) {
      mintemp = `$this$normalization`.field_72334_f
      `$this$normalization`.field_72334_f = `$this$normalization`.field_72339_c
      `$this$normalization`.field_72339_c = mintemp
   }

   return `$this$normalization`
}

public fun Block.setBlockBounds(minX: Double, minY: Double, minZ: Double, maxX: Double, maxY: Double, maxZ: Double) {
   `$this$setBlockBounds`.func_149676_a((float)minX, (float)minY, (float)minZ, (float)maxX, (float)maxY, (float)maxZ)
}

public fun Block.setBlockBounds(aabb: AxisAlignedBB) {
   KotlinUtil.setBlockBounds(`$this$setBlockBounds`, aabb.field_72340_a, aabb.field_72338_b, aabb.field_72339_c, aabb.field_72336_d, aabb.field_72337_e, aabb.field_72334_f)
}

public final val min: Vec3D
   public final get() {
      return Vec3D(`$this$min`.field_72340_a, `$this$min`.field_72338_b, `$this$min`.field_72339_c)
   }


public final val max: Vec3D
   public final get() {
      return Vec3D(`$this$max`.field_72336_d, `$this$max`.field_72337_e, `$this$max`.field_72334_f)
   }


public fun AxisAlignedBB(minX: Double, minY: Double, minZ: Double, maxX: Double, maxY: Double, maxZ: Double): AxisAlignedBB {
   val var10000: AxisAlignedBB = AxisAlignedBB.func_72330_a(minX, minY, minZ, maxX, maxY, maxZ)
   if (var10000 == null) {
      Intrinsics.throwNpe()
   }

   return var10000
}

public fun AxisAlignedBB(min: Vec3D, max: Vec3D): AxisAlignedBB {
   val var10000: AxisAlignedBB = AxisAlignedBB.func_72330_a(min.x, min.y, min.z, max.x, max.y, max.z)
   if (var10000 == null) {
      Intrinsics.throwNpe()
   }

   return var10000
}

public fun Any?.shortHashStr(): String {
   val var10000: java.lang.String
   if (`$this$shortHashStr` == null) {
      var10000 = "null"
   } else {
      val var2: Array<Any> = arrayOf(
         Integer.valueOf(System.identityHashCode(`$this$shortHashStr`) and 65535)
      )
      var10000 = String.format("%04x", Arrays.copyOf(var2, var2.length))
   }

   return var10000
}

internal fun EntityPlayer.openGui(id: GuiId, world: World, x: Int, y: Int, z: Int) {
   `$this$openGui`.openGui(ModAegisSystem.Companion.getInstance(), id.getId(), world, x, y, z)
}

public final val currentWorld: World
   public final get() {
      if (`$this$currentWorld`.side == null) {
         Intrinsics.throwNpe()
      }

      var var1: World
      when (KotlinUtil$WhenMappings.$EnumSwitchMapping$0[`$this$currentWorld`.side.ordinal()]) {
         1 -> {
            var1 = `$this$currentWorld`.getServerHandler()
               .field_147369_b
               .field_70170_p
         }
         2 -> {
            val var10000: WorldClient = Minecraft.func_71410_x()
               .field_71441_e
            var1 = var10000 as World
         }
         else -> throw NoWhenBranchMatchedException()
      }

      return var1
   }


public infix fun ClosedFloatingPointRange<Double>.expand(expand: Double): ClosedFloatingPointRange<Double> {
   return RangesKt.rangeTo(`$this$expand`.getStart() as java.lang.Number.doubleValue()
         - expand, `$this$expand`.getEndInclusive() as java.lang.Number.doubleValue()
         + expand)
}

public fun Sequence<Int>.bitSetFromIndices(): BitSet {
   val var1: BitSet = BitSet()
   val `$this$apply`: BitSet = var1
   val var6: java.util.Iterator = `$this$bitSetFromIndices`.iterator()

   while (var6.hasNext()) {
      `$this$apply`.set(var6.next() as java.lang.Number.intValue(), true)
   }

   return var1
}

public fun FontRenderer.drawCenteredString(string: String, centerX: Double, y: Double, color: Int, shadow: Boolean = true) {
   KotlinUtil.drawString(`$this$drawCenteredString`, string, centerX
         - (double)`$this$drawCenteredString`.func_78256_a(string)
            / 2.0, y, color, shadow)
}

public fun FontRenderer.drawString(string: String, x: Double, y: Double, color: Int, shadow: Boolean = true) {
   GL11.glPushMatrix()
   GL11.glTranslated(x, y, 0.0)
   `$this$drawString`.func_85187_a(string, 0, 0, color, shadow)
   GL11.glPopMatrix()
}

fun {
   var var10000: Boolean
   try {
      Entity::class.java.getField("worldObj")
      var10000 = true
   } catch (var4: NoSuchFieldException) {
      var10000 = false
   }

   isDebugRun = var10000
}
