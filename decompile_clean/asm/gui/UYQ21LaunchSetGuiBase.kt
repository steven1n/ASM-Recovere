package com.gitlab.minecraft_defense_force.asm.gui

import com.gitlab.minecraft_defense_force.asm.ASMProxy
import com.gitlab.minecraft_defense_force.asm.ModAegisSystem
import com.gitlab.minecraft_defense_force.asm.gui.newGui.ContainerGuiElement
import com.gitlab.minecraft_defense_force.asm.gui.newGui.GuiContainerGuiElement
import com.gitlab.minecraft_defense_force.asm.gui.newGui.GuiElement
import com.gitlab.minecraft_defense_force.asm.gui.newGui.IconGuiElement
import com.gitlab.minecraft_defense_force.asm.gui.newGui.NBackGround
import com.gitlab.minecraft_defense_force.asm.gui.newGui.RadioButtonController
import com.gitlab.minecraft_defense_force.asm.gui.newGui.ScrollGuiElement
import com.gitlab.minecraft_defense_force.asm.gui.newGui.SimpleContainerGuiElement
import com.gitlab.minecraft_defense_force.asm.gui.newGui.SimpleSingleChildGuiElement
import com.gitlab.minecraft_defense_force.asm.gui.newGui.TextAlign
import com.gitlab.minecraft_defense_force.asm.gui.newGui.TextGuiElement
import com.gitlab.minecraft_defense_force.asm.gui.newGui.buttons.NCustomGuiButtonCircle
import com.gitlab.minecraft_defense_force.asm.gui.newGui.buttons.NCustomGuiButtonFire
import com.gitlab.minecraft_defense_force.asm.gui.newGui.buttons.NCustomGuiButtonSelect
import com.gitlab.minecraft_defense_force.asm.gui.newGui.buttons.NCustomGuiButtonWCSB
import com.gitlab.minecraft_defense_force.asm.gui.newGui.buttons.NGuiButton
import com.gitlab.minecraft_defense_force.asm.gui.radarGui.NRadarGuiElement
import com.gitlab.minecraft_defense_force.asm.gui.toastAlert.ToastAlert
import com.gitlab.minecraft_defense_force.asm.gui.toastAlert.ToastContainer
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.TileUYK43_CD
import com.gitlab.minecraft_defense_force.asm.machineI.uyq21.TileUYQ21
import com.gitlab.minecraft_defense_force.asm.missile.MissileTarget
import com.gitlab.minecraft_defense_force.asm.missile.MissileTargetEntityClient
import com.gitlab.minecraft_defense_force.asm.missile.MissileTargetEntityServer
import com.gitlab.minecraft_defense_force.asm.missile.MissileTargetPosition
import com.gitlab.minecraft_defense_force.asm.network.PacketHandlerASM
import com.gitlab.minecraft_defense_force.asm.network.tileSync.PowerMessage
import com.gitlab.minecraft_defense_force.asm.radarEntity.client.ClientEntityRadarAccess
import com.gitlab.minecraft_defense_force.asm.radarEntity.client.ClientRadarEntityData
import com.gitlab.minecraft_defense_force.asm.vector.Vec2D
import com.gitlab.minecraft_defense_force.asm.vector.Vec3D
import java.util.ArrayList
import java.util.LinkedHashMap
import java.util.Map.Entry
import kotlin.jvm.internal.Intrinsics
import kotlin.jvm.internal.TypeIntrinsics
import net.minecraft.entity.player.EntityPlayer
import net.minecraft.util.ResourceLocation
import net.minecraft.world.World

public abstract class UYQ21LaunchSetGuiBase<LaunchingItem extends ILaunchingItemGuiInfo<LIId>, LIId, WeaponType extends IColoredText> : GuiContainerGuiElement {
   public final val guiSize: Vec2D
   protected final val containerImpl: SimpleContainerGuiElement
   protected final val tileCD: TileUYK43_CD
   protected final val mainElements: SimpleContainerGuiElement
   protected final val powerButton: NGuiButton
   private final val actionRadio: RadioButtonController<com.gitlab.minecraft_defense_force.asm.gui.UYQ21LaunchSetGuiBase.GuiState>
   protected final val buttonAssign: NCustomGuiButtonWCSB
   protected final val buttonSuspend: NCustomGuiButtonWCSB
   protected final val buttonCancel: NCustomGuiButtonWCSB
   protected final val buttonDestroy: NCustomGuiButtonWCSB
   protected final val buttonCleanUp: NCustomGuiButtonWCSB
   protected final val fireButton: NCustomGuiButtonFire
   protected final val doneButton: NCustomGuiButtonCircle
   protected final val guiElements: MutableList<com.gitlab.minecraft_defense_force.asm.gui.UYQ21LaunchSetGuiBase.LaunchingItemGuiElement>
   protected final val recommendingOnly: SimpleContainerGuiElement
   protected final val recommendingOnlyButton: NCustomGuiButtonSelect
   protected final val weaponSelectDisplay: SimpleContainerGuiElement
   protected final val assignButtons: MutableMap<Any, NGuiButton>
   private final var launchingItemWeaponType: Any?

