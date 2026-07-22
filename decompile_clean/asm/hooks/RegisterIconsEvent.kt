package com.gitlab.minecraft_defense_force.asm.hooks

import cpw.mods.fml.common.eventhandler.Cancelable
import cpw.mods.fml.common.eventhandler.Event
import kotlin.jvm.internal.Intrinsics
import net.minecraft.client.renderer.texture.IIconRegister
import net.minecraft.util.IIcon

@Cancelable
public class RegisterIconsEvent(textureType: Int, register: IIconRegister) : Event {
   public final val textureType: Int
   public final val register: IIconRegister

   public fun registerIcon(textureName: String): IIcon {
      val var10000: IIcon = this.register.func_94245_a(textureName)
      return var10000
   }

   init {
      Intrinsics.checkParameterIsNotNull(register, "register")
      super()
      this.textureType = textureType
      this.register = register
   }
}
