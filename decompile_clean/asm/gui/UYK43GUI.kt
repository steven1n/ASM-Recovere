package com.gitlab.minecraft_defense_force.asm.gui

import com.gitlab.minecraft_defense_force.asm.gui.newGui.GuiContainerGuiElement
import com.gitlab.minecraft_defense_force.asm.gui.newGui.GuiController
import com.gitlab.minecraft_defense_force.asm.gui.newGui.GuiElement
import com.gitlab.minecraft_defense_force.asm.gui.newGui.RadioButtonController
import com.gitlab.minecraft_defense_force.asm.gui.newGui.SimpleContainerGuiElement
import com.gitlab.minecraft_defense_force.asm.gui.newGui.SimpleSingleChildGuiElement
import com.gitlab.minecraft_defense_force.asm.gui.newGui.SingleChildGuiElement
import com.gitlab.minecraft_defense_force.asm.gui.newGui.TextGuiElement
import com.gitlab.minecraft_defense_force.asm.gui.newGui.buttons.NCustomGuiButtonOnOff
import com.gitlab.minecraft_defense_force.asm.gui.newGui.buttons.NCustomGuiButtonWCSB
import com.gitlab.minecraft_defense_force.asm.gui.toastAlert.ToastAlert
import com.gitlab.minecraft_defense_force.asm.gui.toastAlert.ToastContainer
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.TileUYK43
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.TileUYK43_ACTS
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.TileUYK43_CD
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.TileUYK43_LINK
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.TileUYK43_SPY1D
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.UYK43Type
import com.gitlab.minecraft_defense_force.asm.network.PacketHandlerASM
import com.gitlab.minecraft_defense_force.asm.network.tileSync.UYKModeSetMessage
import com.gitlab.minecraft_defense_force.asm.toolStruct.KotlinUtil
import com.gitlab.minecraft_defense_force.asm.toolStruct.Link11Mode
import com.gitlab.minecraft_defense_force.asm.vector.Vec2D
import com.gitlab.minecraft_defense_force.asm.vector.Vec3I
import com.gitlab.minecraft_defense_force.asm.weapon.TileNavalGun
import kotlin.jvm.internal.Intrinsics
import kotlin.random.Random
import kotlin.random.RandomKt
import net.minecraft.entity.player.EntityPlayer
import net.minecraft.tileentity.TileEntity
import net.minecraft.world.IBlockAccess
import net.minecraft.world.World

public class UYK43GUI(player: EntityPlayer, world: World, tileUYK43: TileUYK43) : GuiContainerGuiElement {
   protected open val containerImpl: SimpleContainerGuiElement
   private final val pos: Vec3I
   private final val modeRadio: RadioButtonController<UYK43Type>
   private final val perModeContainer: SimpleSingleChildGuiElement

   protected final var perModeController: GuiController?
      internal set

   public final val player: EntityPlayer
   private final val world: World
   @JvmStatic
   public UYK43GUI.Companion Companion = UYK43GUI.Companion(null);

   private final val tileUYK43: TileUYK43
      private final get() {
         val var10000: TileEntity = KotlinUtil.getTileEntity(this.world as IBlockAccess, this.pos)
         if (var10000 == null) {
            throw TypeCastException("null cannot be cast to non-null type com.gitlab.minecraft_defense_force.asm.machineI.uyk43.TileUYK43")
         } else {
            return var10000 as TileUYK43
         }
      }


   protected override fun tick() {
      super.tick()
      if (this.modeRadio.getValue() as UYK43Type
         != this.tileUYK43.getMode()) {
         this.modeRadio.setValue(this.tileUYK43.getMode())
         this.setPerMode()
      }
   }