   private final var state: com.gitlab.minecraft_defense_force.asm.gui.UYQ21LaunchSetGuiBase.GuiState
      private final get() {
         return this.actionRadio.getValue() as UYQ21LaunchSetGuiBase.GuiState
      }

      private final set(value) {
         val old: UYQ21LaunchSetGuiBase.GuiState = this.actionRadio.getValue() as UYQ21LaunchSetGuiBase.GuiState
         this.state = value
         this.actionRadio.setValue(value)
         if (old != value) {
            this.onChangeState(value)
         }
      }


   private final val launchingItemGuiElements: MutableMap<Any, com.gitlab.minecraft_defense_force.asm.gui.UYQ21LaunchSetGuiBase.LaunchingItemGuiElement>
   protected final val theWorld: World
   protected final val tileF: TileUYQ21
   @JvmStatic
   private ResourceLocation recommendIcon = ResourceLocation("aegissystemmod", "textures/gui_symbol/recommend-icon.png");
   @JvmStatic
   public UYQ21LaunchSetGuiBase.Companion Companion = UYQ21LaunchSetGuiBase.Companion(null);

   protected abstract val liList: Collection<Any>

   protected abstract val selectableWeaponTypes: List<Any>

   protected abstract val smallButtonText: String

   protected abstract val kindType: String

   public fun getAssignableCountGetter(weaponType: Any): () -> String {
      return {
         return String.valueOf(UYQ21LaunchSetGuiBase.this.getAssignableCount(weaponType))
      } as () -> java.lang.String
   }

   public fun getAssignedCountGetter(weaponType: Any): () -> String {
      return {
         val assignedCount: Int = UYQ21LaunchSetGuiBase.this.getAssignedCount(weaponType)
         return if (assignedCount == 0)
            ""
            else
            StringBuilder().append('(').append(assignedCount).append(')').toString()
         } as () -> java.lang.String
   }

   private fun onChangeState(value: com.gitlab.minecraft_defense_force.asm.gui.UYQ21LaunchSetGuiBase.GuiState) {
      this.powerButton.setVisible(value === UYQ21LaunchSetGuiBase.GuiState.Off)
      this.mainElements.setVisible(value != UYQ21LaunchSetGuiBase.GuiState.Off)
      this.weaponSelectDisplay.setVisible(value === UYQ21LaunchSetGuiBase.GuiState.AssignSelectingWeapon)
      val `$this$mapTo$iv$iv`: java.util.Map = this.launchingItemGuiElements
      val `destination$iv$iv`: java.util.Collection = ArrayList(
         this.launchingItemGuiElements.size()
      )
      val var9: java.util.Iterator = `$this$mapTo$iv$iv`.entrySet().iterator()

      while (var9.hasNext()) {
         var9.next() as Entry.getValue() as UYQ21LaunchSetGuiBase.LaunchingItemGuiElement.setChecked(false)
         `destination$iv$iv`.add(Unit.INSTANCE)
      }

      this.buttonAssign.setDisplayText("Assign")
      when (UYQ21LaunchSetGuiBase$WhenMappings.$EnumSwitchMapping$0[value.ordinal()]) {
         1 -> this.doneButton.setVisible(false)
         2 -> this.doneButton.setVisible(false)
         3 -> this.doneButton.setVisible(false)
         4 -> this.doneButton.setVisible(true)
         5 -> this.doneButton.setVisible(true)
         6 -> this.doneButton.setVisible(true)
         7 -> this.doneButton.setVisible(true)
         else -> {}
      }
   }

   private fun onPowerButton() {
      PacketHandlerASM.sendPacketServer(PowerMessage(this.tileF, true))
   }

   private fun onCleanUpClicked() {
      this.onCleanUp()
   }

   private fun onFireClicked() {
      this.onFire(this.recommendingOnlyButton.getPush())
      ToastAlert.INSTANCE.clearTiMode(GuiId.UYQ21EntryGui)
   }

   private final val selectedIDs: Set<Any>
      private final get() {
         return SequencesKt.toSet(SequencesKt.map(SequencesKt.filter(CollectionsKt.asSequence(this.guiElements), { it ->
                     it.getChecked()
                  }),
               { it ->
                  it.getLi().getLiId()
               }))
      }


   private fun onDone() {
      when (UYQ21LaunchSetGuiBase$WhenMappings.$EnumSwitchMapping$1[this.state.ordinal()]) {
         1, 2, 3 -> throw IllegalStateException(
               "unsupported state for button done.".toString()
            ) as java.lang.Throwable
         4 -> {
            val var10001: java.util.Set = this.selectedIDs
            if (this.launchingItemWeaponType == null) {
               Intrinsics.throwNpe()
            }

            this.onDoneAssign(var10001, this.launchingItemWeaponType)
            break
         }
         5 -> this.onDoneSuspendOrSalvo(this.selectedIDs)
         6 -> this.onDoneCancel(this.selectedIDs)
         7 -> this.onDestroy(this.selectedIDs)
         else -> {}
      }

      this.state = UYQ21LaunchSetGuiBase.GuiState.None
   }

