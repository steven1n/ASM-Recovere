package com.gitlab.minecraft_defense_force.asm.gui

import com.gitlab.minecraft_defense_force.asm.cable.MasterPort
import com.gitlab.minecraft_defense_force.asm.enums.ActsMode
import com.gitlab.minecraft_defense_force.asm.enums.PowerCategory
import com.gitlab.minecraft_defense_force.asm.gui.newGui.GuiContainerGuiElement
import com.gitlab.minecraft_defense_force.asm.gui.newGui.RadioButtonController
import com.gitlab.minecraft_defense_force.asm.gui.newGui.ScrollGuiElement
import com.gitlab.minecraft_defense_force.asm.gui.newGui.SimpleContainerGuiElement
import com.gitlab.minecraft_defense_force.asm.gui.newGui.buttons.NCustomGuiButtonOnOff
import com.gitlab.minecraft_defense_force.asm.gui.newGui.buttons.NGuiButton
import com.gitlab.minecraft_defense_force.asm.gui.toastAlert.ToastContainer
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.OperatingMode
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.TileUYK43_ACTS
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.TileUYK43_BMD
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.TileUYK43_CD
import com.gitlab.minecraft_defense_force.asm.machineI.uyq21.TileUYQ21
import com.gitlab.minecraft_defense_force.asm.network.PacketHandlerASM
import com.gitlab.minecraft_defense_force.asm.network.other.ActsModeSet
import com.gitlab.minecraft_defense_force.asm.network.tileSync.OperatingModeMessage
import com.gitlab.minecraft_defense_force.asm.network.tileSync.PowerMessage
import com.gitlab.minecraft_defense_force.asm.toolStruct.IPowerControlledByUser
import com.gitlab.minecraft_defense_force.asm.toolStruct.IPowerGrayOut
import com.gitlab.minecraft_defense_force.asm.toolStruct.KotlinUtil
import com.gitlab.minecraft_defense_force.asm.toolStruct.RadarViewer
import com.gitlab.minecraft_defense_force.asm.vector.Vec2D
import java.util.ArrayList
import java.util.EnumMap
import kotlin.jvm.internal.Intrinsics
import net.minecraft.client.entity.EntityClientPlayerMP
import net.minecraft.client.multiplayer.WorldClient
import net.minecraft.client.resources.I18n
import net.minecraft.entity.player.EntityPlayer
import net.minecraft.world.World

public class UYQ21PowerGui(player: EntityPlayer, world: World, tileR: RadarViewer) : GuiContainerGuiElement {
   private final val tileCD: TileUYK43_CD
   private final val modeRadio: RadioButtonController<OperatingMode>
   private final val bManual: NCustomGuiButtonOnOff
   private final val bHalfAuto: NCustomGuiButtonOnOff
   private final val bFullAuto: NCustomGuiButtonOnOff
   private final val bBMD: NCustomGuiButtonOnOff
   private final val actsModeRadio: RadioButtonController<ActsMode>
   private final val bNormal: NCustomGuiButtonOnOff
   private final val bActs: NCustomGuiButtonOnOff
   private final val powers: List<Pair<NCustomGuiButtonOnOff, IPowerControlledByUser>>
   protected open val containerImpl: SimpleContainerGuiElement
   private final val tileR: RadarViewer

   private fun powerIndexMap(): Sequence<List<Int>> {
      val `$this$groupByTo$iv`: Sequence = SequencesKt.withIndex(SequencesKt.map(CollectionsKt.asSequence(this.powers), { it ->
               it.getSecond() as IPowerControlledByUser
            }))
      val `destination$iv`: Array<Any> = PowerCategory.values()
      val `element$iv`: java.util.Collection = ArrayList(`destination$iv`.length)
      val var7: Array<Any> = `destination$iv`
      val `key$iv`: Int = `destination$iv`.length

      repeat(`key$iv`) { `$this$getOrPut$iv$iv` ->
         `element$iv`.add(TuplesKt.to(var7[`$this$getOrPut$iv$iv`], ArrayList()))
      }

      val var19: java.util.Map = EnumMap(
         MapsKt.toMap(`element$iv` as java.util.List)
      )
      val var23: java.util.Iterator = `$this$groupByTo$iv`.iterator()

      while (var23.hasNext()) {
         val var25: Any = var23.next()
         val var29: Any = var25 as IndexedValue.getValue() as IPowerControlledByUser.getPowerCategory()
         val var32: Any = var19.get(var29)
         val var10000: Any
         if (var32 == null) {
            val var34: Any = ArrayList()
            var19.put(var29, var34)
            var10000 = var34
         } else {
            var10000 = var32
         }

         var10000 as java.util.List.add(var25)
      }

      val var36: java.util.Collection = var19 as EnumMap.values()
      return SequencesKt.flatMap(SequencesKt.map(CollectionsKt.asSequence(var36), { it ->
               SequencesKt.map(CollectionsKt.asSequence(it), { it ->
                     it.getIndex()
                  })
            }),
         { it ->
            SequencesKt.ifEmpty(SequencesKt.chunked(it, 4), {
                  SequencesKt.sequenceOf(arrayOf(CollectionsKt.emptyList()))
               })
         })
   }

