package com.gitlab.minecraft_defense_force.asm.machineI.uyk43

import com.gitlab.minecraft_defense_force.asm.enums.GunLaunchItemPhase
import com.gitlab.minecraft_defense_force.asm.enums.MissileLaunchSyncAuto
import com.gitlab.minecraft_defense_force.asm.network.PacketHandlerASM
import com.gitlab.minecraft_defense_force.asm.network.gunLi.GunLaunchingItemDataNewMessage
import com.gitlab.minecraft_defense_force.asm.network.gunLi.GunLaunchingItemUpdateToCliMessage
import com.gitlab.minecraft_defense_force.asm.toolStruct.GunLIId
import com.gitlab.minecraft_defense_force.asm.toolStruct.GunLaunchingItem
import com.gitlab.minecraft_defense_force.asm.vector.Vec3D
import com.gitlab.minecraft_defense_force.asm.weapon.TileNavalGun
import com.gitlab.minecraft_defense_force.asm.weapon.WeaponType
import java.util.ArrayList
import java.util.LinkedHashSet
import kotlin.jvm.functions.Function1
import kotlin.jvm.internal.Intrinsics
import net.minecraft.entity.player.EntityPlayer
import net.minecraft.entity.player.EntityPlayerMP
import org.apache.logging.log4j.Logger

public class GunLIController(tileuyk43Cd: TileUYK43_CD) {
   private final val add: MutableSet<GunLIId>
   private final val remove: MutableSet<GunLIId>
   private final val update: MutableSet<GunLIId>
   public final val container: LIContainer<GunLaunchingItem, GunLIId>
   public final val tileuyk43Cd: TileUYK43_CD
   @JvmStatic
   private Logger logger = com.gitlab.minecraft_defense_force.asm.Logger.get();
   @JvmStatic
   public GunLIController.Companion Companion = GunLIController.Companion(null);

   public fun assign(gunLIIds: Set<GunLIId>, type: WeaponType) {
      val var4: java.util.Iterator = gunLIIds.iterator()

      while (var4.hasNext()) {
         this.assign-E_ZX5u0(var4.next() as GunLIId.unbox-impl(), type)
      }
   }

   public fun assign(gunId: GunLIId, type: WeaponType) {
      if (this.canAssign(type)) {
         val var10000: GunLaunchingItem = LIContainer.getLaunchingItemByItemId$default(this.container, GunLIId.box-impl(gunId), false, 2, null) as GunLaunchingItem
         if (var10000 != null) {
            var realLI: GunLaunchingItem = var10000
            logger.trace(StringBuilder().append("assign ").append(type).append(" for ").append(var10000.idAndHash()).toString())
            if (!var10000.getPhase().isAfter(GunLaunchItemPhase.StandBy)) {
               realLI = var10000.standByWith(type)
            }

            LIContainer.replaseLaunchingItem$default(this.container, realLI, false, 2, null)
         }
      }
   }

   private fun canAssign(type: WeaponType): Boolean {
      return SequencesKt.firstOrNull(SequencesKt.filter(SequencesKt.filter(CollectionsKt.asSequence(this.tileuyk43Cd.getGunsOf(type)), { it ->
                     it.getOperatingMode() === TileNavalGun.OperatingMode.ManualTarget
                  }),
               { it ->
                  it.getManualTarget()
                     == null
                  }))
         != null
      }

   public fun cancel(missileIds: Set<GunLIId>) {
      val removeds: java.util.List = this.container.removeLaunchingItems(missileIds)
      val `$this$filterTo$iv$iv`: java.lang.Iterable = this.tileuyk43Cd.getTileNavGuns()
      val `destination$iv$iv`: java.util.Collection = ArrayList()
      val var10: java.util.Iterator = `$this$filterTo$iv$iv`.iterator()

      while (var10.hasNext()) {
         val `element$iv$iv`: Any = var10.next()
         if (CollectionsKt.contains(missileIds, `element$iv$iv` as TileNavalGun.getGunLIId())) {
            `destination$iv$iv`.add(`element$iv$iv`)
         }
      }

      val var4: java.util.Iterator = `destination$iv$iv` as java.util.List.iterator()

      while (var4.hasNext()) {
         var4.next() as TileNavalGun.setGunLIId-xJElf_c(null as GunLIId)
      }

      logger.trace(StringBuilder().append("cancel launch: ").append(CollectionsKt.joinToString$default(removeds, null, null, null, 0, null, { it ->
                     it.idAndHash()
                  },
                  31,
                  null)).toString())
   }