   private fun selectAssign(type: Any) {
      this.buttonAssign.setDisplayText(type.getGuiString())
      this.launchingItemWeaponType = (WeaponType)type
      this.state = UYQ21LaunchSetGuiBase.GuiState.AssignSelectingItem
   }

   protected override fun tick() {
      super.tick()
      if (this.tileF.getPower()) {
         if (this.state === UYQ21LaunchSetGuiBase.GuiState.Off) {
            this.state = UYQ21LaunchSetGuiBase.GuiState.None
         }
      } else {
         this.state = UYQ21LaunchSetGuiBase.GuiState.Off
      }

      this.guiElements.clear()
      val `$this$forEachIndexed$iv`: java.lang.Iterable = this.getLiList()
      var weapon: Int = 0
      val assignButton: java.util.Iterator = `$this$forEachIndexed$iv`.iterator()

      while (assignButton.hasNext()) {
         val `item$iv`: Any = assignButton.next()
         val var6: Int = weapon++
         if (var6 < 0) {
            CollectionsKt.throwIndexOverflow()
         }

         val launchingItem: ILaunchingItemGuiInfo = `item$iv` as ILaunchingItemGuiInfo
         val var12: java.util.Collection = this.guiElements
         val var13: UYQ21LaunchSetGuiBase.LaunchingItemGuiElement = this.getLaunchingItemGuiElementFor((LaunchingItem)launchingItem)
         var13.setLi(launchingItem)
         var13.setOffset(Vec2D(0, var6 * 14))
         var12.add(var13)
      }

      val var19: java.util.Iterator = this.assignButtons.entrySet().iterator()

      while (var19.hasNext()) {
         val var18: Entry = var19.next() as Entry
         var18.getValue() as NGuiButton.setEnabled(this.getAssignableCount(var18.getKey() as IColoredText)
               > 0)
      }

      this.buttonAssign.setEnabled(this.isAssignEnabled())
      this.buttonSuspend.setEnabled(this.isSuspendEnabled())
      this.buttonCancel.setEnabled(this.isCancelEnabled())
      this.buttonDestroy.setEnabled(this.isDestroyEnabled())
      this.buttonCleanUp.setEnabled(this.isCleanUpEnabled())
      this.fireButton.setEnabled(this.isFireEnabled())
   }

   private fun getLaunchingItemGuiElementFor(gunLaunchingItem: Any): com.gitlab.minecraft_defense_force.asm.gui.UYQ21LaunchSetGuiBase.LaunchingItemGuiElement {
      val `$this$getOrPut$iv`: java.util.Map = this.launchingItemGuiElements
      val `key$iv`: Any = gunLaunchingItem.getLiId()
      val `value$iv`: Any = `$this$getOrPut$iv`.get(`key$iv`)
      val var10000: Any
      if (`value$iv` == null) {
         val `answer$iv`: Any = UYQ21LaunchSetGuiBase.LaunchingItemGuiElement((LaunchingItem)gunLaunchingItem)
         `$this$getOrPut$iv`.put(`key$iv`, `answer$iv`)
         var10000 = `answer$iv`
      } else {
         var10000 = `value$iv`
      }

      return var10000 as UYQ21LaunchSetGuiBase.LaunchingItemGuiElement
   }

   open fun func_73868_f(): Boolean {
      false
   }

   protected abstract fun onDoneAssign(selected: Set<Any>, weapon: Any) {
   }

   protected abstract fun onDoneSuspendOrSalvo(selected: Set<Any>) {
   }

   protected abstract fun onDoneCancel(selected: Set<Any>) {
   }

   protected abstract fun onDestroy(selected: Set<Any>) {
   }

   protected abstract fun onCleanUp() {
   }

   protected abstract fun onFire(recommendingOnly: Boolean) {
   }

   protected abstract fun onSmallButton(li: Any) {
   }

   protected abstract fun getAssignableCount(weaponType: Any): Int {
   }

   protected abstract fun getAssignedCount(weaponType: Any): Int {
   }

   protected abstract fun isCheckable(li: Any, forState: com.gitlab.minecraft_defense_force.asm.gui.UYQ21LaunchSetGuiBase.GuiState, weaponType: Any?): Boolean {
   }

   protected abstract fun isSmallButtonEnabled(li: Any): Boolean {
   }

   protected abstract fun isRecommendingFire(li: Any): Boolean {
   }

   protected abstract fun isAssignEnabled(): Boolean {
   }

   protected abstract fun isSuspendEnabled(): Boolean {
   }

   protected abstract fun isCancelEnabled(): Boolean {
   }

   protected abstract fun isDestroyEnabled(): Boolean {
   }

   protected abstract fun isCleanUpEnabled(): Boolean {
   }