   private fun setPerMode() {
      var var1: GuiController
      when (UYK43GUI$WhenMappings.$EnumSwitchMapping$0[this.modeRadio.getValue() as UYK43Type.ordinal()]) {
         1 -> var1 = null
         2 -> var1 = null
         3 -> {
            val var4: UYK43GUI.CDElement = UYK43GUI.CDElement
            val var6: TileUYK43 = this.tileUYK43
            if (var6 == null) {
               throw TypeCastException("null cannot be cast to non-null type com.gitlab.minecraft_defense_force.asm.machineI.uyk43.TileUYK43_CD")
            }

            var4./* $VF: Unable to resugar constructor */<init>(var6 as TileUYK43_CD)
            var1 = var4
            break
         }
         4 -> {
            val var3: UYK43GUI.SPY1DElement = UYK43GUI.SPY1DElement
            val var5: TileUYK43 = this.tileUYK43
            if (var5 == null) {
               throw TypeCastException("null cannot be cast to non-null type com.gitlab.minecraft_defense_force.asm.machineI.uyk43.TileUYK43_SPY1D")
            }

            var3./* $VF: Unable to resugar constructor */<init>(var5 as TileUYK43_SPY1D)
            var1 = var3
            break
         }
         5 -> var1 = null
         6 -> {
            val var2: UYK43GUI.LINKElement = UYK43GUI.LINKElement
            val var10003: TileUYK43 = this.tileUYK43
            if (var10003 == null) {
               throw TypeCastException("null cannot be cast to non-null type com.gitlab.minecraft_defense_force.asm.machineI.uyk43.TileUYK43_LINK")
            }

            var2./* $VF: Unable to resugar constructor */<init>(var10003 as TileUYK43_LINK)
            var1 = var2
            break
         }
         7 -> var1 = null
         8 -> var1 = null
         9 -> {
            var1 = UYK43GUI.ACTSElement
            val var10004: TileUYK43 = this.tileUYK43
            if (var10004 == null) {
               throw TypeCastException("null cannot be cast to non-null type com.gitlab.minecraft_defense_force.asm.machineI.uyk43.TileUYK43_ACTS")
            }

            var1./* $VF: Unable to resugar constructor */<init>(var10004 as TileUYK43_ACTS)
            var1 = var1
            break
         }
         else -> throw NoWhenBranchMatchedException()
      }

      this.perModeController = var1
      this.perModeContainer.setChild(if (this.perModeController != null)
            this.perModeController.getElement()
            else
            null)
      if (this.getControllers().isEmpty()) {
         this.getControllers().add(null)
      }

      this.getControllers().set(0, this.perModeController)
   }

   private fun onModeClicked(mode: UYK43Type) {
      PacketHandlerASM.sendPacketServer(UYKModeSetMessage(this.tileUYK43, mode))
   }

   fun func_146281_b() {
      ToastAlert.INSTANCE.clearTiMode(GuiId.UYK43)
   }

   init {
      Intrinsics.checkParameterIsNotNull(player, "player")
      Intrinsics.checkParameterIsNotNull(world, "world")
      Intrinsics.checkParameterIsNotNull(tileUYK43, "tileUYK43")
      super(ContainerASM(player, world, tileUYK43))
      this.player = player
      this.world = world
      this.containerImpl = SimpleContainerGuiElement(Vec2D(400, 220))
      this.pos = vec
      val `$this$apply`: SimpleContainerGuiElement = this.containerImpl
      `$this$apply`.setBackGroundColor(0)
      val `$this$applyx`: RadioButtonController = RadioButtonController(UYK43Type.None, false, false, 6, null)
      `$this$applyx`.onChanged.subscribe(UYK43GUI$1$1$1(this))
      `$this$apply`.unaryPlus(`$this$applyx`.addAsRadio(NCustomGuiButtonOnOff(60, Vec2D(20, 10), "ADS", null, 8, null), UYK43Type.ADS))
      `$this$apply`.unaryPlus(`$this$applyx`.addAsRadio(NCustomGuiButtonOnOff(60, Vec2D(20, 35), "C&D", null, 8, null), UYK43Type.CD))
      `$this$apply`.unaryPlus(`$this$applyx`.addAsRadio(NCustomGuiButtonOnOff(60, Vec2D(20, 60), "SPY-1", null, 8, null), UYK43Type.SPY1))
      `$this$apply`.unaryPlus(`$this$applyx`.addAsRadio(NCustomGuiButtonOnOff(60, Vec2D(20, 85), "WCS", null, 8, null), UYK43Type.WCS))
      `$this$apply`.unaryPlus(`$this$applyx`.addAsRadio(NCustomGuiButtonOnOff(60, Vec2D(20, 110), "LINK", null, 8, null), UYK43Type.LINK))
      `$this$apply`.unaryPlus(`$this$applyx`.addAsRadio(NCustomGuiButtonOnOff(60, Vec2D(20, 135), "GunFCS", null, 8, null), UYK43Type.GunFCS))
      `$this$apply`.unaryPlus(`$this$applyx`.addAsRadio(NCustomGuiButtonOnOff(60, Vec2D(20, 160), "BMD", null, 8, null), UYK43Type.BMD))
      `$this$apply`.unaryPlus(`$this$applyx`.addAsRadio(NCustomGuiButtonOnOff(60, Vec2D(20, 185), "ACTS", null, 8, null), UYK43Type.ACTS))
      this.modeRadio = `$this$applyx`
      val `$this$applyxx`: SimpleSingleChildGuiElement = SimpleSingleChildGuiElement(Companion.perModeSize)
      `$this$applyxx`.setOffset(Vec2D(170, 30))
      this.perModeContainer = `$this$apply`.unaryPlus(`$this$applyxx`)
      `$this$apply`.unaryPlus(ToastContainer(`$this$apply`.size, GuiId.UYK43))
      this.modeRadio.value = tileUYK43.getMode()
      this.setPerMode()
   }