   public fun suspend(missileIds: Set<GunLIId>) {
      val `$this$mapNotNullTo$iv$iv`: java.lang.Iterable = missileIds
      val `destination$iv$iv`: java.util.Collection = ArrayList()
      val var10: java.util.Iterator = `$this$mapNotNullTo$iv$iv`.iterator()

      while (var10.hasNext()) {
         val var10000: Any = LIContainer.getLaunchingItemByItemId$default(this.container, GunLIId.box-impl(var10.next() as GunLIId.unbox-impl()), false, 2, null) as GunLaunchingItem
         if (var10000 != null) {
            `destination$iv$iv`.add(var10000)
         }
      }

      val suspends: java.util.List = `destination$iv$iv` as java.util.List
      val var22: java.util.Iterator = `destination$iv$iv` as java.util.List.iterator()

      while (var22.hasNext()) {
         LIContainer.replaseLaunchingItem$default(this.container, var22.next() as GunLaunchingItem.ready(), false, 2, null)
      }

      logger.trace(StringBuilder().append("cancel launch: ").append(CollectionsKt.joinToString$default(suspends, null, null, null, 0, null, { it ->
                     it.idAndHash()
                  },
                  31,
                  null)).toString())
   }

   public fun cleanLaunchingItems() {
      logger.trace(StringBuilder().append("clean: ").append(CollectionsKt.joinToString$default(this.container.removeLaunchingItemIf({ it ->
                        it.getPhase().isAfter(GunLaunchItemPhase.Fire)
                     }),
                  null,
                  null,
                  null,
                  0,
                  null,
                  { it ->
                     it.idAndHash()
                  },
                  31,
                  null)).toString())
   }

   public fun fireOfCan(
      filter: (GunLaunchingItem) -> Boolean = { it ->
            true
         } as Function1
   ): Boolean {
      val var3: java.util.Iterator = this.container.getListLaunchingItem().iterator()

      while (var3.hasNext()) {
         val li: GunLaunchingItem = var3.next() as GunLaunchingItem
         if (filter.invoke(li) as java.lang.Boolean.booleanValue()) {
            when (GunLIController$WhenMappings.$EnumSwitchMapping$0[li.getPhase().ordinal()]) {
               1 -> {
                  val gunx: TileNavalGun = SequencesKt.firstOrNull(SequencesKt.filter(SequencesKt.filter(SequencesKt.filter(SequencesKt.filter(CollectionsKt.asSequence(this.tileuyk43Cd.getTileNavGuns()), { it: TileNavalGun ->
                                    return it.getThisWeaponType() === li.getWeaponType()
                                 } as Function1),
                              { it ->
                                 it.getPower()
                              }),
                           { it ->
                              it.getOperatingMode() === TileNavalGun.OperatingMode.ManualTarget
                           }),
                        { it ->
                           val var10000: GunLaunchingItem = it.getLi()
                           if (var10000 != null) {
                              val var2: GunLaunchItemPhase = var10000.getPhase()
                              if (var2 != null) {
                                 var2.isReAssignable()
                              }
                           }

                           true
                        })) as TileNavalGun
                  if (gunx == null) {
                     return true
                  }

                  gunx.setGunLIId-xJElf_c(GunLIId.box-impl(li.getGunLIId()))
                  LIContainer.replaseLaunchingItem$default(this.container, li.fired(gunx), false, 2, null)
                  continue
               }
               2 -> {
                  val var10000: TileNavalGun = li.gun(this.tileuyk43Cd)
                  if (var10000 != null) {
                     LIContainer.replaseLaunchingItem$default(this.container, li.fired(var10000), false, 2, null)
                  }
               }
               3, 4, 5, 6, 7, 8, 9 -> {}
               else -> {}
            }
         }
      }

      return false
   }

