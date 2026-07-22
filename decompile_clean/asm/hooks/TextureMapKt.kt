@file:JvmName(name = "TextureMapKt")

package com.gitlab.minecraft_defense_force.asm.hooks

import cpw.mods.fml.common.eventhandler.EventBus
import kotlin.jvm.internal.Intrinsics
import net.minecraft.client.renderer.texture.IIconRegister
import net.minecraft.client.renderer.texture.TextureMap
import net.minecraftforge.common.MinecraftForge

public fun fireRegisterIconsEvent(register: TextureMap) {
   MinecraftForge.EVENT_BUS.post(RegisterIconsEvent(register.func_130086_a(), register as IIconRegister))
}