   public inner class ACTSElement(tileACTS: TileUYK43_ACTS) : GuiController {
      public open val element: SimpleContainerGuiElement
      private final val tileCDStatus: TextGuiElement
      private final val tileWCSStatus: TextGuiElement
      public final val tileACTS: TileUYK43_ACTS

      public override fun tick() {
         super.tick()
         if (this.tileACTS.getTileCD()
            != null) {
            this.tileCDStatus.setText("TileCD : Connected")
            this.tileCDStatus.setColor(16777215)
         } else {
            this.tileCDStatus.setText("TileCD : Non Connect!")
            this.tileCDStatus.setColor(16711680)
         }

         if (this.tileACTS.getTileWCS()
            != null) {
            this.tileWCSStatus.setText("TileWCS : Connected")
            this.tileWCSStatus.setColor(16777215)
         } else {
            this.tileWCSStatus.setText("TileWCS : Non Connect!")
            this.tileWCSStatus.setColor(16711680)
         }
      }

      init {
         Intrinsics.checkParameterIsNotNull(tileACTS, "tileACTS")
         super()
         this.tileACTS = tileACTS
         this.element = SimpleContainerGuiElement(UYK43GUI.Companion.perModeSize)
         val `$this$apply`: SimpleContainerGuiElement = this.element
         this.tileCDStatus = `$this$apply`.unaryPlus(TextGuiElement("", 16777215, Vec2D(10, 10), null, 8, null))
         this.tileWCSStatus = `$this$apply`.unaryPlus(TextGuiElement("", 16777215, Vec2D(10, 30), null, 8, null))
      }
   }

   public class CDElement(tileCD: TileUYK43_CD) : GuiController {
      public open val element: SimpleContainerGuiElement
      private final val usc42ConnectState: TextGuiElement
      private final val pleaseConnectVlsByCable: TextGuiElement
      private final val pleaseConnectRadarByCable: TextGuiElement
      private final val pleaseConnectGunFCSByCable: TextGuiElement
      public final val tileCD: TileUYK43_CD

      public override fun tick() {
         this.usc42ConnectState.setVisible(this.tileCD.getTileUSC42()
               != null)
         this.pleaseConnectVlsByCable.setVisible(this.tileCD.getListVLS().isEmpty())
         this.pleaseConnectRadarByCable.setVisible(!this.tileCD.getRadarEnabled())
         val var10000: TextGuiElement = this.pleaseConnectGunFCSByCable
         val `$this$any$iv`: java.lang.Iterable = this.tileCD.getTileNavGuns()
         var var9: Boolean
         if (`$this$any$iv` is java.util.Collection
            && `$this$any$iv` as java.util.Collection.isEmpty()) {
            var9 = false
         } else {
            run label51@{
               val var3: java.util.Iterator = `$this$any$iv`.iterator()

               while (var3.hasNext()) {
                  if (!var3.next() as TileNavalGun.isConectedGunFCS()) {
                     var9 = true
                     return@label51
                  }
               }

               var9 = false
            }
         }

         var10000.setVisible(var9)
      }