   protected abstract fun isFireEnabled(): Boolean {
   }

   open fun UYQ21LaunchSetGuiBase(player: EntityPlayer, theWorld: World, tileF: TileUYQ21) {
      Intrinsics.checkParameterIsNotNull(player, "player")
      Intrinsics.checkParameterIsNotNull(theWorld, "theWorld")
      Intrinsics.checkParameterIsNotNull(tileF, "tileF")
      super(ContainerLaunchingItem(player, theWorld, tileF.tileCD))
      this.theWorld = theWorld
      this.tileF = tileF
      this.guiSize = Vec2D(400, 216)
      this.containerImpl = SimpleContainerGuiElement(this.guiSize)
      val var10001: TileUYK43_CD = this.tileF.tileCD
      if (var10001 == null) {
         throw IllegalArgumentException("tileCD is null") as java.lang.Throwable
      } else {
         this.tileCD = var10001
         this.mainElements = SimpleContainerGuiElement(this.guiSize)
         this.assignButtons = LinkedHashMap<>()
         val `$this$apply`: SimpleContainerGuiElement = this.containerImpl
         this.containerImpl.setBackGroundColor(0)
         val `$this$applyx`: NGuiButton = NGuiButton(40, Vec2D(170, 106), "Power On", null, 8, null)
         `$this$applyx`.setOnClick(UYQ21LaunchSetGuiBase$1$1$1(this))
         this.powerButton = `$this$apply`.unaryPlus(`$this$applyx`)
         val var51: SimpleContainerGuiElement = this.mainElements
         val `$this$applyxx`: SimpleContainerGuiElement = this.mainElements
         val `$this$applyxxx`: RadioButtonController = RadioButtonController(UYQ21LaunchSetGuiBase.GuiState.None, false, true, 2, null)
         `$this$applyxxx`.value = UYQ21LaunchSetGuiBase.GuiState.AssignSelectingItem
         this.buttonAssign = `$this$applyxx`.unaryPlus(
            `$this$applyxxx`.addAsRadio(
               NCustomGuiButtonWCSB(Vec2D(55, 15), Vec2D(15, 82), "Assign", null, 8, null), UYQ21LaunchSetGuiBase.GuiState.AssignSelectingWeapon
            )
         )
         this.buttonSuspend = `$this$applyxx`.unaryPlus(
            `$this$applyxxx`.addAsRadio(
               NCustomGuiButtonWCSB(Vec2D(55, 15), Vec2D(15, 99), "Suspend", null, 8, null), UYQ21LaunchSetGuiBase.GuiState.SuspendOrSalvoSelectingItem
            )
         )
         this.buttonCancel = `$this$applyxx`.unaryPlus(
            `$this$applyxxx`.addAsRadio(
               NCustomGuiButtonWCSB(Vec2D(55, 15), Vec2D(15, 116), "Cancel", null, 8, null), UYQ21LaunchSetGuiBase.GuiState.CancelSelectingItem
            )
         )
         this.buttonDestroy = `$this$applyxx`.unaryPlus(
            `$this$applyxxx`.addAsRadio(
               NCustomGuiButtonWCSB(Vec2D(55, 15), Vec2D(15, 133), "Desctroy", null, 8, null), UYQ21LaunchSetGuiBase.GuiState.DestroySelectingItem
            )
         )
         `$this$applyxxx`.onChanged.subscribe(UYQ21LaunchSetGuiBase$1$2$1$1(this))
         this.actionRadio = `$this$applyxxx`
         val `$this$applyxxxx`: NCustomGuiButtonWCSB = NCustomGuiButtonWCSB(Vec2D(55, 15), Vec2D(15, 150), "Clean up", null, 8, null)
         `$this$applyxxxx`.setOnClick(UYQ21LaunchSetGuiBase$1$2$2$1(this))
         this.buttonCleanUp = `$this$applyxx`.unaryPlus(`$this$applyxxxx`)
         val `$this$applyxxxxx`: NCustomGuiButtonFire = NCustomGuiButtonFire(Vec2D(47, 24), Vec2D(20, 181), "fire!", null, 8, null)
         `$this$applyxxxxx`.setOnClick(UYQ21LaunchSetGuiBase$1$2$3$1(this))
         this.fireButton = `$this$applyxx`.unaryPlus(`$this$applyxxxxx`)
         val `$this$applyxxxxxx`: NCustomGuiButtonCircle = NCustomGuiButtonCircle(12.5, Vec2D(87, 193), "Done", null, 8, null)
         `$this$applyxxxxxx`.setPush(true)
         `$this$applyxxxxxx`.setOnClick(UYQ21LaunchSetGuiBase$1$2$4$1(this))
         this.doneButton = `$this$applyxx`.unaryPlus(`$this$applyxxxxxx`)
         val `$this$applyxxxxxxx`: SimpleContainerGuiElement = SimpleContainerGuiElement(Vec2D(325, 147))
         `$this$applyxxxxxxx`.setOffset(Vec2D(75, 30))
         `$this$applyxxxxxxx`.unaryPlus(TextGuiElement("Target\nIcon", 16777215, Vec2D(28, 2), TextAlign.Center))
         `$this$applyxxxxxxx`.unaryPlus(TextGuiElement("Track\nNumber", 16777215, Vec2D(64, 2), TextAlign.Center))
         `$this$applyxxxxxxx`.unaryPlus(TextGuiElement("Target Spot", 16777215, Vec2D(138, 2), TextAlign.Center))
         `$this$applyxxxxxxx`.unaryPlus(TextGuiElement("x", 16777215, Vec2D(103, 11), TextAlign.Center))
         `$this$applyxxxxxxx`.unaryPlus(TextGuiElement("y", 16777215, Vec2D(138, 11), TextAlign.Center))
         `$this$applyxxxxxxx`.unaryPlus(TextGuiElement("z", 16777215, Vec2D(174, 11), TextAlign.Center))
         `$this$applyxxxxxxx`.unaryPlus(TextGuiElement("Recommend\nFire", 16777215, Vec2D(199, 2), TextAlign.Center))
         val var189: Vec2D = Vec2D(235, 2)
         val var10005: TextAlign = TextAlign.Center
         `$this$applyxxxxxxx`.unaryPlus(TextGuiElement("Kind of\n${this.kindType}", 16777215, var189, var10005))
         `$this$applyxxxxxxx`.unaryPlus(TextGuiElement("State", 16777215, Vec2D(273, 7), TextAlign.Center))
         var `$this$applyxxxxxxxx`: SimpleSingleChildGuiElement = SimpleSingleChildGuiElement(Vec2D(174, 1))
         `$this$applyxxxxxxxx`.setBackGroundColor(16777215)
         `$this$applyxxxxxxxx`.setOffset(Vec2D(14, 25))
         `$this$applyxxxxxxx`.unaryPlus(`$this$applyxxxxxxxx`)
         `$this$applyxxxxxxxx` = SimpleSingleChildGuiElement(Vec2D(90, 1))
         `$this$applyxxxxxxxx`.setBackGroundColor(16777215)
         `$this$applyxxxxxxxx`.setOffset(Vec2D(210, 25))
         `$this$applyxxxxxxx`.unaryPlus(`$this$applyxxxxxxxx`)
         val `$this$applyxxxxxxxxx`: ScrollGuiElement = ScrollGuiElement(Vec2D(325, 119))
         `$this$applyxxxxxxxxx`.setOffset(Vec2D(0, 28))
         val var182: java.util.List = `$this$applyxxxxxxxxx`.elements
         if (var182 == null) {
            throw TypeCastException(
               "null cannot be cast to non-null type kotlin.collections.MutableList<com.gitlab.minecraft_defense_force.asm.gui.UYQ21LaunchSetGuiBase<LaunchingItem, LIId, WeaponType>.LaunchingItemGuiElement>"
            )
         } else {
            this.guiElements = TypeIntrinsics.asMutableList(var182)
            `$this$applyxxxxxxx`.unaryPlus(`$this$applyxxxxxxxxx`)
            `$this$applyxx`.unaryPlus(`$this$applyxxxxxxx`)
            val `$this$applyxxxxxxxxxx`: SimpleContainerGuiElement = SimpleContainerGuiElement(Vec2D(70, 14))
            `$this$applyxxxxxxxxxx`.setOffset(Vec2D(10, 165))
            `$this$applyxxxxxxxxxx`.unaryPlus(TextGuiElement("Recommend Only", 16777215, Vec2D(13, 3), null, 8, null))
            val `$this$applyxxxxxxxxxxx`: NCustomGuiButtonSelect = NCustomGuiButtonSelect(Vec2D(8, 8), Vec2D(2, 3), null, null, 12, null)
            `$this$applyxxxxxxxxxxx`.setOnClick(UYQ21LaunchSetGuiBase$1$2$6$1$1(`$this$applyxxxxxxxxxxx`))
            this.recommendingOnlyButton = `$this$applyxxxxxxxxxx`.unaryPlus(`$this$applyxxxxxxxxxxx`)
            this.recommendingOnly = `$this$applyxx`.unaryPlus(`$this$applyxxxxxxxxxx`)
            val var63: SimpleContainerGuiElement = SimpleContainerGuiElement(Vec2D(130, 150))
            val `$this$applyxxxxxxxxxxxx`: SimpleContainerGuiElement = var63
            var63.setOffset(Vec2D(140, 46))
            var63.unaryPlus(NBackGround(130, 150))
            val var117: java.util.List = this.selectableWeaponTypes
            val var131: java.lang.Iterable = var117
            var var161: Int = 0

            for (var171 in var131) {
               val var176: Int = var161++
               if (var176 < 0) {
                  CollectionsKt.throwIndexOverflow()
               }

               val weaponType: IColoredText = var171 as IColoredText
               val `$this$applyxxxxxxxxxxxxx`: NGuiButton = NGuiButton(75, Vec2D(25, 25 * var176 + 15), (var171 as IColoredText).guiString, null, 8, null)
               `$this$applyxxxxxxxxxxxxx`.setOnClick(
                  UYQ21LaunchSetGuiBase$$special$$inlined$apply$lambda$5(var171 as IColoredText, `$this$applyxxxxxxxxxxxx`, this)
               )
               this.assignButtons.put((WeaponType)weaponType, `$this$applyxxxxxxxxxxxxx`)
               `$this$applyxxxxxxxxxxxx`.unaryPlus(`$this$applyxxxxxxxxxxxxx`)
            }

            var var132: Int = var117.size()

            // $VF: Unable to resugar Kotlin loop from Java for loop
            val var147: Byte = 4
            while (true) {
               if (var132 <= var147) break
               val `$this$applyxxxxxxxxxxxxx`: NGuiButton = NGuiButton(75, Vec2D(25, 115), "Reserved$var132", null, 8, null)
               `$this$applyxxxxxxxxxxxxx`.setEnabled(false)
               `$this$applyxxxxxxxxxxxxx`.setOnClick(UYQ21LaunchSetGuiBase$$special$$inlined$apply$lambda$2(var132))
               `$this$applyxxxxxxxxxxxx`.unaryPlus(`$this$applyxxxxxxxxxxxxx`)

               var132++
            }

            this.weaponSelectDisplay = `$this$applyxx`.unaryPlus(var63)
            `$this$apply`.unaryPlus(var51)
            `$this$apply`.unaryPlus(ToastContainer(`$this$apply`.size, GuiId.UYQ21EntryGui))
            this.state = UYQ21LaunchSetGuiBase.GuiState.None
            this.launchingItemGuiElements = LinkedHashMap<>()
            if (this.tileCD.terminalPos == null) {
               this.tileCD
                  .setTerminalPos(
                     (double)(this.tileCD.field_145851_c + 50000), (double)(this.tileCD.field_145848_d + 20000), (double)this.tileCD.field_145849_e
                  )
               }

            this.state = if (this.tileF.power) UYQ21LaunchSetGuiBase.GuiState.None else UYQ21LaunchSetGuiBase.GuiState.Off
            this.weaponSelectDisplay.setVisible(false)
         }
      }
   }