   public fun munualFire(gunLIId: GunLIId, player: EntityPlayer): GunLIId? {
      val var10000: GunLaunchingItem = LIContainer.getLaunchingItemByItemId$default(this.container, GunLIId.box-impl(gunLIId), false, 2, null) as GunLaunchingItem
      if (var10000 != null) {
         val var10: GunLIId
         if (var10000.getPhase() === GunLaunchItemPhase.Ready) {
            val var12: TileNavalGun = var10000.gun(this.tileuyk43Cd)
            if (var12 != null) {
               LIContainer.replaseLaunchingItem$default(this.container, var10000.manualReady(player, var12), false, 2, null)
            }

            var10 = GunLIId.box-impl(var10000.getGunLIId())
         } else if (var10000.getPhase().isBefore(GunLaunchItemPhase.Fire)) {
            val var13: TileNavalGun = SequencesKt.firstOrNull(SequencesKt.filter(SequencesKt.filter(SequencesKt.filter(SequencesKt.filter(CollectionsKt.asSequence(this.tileuyk43Cd.getTileNavGuns()), { it: TileNavalGun ->
                              return it.getThisWeaponType() === manualFire.getWeaponType()
                           } as Function1),
                        { it ->
                           it.getPower()
                        }),
                     { it ->
                        it.getOperatingMode() === TileNavalGun.OperatingMode.ManualTarget
                     }),
                  { it ->
                     val var10000: GunLaunchingItem = it.getLi()
                     if (var10000 != null) {
                        val var2: GunLaunchItemPhase = var10000.getPhase()
                        if (var2 != null) {
                           var2.isReAssignable()
                        }
                     }

                     true
                  })) as TileNavalGun
            if (var13 == null) {
               return null
            }

            var13.setGunLIId-xJElf_c(GunLIId.box-impl(var10000.getGunLIId()))
            LIContainer.replaseLaunchingItem$default(this.container, var10000.manualReady(player, var13), false, 2, null)
            var10 = GunLIId.box-impl(var10000.getGunLIId())
         } else {
            var10 = null as GunLIId
         }

         logger.trace(StringBuilder().append("Manual Fire Mode set for ").append(var10000.idAndHash()).toString())
         return var10
      } else {
         return null
      }
   }

   public fun setList(arrayList: List<GunLaunchingItem>) {
      this.container.clear()
      val var4: java.util.Iterator = arrayList.iterator()

      while (var4.hasNext()) {
         this.container.addLaunchingItem(var4.next() as GunLaunchingItem)
      }
   }

   public fun update(shareRequestedEPMP: Collection<EntityPlayerMP>) {
      if (!this.add.isEmpty()) {
         val var40: java.lang.Iterable = this.add
         val var23: TileUYK43_CD = this.tileuyk43Cd
         val `destination$iv$iv`: java.util.Collection = ArrayList()
         val it: java.util.Iterator = var40.iterator()

         while (it.hasNext()) {
            val var10000: Any = LIContainer.getLaunchingItemByItemId$default(this.container, GunLIId.box-impl(it.next() as GunLIId.unbox-impl()), false, 2, null) as GunLaunchingItem
            if (var10000 != null) {
               `destination$iv$iv`.add(var10000)
            }
         }

         val var35: GunLaunchingItemUpdateToCliMessage = GunLaunchingItemUpdateToCliMessage(
            var23, `destination$iv$iv` as MutableList<GunLaunchingItem>, MissileLaunchSyncAuto.Add
         )
         val var48: java.util.Iterator = shareRequestedEPMP.iterator()

         while (var48.hasNext()) {
            PacketHandlerASM.sendPacketEPM(var35, var48.next() as EntityPlayerMP)
         }
      }

      if (!this.update.isEmpty()) {
         val var43: java.lang.Iterable = this.update
         val var76: TileUYK43_CD = this.tileuyk43Cd
         val var55: java.util.Collection = ArrayList()
         val var63: java.util.Iterator = var43.iterator()

         while (var63.hasNext()) {
            val var81: Any = LIContainer.getLaunchingItemByItemId$default(this.container, GunLIId.box-impl(var63.next() as GunLIId.unbox-impl()), false, 2, null) as GunLaunchingItem
            if (var81 != null) {
               var55.add(var81)
            }
         }

         val var37: GunLaunchingItemUpdateToCliMessage = GunLaunchingItemUpdateToCliMessage(
            var76, var55 as MutableList<GunLaunchingItem>, MissileLaunchSyncAuto.Update
         )
         val var50: java.util.Iterator = shareRequestedEPMP.iterator()

         while (var50.hasNext()) {
            PacketHandlerASM.sendPacketEPM(var37, var50.next() as EntityPlayerMP)
         }
      }

      if (!this.remove.isEmpty()) {
         val var46: java.lang.Iterable = this.remove
         val var77: TileUYK43_CD = this.tileuyk43Cd
         val var56: java.util.Collection = ArrayList(
            CollectionsKt.collectionSizeOrDefault(var46, 10)
         )
         val var60: java.util.Iterator = var46.iterator()

         while (var60.hasNext()) {
            var56.add(GunLaunchingItem(
                  Vec3D(0, 0, 0),
                  var60.next() as GunLIId.unbox-impl(),
                  true,
                  null
               ))
         }

         val var39: GunLaunchingItemUpdateToCliMessage = GunLaunchingItemUpdateToCliMessage(
            var77, var56 as MutableList<GunLaunchingItem>, MissileLaunchSyncAuto.Del
         )
         val var52: java.util.Iterator = shareRequestedEPMP.iterator()

         while (var52.hasNext()) {
            PacketHandlerASM.sendPacketEPM(var39, var52.next() as EntityPlayerMP)
         }
      }

      this.add.clear()
      this.update.clear()
      this.remove.clear()
   }