      init {
         Intrinsics.checkParameterIsNotNull(tileCD, "tileCD")
         super()
         this.tileCD = tileCD
         this.element = SimpleContainerGuiElement(UYK43GUI.Companion.perModeSize)
         val `$this$apply`: SimpleContainerGuiElement = this.element
         `$this$apply`.unaryPlus(TextGuiElement(UYK43GUI$CDElement$$special$$inlined$apply$lambda$1(this), 16777215, Vec2D(0, 0), null, 8, null))
         `$this$apply`.unaryPlus(TextGuiElement(UYK43GUI$CDElement$$special$$inlined$apply$lambda$2(this), 16777215, Vec2D(0, 10), null, 8, null))
         this.usc42ConnectState = `$this$apply`.unaryPlus(
            TextGuiElement("USC42 Connect State : Connected (${if (this.tileCD.usc42Enabled) "Enabled" else "Disable"})", 16777215, Vec2D(0, 20), null, 8, null)
         )
         this.pleaseConnectVlsByCable = `$this$apply`.unaryPlus(TextGuiElement("Please Connect VLS by Cable!!", 16734810, Vec2D(0, 50), null, 8, null))
         this.pleaseConnectRadarByCable = `$this$apply`.unaryPlus(TextGuiElement("Please Connect Radar by Cable!!", 16734810, Vec2D(0, 60), null, 8, null))
         this.pleaseConnectGunFCSByCable = `$this$apply`.unaryPlus(
            TextGuiElement("Please Connect FCS2 to GunFCS by Cable!!", 16734810, Vec2D(0, 70), null, 8, null)
         )
      }
   }

   public companion object {
      private final val perModeSize: Vec2D
         private final get() {
            return Vec2D(200, 160)
         }

   }

   public class LINKElement(tileLink: TileUYK43_LINK) : GuiController {
      public open val element: SingleChildGuiElement
      private final var perStateController: GuiController?
      public final val tileLink: TileUYK43_LINK

      public fun setPerMode() {
         if (this.tileLink.isConnectToCD()) {
            when (UYK43GUI$LINKElement$WhenMappings.$EnumSwitchMapping$0[this.tileLink.getLink11Mode().ordinal()]) {
               1 -> {
                  if (this.perStateController !is UYK43GUI.LINKElement.Opening) {
                     this.perStateController = UYK43GUI.LINKElement.Opening()
                  }
               }
               2 -> {
                  if (this.perStateController !is UYK43GUI.LINKElement.Joining) {
                     this.perStateController = UYK43GUI.LINKElement.Joining()
                  }
               }
               3 -> {
                  if (this.perStateController !is UYK43GUI.LINKElement.Start) {
                     this.perStateController = UYK43GUI.LINKElement.Start()
                  }
               }
               4 -> {
                  if (this.perStateController !is UYK43GUI.LINKElement.Start) {
                     this.perStateController = UYK43GUI.LINKElement.Start()
                  }
               }
               else -> {}
            }
         } else if (this.perStateController !is UYK43GUI.LINKElement.CDNotConnected) {
            this.perStateController = UYK43GUI.LINKElement.CDNotConnected()
         }
      }

      public override fun tick() {
         super.tick()
         if (this.perStateController != null) {
            this.perStateController.tick()
         }
      }

      init {
         Intrinsics.checkParameterIsNotNull(tileLink, "tileLink")
         super()
         this.tileLink = tileLink
         this.element = object : SingleChildGuiElement {
            public open val size: Vec2D
               public open get() {
                  return UYK43GUI.Companion.access$getPerModeSize$p(UYK43GUI.Companion)
               }


            protected open val child: GuiElement?
               protected open get() {
                  val var10000: GuiController = LINKElement.access$getPerStateController$p(LINKElement.this)
                  return if (var10000 != null)
                     var10000.getElement()
                     else
                     null
                  }

         }
         this.setPerMode()
      }