   public companion object

   protected enum class GuiState {
      Off,
      None,
      AssignSelectingWeapon,
      AssignSelectingItem,
      SuspendOrSalvoSelectingItem,
      CancelSelectingItem,
      DestroySelectingItem;
   }

   public inner class LaunchingItemGuiElement(li: Any) : ContainerGuiElement {
      private final val checkBox: NCustomGuiButtonSelect
      public open val size: Vec2D
      private final val targetIcon: IconGuiElement
      private final val recommend: IconGuiElement
      private final val weapon: TextGuiElement
      private final val status: TextGuiElement
      private final val smallButton: NGuiButton
      private final var recommendFireCounter: Int

      public final var trNo: Int?
         internal set

      public final var pos: Vec3D?
         internal set

      public final var li: Any
         internal set

      public final var checked: Boolean
         public final get() {
            return this.checkBox.getPush()
         }

         public final set(value) {
            this.checkBox.setPush(value)
         }


      private fun getTrackNo(): String {
         val var1: java.lang.String = if (this.trNo != null)
            String.valueOf(this.trNo.intValue())
            else
            null
            var var10000: java.lang.String = var1
         if (var1 == null) {
            var10000 = ""
         }

         return var10000
      }

      private fun getPosX(): String {
         val var1: java.lang.String = if (this.pos != null)
            String.valueOf((int)this.pos.x)
            else
            null
            var var10000: java.lang.String = var1
         if (var1 == null) {
            var10000 = ""
         }

         return var10000
      }

      private fun getPosY(): String {
         val var1: java.lang.String = if (this.pos != null)
            String.valueOf((int)this.pos.y)
            else
            null
            var var10000: java.lang.String = var1
         if (var1 == null) {
            var10000 = ""
         }

         return var10000
      }

      private fun getPosZ(): String {
         val var1: java.lang.String = if (this.pos != null)
            String.valueOf((int)this.pos.z)
            else
            null
            var var10000: java.lang.String = var1
         if (var1 == null) {
            var10000 = ""
         }

         return var10000
      }

      private fun getLostOrEmpty(): String {
         return if (this.pos == null) "Lost" else ""
      }

      protected override fun tickInternal(mouseAt: Vec2D?) {
         super.tickInternal(mouseAt)
         this.checkBox.setVisible(UYQ21LaunchSetGuiBase.this.isCheckable(this.li, UYQ21LaunchSetGuiBase.access$getState$p(UYQ21LaunchSetGuiBase.this), UYQ21LaunchSetGuiBase.access$getLaunchingItemWeaponType$p(UYQ21LaunchSetGuiBase.this)))
         val target: MissileTarget = this.li.getTarget()
         val var14: ResourceLocation
         if (target is MissileTargetPosition) {
            this.pos = target as MissileTargetPosition.getTarget()
            this.trNo = null as Int
            var14 = null as ResourceLocation
         } else {
            if (target !is MissileTargetEntityClient) {
               if (target is MissileTargetEntityServer) {
                  throw IllegalStateException(
                     "only for client".toString()
                  ) as java.lang.Throwable
               }

               throw NoWhenBranchMatchedException()
            }

            val entityData: ClientRadarEntityData = ModAegisSystem.Companion.getProxy().getRadarData().getEntityDataFromTrack(target as MissileTargetEntityClient.getTarget().getTrNo())
            this.pos = if (entityData != null)
               entityData.getEntityPos()
               else
               null
               this.trNo = if (entityData != null)
               Integer.valueOf(entityData.getTrNo())
               else
               null
               var14 = if (entityData != null)
               NRadarGuiElement.Companion.getRadarIcon(entityData)
               else
               null
            }

         if (var14 == null) {
            this.targetIcon.setVisible(false)
         } else {
            this.targetIcon.setTexture(var14)
         }

         var var20: TextGuiElement = this.weapon
         var var10001: IColoredText = this.li.getWeaponName()
         var20.setColor(if (var10001 != null) var10001.getColor() else 0)
         var20 = this.weapon
         var10001 = this.li.getWeaponName()
         val var15: java.lang.String = if (var10001 != null)
            var10001.getGuiString()
            else
            null
            var var22: java.lang.String = var15
         if (var15 == null) {
            var22 = ""
         }

         var20.setText(var22)
         this.status.setColor(this.li.getStatusName().getColor())
         this.status.setText(this.li.getStatusName().getGuiString())
         if (UYQ21LaunchSetGuiBase.this.isRecommendingFire(this.li)) {
            this.recommend.setVisible(this.recommendFireCounter < 12)
            val var16: Int = this.recommendFireCounter++
            if (this.recommendFireCounter == 20) {
               this.recommendFireCounter = 0
            }
         } else {
            this.recommendFireCounter = 0
            this.recommend.setVisible(false)
         }

         this.smallButton.setVisible(UYQ21LaunchSetGuiBase.this.isSmallButtonEnabled(this.li))
      }

      private fun onClickCheckBox() {
         if (this.checkBox.getPush()) {
            this.checkBox.setPush(false)
         } else {
            val weaponType: IColoredText = UYQ21LaunchSetGuiBase.access$getLaunchingItemWeaponType$p(UYQ21LaunchSetGuiBase.this)
            if (weaponType == null) {
               this.checkBox.setPush(true)
            } else if (UYQ21LaunchSetGuiBase.this.getAssignableCount(weaponType)
               > UYQ21LaunchSetGuiBase.access$getSelectedIDs$p(UYQ21LaunchSetGuiBase.this).size()) {
               this.checkBox.setPush(true)
            }
         }
      }

      private fun onEditClicked() {
         UYQ21LaunchSetGuiBase.this.onSmallButton(this.li)
      }

      init {
         Intrinsics.checkParameterIsNotNull(li, "li")
         super()
         this.li = (LaunchingItem)li
         this.size = Vec2D(317, 14)
         val self: UYQ21LaunchSetGuiBase.LaunchingItemGuiElement = this
         val var4: NCustomGuiButtonSelect = NCustomGuiButtonSelect(Vec2D(8, 8), Vec2D(2, 3), null, null, 12, null)
         self.addElement(var4)
         var4.setOnClick(UYQ21LaunchSetGuiBase$LaunchingItemGuiElement$1$1(self))
         this.checkBox = var4
         val `$this$applyx`: IconGuiElement = IconGuiElement(Vec2D(8, 8), Vec2D(24, 3), UYQ21LaunchSetGuiBase.recommendIcon, false, 8, null)
         self.addElement(`$this$applyx`)
         this.targetIcon = `$this$applyx`
         var var107: Vec2D = Vec2D(64, 3)
         var var113: TextAlign = TextAlign.Center
         self.addElement(
            TextGuiElement(
               {
                  return LaunchingItemGuiElement.access$getTrackNo(this.receiver as UYQ21LaunchSetGuiBase.LaunchingItemGuiElement)
               } as () -> java.lang.String,
               16777215,
               var107,
               var113
            )
         )
         var107 = Vec2D(103, 3)
         var113 = TextAlign.Center
         self.addElement(
            TextGuiElement(
               {
                  return LaunchingItemGuiElement.access$getPosX(this.receiver as UYQ21LaunchSetGuiBase.LaunchingItemGuiElement)
               } as () -> java.lang.String,
               16777215,
               var107,
               var113
            )
         )
         var107 = Vec2D(138, 3)
         var113 = TextAlign.Center
         self.addElement(
            TextGuiElement(
               {
                  return LaunchingItemGuiElement.access$getPosY(this.receiver as UYQ21LaunchSetGuiBase.LaunchingItemGuiElement)
               } as () -> java.lang.String,
               16777215,
               var107,
               var113
            )
         )
         var107 = Vec2D(174, 3)
         var113 = TextAlign.Center
         self.addElement(
            TextGuiElement(
               {
                  return LaunchingItemGuiElement.access$getPosZ(this.receiver as UYQ21LaunchSetGuiBase.LaunchingItemGuiElement)
               } as () -> java.lang.String,
               16777215,
               var107,
               var113
            )
         )
         var107 = Vec2D(138, 3)
         var113 = TextAlign.Center
         self.addElement(
            TextGuiElement(
               {
                  return LaunchingItemGuiElement.access$getLostOrEmpty(this.receiver as UYQ21LaunchSetGuiBase.LaunchingItemGuiElement)
               } as () -> java.lang.String,
               16734810,
               var107,
               var113
            )
         )
         val `$this$applyxx`: IconGuiElement = IconGuiElement(Vec2D(8, 8), Vec2D(195, 3), UYQ21LaunchSetGuiBase.recommendIcon, false, 8, null)
         self.addElement(`$this$applyxx`)
         this.recommend = `$this$applyxx`
         val `$this$applyxxx`: TextGuiElement = TextGuiElement("", 65280, Vec2D(235, 3), TextAlign.Center)
         self.addElement(`$this$applyxxx`)
         this.weapon = `$this$applyxxx`
         val `$this$applyxxxx`: TextGuiElement = TextGuiElement("", 16776960, Vec2D(273, 3), TextAlign.Center)
         self.addElement(`$this$applyxxxx`)
         this.status = `$this$applyxxxx`
         val `$this$applyxxxxx`: NGuiButton = NGuiButton(20, 10, Vec2D(295, 2), UYQ21LaunchSetGuiBase.this.smallButtonText, null, 16, null)
         self.addElement(`$this$applyxxxxx`)
         `$this$applyxxxxx`.setOnClick(UYQ21LaunchSetGuiBase$LaunchingItemGuiElement$16$1(self))
         this.smallButton = `$this$applyxxxxx`
         this.tickInternal(null)
      }
   }

