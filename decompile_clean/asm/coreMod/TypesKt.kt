package com.gitlab.minecraft_defense_force.asm.coreMod

import kotlin.jvm.internal.Intrinsics
import org.objectweb.asm.Type

public final val EntityAttackEventKt: Type = getObjectType("com/gitlab/minecraft_defense_force/asm/hooks/EntityAttackEventKt")
public final val PlayerLoadChunkEventKt: Type = getObjectType("com/gitlab/minecraft_defense_force/asm/hooks/PlayerLoadChunkEventKt")
public final val HooksKt: Type = getObjectType("com/gitlab/minecraft_defense_force/asm/hooks/HooksKt")
public final val TextureMapKt: Type = getObjectType("com/gitlab/minecraft_defense_force/asm/hooks/TextureMapKt")
public final val Entity: Type = getObjectType("net/minecraft/entity/Entity")
public final val Entity_attackEntityFrom: String = ASMFMLLoadingPlugin.Companion.getSrgOrMcpName("attackEntityFrom", "func_70097_a")
public final val DamageSource: Type = getObjectType("net/minecraft/util/DamageSource")
public final val EntityPlayerMP: Type = getObjectType("net/minecraft/entity/player/EntityPlayerMP")
public final val ChunkCoordIntPair: Type = getObjectType("net/minecraft/world/ChunkCoordIntPair")
public final val PlayerManager: Type = getObjectType("net/minecraft/server/management/PlayerManager")
public final val PlayerManager_getOrCreateChunkWatcher: String = ASMFMLLoadingPlugin.Companion.getSrgOrMcpName("getOrCreateChunkWatcher", "func_72690_a")
public final val PlayerInstance_playersWatchingChunk: String = ASMFMLLoadingPlugin.Companion.getSrgOrMcpName("playersWatchingChunk", "field_73263_b")
public final val PlayerInstance: Type = getObjectType("net/minecraft/server/management/PlayerManager$PlayerInstance")
public final val PlayerInstance_addPlayer: String = ASMFMLLoadingPlugin.Companion.getSrgOrMcpName("addPlayer", "func_73255_a")
public final val PlayerInstance_chunkLocation: String = ASMFMLLoadingPlugin.Companion.getSrgOrMcpName("chunkLocation", "field_73264_c")
public final val TextureMap: Type = getObjectType("net/minecraft/client/renderer/texture/TextureMap")
public final val TextureMap_addPlayer: String = ASMFMLLoadingPlugin.Companion.getSrgOrMcpName("registerIcons", "func_110573_f")
public final val TextureMap_textureType: String = ASMFMLLoadingPlugin.Companion.getSrgOrMcpName("textureType", "field_94255_a")
public final val Set: Type = getObjectType("java/util/Set")
public final val HashMap: Type = getObjectType("java/util/HashMap")
public final val List: Type = getObjectType("java/util/List")
public final val getLoadingPlayersHookMethodName: String = "aegis-system-mod-get-loading-players-hook-method"

public fun getObjectType(internalName: String): Type {
   val var10000: Type = Type.getObjectType(internalName)
   return var10000
}

public fun Type.parms(vararg parameterType: String): String {
   return StringBuilder().append('L').append(`$this$parms`.getInternalName()).append('<').append(ArraysKt.joinToString$default(parameterType, "", null, null, 0, null, null, 62, null)).append(">;").toString()
}
