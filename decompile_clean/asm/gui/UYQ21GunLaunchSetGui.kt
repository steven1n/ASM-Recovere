package com.gitlab.minecraft_defense_force.asm.gui

import com.gitlab.minecraft_defense_force.asm.enums.GunLaunchItemPhase
import com.gitlab.minecraft_defense_force.asm.gui.UYQ21LaunchSetGuiBase.GuiState
import com.gitlab.minecraft_defense_force.asm.gui.newGui.SimpleContainerGuiElement
import com.gitlab.minecraft_defense_force.asm.gui.newGui.TextAlign
import com.gitlab.minecraft_defense_force.asm.gui.newGui.TextGuiElement
import com.gitlab.minecraft_defense_force.asm.gui.newGui.buttons.NCustomGuiButtonOnOff
import com.gitlab.minecraft_defense_force.asm.gui.toastAlert.ToastAlert
import com.gitlab.minecraft_defense_force.asm.gui.toastAlert.ToastContainer
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.GunLIController
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.LIContainer
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.TileUYK43_CD
import com.gitlab.minecraft_defense_force.asm.machineI.uyq21.TileUYQ21
import com.gitlab.minecraft_defense_force.asm.network.PacketHandlerASM
import com.gitlab.minecraft_defense_force.asm.network.gunLi.GunLancingItemDataUpdateToServerMessage
import com.gitlab.minecraft_defense_force.asm.network.tileSync.PowerMessage
import com.gitlab.minecraft_defense_force.asm.toolStruct.GunLIId
import com.gitlab.minecraft_defense_force.asm.toolStruct.GunLaunchingItem
import com.gitlab.minecraft_defense_force.asm.toolStruct.IPowerGrayOut
import com.gitlab.minecraft_defense_force.asm.vector.Vec2D
import com.gitlab.minecraft_defense_force.asm.weapon.TileNavalGun
import com.gitlab.minecraft_defense_force.asm.weapon.WeaponType
import kotlin.jvm.functions.Function1
import kotlin.jvm.internal.Intrinsics
import net.minecraft.entity.player.EntityPlayer
import net.minecraft.world.World

public class UYQ21GunLaunchSetGui(player: EntityPlayer, theWorld: World, tileF: TileUYQ21) : UYQ21LaunchSetGuiBase<GunLaunchingItem, GunLIId, WeaponType> {
   public final val navalGunPowerButtons: Array<NCustomGuiButtonOnOff>

   private fun getGunTypeName(index: Int): String {
      val var10000: TileNavalGun = CollectionsKt.getOrNull(this.getTileCD().getTileNavGuns(), index) as TileNavalGun
      if (var10000 != null) {
         val var2: WeaponType = var10000.getThisWeaponType()
         if (var2 != null) {
            val var3: java.lang.String = var2.getGuiShortString()
            if (var3 != null) {
               return var3
            }
         }
      }

      return ""
   }

   private fun colonOrEmpty(index: Int): String {
      return if (CollectionsKt.getOrNull(this.getTileCD().getTileNavGuns(), index)
            != null)
         ":"
         else
         ""
      }

   private fun getGunCountString(index: Int): String {
      val var10000: TileNavalGun = CollectionsKt.getOrNull(this.getTileCD().getTileNavGuns(), index) as TileNavalGun
      if (var10000 != null) {
         val var2: java.lang.String = String.valueOf(var10000.getBulletStack())
         if (var2 != null) {
            return var2
         }
      }

      return ""
   }

   private fun onPowerChange(index: Int) {
      val power: TileNavalGun = this.getTileCD().getTileNavGuns().get(index) as TileNavalGun
      if (power.canChangePower()) {
         PacketHandlerASM.sendPacketServer(PowerMessage(power, !power.getPower()))
      }
   }

