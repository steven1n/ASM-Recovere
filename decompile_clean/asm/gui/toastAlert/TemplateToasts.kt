package com.gitlab.minecraft_defense_force.asm.gui.toastAlert

public enum class TemplateToasts(menverID: Int, bodyGenerator: () -> ToastItem) {
   SELL_LONGER_POS,
   WCS_FULL,
   ToastLink11ChannelNothing,
   ToastUSC42isNotConnected,
   ToastLink11ChannelTooFar,
   ToastSelectedTargetEntityisCantHit,
   ToastInternalError,
   ToastTargetIsLost,
   ToastTargetCantHit,
   ToastCantPredict,
   ToastPosNotSupported,
   ToastMaximumRecordingTimeHasReached,
   ToastEndOfRecordHasReached,
   ToastNoHasBulletVersion;

   public final val menverID: Int
   public final val bodyGenerator: () -> ToastItem

   init {
      this.menverID = menverID
      this.bodyGenerator = bodyGenerator
   }
}