   public class StockGuiElement(xSize: Int, ySize: Int, stockName: String) : ContainerGuiElement {
      public open val size: Vec2D
      private final val innerBox: SimpleContainerGuiElement

      private fun <T : GuiElement> T.add(): T {
         this.addElement(`$this$add`)
         return (T)`$this$add`
      }

      public operator fun <T : GuiElement> T.unaryPlus(): T {
         this.innerBox.unaryPlus(`$this$unaryPlus`)
         return (T)`$this$unaryPlus`
      }

      init {
         Intrinsics.checkParameterIsNotNull(stockName, "stockName")
         super()
         this.size = Vec2D(xSize, ySize)
         val var5: TextGuiElement = TextGuiElement(stockName, 16777215, Vec2D(0, 0), null, 8, null)
         val var13: Int = var5.getStringWidth()
         this.add(var5)
         if (var13 < xSize - 3) {
            val `$this$applyx`: SimpleSingleChildGuiElement = SimpleSingleChildGuiElement(Vec2D(xSize - var13, 2))
            `$this$applyx`.setBackGroundColor(16777215)
            `$this$applyx`.setOffset(Vec2D(var13, 4))
            this.add(`$this$applyx`)
         }

         val `$this$applyx`: SimpleSingleChildGuiElement = SimpleSingleChildGuiElement(Vec2D(xSize, 2))
         `$this$applyx`.setBackGroundColor(16777215)
         `$this$applyx`.setOffset(Vec2D(0, ySize - 3))
         this.add(`$this$applyx`)
         val `$this$applyxx`: SimpleSingleChildGuiElement = SimpleSingleChildGuiElement(Vec2D(2, ySize - 8))
         `$this$applyxx`.setBackGroundColor(16777215)
         `$this$applyxx`.setOffset(Vec2D(1, 8))
         this.add(`$this$applyxx`)
         if (var13 < xSize - 3) {
            val `$this$applyxxx`: SimpleSingleChildGuiElement = SimpleSingleChildGuiElement(Vec2D(2, ySize - 3))
            `$this$applyxxx`.setBackGroundColor(16777215)
            `$this$applyxxx`.setOffset(Vec2D(xSize - 3, 3))
            this.add(`$this$applyxxx`)
         } else {
            val `$this$applyxxx`: SimpleSingleChildGuiElement = SimpleSingleChildGuiElement(Vec2D(2, ySize - 8))
            `$this$applyxxx`.setBackGroundColor(16777215)
            `$this$applyxxx`.setOffset(Vec2D(xSize - 3, 8))
            this.add(`$this$applyxxx`)
         }

         val `$this$applyxxx`: SimpleContainerGuiElement = SimpleContainerGuiElement(Vec2D(xSize - 6, ySize - 11))
         `$this$applyxxx`.setOffset(Vec2D(3, 8))
         this.innerBox = this.add(`$this$applyxxx`)
      }
   }
}
