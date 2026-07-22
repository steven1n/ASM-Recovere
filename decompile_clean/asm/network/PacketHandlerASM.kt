package com.gitlab.minecraft_defense_force.asm.network

import com.gitlab.minecraft_defense_force.asm.network.gunLi.GunLancingItemDataUpdateToServerMessage
import com.gitlab.minecraft_defense_force.asm.network.gunLi.GunLaunchingItemDataNewMessage
import com.gitlab.minecraft_defense_force.asm.network.gunLi.GunLaunchingItemUpdateToCliMessage
import com.gitlab.minecraft_defense_force.asm.network.gunLi.GunManualFireLaunchMessage
import com.gitlab.minecraft_defense_force.asm.network.gunLi.GunManualFirePermissionMessage
import com.gitlab.minecraft_defense_force.asm.network.li.AddRequestTargetMessage
import com.gitlab.minecraft_defense_force.asm.network.li.LancingItemDataUpdateToServerMessage
import com.gitlab.minecraft_defense_force.asm.network.li.LaunchingItemDataNewMessage
import com.gitlab.minecraft_defense_force.asm.network.li.LaunchingItemUpdateToCliMessage
import com.gitlab.minecraft_defense_force.asm.network.li.ShowToastLIFireResult
import com.gitlab.minecraft_defense_force.asm.network.li.WaypointUpdateMessage
import com.gitlab.minecraft_defense_force.asm.network.link11.RequestLink11Setting
import com.gitlab.minecraft_defense_force.asm.network.link11.SetLink11SettingMessage
import com.gitlab.minecraft_defense_force.asm.network.link11.ShowToastLink11ChannelNothing
import com.gitlab.minecraft_defense_force.asm.network.link11.ShowToastLink11ChannelTooFar
import com.gitlab.minecraft_defense_force.asm.network.missile.LaunchingMessage
import com.gitlab.minecraft_defense_force.asm.network.missile.MissileExplodeMessage
import com.gitlab.minecraft_defense_force.asm.network.missile.MissileLaunchedMessage
import com.gitlab.minecraft_defense_force.asm.network.missile.MissileRequestSyncMessage
import com.gitlab.minecraft_defense_force.asm.network.missile.MissileStareMessage
import com.gitlab.minecraft_defense_force.asm.network.missile.RegDelMissileMessage
import com.gitlab.minecraft_defense_force.asm.network.other.ActsModeSet
import com.gitlab.minecraft_defense_force.asm.network.other.AddRequestTargetResultMessage
import com.gitlab.minecraft_defense_force.asm.network.other.CTULShowMessage
import com.gitlab.minecraft_defense_force.asm.network.other.DEADMessage
import com.gitlab.minecraft_defense_force.asm.network.other.DebugGetInfoMessage
import com.gitlab.minecraft_defense_force.asm.network.other.DebugShowConnectionsMessage
import com.gitlab.minecraft_defense_force.asm.network.other.PositionSoundMessage
import com.gitlab.minecraft_defense_force.asm.network.other.PowerCantChangeMessage
import com.gitlab.minecraft_defense_force.asm.network.other.RequestSpawnDemoEntity
import com.gitlab.minecraft_defense_force.asm.network.other.SendChatMessage
import com.gitlab.minecraft_defense_force.asm.network.other.SetASMDebug
import com.gitlab.minecraft_defense_force.asm.network.other.SwitchVLSPage
import com.gitlab.minecraft_defense_force.asm.network.radar.AllyShareMessage
import com.gitlab.minecraft_defense_force.asm.network.radar.ClearRadarDataMessage
import com.gitlab.minecraft_defense_force.asm.network.radar.RadarDataNewMessage
import com.gitlab.minecraft_defense_force.asm.network.radar.RadarDataUpdateMessage
import com.gitlab.minecraft_defense_force.asm.network.tileSync.AngPitchYawMessage
import com.gitlab.minecraft_defense_force.asm.network.tileSync.CableConnectionDataPacketMessage
import com.gitlab.minecraft_defense_force.asm.network.tileSync.CableUpdateMessage
import com.gitlab.minecraft_defense_force.asm.network.tileSync.GunMessage
import com.gitlab.minecraft_defense_force.asm.network.tileSync.LSDGuiOperationMessage
import com.gitlab.minecraft_defense_force.asm.network.tileSync.LSDOperationMessage
import com.gitlab.minecraft_defense_force.asm.network.tileSync.MSetSeat
import com.gitlab.minecraft_defense_force.asm.network.tileSync.NBTDataMessage
import com.gitlab.minecraft_defense_force.asm.network.tileSync.OperatingModeMessage
import com.gitlab.minecraft_defense_force.asm.network.tileSync.PowerMessage
import com.gitlab.minecraft_defense_force.asm.network.tileSync.RPowerMessage
import com.gitlab.minecraft_defense_force.asm.network.tileSync.RUYKMode
import com.gitlab.minecraft_defense_force.asm.network.tileSync.RadarEnabledMessage
import com.gitlab.minecraft_defense_force.asm.network.tileSync.RequestCableConnectionDataMessage
import com.gitlab.minecraft_defense_force.asm.network.tileSync.RequestNBTDataMessage
import com.gitlab.minecraft_defense_force.asm.network.tileSync.RequestRadarEnabledMessage
import com.gitlab.minecraft_defense_force.asm.network.tileSync.RequestUYQ21ModeChangeMessage
import com.gitlab.minecraft_defense_force.asm.network.tileSync.RotateONOFFMessage
import com.gitlab.minecraft_defense_force.asm.network.tileSync.SyncAutoWeaponMessage
import com.gitlab.minecraft_defense_force.asm.network.tileSync.UYK44ModeSetMessage
import com.gitlab.minecraft_defense_force.asm.network.tileSync.UYKModeSetMessage
import cpw.mods.fml.common.network.NetworkRegistry
import cpw.mods.fml.common.network.NetworkRegistry.TargetPoint
import cpw.mods.fml.common.network.simpleimpl.IMessage
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler
import cpw.mods.fml.common.network.simpleimpl.SimpleNetworkWrapper
import cpw.mods.fml.relauncher.Side
import kotlin.jvm.internal.Intrinsics
import net.minecraft.entity.player.EntityPlayerMP

