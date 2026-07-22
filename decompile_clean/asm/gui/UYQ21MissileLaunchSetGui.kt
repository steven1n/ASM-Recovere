package com.gitlab.minecraft_defense_force.asm.gui

import com.gitlab.minecraft_defense_force.asm.enums.LaunchingItemWeaponMissile
import com.gitlab.minecraft_defense_force.asm.enums.LaunchingItemWeaponType
import com.gitlab.minecraft_defense_force.asm.enums.MissileLaunchItemPhase
import com.gitlab.minecraft_defense_force.asm.enums.MissileType
import com.gitlab.minecraft_defense_force.asm.enums.NavalGunForSelectLaunchingItemWeaponType
import com.gitlab.minecraft_defense_force.asm.gui.UYQ21LaunchSetGuiBase.GuiState
import com.gitlab.minecraft_defense_force.asm.gui.newGui.SimpleContainerGuiElement
import com.gitlab.minecraft_defense_force.asm.gui.newGui.TextAlign
import com.gitlab.minecraft_defense_force.asm.gui.newGui.TextGuiElement
import com.gitlab.minecraft_defense_force.asm.gui.newGui.buttons.NCustomGuiButtonPower
import com.gitlab.minecraft_defense_force.asm.gui.newGui.buttons.NCustomGuiButtonWCSB
import com.gitlab.minecraft_defense_force.asm.gui.toastAlert.ToastAlert
import com.gitlab.minecraft_defense_force.asm.gui.toastAlert.ToastContainer
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.TileUYK43_CD
import com.gitlab.minecraft_defense_force.asm.machineI.uyq21.TileUYQ21
import com.gitlab.minecraft_defense_force.asm.network.PacketHandlerASM
import com.gitlab.minecraft_defense_force.asm.network.li.LancingItemDataUpdateToServerMessage
import com.gitlab.minecraft_defense_force.asm.toolStruct.KotlinUtil
import com.gitlab.minecraft_defense_force.asm.toolStruct.MissileId
import com.gitlab.minecraft_defense_force.asm.toolStruct.MissileLaunchingItem
import com.gitlab.minecraft_defense_force.asm.vector.Vec2D
import kotlin.jvm.functions.Function1
import kotlin.jvm.internal.Intrinsics
import net.minecraft.client.entity.EntityClientPlayerMP
import net.minecraft.entity.player.EntityPlayer
import net.minecraft.world.World