   protected override fun tick() {
      super.tick()
      var index: Int = 0

      for (var2 in this.navalGunPowerButtons.length..index) {
         val button: NCustomGuiButtonOnOff = this.navalGunPowerButtons[index]
         val power: TileNavalGun = CollectionsKt.getOrNull(this.getTileCD().getTileNavGuns(), index) as TileNavalGun
         if (power != null) {
            var var10001: TileNavalGun = power
            if (power !is IPowerGrayOut) {
               var10001 = null
            }

            button.setEnabled(var10001 as IPowerGrayOut == null
                  || var10001 as IPowerGrayOut.isPowerButtonEnabled())
            button.setPush(!power.canChangePower())
            button.setDisplayText(StringBuilder().append(power.getPowerName()).append(":").append(if (power.getPower()) "ON" else "OFF").toString())
            button.setVisible(true)
         } else {
            button.setVisible(false)
         }
      }
   }

   protected open val selectableWeaponTypes: List<WeaponType>
      protected open get() {
         return CollectionsKt.listOf(arrayOf(WeaponType.Oto76mm, WeaponType.Oto127mm, WeaponType.Mk45mod2, WeaponType.Mk45mod4))
      }


   protected open val liList: Collection<GunLaunchingItem>
      protected open get() {
         return this.getTileCD().getGunLI().getContainer().getListLaunchingItem()
      }


   protected open val smallButtonText: String
      protected open get() {
         return "Fire"
      }


   protected open val kindType: String
      protected open get() {
         return "Gun"
      }


   protected open fun onDoneAssign(selected: Set<GunLIId>, weapon: WeaponType) {
      PacketHandlerASM.sendPacketServer(GunLancingItemDataUpdateToServerMessage.Companion.assign(this.getTileCD(), selected, weapon))
   }

   protected override fun onDoneSuspendOrSalvo(selected: Set<GunLIId>) {
      PacketHandlerASM.sendPacketServer(GunLancingItemDataUpdateToServerMessage.Companion.suspend(this.getTileCD(), selected))
   }

   protected override fun onDoneCancel(selected: Set<GunLIId>) {
      PacketHandlerASM.sendPacketServer(GunLancingItemDataUpdateToServerMessage.Companion.cancel(this.getTileCD(), selected))
   }

   protected override fun onDestroy(selected: Set<GunLIId>) {
      throw IllegalStateException(
         "not implemented in Gun LI Gui".toString()
      ) as java.lang.Throwable
   }

   protected override fun onCleanUp() {
      PacketHandlerASM.sendPacketServer(GunLancingItemDataUpdateToServerMessage.Companion.clean(this.getTileCD()))
   }

   protected override fun onFire(recommendingOnly: Boolean) {
      PacketHandlerASM.sendPacketServer(GunLancingItemDataUpdateToServerMessage.Companion.fire(this.getTileCD()))
      ToastAlert.INSTANCE.clearTiMode(GuiId.UYQ21EntryGui)
   }

   protected open fun onSmallButton(li: GunLaunchingItem) {
      PacketHandlerASM.sendPacketServer(GunLancingItemDataUpdateToServerMessage.Companion.manualFire-8PijqIU(this.getTileF(), li.getGunLIId()))
   }

   protected open fun getAssignableCount(weaponType: WeaponType): Int {
var var10000: Int
      when (UYQ21GunLaunchSetGui$WhenMappings.$EnumSwitchMapping$0[weaponType.ordinal()]) {
         1 -> var10000 = 0
         2 -> var10000 = this.getTileCD().getAssignableGunCount(weaponType)
         3 -> var10000 = this.getTileCD().getAssignableGunCount(weaponType)
         4 -> var10000 = this.getTileCD().getAssignableGunCount(weaponType)
         else -> throw NoWhenBranchMatchedException()
      }

      return var10000
   }

   protected open fun getAssignedCount(weaponType: WeaponType): Int {
      return SequencesKt.count(SequencesKt.filter(SequencesKt.filter(CollectionsKt.asSequence(this.getLiList()), { it: GunLaunchingItem ->
                  return it.getWeaponType() === weaponType
               } as Function1),
            { it ->
               it.getPhase() === GunLaunchItemPhase.StandBy
            }))
   }