   protected override fun tick() {
      val var2: java.util.Iterator = this.powers.iterator()

      while (var2.hasNext()) {
         val bmdEnabled: Pair = var2.next() as Pair
         this.initPowerButton(
            bmdEnabled.component1() as NCustomGuiButtonOnOff,
            bmdEnabled.component2() as IPowerControlledByUser
         )
      }

      var var7: TileUYK43_BMD
      run label39@{
         val var10000: TileUYK43_CD = this.tileR.getTileCD()
         if (var10000 != null) {
            val var6: MasterPort = var10000.getBmdPort()
            if (var6 != null) {
               var7 = var6.getOtherPeer() as TileUYK43_BMD
               return@label39
            }
         }

         var7 = null
      }

      val var5: Boolean = var7 != null
      this.modeRadio.setValue(this.tileCD.getOperatingMode())
      this.bBMD.setEnabled(var5)
      val var8: RadioButtonController = this.actsModeRadio
      val var10001: TileUYK43_ACTS = this.tileCD.getTileACTS()
      var8.setEnabled(var10001 != null && var10001.getEnabled())
      this.actsModeRadio.setValue(this.tileCD.getActsMode())
      super.tick()
   }

   private fun initPowerButton(button: NCustomGuiButtonOnOff, power: IPowerControlledByUser) {
      var var10001: IPowerControlledByUser = power
      if (power !is IPowerGrayOut) {
         var10001 = null
      }

      button.setEnabled(var10001 as IPowerGrayOut == null
            || var10001 as IPowerGrayOut.isPowerButtonEnabled())
      button.setPush(!power.canChangePower())
      button.setDisplayText(StringBuilder().append(power.getPowerName()).append(":").append(if (power.getPower()) "ON" else "OFF").toString())
      button.setVisible(true)
   }

   private fun onCloseButtonClick() {
      if (this.tileR is TileUYQ21) {
         val var10000: EntityClientPlayerMP = this.field_146297_k.field_71439_g
         val var1: EntityPlayer = var10000 as EntityPlayer
         val var10001: GuiId = GuiId.UYQ21EntryGui
         val var10002: WorldClient = this.field_146297_k.field_71441_e
         KotlinUtil.openGui(var1, var10001, var10002 as World, (this.tileR as TileUYQ21).field_145851_c, (this.tileR as TileUYQ21).field_145848_d, (this.tileR as TileUYQ21).field_145849_e)
      }
   }

   private fun onModeChange(mode: OperatingMode) {
      PacketHandlerASM.sendPacketServer(OperatingModeMessage(this.tileCD, mode))
   }

   private fun onATCSModeChange(mode: ActsMode) {
      if (this.tileCD.getTileACTS()
         != null) {
         val var10000: ActsModeSet = ActsModeSet
         val var10002: TileUYK43_ACTS = this.tileCD.getTileACTS()
         if (var10002 == null) {
            Intrinsics.throwNpe()
         }

         var10000./* $VF: Unable to resugar constructor */<init>(var10002, mode)
         PacketHandlerASM.sendPacketServer(var10000)
      }
   }

   private fun clickPowerButton(index: Int) {
      val power: IPowerControlledByUser = this.powers.get(index) as Pair.getSecond() as IPowerControlledByUser
      if (power.canChangePower()) {
         PacketHandlerASM.sendPacketServer(PowerMessage(power, !power.getPower()))
      }
   }