public class UYQ21MissileLaunchSetGui(player: EntityPlayer, theWorld: World, tileF: TileUYQ21)
   : UYQ21LaunchSetGuiBase<MissileLaunchingItem, MissileId, LaunchingItemWeaponType> {
   protected final val targetNumberSetButton: NCustomGuiButtonWCSB
   protected final val targetEntitySetButton: NCustomGuiButtonWCSB
   protected final val targetPosSetButton: NCustomGuiButtonWCSB
   @JvmStatic
   private java.util.Set<MissileLaunchItemPhase> assignEnablePhases = SetsKt.setOf(MissileLaunchItemPhase.Add, MissileLaunchItemPhase.Standby);
   @JvmStatic
   private java.util.Set<MissileLaunchItemPhase> salvoEnablePhases = SetsKt.setOf(MissileLaunchItemPhase.Standby);
   @JvmStatic
   private java.util.Set<MissileLaunchItemPhase> cancelEnablePhases = SetsKt.setOf(MissileLaunchItemPhase.Add, MissileLaunchItemPhase.Standby);
   @JvmStatic
   private java.util.Set<MissileLaunchItemPhase> destroyEnablePhases = SetsKt.setOf(MissileLaunchItemPhase.Flying);
   @JvmStatic
   private java.util.Set<MissileLaunchItemPhase> cleanUpEnablePhases = SetsKt.setOf(
      MissileLaunchItemPhase.destroyed, MissileLaunchItemPhase.hit, MissileLaunchItemPhase.Hidden, MissileLaunchItemPhase.Lost
   );
   @JvmStatic
   private java.util.Set<MissileLaunchItemPhase> fireEnablePhases = SetsKt.setOf(MissileLaunchItemPhase.Standby);
   @JvmStatic
   public UYQ21MissileLaunchSetGui.Companion Companion = UYQ21MissileLaunchSetGui.Companion(null);

   private fun onOpenGui(gui: GuiId) {
      val var10000: EntityClientPlayerMP = this.field_146297_k.field_71439_g
      KotlinUtil.openGui(var10000 as EntityPlayer, gui, this.getTheWorld(), this.getTileF()
            .field_145851_c, this.getTileF()
            .field_145848_d, this.getTileF()
            .field_145849_e)
   }

   protected open val selectableWeaponTypes: List<LaunchingItemWeaponType>
      protected open get() {
         return CollectionsKt.listOf(arrayOf(
               LaunchingItemWeaponMissile(MissileType.SM2) as LaunchingItemWeaponType,
               LaunchingItemWeaponMissile(MissileType.ESSM) as LaunchingItemWeaponType,
               LaunchingItemWeaponMissile(MissileType.TcTM) as LaunchingItemWeaponType,
               LaunchingItemWeaponMissile(MissileType.VLA) as LaunchingItemWeaponType,
               NavalGunForSelectLaunchingItemWeaponType.INSTANCE as LaunchingItemWeaponType
            ))
      }


   protected open val liList: Collection<MissileLaunchingItem>
      protected open get() {
         return this.getTileCD().getListLaunchingItem()
      }


   protected open val smallButtonText: String
      protected open get() {
         return "Fire"
      }


   protected open val kindType: String
      protected open get() {
         return "Missile"
      }


   protected open fun onDoneAssign(selected: Set<MissileId>, weapon: LaunchingItemWeaponType) {
      val var10000: LancingItemDataUpdateToServerMessage.Companion = LancingItemDataUpdateToServerMessage.Companion
      val var10001: TileUYK43_CD = this.getTileCD()
      var var10003: LaunchingItemWeaponType = weapon
      if (weapon !is LaunchingItemWeaponMissile) {
         var10003 = null
      }

      PacketHandlerASM.sendPacketServer(var10000.assign(var10001, selected, if (var10003 as LaunchingItemWeaponMissile != null)
               var10003 as LaunchingItemWeaponMissile.getMissileType()
               else
               null))
   }

   protected override fun onDoneSuspendOrSalvo(selected: Set<MissileId>) {
      PacketHandlerASM.sendPacketServer(LancingItemDataUpdateToServerMessage.Companion.salvo(this.getTileCD(), selected))
   }

   protected override fun onDoneCancel(selected: Set<MissileId>) {
      PacketHandlerASM.sendPacketServer(LancingItemDataUpdateToServerMessage.Companion.cancel(this.getTileCD(), selected))
   }

   protected override fun onDestroy(selected: Set<MissileId>) {
      PacketHandlerASM.sendPacketServer(LancingItemDataUpdateToServerMessage.Companion.destroy(this.getTileCD(), selected))
   }

   protected override fun onCleanUp() {
      PacketHandlerASM.sendPacketServer(LancingItemDataUpdateToServerMessage.Companion.clean(this.getTileCD()))
   }

   protected override fun onFire(recommendingOnly: Boolean) {
      if (recommendingOnly) {
         PacketHandlerASM.sendPacketServer(LancingItemDataUpdateToServerMessage.Companion.fireRecommendingOnly(this.getTileCD()))
      } else {
         PacketHandlerASM.sendPacketServer(LancingItemDataUpdateToServerMessage.Companion.fire(this.getTileCD()))
      }

      ToastAlert.INSTANCE.clearTiMode(GuiId.UYQ21EntryGui)
   }

   protected open fun onSmallButton(li: MissileLaunchingItem) {
      this.getTileCD().setActiveLiMissileId-S630tdw(li.getLiId().unbox-impl())
      val var10000: EntityClientPlayerMP = this.field_146297_k.field_71439_g
      KotlinUtil.openGui(var10000 as EntityPlayer, GuiId.WaypointSet, this.getTheWorld(), this.getTileF()
            .field_145851_c, this.getTileF()
            .field_145848_d, this.getTileF()
            .field_145849_e)
   }

   protected open fun getAssignableCount(weaponType: LaunchingItemWeaponType): Int {
      run label17@{
         var var10000: LaunchingItemWeaponType = weaponType
         if (weaponType !is LaunchingItemWeaponMissile) {
            var10000 = null
         }

         return if (var10000 as LaunchingItemWeaponMissile != null)
            this.getTileCD().getStackSize(var10000 as LaunchingItemWeaponMissile)
               - this.getAssignedCount(weaponType)
            else
            Integer.MAX_VALUE
         }
   }

   protected open fun getAssignedCount(weaponType: LaunchingItemWeaponType): Int {
      return SequencesKt.count(SequencesKt.filter(SequencesKt.filter(CollectionsKt.asSequence(this.getLiList()), { it: MissileLaunchingItem ->
                  return Intrinsics.areEqual(it.getLaunchingItemWeaponType(), weaponType)
               } as Function1),
            { it ->
               it.getPhase() === MissileLaunchItemPhase.Standby
            }))
   }

   protected open fun isCheckable(li: MissileLaunchingItem, forState: GuiState, weaponType: LaunchingItemWeaponType?): Boolean {
var var10000: Boolean
      when (UYQ21MissileLaunchSetGui$WhenMappings.$EnumSwitchMapping$0[forState.ordinal()]) {
         1 -> var10000 = assignEnablePhases.contains(li.getPhase())
               && (
                  weaponType == null
                     || weaponType.canUseFor(li)
               )
            2 -> var10000 = salvoEnablePhases.contains(li.getPhase())
         3 -> var10000 = cancelEnablePhases.contains(li.getPhase())
         4 -> var10000 = destroyEnablePhases.contains(li.getPhase())
         else -> var10000 = false
      }

      return var10000
   }

   protected open fun isSmallButtonEnabled(li: MissileLaunchingItem): Boolean {
      return Intrinsics.areEqual(li.getMissileType(), MissileType.TcTM)
         && li.getPhase().isBefore(MissileLaunchItemPhase.Launching)
      }

   protected open fun isRecommendingFire(li: MissileLaunchingItem): Boolean {
      return li.isRecommendingFire()
   }

   protected override fun isAssignEnabled(): Boolean {
      val `$this$any$iv`: java.lang.Iterable = this.getLiList()
      var var10000: Boolean
      if (`$this$any$iv` is java.util.Collection
         && `$this$any$iv` as java.util.Collection.isEmpty()) {
         var10000 = false
      } else {
         val var3: java.util.Iterator = `$this$any$iv`.iterator()

         while (true) {
            if (!var3.hasNext()) {
               var10000 = false
               break
            }

            if (assignEnablePhases.contains(var3.next() as MissileLaunchingItem.getPhase())) {
               var10000 = true
               break
            }
         }
      }

      return var10000
   }

   protected override fun isSuspendEnabled(): Boolean {
      val `$this$any$iv`: java.lang.Iterable = this.getLiList()
      var var10000: Boolean
      if (`$this$any$iv` is java.util.Collection
         && `$this$any$iv` as java.util.Collection.isEmpty()) {
         var10000 = false
      } else {
         val var3: java.util.Iterator = `$this$any$iv`.iterator()

         while (true) {
            if (!var3.hasNext()) {
               var10000 = false
               break
            }

            val it: MissileLaunchingItem = var3.next() as MissileLaunchingItem
            if (salvoEnablePhases.contains(it.getPhase())
               && Intrinsics.areEqual(it.getMissileType(), MissileType.SM2)) {
               var10000 = true
               break
            }
         }
      }

      return var10000
   }

   protected override fun isCancelEnabled(): Boolean {
      val `$this$any$iv`: java.lang.Iterable = this.getLiList()
      var var10000: Boolean
      if (`$this$any$iv` is java.util.Collection
         && `$this$any$iv` as java.util.Collection.isEmpty()) {
         var10000 = false
      } else {
         val var3: java.util.Iterator = `$this$any$iv`.iterator()

         while (true) {
            if (!var3.hasNext()) {
               var10000 = false
               break
            }

            if (cancelEnablePhases.contains(var3.next() as MissileLaunchingItem.getPhase())) {
               var10000 = true
               break
            }
         }
      }

      return var10000
   }

   protected override fun isDestroyEnabled(): Boolean {
      val `$this$any$iv`: java.lang.Iterable = this.getLiList()
      var var10000: Boolean
      if (`$this$any$iv` is java.util.Collection
         && `$this$any$iv` as java.util.Collection.isEmpty()) {
         var10000 = false
      } else {
         val var3: java.util.Iterator = `$this$any$iv`.iterator()

         while (true) {
            if (!var3.hasNext()) {
               var10000 = false
               break
            }

            if (destroyEnablePhases.contains(var3.next() as MissileLaunchingItem.getPhase())) {
               var10000 = true
               break
            }
         }
      }

      return var10000
   }

   protected override fun isCleanUpEnabled(): Boolean {
      val `$this$any$iv`: java.lang.Iterable = this.getLiList()
      var var10000: Boolean
      if (`$this$any$iv` is java.util.Collection
         && `$this$any$iv` as java.util.Collection.isEmpty()) {
         var10000 = false
      } else {
         val var3: java.util.Iterator = `$this$any$iv`.iterator()

         while (true) {
            if (!var3.hasNext()) {
               var10000 = false
               break
            }

            if (cleanUpEnablePhases.contains(var3.next() as MissileLaunchingItem.getPhase())) {
               var10000 = true
               break
            }
         }
      }

      return var10000
   }

   protected override fun isFireEnabled(): Boolean {
      val `$this$any$iv`: java.lang.Iterable = this.getLiList()
      var var10000: Boolean
      if (`$this$any$iv` is java.util.Collection
         && `$this$any$iv` as java.util.Collection.isEmpty()) {
         var10000 = false
      } else {
         val var3: java.util.Iterator = `$this$any$iv`.iterator()

         while (true) {
            if (!var3.hasNext()) {
               var10000 = false
               break
            }

            if (fireEnablePhases.contains(var3.next() as MissileLaunchingItem.getPhase())) {
               var10000 = true
               break
            }
         }
      }

      return var10000
   }

   init {
      Intrinsics.checkParameterIsNotNull(player, "player")
      Intrinsics.checkParameterIsNotNull(theWorld, "theWorld")
      Intrinsics.checkParameterIsNotNull(tileF, "tileF")
      super(player, theWorld, tileF)
      this.getButtonSuspend().displayText = "Salvo"
      val `$this$apply`: SimpleContainerGuiElement = this.getMainElements()
      val `$this$applyx`: NCustomGuiButtonPower = NCustomGuiButtonPower(Vec2D(78, 18), Vec2D(90, 9), "Weapon System", null, 8, null)
      `$this$applyx`.setOnClick(UYQ21MissileLaunchSetGui$$special$$inlined$apply$lambda$5(this))
      `$this$apply`.unaryPlus(`$this$applyx`)
      val `$this$applyxx`: NCustomGuiButtonWCSB = NCustomGuiButtonWCSB(Vec2D(70, 18), Vec2D(173, 9), "Target Number Set", null, 8, null)
      `$this$applyxx`.setOnClick(UYQ21MissileLaunchSetGui$$special$$inlined$apply$lambda$6(this))
      this.targetNumberSetButton = `$this$apply`.unaryPlus(`$this$applyxx`)
      val `$this$applyxxx`: NCustomGuiButtonWCSB = NCustomGuiButtonWCSB(Vec2D(70, 18), Vec2D(247, 9), "Target Entity Set", null, 8, null)
      `$this$applyxxx`.setOnClick(UYQ21MissileLaunchSetGui$$special$$inlined$apply$lambda$7(this))
      this.targetEntitySetButton = `$this$apply`.unaryPlus(`$this$applyxxx`)
      val `$this$applyxxxx`: NCustomGuiButtonWCSB = NCustomGuiButtonWCSB(Vec2D(70, 18), Vec2D(320, 9), "Target Pos Set", null, 8, null)
      `$this$applyxxxx`.setOnClick(UYQ21MissileLaunchSetGui$$special$$inlined$apply$lambda$8(this))
      this.targetPosSetButton = `$this$apply`.unaryPlus(`$this$applyxxxx`)
      val var38: UYQ21LaunchSetGuiBase.StockGuiElement = UYQ21LaunchSetGuiBase.StockGuiElement(55, 70, "Missile Stock")
      val `$this$applyxxxxx`: UYQ21LaunchSetGuiBase.StockGuiElement = var38
      var38.setOffset(Vec2D(15, 9))
      val `$this$forEachIndexed$iv`: java.lang.Iterable = CollectionsKt.listOf(
         "SM-2" to LaunchingItemWeaponMissile(MissileType.SM2),
         "ESSM" to LaunchingItemWeaponMissile(MissileType.ESSM),
         "TcTM" to LaunchingItemWeaponMissile(MissileType.TcTM),
         "VLA" to LaunchingItemWeaponMissile(MissileType.VLA)
      )
      var `index$iv`: Int = 0

      for (`item$iv` in `$this$forEachIndexed$iv`) {
         val var23: Int = `index$iv`++
         if (var23 < 0) {
            CollectionsKt.throwIndexOverflow()
         }

         val name: java.lang.String = (`item$iv` as Pair).component1() as java.lang.String
         val weapon: LaunchingItemWeaponMissile = (`item$iv` as Pair).component2() as LaunchingItemWeaponMissile
         `$this$applyxxxxx`.unaryPlus(TextGuiElement(name, 16777215, Vec2D(2, 6 + 12 * var23), null, 8, null))
         `$this$applyxxxxx`.unaryPlus(TextGuiElement(":", 16777215, Vec2D(26, 6 + 12 * var23), null, 8, null))
         var var78: Vec2D = Vec2D(37, 6 + 12 * var23)
         var var10005: TextAlign = TextAlign.Right
         `$this$applyxxxxx`.unaryPlus(TextGuiElement(this.getAssignableCountGetter(weapon), 16777215, var78, var10005))
         var78 = Vec2D(37, 6 + 12 * var23)
         var10005 = TextAlign.Left
         `$this$applyxxxxx`.unaryPlus(TextGuiElement(this.getAssignedCountGetter(weapon), 16777215, var78, var10005))
      }

      `$this$apply`.unaryPlus(var38)
      `$this$apply`.unaryPlus(ToastContainer(`$this$apply`.size, GuiId.UYQ21EntryGui))
   }

   public companion object {
      public final val assignEnablePhases: Set<MissileLaunchItemPhase>

      public final val salvoEnablePhases: Set<MissileLaunchItemPhase>

      public final val cancelEnablePhases: Set<MissileLaunchItemPhase>

      public final val destroyEnablePhases: Set<MissileLaunchItemPhase>

      public final val cleanUpEnablePhases: Set<MissileLaunchItemPhase>

      public final val fireEnablePhases: Set<MissileLaunchItemPhase>
   }
}