   public fun update(mode: MissileLaunchSyncAuto, liList: List<GunLaunchingItem>) {
      when (GunLIController$WhenMappings.$EnumSwitchMapping$1[mode.ordinal()]) {
         1 -> {
            val var29: java.util.Collection = ArrayList(
               CollectionsKt.collectionSizeOrDefault(liList, 10)
            )
            val var37: java.util.Iterator = liList.iterator()

            while (var37.hasNext()) {
               var29.add(var37.next() as GunLaunchingItem.setWorldSwap(this.tileuyk43Cd))
            }

            val var26: java.util.Iterator = var29 as java.util.List.iterator()

            while (var26.hasNext()) {
               this.container.addLaunchingItem(var26.next() as GunLaunchingItem)
            }
            break
         }
         2 -> {
            val var27: java.util.Collection = ArrayList(
               CollectionsKt.collectionSizeOrDefault(liList, 10)
            )
            val var35: java.util.Iterator = liList.iterator()

            while (var35.hasNext()) {
               var27.add(var35.next() as GunLaunchingItem.setWorldSwap(this.tileuyk43Cd))
            }

            val var24: java.util.Iterator = var27 as java.util.List.iterator()

            while (var24.hasNext()) {
               LIContainer.replaseLaunchingItem$default(this.container, var24.next() as GunLaunchingItem, false, 2, null)
            }
            break
         }
         3 -> {
            val `$this$map$iv`: java.lang.Iterable = liList
            val var12: LIContainer = this.container
            val `destination$iv$iv`: java.util.Collection = ArrayList(
               CollectionsKt.collectionSizeOrDefault(`$this$map$iv`, 10)
            )
            val var8: java.util.Iterator = `$this$map$iv`.iterator()

            while (var8.hasNext()) {
               `destination$iv$iv`.add(GunLIId.box-impl(var8.next() as GunLaunchingItem.getGunLIId()))
            }

            var12.removeLaunchingItems(`destination$iv$iv` as java.util.List)
         }
         else -> {}
      }
   }

   public fun requestShare(playerMP: EntityPlayerMP) {
      PacketHandlerASM.sendPacketEPM(GunLaunchingItemDataNewMessage(
            this.tileuyk43Cd,
            this.container.getListLaunchingItem()
         ), playerMP)
   }

   public fun serverTick(tileuyk43Cd: TileUYK43_CD) {
      val var3: java.util.Iterator = this.container.getListLaunchingItem().iterator()

      while (var3.hasNext()) {
         var3.next() as GunLaunchingItem.serverTick(tileuyk43Cd)
      }
   }

   init {
      Intrinsics.checkParameterIsNotNull(tileuyk43Cd, "tileuyk43Cd")
      super()
      this.tileuyk43Cd = tileuyk43Cd
      this.add = LinkedHashSet<>()
      this.remove = LinkedHashSet<>()
      this.update = LinkedHashSet<>()
      val var11: LIContainer = LIContainer(GunLIController$container$1.INSTANCE /* FIXME: 匿名类名被混淆成数字，需人工确认实际类型 */, "GunLaunchingItem")
      var11.onAdd.invoke(GunLIController$$special$$inlined$apply$lambda$1(this))
      var11.onRemove.invoke(GunLIController$$special$$inlined$apply$lambda$2(this))
      var11.onReplace.invoke(GunLIController$$special$$inlined$apply$lambda$3(this))
      this.container = var11
   }

   public companion object
}