public object PacketHandlerASM {
   private final val INSTANCE: SimpleNetworkWrapper = NetworkRegistry.INSTANCE.newSimpleChannel("AegisSystemMod")
   @JvmStatic
   public PacketHandlerASM INSTANCE = PacketHandlerASM();

   public fun init() {
      this.registerMessage(RequestSpawnDemoEntity.Companion, RequestSpawnDemoEntity::class.java, 4, Side.SERVER)
      this.registerMessage(SwitchVLSPage.Companion, SwitchVLSPage::class.java, 13, Side.SERVER)
      this.registerMessage(ActsModeSet.Companion, ActsModeSet::class.java, 14, Side.SERVER)
      this.registerMessage(AddRequestTargetMessage.Companion, AddRequestTargetMessage::class.java, 16, Side.SERVER)
      this.registerMessage(LancingItemDataUpdateToServerMessage.Companion, LancingItemDataUpdateToServerMessage::class.java, 17, Side.SERVER)
      this.registerMessage(WaypointUpdateMessage.Companion, WaypointUpdateMessage::class.java, 20, Side.SERVER)
      this.registerMessage(GunLancingItemDataUpdateToServerMessage.Companion, GunLancingItemDataUpdateToServerMessage::class.java, 112, Side.SERVER)
      this.registerMessage(GunManualFirePermissionMessage.Companion, GunManualFirePermissionMessage::class.java, 115, Side.SERVER)
      this.registerMessage(GunManualFireLaunchMessage.Companion, GunManualFireLaunchMessage::class.java, 116, Side.SERVER)
      this.registerMessage(MissileRequestSyncMessage.Companion, MissileRequestSyncMessage::class.java, 35, Side.SERVER)
      this.registerMessage(AllyShareMessage.Companion, AllyShareMessage::class.java, 48, Side.SERVER)
      this.registerMessage(ClearRadarDataMessage.Companion, ClearRadarDataMessage::class.java, 49, Side.SERVER)
      this.registerMessage(OperatingModeMessage.Companion, OperatingModeMessage::class.java, 77, Side.SERVER)
      this.registerMessage(PowerMessage.Companion, PowerMessage::class.java, 69, Side.SERVER)
      this.registerMessage(RequestNBTDataMessage.Companion, RequestNBTDataMessage::class.java, 78, Side.SERVER)
      this.registerMessage(RotateONOFFMessage.Companion, RotateONOFFMessage::class.java, 70, Side.SERVER)
      this.registerMessage(RPowerMessage.Companion, RPowerMessage::class.java, 71, Side.SERVER)
      this.registerMessage(RequestRadarEnabledMessage.Companion, RequestRadarEnabledMessage::class.java, 100, Side.SERVER)
      this.registerMessage(RUYKMode.Companion, RUYKMode::class.java, 72, Side.SERVER)
      this.registerMessage(UYKModeSetMessage.Companion, UYKModeSetMessage::class.java, 73, Side.SERVER)
      this.registerMessage(UYK44ModeSetMessage.Companion, UYK44ModeSetMessage::class.java, 74, Side.SERVER)
      this.registerMessage(LSDOperationMessage.Companion, LSDOperationMessage::class.java, 98, Side.SERVER)
      this.registerMessage(RequestCableConnectionDataMessage.Handler, RequestCableConnectionDataMessage::class.java, 99, Side.SERVER)
      this.registerMessage(RequestUYQ21ModeChangeMessage.Companion, RequestUYQ21ModeChangeMessage::class.java, 66, Side.SERVER)
      this.registerMessage(RequestLink11Setting.Companion, RequestLink11Setting::class.java, 83, Side.SERVER)
      this.registerMessage(SetLink11SettingMessage.Companion, SetLink11SettingMessage::class.java, 80, Side.SERVER)
      this.registerMessage(CTULShowMessage.Companion, CTULShowMessage::class.java, 0, Side.CLIENT)
      this.registerMessage(DEADMessage.Companion, DEADMessage::class.java, 1, Side.CLIENT)
      this.registerMessage(PositionSoundMessage.Companion, PositionSoundMessage::class.java, 3, Side.CLIENT)
      this.registerMessage(SendChatMessage.Companion, SendChatMessage::class.java, 5, Side.CLIENT)
      this.registerMessage(SetASMDebug.Companion, SetASMDebug::class.java, 6, Side.CLIENT)
      this.registerMessage(AddRequestTargetResultMessage.Companion, AddRequestTargetResultMessage::class.java, 8, Side.CLIENT)
      this.registerMessage(ShowToastLIFireResult.Companion, ShowToastLIFireResult::class.java, 9, Side.CLIENT)
      this.registerMessage(PowerCantChangeMessage.Companion, PowerCantChangeMessage::class.java, 10, Side.CLIENT)
      this.registerMessage(ActsModeSet.Companion, ActsModeSet::class.java, 14, Side.CLIENT)
      this.registerMessage(LaunchingItemDataNewMessage.Companion, LaunchingItemDataNewMessage::class.java, 18, Side.CLIENT)
      this.registerMessage(LaunchingItemUpdateToCliMessage.Companion, LaunchingItemUpdateToCliMessage::class.java, 19, Side.CLIENT)
      this.registerMessage(GunLaunchingItemDataNewMessage.Companion, GunLaunchingItemDataNewMessage::class.java, 113, Side.CLIENT)
      this.registerMessage(GunLaunchingItemUpdateToCliMessage.Companion, GunLaunchingItemUpdateToCliMessage::class.java, 114, Side.CLIENT)
      this.registerMessage(GunManualFirePermissionMessage.Companion, GunManualFirePermissionMessage::class.java, 115, Side.CLIENT)
      this.registerMessage(LaunchingMessage.Companion, LaunchingMessage::class.java, 32, Side.CLIENT)
      this.registerMessage(MissileExplodeMessage.Companion, MissileExplodeMessage::class.java, 33, Side.CLIENT)
      this.registerMessage(MissileLaunchedMessage.Companion, MissileLaunchedMessage::class.java, 34, Side.CLIENT)
      this.registerMessage(MissileStareMessage.Companion, MissileStareMessage::class.java, 36, Side.CLIENT)
      this.registerMessage(RegDelMissileMessage.Companion, RegDelMissileMessage::class.java, 37, Side.CLIENT)
      this.registerMessage(AllyShareMessage.Companion, AllyShareMessage::class.java, 48, Side.CLIENT)
      this.registerMessage(RadarDataNewMessage.Companion, RadarDataNewMessage::class.java, 50, Side.CLIENT)
      this.registerMessage(RadarDataUpdateMessage.Companion, RadarDataUpdateMessage::class.java, 51, Side.CLIENT)
      this.registerMessage(DebugShowConnectionsMessage.Handler, DebugShowConnectionsMessage::class.java, 54, Side.SERVER)
      this.registerMessage(DebugGetInfoMessage.Handler, DebugGetInfoMessage::class.java, 55, Side.SERVER)
      this.registerMessage(AngPitchYawMessage.Companion, AngPitchYawMessage::class.java, 64, Side.CLIENT)
      this.registerMessage(CableUpdateMessage.Companion, CableUpdateMessage::class.java, 65, Side.CLIENT)
      this.registerMessage(GunMessage.Companion, GunMessage::class.java, 67, Side.CLIENT)
      this.registerMessage(MSetSeat.Companion, MSetSeat::class.java, 68, Side.CLIENT)
      this.registerMessage(PowerMessage.Companion, PowerMessage::class.java, 69, Side.CLIENT)
      this.registerMessage(RadarEnabledMessage.Companion, RadarEnabledMessage::class.java, 76, Side.CLIENT)
      this.registerMessage(RotateONOFFMessage.Companion, RotateONOFFMessage::class.java, 70, Side.CLIENT)
      this.registerMessage(RPowerMessage.Companion, RPowerMessage::class.java, 71, Side.CLIENT)
      this.registerMessage(UYK44ModeSetMessage.Companion, UYK44ModeSetMessage::class.java, 73, Side.CLIENT)
      this.registerMessage(UYKModeSetMessage.Companion, UYKModeSetMessage::class.java, 74, Side.CLIENT)
      this.registerMessage(SyncAutoWeaponMessage.Companion, SyncAutoWeaponMessage::class.java, 75, Side.CLIENT)
      this.registerMessage(OperatingModeMessage.Companion, OperatingModeMessage::class.java, 77, Side.CLIENT)
      this.registerMessage(NBTDataMessage.Companion, NBTDataMessage::class.java, 79, Side.CLIENT)
      this.registerMessage(CableConnectionDataPacketMessage.Handler, CableConnectionDataPacketMessage::class.java, 96, Side.CLIENT)
      this.registerMessage(LSDGuiOperationMessage.Companion, LSDGuiOperationMessage::class.java, 97, Side.CLIENT)
      this.registerMessage(SetLink11SettingMessage.Companion, SetLink11SettingMessage::class.java, 80, Side.CLIENT)
      this.registerMessage(ShowToastLink11ChannelNothing.Companion, ShowToastLink11ChannelNothing::class.java, 81, Side.CLIENT)
      this.registerMessage(ShowToastLink11ChannelTooFar.Companion, ShowToastLink11ChannelTooFar::class.java, 82, Side.CLIENT)
   }

   private fun <REQ : IMessage, REPLY : IMessage?> registerMessage(
      messageHandler: IMessageHandler<REQ, REPLY>,
      requestMessageType: Class<REQ>,
      discriminator: Int,
      sendTo: Side
   ) {
      INSTANCE.registerMessage(messageHandler, requestMessageType, discriminator, sendTo)
   }

   @JvmStatic
   public fun sendPacketServer(message: IMessage) {
      INSTANCE.sendToServer(message)
   }

   @JvmStatic
   public fun sendPacketAll(message: IMessage) {
      INSTANCE.sendToAll(message)
   }

   @JvmStatic
   public fun sendPacketEPM(message: IMessage, EPM: EntityPlayerMP) {
      INSTANCE.sendTo(message, EPM)
   }

   @JvmStatic
   public fun sendPacketAround(message: IMessage, dimension: Int, x: Double, y: Double, z: Double, range: Double) {
      INSTANCE.sendToAllAround(message, TargetPoint(dimension, x, y, z, range))
   }
}