      private open inner class CDConnectedBase : GuiController {
         public final val element: SimpleContainerGuiElement = SimpleContainerGuiElement(UYK43GUI.Companion.perModeSize)
         private final val usc42State: TextGuiElement

         private fun getViewNameForCurrentState(): String {
            var var10000: java.lang.String
            when (UYK43GUI$LINKElement$CDConnectedBase$WhenMappings.$EnumSwitchMapping$0[LINKElement.this.getTileLink().getLink11Mode().ordinal()]) {
               1 -> var10000 = "Open (Owner)"
               2 -> var10000 = "Joined"
               3 -> var10000 = "Single"
               4 -> var10000 = "Not Connect"
               else -> throw NoWhenBranchMatchedException()
            }

            return var10000
         }

         private fun getViewChannelNumForCurrentState(): String {
            var var10000: java.lang.String
            when (UYK43GUI$LINKElement$CDConnectedBase$WhenMappings.$EnumSwitchMapping$1[LINKElement.this.getTileLink().getLink11Mode().ordinal()]) {
               1 -> var10000 = String.valueOf(LINKElement.this.getTileLink().getLink11Channel())
               2 -> var10000 = String.valueOf(LINKElement.this.getTileLink().getLink11Channel())
               3 -> var10000 = "  -  "
               4 -> var10000 = "  -  "
               else -> throw NoWhenBranchMatchedException()
            }

            return var10000
         }

         public override fun tick() {
            super.tick()
            this.usc42State.setVisible(LINKElement.this.getTileLink().getUsc42Enabled())
         }

         init {
            val `$this$apply`: SimpleContainerGuiElement = this.element
            this.element
               .unaryPlus(TextGuiElement(UYK43GUI$LINKElement$CDConnectedBase$$special$$inlined$apply$lambda$1(this), 16777215, Vec2D(0, 0), null, 8, null))
               `$this$apply`.unaryPlus(
               TextGuiElement(UYK43GUI$LINKElement$CDConnectedBase$$special$$inlined$apply$lambda$2(this), 16777215, Vec2D(0, 10), null, 8, null)
            )
            this.usc42State = `$this$apply`.unaryPlus(TextGuiElement("USC42 Connect State : Connected (Enabled)", 16777215, Vec2D(0, 20), null, 8, null))
         }
      }

      private class CDNotConnected : GuiController {
         public open val element: SimpleContainerGuiElement = SimpleContainerGuiElement(UYK43GUI.Companion.perModeSize)

         init {
            this.element.unaryPlus(TextGuiElement("Please Connect CD by Cable!!", 16734810, Vec2D(0, 50), null, 8, null))
         }
      }

      private open inner class Joining : UYK43GUI.LINKElement.CDConnectedBase {
         private final val keyboard: NumericKeypadGuiElement

         private fun goOpening() {
            LINKElement.access$setPerStateController$p(LINKElement.this, LINKElement.this.Opening())
         }

         private fun defect() {
            LINKElement.this.getTileLink().setLink11Setting(Link11Mode.Single, 0)
            LINKElement.access$setPerStateController$p(LINKElement.this, LINKElement.this.Start())
         }

         private fun enter() {
            LINKElement.this.getTileLink().setLink11Setting(Link11Mode.Join, this.keyboard.getValue())
         }

         init {
            val `$this$apply`: SimpleContainerGuiElement = this.getElement()
            `$this$apply`.unaryPlus(NCustomGuiButtonWCSB(Vec2D(60, 20), Vec2D(10, 40), "Channel Open", UYK43GUI$LINKElement$Joining$1$1(this)))
            val `$this$applyx`: NCustomGuiButtonWCSB = NCustomGuiButtonWCSB(
               Vec2D(60, 20), Vec2D(110, 40), "Defect Channel", UYK43GUI$LINKElement$Joining$1$2(this)
            )
            `$this$applyx`.setPush(true)
            `$this$apply`.unaryPlus(`$this$applyx`)
            val `$this$applyxx`: SimpleContainerGuiElement = SimpleContainerGuiElement(Vec2D(200, 100))
            `$this$applyxx`.setOffset(Vec2D(0, 60))
            `$this$applyxx`.setBorderColor(11586560)
            `$this$applyxx`.setBorderWidth(2.0F)
            this.keyboard = `$this$applyxx`.unaryPlus(NumericKeypadGuiElement(Vec2D(125, 10), IntRange(0, 999999)))
            `$this$applyxx`.unaryPlus(NCustomGuiButtonWCSB(Vec2D(40, 20), Vec2D(80, 70), "Enter", UYK43GUI$LINKElement$Joining$1$4$1(this)))
            `$this$applyxx`.unaryPlus(
               TextGuiElement(UYK43GUI$LINKElement$Joining$$special$$inlined$apply$lambda$2(this), 16777215, Vec2D(10, 20), null, 8, null)
            )
            `$this$apply`.unaryPlus(`$this$applyxx`)
         }
      }