   protected open fun isCheckable(li: GunLaunchingItem, forState: GuiState, weaponType: WeaponType?): Boolean {
var var10000: Boolean
      when (UYQ21GunLaunchSetGui$WhenMappings.$EnumSwitchMapping$1[forState.ordinal()]) {
         1 -> var10000 = assignEnablePhases.contains(li.getPhase())
         2 -> var10000 = suspendEnablePhases.contains(li.getPhase())
         3 -> var10000 = cancelEnablePhases.contains(li.getPhase())
         4 -> throw IllegalStateException(
               "not implemented in Gun LI Gui".toString()
            ) as java.lang.Throwable
         else -> var10000 = false
      }

      return var10000
   }

   protected open fun isSmallButtonEnabled(li: GunLaunchingItem): Boolean {
      return smallButtonEnablePhases.contains(li.getPhase())
   }

   protected open fun isRecommendingFire(li: GunLaunchingItem): Boolean {
      return false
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

            if (assignEnablePhases.contains(var3.next() as GunLaunchingItem.getPhase())) {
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

            if (suspendEnablePhases.contains(var3.next() as GunLaunchingItem.getPhase())) {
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

            if (cancelEnablePhases.contains(var3.next() as GunLaunchingItem.getPhase())) {
               var10000 = true
               break
            }
         }
      }

      return var10000
   }

   protected override fun isDestroyEnabled(): Boolean {
      return false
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

            if (cleanUpEnablePhases.contains(var3.next() as GunLaunchingItem.getPhase())) {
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

            if (fireEnablePhases.contains(var3.next() as GunLaunchingItem.getPhase())) {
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
      this.getButtonDestroy().setVisible(false)
      this.getRecommendingOnly().setVisible(false)
      val `$this$apply`: SimpleContainerGuiElement = this.getMainElements()
      val var9: Byte = 2
      val var11: Array<NCustomGuiButtonOnOff> = arrayOfNulls(2)

      repeat(var9) { var12 ->
         var11[var12] = `$this$apply`.unaryPlus(
            NCustomGuiButtonOnOff(
               78, 18, Vec2D(90 + 110 * var12, 9), null, UYQ21GunLaunchSetGui$$special$$inlined$apply$lambda$4(var12, `$this$apply`, this), 8, null
            )
         )
      }

      this.navalGunPowerButtons = var11
      val var28: UYQ21LaunchSetGuiBase.StockGuiElement = UYQ21LaunchSetGuiBase.StockGuiElement(55, 39, "GunType/Bullet")
      val `$this$applyx`: UYQ21LaunchSetGuiBase.StockGuiElement = var28
      var28.setOffset(Vec2D(15, 9))
      var var36: Int = 0

      for (var21 in 2..var36) {
         `$this$applyx`.unaryPlus(
            TextGuiElement(
               UYQ21GunLaunchSetGui$$special$$inlined$apply$lambda$5(var36, `$this$applyx`, this), 16777215, Vec2D(2, 3 + 12 * var36), null, 8, null
            )
         )
         `$this$applyx`.unaryPlus(
            TextGuiElement(
               UYQ21GunLaunchSetGui$$special$$inlined$apply$lambda$6(var36, `$this$applyx`, this), 16777215, Vec2D(26, 3 + 12 * var36), null, 8, null
            )
         )
         val var46: Vec2D = Vec2D(40, 3 + 12 * var36)
         val var48: TextAlign = TextAlign.Right
         `$this$applyx`.unaryPlus(TextGuiElement(UYQ21GunLaunchSetGui$$special$$inlined$apply$lambda$7(var36, `$this$applyx`, this), 16777215, var46, var48))
      }

      `$this$apply`.unaryPlus(var28)
      `$this$apply`.unaryPlus(ToastContainer(`$this$apply`.size, GuiId.UYQ21EntryGui))
   }

   public companion object {
      public final val assignEnablePhases: Set<GunLaunchItemPhase>
      public final val cancelEnablePhases: Set<GunLaunchItemPhase>
      public final val cleanUpEnablePhases: Set<GunLaunchItemPhase>
      public final val fireEnablePhases: Set<GunLaunchItemPhase>
      public final val smallButtonEnablePhases: Set<GunLaunchItemPhase>
      public final val suspendEnablePhases: Set<GunLaunchItemPhase>
   }
}