   init {
      Intrinsics.checkParameterIsNotNull(player, "player")
      Intrinsics.checkParameterIsNotNull(world, "world")
      Intrinsics.checkParameterIsNotNull(tileR, "tileR")
      super(ContainerRadar(player, world, tileR, tileR.tileCD))
      this.tileR = tileR
      val var10001: TileUYK43_CD = this.tileR.tileCD
      if (var10001 == null) {
         Intrinsics.throwNpe()
      }

      this.tileCD = var10001
      this.containerImpl = SimpleContainerGuiElement(Vec2D(400, 216))
      val `$this$apply`: SimpleContainerGuiElement = this.containerImpl
      `$this$apply`.setOffset(Vec2D.Companion.ORIGIN)
      `$this$apply`.setBackGroundColor(0)
      val var9: ScrollGuiElement = ScrollGuiElement(Vec2D(325, 155))
      val `$this$applyx`: ScrollGuiElement = var9
      var9.setOffset(Vec2D(40, 36))
      val `$this$forEachIndexed$iv`: java.lang.Iterable = this.tileCD.listPower
      val `destination$iv$iv`: java.util.Collection = ArrayList(CollectionsKt.collectionSizeOrDefault(`$this$forEachIndexed$iv`, 10))
      var `index$iv$iv`: Int = 0

      for (`item$iv$iv` in `$this$forEachIndexed$iv`) {
         val list: Int = `index$iv$iv`++
         if (list < 0) {
            CollectionsKt.throwIndexOverflow()
         }

         val `$i$f$forEachIndexed`: IPowerControlledByUser = `item$iv$iv` as IPowerControlledByUser
         val `$this$applyxx`: NCustomGuiButtonOnOff = NCustomGuiButtonOnOff(80, null, null, null, 14, null)
         `$this$applyxx`.setOnClick(UYQ21PowerGui$$special$$inlined$apply$lambda$3(list, `$i$f$forEachIndexed`, `$this$applyx`, this))
         this.initPowerButton(`$this$applyxx`, `$i$f$forEachIndexed`)
         `destination$iv$iv`.add(`$this$applyx`.unaryPlus(`$this$applyxx`) to `$i$f$forEachIndexed`)
      }

      this.powers = `destination$iv$iv` as MutableList<Pair<NCustomGuiButtonOnOff, IPowerControlledByUser>>
      val var58: Sequence = this.powerIndexMap()
      var var60: Int = 0

      for (var62 in var58) {
         `index$iv$iv` = var60++
         if (`index$iv$iv` < 0) {
            CollectionsKt.throwIndexOverflow()
         }

         val var66: java.util.List = var62 as java.util.List
         val var67: Int = `index$iv$iv`
         val `$this$forEachIndexed$ivx`: java.lang.Iterable = var66
         var `index$ivx`: Int = 0

         for (`item$ivx` in `$this$forEachIndexed$ivx`) {
            val var75: Int = `index$ivx`++
            if (var75 < 0) {
               CollectionsKt.throwIndexOverflow()
            }

            (this.powers.get((`item$ivx` as java.lang.Number).intValue()) as Pair).first.setOffset(Vec2D(var75 * 80, var67 * 20))
         }
      }

      `$this$apply`.unaryPlus(var9)
      `$this$apply`.unaryPlus(NGuiButton(20, Vec2D(365, 6), "×", UYQ21PowerGui$1$2(this)))
      val `$this$applyxx`: RadioButtonController = RadioButtonController(null, false, false, 7, null)
      `$this$applyxx`.onChanged.subscribe(UYQ21PowerGui$1$3$1(this))
      var var10006: Vec2D = Vec2D(180, 6)
      var var10007: java.lang.String = I18n.func_135052_a("operatingMode.Manual", arrayOfNulls(0))
      Intrinsics.checkExpressionValueIsNotNull(var10007, "I18n.format(\"operatingMode.Manual\")")
      this.bManual = `$this$apply`.unaryPlus(`$this$applyxx`.addAsRadio(NCustomGuiButtonOnOff(45, var10006, var10007, null, 8, null), OperatingMode.Manual))
      var10006 = Vec2D(225, 6)
      var10007 = I18n.func_135052_a("operatingMode.HalfAuto", arrayOfNulls(0))
      Intrinsics.checkExpressionValueIsNotNull(var10007, "I18n.format(\"operatingMode.HalfAuto\")")
      this.bHalfAuto = `$this$apply`.unaryPlus(`$this$applyxx`.addAsRadio(NCustomGuiButtonOnOff(45, var10006, var10007, null, 8, null), OperatingMode.HalfAuto))
      var10006 = Vec2D(270, 6)
      var10007 = I18n.func_135052_a("operatingMode.FullAuto", arrayOfNulls(0))
      Intrinsics.checkExpressionValueIsNotNull(var10007, "I18n.format(\"operatingMode.FullAuto\")")
      this.bFullAuto = `$this$apply`.unaryPlus(`$this$applyxx`.addAsRadio(NCustomGuiButtonOnOff(45, var10006, var10007, null, 8, null), OperatingMode.FullAuto))
      this.bBMD = `$this$apply`.unaryPlus(`$this$applyxx`.addAsRadio(NCustomGuiButtonOnOff(45, Vec2D(315, 6), "BMD", null, 8, null), OperatingMode.BMD))
      this.modeRadio = `$this$applyxx`
      val `$this$applyxxx`: RadioButtonController = RadioButtonController(null, false, false, 7, null)
      `$this$applyxxx`.onChanged.subscribe(UYQ21PowerGui$1$4$1(this))
      this.bNormal = `$this$apply`.unaryPlus(`$this$applyxxx`.addAsRadio(NCustomGuiButtonOnOff(45, Vec2D(40, 6), "Normal", null, 8, null), ActsMode.Normal))
      this.bActs = `$this$apply`.unaryPlus(`$this$applyxxx`.addAsRadio(NCustomGuiButtonOnOff(45, Vec2D(100, 6), "ACTS", null, 8, null), ActsMode.ACTS))
      this.actsModeRadio = `$this$applyxxx`
      `$this$apply`.unaryPlus(ToastContainer(`$this$apply`.size, GuiId.Power))
   }
}