      private open inner class Opening : UYK43GUI.LINKElement.CDConnectedBase {
         private fun close() {
            LINKElement.this.getTileLink().setLink11Setting(Link11Mode.Single, 0)
            LINKElement.access$setPerStateController$p(LINKElement.this, LINKElement.this.Start())
         }

         private fun goJoining() {
            LINKElement.access$setPerStateController$p(LINKElement.this, LINKElement.this.Joining())
         }

         private fun generateAndOpen() {
            LINKElement.this.getTileLink().setLink11Setting(Link11Mode.Open, RandomKt.nextInt(Random.Default, IntRange(1, 999999)))
         }

         init {
            val `$this$apply`: SimpleContainerGuiElement = this.getElement()
            val `$this$applyx`: NCustomGuiButtonWCSB = NCustomGuiButtonWCSB(
               Vec2D(60, 20), Vec2D(10, 40), "Channel Close", UYK43GUI$LINKElement$Opening$1$1(this)
            )
            `$this$applyx`.setPush(true)
            `$this$apply`.unaryPlus(`$this$applyx`)
            `$this$apply`.unaryPlus(NCustomGuiButtonWCSB(Vec2D(60, 20), Vec2D(110, 40), "Join Channel", UYK43GUI$LINKElement$Opening$1$3(this)))
            val `$this$applyxx`: SimpleContainerGuiElement = SimpleContainerGuiElement(Vec2D(200, 100))
            `$this$applyxx`.setOffset(Vec2D(0, 60))
            `$this$applyxx`.setBorderColor(11586560)
            `$this$applyxx`.setBorderWidth(2.0F)
            `$this$applyxx`.unaryPlus(NCustomGuiButtonWCSB(Vec2D(60, 20), Vec2D(60, 40), "Generate & Open", UYK43GUI$LINKElement$Opening$1$4$1(this)))
            `$this$apply`.unaryPlus(`$this$applyxx`)
         }
      }

      private open inner class Start : UYK43GUI.LINKElement.CDConnectedBase {
         private final val buttonChannelOpen: NCustomGuiButtonWCSB
         private final val buttonChannelJoin: NCustomGuiButtonWCSB
         private final val connectUSC42: TextGuiElement

         private fun goOpening() {
            LINKElement.access$setPerStateController$p(LINKElement.this, LINKElement.this.Opening())
         }

         private fun goJoining() {
            LINKElement.access$setPerStateController$p(LINKElement.this, LINKElement.this.Joining())
         }

         public override fun tick() {
            super.tick()
            this.connectUSC42.setVisible(LINKElement.this.getTileLink().getTileUSC42()
                  == null)
            this.buttonChannelOpen.setEnabled(LINKElement.this.getTileLink().getUsc42Enabled())
            this.buttonChannelJoin.setEnabled(LINKElement.this.getTileLink().getUsc42Enabled())
         }

         init {
            val `$this$apply`: SimpleContainerGuiElement = this.getElement()
            this.buttonChannelOpen = `$this$apply`.unaryPlus(
               NCustomGuiButtonWCSB(Vec2D(60, 20), Vec2D(10, 40), "Channel Open", UYK43GUI$LINKElement$Start$1$1(this))
            )
            this.buttonChannelJoin = `$this$apply`.unaryPlus(
               NCustomGuiButtonWCSB(Vec2D(60, 20), Vec2D(110, 40), "Join Channel", UYK43GUI$LINKElement$Start$1$2(this))
            )
            this.connectUSC42 = `$this$apply`.unaryPlus(TextGuiElement("Please Connect USC42 by Cable!!", 16734810, Vec2D(0, 20), null, 8, null))
         }
      }
   }

   public class SPY1DElement(tileSPY1D: TileUYK43_SPY1D) : GuiController {
      public open val element: SimpleContainerGuiElement
      public final val tileSPY1D: TileUYK43_SPY1D

      init {
         Intrinsics.checkParameterIsNotNull(tileSPY1D, "tileSPY1D")
         super()
         this.tileSPY1D = tileSPY1D
         this.element = SimpleContainerGuiElement(UYK43GUI.Companion.perModeSize)
         this.element.unaryPlus(TextGuiElement(UYK43GUI$SPY1DElement$$special$$inlined$apply$lambda$1(this), 16777215, Vec2D(0, 0), null, 8, null))
      }
   }
}
