package com.gitlab.minecraft_defense_force.asm

import com.gitlab.minecraft_defense_force.asm.block.DemoEntity
import com.gitlab.minecraft_defense_force.asm.block.cable.BlockCable
import com.gitlab.minecraft_defense_force.asm.block.cable.ItemBlockCable
import com.gitlab.minecraft_defense_force.asm.block.cable.RenderCable
import com.gitlab.minecraft_defense_force.asm.block.cable.TileCable
import com.gitlab.minecraft_defense_force.asm.block.hitBox.BlockHitBox
import com.gitlab.minecraft_defense_force.asm.block.hitBox.ItemBigBlock
import com.gitlab.minecraft_defense_force.asm.block.hitBox.ItemBlockHitBox
import com.gitlab.minecraft_defense_force.asm.block.hitBox.TileHitBox
import com.gitlab.minecraft_defense_force.asm.block.seat.EntitySeat
import com.gitlab.minecraft_defense_force.asm.cable.serializer.ConnectionHandlerClient
import com.gitlab.minecraft_defense_force.asm.cable.serializer.ConnectionHandlerServer
import com.gitlab.minecraft_defense_force.asm.datalink.Link11
import com.gitlab.minecraft_defense_force.asm.debug.CommandASMDebug
import com.gitlab.minecraft_defense_force.asm.debug.ItemDebugConnections
import com.gitlab.minecraft_defense_force.asm.debug.ItemDebugGetInfo
import com.gitlab.minecraft_defense_force.asm.gui.GuiHandler
import com.gitlab.minecraft_defense_force.asm.machineI.anuyh3.BLockANUYH3
import com.gitlab.minecraft_defense_force.asm.machineI.anuyh3.TileANUYH3
import com.gitlab.minecraft_defense_force.asm.machineI.cicClearBoard.BlockClearBoard
import com.gitlab.minecraft_defense_force.asm.machineI.cicClearBoard.TileClearBoard
import com.gitlab.minecraft_defense_force.asm.machineI.electric.BlockElectric
import com.gitlab.minecraft_defense_force.asm.machineI.electric.TileElectric
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.BlockUYK43
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.TileUYK43
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.TileUYK43_ACTS
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.TileUYK43_ADS
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.TileUYK43_BMD
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.TileUYK43_CD
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.TileUYK43_GunFCS
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.TileUYK43_LINK
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.TileUYK43_SPY1D
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.TileUYK43_WCS
import com.gitlab.minecraft_defense_force.asm.machineI.uyk44.BlockUYK44
import com.gitlab.minecraft_defense_force.asm.machineI.uyk44.TileSimpleUYK44
import com.gitlab.minecraft_defense_force.asm.machineI.uyk44.TileUYK44CIWS
import com.gitlab.minecraft_defense_force.asm.machineI.uyk44.TileUYK44DataLINK11
import com.gitlab.minecraft_defense_force.asm.machineI.uyk44.TileUYK44GunFCS
import com.gitlab.minecraft_defense_force.asm.machineI.uyk44.TileUYK44HarpoonMissile
import com.gitlab.minecraft_defense_force.asm.machineI.uyk44.TileUYK44MissileFCS
import com.gitlab.minecraft_defense_force.asm.machineI.uyk44.TileUYK44MissileVLS
import com.gitlab.minecraft_defense_force.asm.machineI.uyk44.TileUYK44SatelliteTR
import com.gitlab.minecraft_defense_force.asm.machineI.uyk44.TileUYK44SurfaceRadar
import com.gitlab.minecraft_defense_force.asm.machineI.uyq21.BlockUYQ21
import com.gitlab.minecraft_defense_force.asm.machineI.uyq21.TileUYQ21
import com.gitlab.minecraft_defense_force.asm.machineO.bmdL.BlockBMDL
import com.gitlab.minecraft_defense_force.asm.machineO.bmdL.TileBMDL
import com.gitlab.minecraft_defense_force.asm.machineO.bmdRUHF.BlockBMDR
import com.gitlab.minecraft_defense_force.asm.machineO.bmdRUHF.TileBMDR
import com.gitlab.minecraft_defense_force.asm.machineO.fcS2.BlockFCS2
import com.gitlab.minecraft_defense_force.asm.machineO.fcS2.TileFCS2
import com.gitlab.minecraft_defense_force.asm.machineO.fcS2_31.BlockFCS2_31
import com.gitlab.minecraft_defense_force.asm.machineO.fcS2_31.TileFCS2_31
import com.gitlab.minecraft_defense_force.asm.machineO.nolQ2.BlockNOLQ2
import com.gitlab.minecraft_defense_force.asm.machineO.nolQ2.TileNOLQ2
import com.gitlab.minecraft_defense_force.asm.machineO.nora1.BlockNORA
import com.gitlab.minecraft_defense_force.asm.machineO.nora1.TileNORA
import com.gitlab.minecraft_defense_force.asm.machineO.norq1.BlockNORQ1
import com.gitlab.minecraft_defense_force.asm.machineO.norq1.TileNORQ1
import com.gitlab.minecraft_defense_force.asm.machineO.orq1.BlockORQ1
import com.gitlab.minecraft_defense_force.asm.machineO.orq1.TileORQ1
import com.gitlab.minecraft_defense_force.asm.machineO.spg62.BlockSPG62
import com.gitlab.minecraft_defense_force.asm.machineO.spg62.TileSPG62
import com.gitlab.minecraft_defense_force.asm.machineO.spq_9.BlockSPQ9
import com.gitlab.minecraft_defense_force.asm.machineO.spq_9.TileSPQ9
import com.gitlab.minecraft_defense_force.asm.machineO.strAntena.BlockSTR
import com.gitlab.minecraft_defense_force.asm.machineO.strAntena.TileSTR
import com.gitlab.minecraft_defense_force.asm.machineO.tacan.BlockTACAN
import com.gitlab.minecraft_defense_force.asm.machineO.tacan.TileTACAN
import com.gitlab.minecraft_defense_force.asm.machineO.usc42.BlockUSC42
import com.gitlab.minecraft_defense_force.asm.machineO.usc42.TileUSC42
import com.gitlab.minecraft_defense_force.asm.missile.entity.EntitySM2
import com.gitlab.minecraft_defense_force.asm.missile.entity.EntitySRBOC
import com.gitlab.minecraft_defense_force.asm.missile.entity.EntityTcTM
import com.gitlab.minecraft_defense_force.asm.missile.item.MissileCanister13Item
import com.gitlab.minecraft_defense_force.asm.missile.item.MissileCanister14Item
import com.gitlab.minecraft_defense_force.asm.missile.item.MissileCanister15Item
import com.gitlab.minecraft_defense_force.asm.missile.item.MissileCanister214Item
import com.gitlab.minecraft_defense_force.asm.missile.item.MissileCanister21Item
import com.gitlab.minecraft_defense_force.asm.missile.item.MissileCanister25Item
import com.gitlab.minecraft_defense_force.asm.missile.item.MissileESSMItem
import com.gitlab.minecraft_defense_force.asm.missile.item.MissileSM2Block4Item
import com.gitlab.minecraft_defense_force.asm.missile.item.MissileSM2Item
import com.gitlab.minecraft_defense_force.asm.missile.item.MissileSM3Item
import com.gitlab.minecraft_defense_force.asm.missile.item.MissileSRBOCItem
import com.gitlab.minecraft_defense_force.asm.missile.item.MissileTcTMItem
import com.gitlab.minecraft_defense_force.asm.missile.item.MissileVLAItem
import com.gitlab.minecraft_defense_force.asm.modelLoader.CustomModelLoader
import com.gitlab.minecraft_defense_force.asm.network.PacketHandlerASM
import com.gitlab.minecraft_defense_force.asm.particle.FireParticleIIconManager
import com.gitlab.minecraft_defense_force.asm.radar.lsd.BlockLSD
import com.gitlab.minecraft_defense_force.asm.radar.lsd.TileLSD
import com.gitlab.minecraft_defense_force.asm.radar.ops20.BlockOPS20
import com.gitlab.minecraft_defense_force.asm.radar.ops20.TileOPS20
import com.gitlab.minecraft_defense_force.asm.radar.ops24b.BlockOPS24B
import com.gitlab.minecraft_defense_force.asm.radar.ops24b.TileOPS24B
import com.gitlab.minecraft_defense_force.asm.radar.ops28.BlockOPS28
import com.gitlab.minecraft_defense_force.asm.radar.ops28.TileOPS28
import com.gitlab.minecraft_defense_force.asm.radar.sps49.BlockSPS49
import com.gitlab.minecraft_defense_force.asm.radar.sps49.TileSPS49
import com.gitlab.minecraft_defense_force.asm.radar.spy1d_V5.BlockSPY1DV5
import com.gitlab.minecraft_defense_force.asm.radar.spy1d_V5.TileSPY1DV5
import com.gitlab.minecraft_defense_force.asm.radar.spy1d_V6.BlockSPY1DV6
import com.gitlab.minecraft_defense_force.asm.radar.spy1d_V6.TileSPY1DV6
import com.gitlab.minecraft_defense_force.asm.radarEntity.server.ServerEntityRadarAccess
import com.gitlab.minecraft_defense_force.asm.toolStruct.IChunkLoadHandler
import com.gitlab.minecraft_defense_force.asm.weapon.ciwsBlock1B.BlockCIWSBlock1B
import com.gitlab.minecraft_defense_force.asm.weapon.ciwsBlock1B.TileCIWSBlock1B
import com.gitlab.minecraft_defense_force.asm.weapon.ciwsBlock1B.bulletCIWS.EntityBulletCIWS
import com.gitlab.minecraft_defense_force.asm.weapon.ciwsBlock1B.bulletCIWS.ItemBulletCIWS
import com.gitlab.minecraft_defense_force.asm.weapon.mk137CHLauncher.BlockCHLauncher
import com.gitlab.minecraft_defense_force.asm.weapon.mk137CHLauncher.TileCHLauncher
import com.gitlab.minecraft_defense_force.asm.weapon.mk141HMLauncher.BlockHMLauncher
import com.gitlab.minecraft_defense_force.asm.weapon.mk141HMLauncher.TileHMLauncher
import com.gitlab.minecraft_defense_force.asm.weapon.mk455inchGun.bullet5inch.EntityBullet5inch
import com.gitlab.minecraft_defense_force.asm.weapon.mk455inchGun.bullet5inch.ItemBullet5inch
import com.gitlab.minecraft_defense_force.asm.weapon.mk455inchGun.cartridge5inch.EntityCartridge5inch
import com.gitlab.minecraft_defense_force.asm.weapon.mk455inchGun.mod2.BlockMk455inchGunMod2
import com.gitlab.minecraft_defense_force.asm.weapon.mk455inchGun.mod2.TileMk455inchGunMod2
import com.gitlab.minecraft_defense_force.asm.weapon.mk455inchGun.mod4.BlockMk455inchGunMod4
import com.gitlab.minecraft_defense_force.asm.weapon.mk455inchGun.mod4.TileMk455inchGunMod4
import com.gitlab.minecraft_defense_force.asm.weapon.otoM127mm.BlockOtoM127mm
import com.gitlab.minecraft_defense_force.asm.weapon.otoM127mm.TileOtoM127mm
import com.gitlab.minecraft_defense_force.asm.weapon.otoM127mm.bullet127.EntityBullet127mm
import com.gitlab.minecraft_defense_force.asm.weapon.otoM127mm.bullet127.ItemBullet127mm
import com.gitlab.minecraft_defense_force.asm.weapon.otoM127mm.cartridge127.EntityCartridge127mm
import com.gitlab.minecraft_defense_force.asm.weapon.vls.mk158.BlockMk158VLS
import com.gitlab.minecraft_defense_force.asm.weapon.vls.mk158.TileMk158VLS
import com.gitlab.minecraft_defense_force.asm.weapon.vls.mk159.BlockMk159VLS
import com.gitlab.minecraft_defense_force.asm.weapon.vls.mk159.TileMk159VLS
import cpw.mods.fml.client.registry.RenderingRegistry
import cpw.mods.fml.common.FMLCommonHandler
import cpw.mods.fml.common.Mod
import cpw.mods.fml.common.SidedProxy
import cpw.mods.fml.common.Mod.EventHandler
import cpw.mods.fml.common.Mod.Instance
import cpw.mods.fml.common.event.FMLInitializationEvent
import cpw.mods.fml.common.event.FMLMissingMappingsEvent
import cpw.mods.fml.common.event.FMLPreInitializationEvent
import cpw.mods.fml.common.event.FMLServerStartingEvent
import cpw.mods.fml.common.event.FMLMissingMappingsEvent.MissingMapping
import cpw.mods.fml.common.eventhandler.EventBus
import cpw.mods.fml.common.eventhandler.SubscribeEvent
import cpw.mods.fml.common.network.NetworkRegistry
import cpw.mods.fml.common.registry.EntityRegistry
import cpw.mods.fml.common.registry.GameRegistry
import cpw.mods.fml.relauncher.Side
import kotlin.jvm.internal.Intrinsics
import net.minecraft.block.Block
import net.minecraft.command.ICommand
import net.minecraft.creativetab.CreativeTabs
import net.minecraft.entity.Entity
import net.minecraft.item.Item
import net.minecraft.nbt.NBTTagCompound
import net.minecraft.tileentity.TileEntity
import net.minecraft.world.World
import net.minecraftforge.common.ForgeChunkManager
import net.minecraftforge.common.MinecraftForge
import net.minecraftforge.common.ForgeChunkManager.Ticket
import net.minecraftforge.common.config.Property.Type
import net.minecraftforge.event.world.WorldEvent.Load
import net.minecraftforge.event.world.WorldEvent.Unload

@Mod(modid = "AegisSystemMod", name = "Aegis System Mod", version = "1.5.7a", guiFactory = "com.gitlab.minecraft_defense_force.asm.gui.ASMModGuiFactory")
public class ModAegisSystem {
   @Instance("AegisSystemMod")
   @JvmStatic
   public ModAegisSystem instance;
   @SidedProxy(clientSide = "com.gitlab.minecraft_defense_force.asm.ASMClientProxy", serverSide = "com.gitlab.minecraft_defense_force.asm.ASMCommonProxy")
   @JvmStatic
   public ASMProxy proxy;
   @JvmStatic
   private CreativeTabs ASMTabs = ASMCreativeTab("AegisSystemMod");
   @JvmStatic
   private boolean asmEnabled;
   @JvmStatic
   public BlockUYK43 a;
   @JvmStatic
   public Item itemSM2;
   @JvmStatic
   public Item itemVLA;
   @JvmStatic
   public Item itemTcTM;
   @JvmStatic
   public Item itemESSM;
   @JvmStatic
   public Item itemSRBOC;
   @JvmStatic
   public Item itemSM3;
   @JvmStatic
   public Item itemSM2Block4;
   @JvmStatic
   public Item itemCan13;
   @JvmStatic
   public Item itemCan14;
   @JvmStatic
   public Item itemCan15;
   @JvmStatic
   public Item itemCan25;
   @JvmStatic
   public Item itemCan214;
   @JvmStatic
   public Item itemCan21;
   @JvmStatic
   public Item itemBulletCIWS;
   @JvmStatic
   public Item itemBullet127Mm;
   @JvmStatic
   public java.lang.String DOMAIN = "aegissystemmod";
   @JvmStatic
   public java.lang.String MOD_ID = "AegisSystemMod";
   @JvmStatic
   private int CableRenderId;
   @JvmStatic
   public ModAegisSystem.Companion Companion = ModAegisSystem.Companion(null);

   @EventHandler
   public fun serverLoad(event: FMLServerStartingEvent) {
      event.registerServerCommand(CommandASM() as ICommand)
      event.registerServerCommand(CommandASMDebug() as ICommand)
   }

   @SubscribeEvent
   public fun worldUnload(event: Unload) {
      asmEnabled = false
      proxy.setReset()
      TickEventManager.INSTANCE.resetCableTickUpdate(event.world.field_72995_K)
      DemoEntity.Companion.resetList()
      Link11.Companion.init()
      InitTickWhenStart.Companion.init()
   }

   @SubscribeEvent
   public fun worldLoad(event: Load) {
      proxy.setReset()
      FMLCommonHandler.instance().bus().register(InitTickWhenStart())
   }

   @EventHandler
   public fun preInit(event: FMLPreInitializationEvent) {
      val var10000: FMLCommonHandler = FMLCommonHandler.instance()
      if (var10000.getSide() === Side.SERVER
         )
       {
         throw IllegalStateException("ASM: Can't run on Server!") as java.lang.Throwable
      } else {
         ASMConfigCore.INSTANCE.loadConfig(event)
         ForgeChunkManager.addConfigProperty(instance, "maximumTicketCount", String.valueOf(4000), Type.INTEGER)
         Logger.registry(event)
         MinecraftForge.EVENT_BUS.register(this)
         PacketHandlerASM.INSTANCE.init()
         ASMDebug.INSTANCE.init()
         if (event.getSide() === Side.CLIENT
            )
          {
            CustomModelLoader.INSTANCE.init()
            MinecraftForge.EVENT_BUS.register(FireParticleIIconManager.INSTANCE)
         }

         ForgeChunkManager.setForcedChunkLoadingCallback(this, { tickets, world ->
               var flag: Boolean = false
               val var5: java.util.Iterator = tickets.iterator()

               while (var5.hasNext()) {
                  val ticket: Ticket = var5.next() as Ticket
                  if (ticket.getEntity() is IChunkLoadHandler
                     )
                   {
                     flag = true
                     val var10000: Entity = ticket.getEntity()
                     if (var10000 == null) {
                        throw TypeCastException("null cannot be cast to non-null type com.gitlab.minecraft_defense_force.asm.toolStruct.IChunkLoadHandler")
                     }

                     var10000 as IChunkLoadHandler.chunkLoaderInit(ticket)
                  } else {
                     val tags: NBTTagCompound = ticket.getModData()
                     if (!tags.func_82582_d() && world != null) {
                        val tileEntity: TileEntity = world.func_147438_o(tags.func_74762_e("xCoord"), tags.func_74762_e("yCoord"), tags.func_74762_e("zCoord"))
                        if (tileEntity is IChunkLoadHandler) {
                           flag = true
                           tileEntity as IChunkLoadHandler.chunkLoaderInit(ticket)
                        }
                     }
                  }
               }

               if (flag) {
                  Logger.info("ticketsLoaded")
               }
            })
         GameRegistry.registerBlock(BlockCable.INSTANCE as Block, ItemBlockCable::class.java, "CableBlock")
         GameRegistry.registerBlock(BLockANUYH3.INSTANCE as Block, "anuyh3")
         GameRegistry.registerBlock(BlockClearBoard.INSTANCE as Block, "Clearboard")
         GameRegistry.registerBlock(BlockElectric.INSTANCE as Block, "Electric")
         GameRegistry.registerBlock(BlockUYQ21.INSTANCE as Block, "Control")
         GameRegistry.registerBlock(BlockUYK43.INSTANCE as Block, "UYK-43")
         GameRegistry.registerBlock(BlockUYK44.INSTANCE as Block, "UYK-44")
         GameRegistry.registerBlock(BlockBMDL.INSTANCE as Block, "BMDLBlock")
         GameRegistry.registerBlock(BlockBMDR.INSTANCE as Block, "BMDRBlock")
         GameRegistry.registerBlock(BlockFCS2.INSTANCE as Block, "FCS2Block")
         GameRegistry.registerBlock(BlockFCS2_31.INSTANCE as Block, "FCS2-31Block")
         GameRegistry.registerBlock(BlockNOLQ2.INSTANCE as Block, "NOLQ2")
         GameRegistry.registerBlock(BlockNORA.INSTANCE as Block, "NoraBlock")
         GameRegistry.registerBlock(BlockNORQ1.INSTANCE as Block, "NORQ")
         GameRegistry.registerBlock(BlockORQ1.INSTANCE as Block, "ORQ1")
         GameRegistry.registerBlock(BlockSPG62.INSTANCE as Block, "SPG62Block")
         GameRegistry.registerBlock(BlockSPQ9.INSTANCE as Block, "SPQ9Block")
         GameRegistry.registerBlock(BlockSTR.INSTANCE as Block, "STRBlock")
         GameRegistry.registerBlock(BlockTACAN.INSTANCE as Block, "TACAN")
         GameRegistry.registerBlock(BlockUSC42.INSTANCE as Block, "USC-42")
         GameRegistry.registerBlock(BlockOPS20.INSTANCE as Block, "OPS20")
         GameRegistry.registerBlock(BlockOPS24B.INSTANCE as Block, "OPS24B")
         GameRegistry.registerBlock(BlockOPS28.INSTANCE as Block, "OPS28Block")
         GameRegistry.registerBlock(BlockSPS49.INSTANCE as Block, "SPS49Block")
         GameRegistry.registerBlock(BlockLSD.INSTANCE as Block, null, "RadarGuiBlock")
         GameRegistry.registerItem(ItemBigBlock(BlockLSD.INSTANCE as Block) as Item, "RadarGuiBlock")
         GameRegistry.registerBlock(BlockSPY1DV6.INSTANCE as Block, null, "SPY1D_V6")
         GameRegistry.registerItem(ItemBigBlock(BlockSPY1DV6.INSTANCE as Block) as Item, "SPY1D_V6")
         GameRegistry.registerBlock(BlockSPY1DV5.INSTANCE as Block, null, "SPY1D_V5")
         GameRegistry.registerItem(ItemBigBlock(BlockSPY1DV5.INSTANCE as Block) as Item, "SPY1D_V5")
         GameRegistry.registerBlock(BlockCIWSBlock1B.INSTANCE as Block, "CIWS_Block1B")
         GameRegistry.registerBlock(BlockCHLauncher.INSTANCE as Block, "CHLauncher")
         GameRegistry.registerBlock(BlockHMLauncher.INSTANCE as Block, "HMLauncher")
         GameRegistry.registerBlock(BlockOtoM127mm.INSTANCE as Block, "OtoM127mm")
         GameRegistry.registerBlock(BlockMk455inchGunMod2.INSTANCE as Block, "Mk455inchGunMod2")
         GameRegistry.registerBlock(BlockMk455inchGunMod4.INSTANCE as Block, "Mk455inchGunMod4")
         GameRegistry.registerBlock(BlockMk158VLS.INSTANCE as Block, "Mk158VLSBlock")
         GameRegistry.registerBlock(BlockMk159VLS.INSTANCE as Block, "Mk159VLSBlock")
         GameRegistry.registerBlock(BlockHitBox.INSTANCE as Block, null, "HitBoxBlock")
         GameRegistry.registerItem(ItemBlockHitBox.INSTANCE as Item, "HitBoxBlock")
         itemSM2 = MissileSM2Item()
         itemTcTM = MissileTcTMItem()
         itemVLA = MissileVLAItem()
         itemESSM = MissileESSMItem()
         itemSRBOC = MissileSRBOCItem()
         itemSM3 = MissileSM3Item()
         itemSM2Block4 = MissileSM2Block4Item()
         itemCan13 = MissileCanister13Item()
         itemCan14 = MissileCanister14Item()
         itemCan15 = MissileCanister15Item()
         itemCan25 = MissileCanister25Item()
         itemCan214 = MissileCanister214Item()
         itemCan21 = MissileCanister21Item()
         itemBulletCIWS = ItemBulletCIWS()
         itemBullet127Mm = ItemBullet127mm()
         GameRegistry.registerItem(itemSM2, "Item_SM-2")
         GameRegistry.registerItem(itemCan13, "Used_Mk.13_canister")
         GameRegistry.registerItem(itemTcTM, "Item_TcTM")
         GameRegistry.registerItem(itemCan14, "Used_Mk.14_canister")
         GameRegistry.registerItem(itemVLA, "Item_ASR")
         GameRegistry.registerItem(itemCan15, "Used_Mk.15_canister")
         GameRegistry.registerItem(itemESSM, "Item_ESSM")
         GameRegistry.registerItem(itemCan25, "Used_Mk.25_canister")
         GameRegistry.registerItem(itemSRBOC, "Item_SRBOC")
         GameRegistry.registerItem(itemCan214, "Used_Mk.214_canister")
         GameRegistry.registerItem(itemSM3, "Item_SM3")
         GameRegistry.registerItem(itemCan21, "Used_Mk.21_canister")
         GameRegistry.registerItem(itemSM2Block4, "Item_SM2_Block4")
         GameRegistry.registerItem(LauncherItem(), "LauncherItem")
         GameRegistry.registerItem(itemBulletCIWS, "Bullet_CIWS")
         GameRegistry.registerItem(ItemBullet5inch(), "Bullet_5inch")
         GameRegistry.registerItem(itemBullet127Mm, "Bullet_127mm")
         GameRegistry.registerItem(ItemDebugConnections.INSTANCE, "ItemDebugConnections")
         GameRegistry.registerItem(ItemDebugGetInfo.INSTANCE, "ItemDebugGetInfo")
      }
   }

   @EventHandler
   public fun init(event: FMLInitializationEvent) {
      EntityRegistry.registerModEntity(EntitySM2::class.java, "SM-2", 0, this, 30000000, 1, true)
      EntityRegistry.registerModEntity(EntityBulletCIWS::class.java, "BulletCIWS", 1, this, 30000000, 1, true)
      EntityRegistry.registerModEntity(EntityBullet5inch::class.java, "Bullet5inch", 8, this, 30000000, 1, true)
      EntityRegistry.registerModEntity(EntityCartridge5inch::class.java, "Cartridge5inch", 9, this, 30000000, 1, true)
      EntityRegistry.registerModEntity(EntityBullet127mm::class.java, "Bullet127mm", 2, this, 30000000, 1, true)
      EntityRegistry.registerModEntity(EntityCartridge127mm::class.java, "Cartridge127mm", 3, this, 30000000, 1, true)
      EntityRegistry.registerModEntity(EntitySRBOC::class.java, "SRBOC", 5, this, 30000000, 1, true)
      EntityRegistry.registerModEntity(EntityTcTM::class.java, "TcTM", 7, this, 30000000, 1, true)
      EntityRegistry.registerModEntity(EntitySeat::class.java, "Seat", 4, this, 30000000, Integer.MAX_VALUE, false)
      EntityRegistry.registerModEntity(DemoEntity::class.java, "DemoEntity", 6, this, 30000000, 1, true)
      GameRegistry.registerTileEntity(TileCable::class.java, "TileCable")
      GameRegistry.registerTileEntity(TileHitBox::class.java, "TileHitBox")
      GameRegistry.registerTileEntity(TileANUYH3::class.java, "TileANUYH3")
      GameRegistry.registerTileEntity(TileClearBoard::class.java, "TileClearBoard")
      GameRegistry.registerTileEntity(TileElectric::class.java, "Tile_electric")
      GameRegistry.registerTileEntity(TileUYQ21::class.java, "Tile_Fire")
      GameRegistry.registerTileEntity(TileUYK43::class.java, "TileUYK43")
      GameRegistry.registerTileEntity(TileUYK43_ADS::class.java, "TileUYK43_ADS")
      GameRegistry.registerTileEntity(TileUYK43_CD::class.java, "TileUYK43_CD")
      GameRegistry.registerTileEntity(TileUYK43_LINK::class.java, "TileUYK43_LINK")
      GameRegistry.registerTileEntity(TileUYK43_SPY1D::class.java, "TileUYK43_SPY1D")
      GameRegistry.registerTileEntity(TileUYK43_WCS::class.java, "TileUYK43_WCS")
      GameRegistry.registerTileEntity(TileUYK43_GunFCS::class.java, "TileUYK43_GunFCS")
      GameRegistry.registerTileEntity(TileUYK43_BMD::class.java, "TileUYK43_BMD")
      GameRegistry.registerTileEntity(TileUYK43_ACTS::class.java, "TileUYK43_ACTS")
      GameRegistry.registerTileEntity(TileUYK44SatelliteTR::class.java, "TileUYK44SatelliteTR")
      GameRegistry.registerTileEntity(TileUYK44SurfaceRadar::class.java, "TileUYK44SurfaceRadar")
      GameRegistry.registerTileEntity(TileUYK44DataLINK11::class.java, "TileUYK44DataLINK11")
      GameRegistry.registerTileEntity(TileUYK44HarpoonMissile::class.java, "TileUYK44HarpoonMissile")
      GameRegistry.registerTileEntity(TileUYK44MissileVLS::class.java, "TileUYK44MissileVLS")
      GameRegistry.registerTileEntity(TileUYK44GunFCS::class.java, "TileUYK44GunFCS")
      GameRegistry.registerTileEntity(TileUYK44MissileFCS::class.java, "TileUYK44MissileFCS")
      GameRegistry.registerTileEntity(TileUYK44CIWS::class.java, "TileUYK44CIWS")
      GameRegistry.registerTileEntity(TileSimpleUYK44::class.java, "TileSimpleUYK44")
      GameRegistry.registerTileEntity(TileBMDL::class.java, "TileBMDL")
      GameRegistry.registerTileEntity(TileBMDR::class.java, "TileBMDR")
      GameRegistry.registerTileEntity(TileFCS2::class.java, "TileFCS2")
      GameRegistry.registerTileEntity(TileFCS2_31::class.java, "TileFCS2-31")
      GameRegistry.registerTileEntity(TileNOLQ2::class.java, "TileNOLQ2")
      GameRegistry.registerTileEntity(TileNORA::class.java, "Tile_Nora")
      GameRegistry.registerTileEntity(TileNORQ1::class.java, "TileNORQ1")
      GameRegistry.registerTileEntity(TileORQ1::class.java, "TileORQ1")
      GameRegistry.registerTileEntity(TileSPG62::class.java, "TileSPG62")
      GameRegistry.registerTileEntity(TileSPQ9::class.java, "TileSPQ9")
      GameRegistry.registerTileEntity(TileSTR::class.java, "TileSTR")
      GameRegistry.registerTileEntity(TileTACAN::class.java, "TileTACAN")
      GameRegistry.registerTileEntity(TileUSC42::class.java, "TileUSC42")
      GameRegistry.registerTileEntity(TileLSD::class.java, "TileRadarGui")
      GameRegistry.registerTileEntity(TileOPS20::class.java, "TileOPS20")
      GameRegistry.registerTileEntity(TileOPS24B::class.java, "TileOPS24B")
      GameRegistry.registerTileEntity(TileOPS28::class.java, "TileOPS28")
      GameRegistry.registerTileEntity(TileSPS49::class.java, "TileSPS49")
      GameRegistry.registerTileEntity(TileSPY1DV6::class.java, "Tile_SYP1D_V6")
      GameRegistry.registerTileEntity(TileSPY1DV5::class.java, "Tile_SYP1D_V5")
      GameRegistry.registerTileEntity(TileCIWSBlock1B::class.java, "TileCIWSBlock1B")
      GameRegistry.registerTileEntity(TileCHLauncher::class.java, "TileCHLauncher")
      GameRegistry.registerTileEntity(TileHMLauncher::class.java, "TileHMLauncher")
      GameRegistry.registerTileEntity(TileOtoM127mm::class.java, "TileOtoM127mm")
      GameRegistry.registerTileEntity(TileMk455inchGunMod2::class.java, "TileMk455inchGunMod2")
      GameRegistry.registerTileEntity(TileMk455inchGunMod4::class.java, "TileMk455inchGunMod4")
      GameRegistry.registerTileEntity(TileMk158VLS::class.java, "TileMk158VLS")
      GameRegistry.registerTileEntity(TileMk159VLS::class.java, "TileMk159VLS")
      NetworkRegistry.INSTANCE.registerGuiHandler(instance, GuiHandler())
      FMLCommonHandler.instance().bus().register(TickEventManager.INSTANCE)
      FMLCommonHandler.instance().bus().register(ASMConfigCore.EventHandler.INSTANCE)
      FMLCommonHandler.instance().bus().register(ServerEntityRadarAccess.EventHandler)
      MinecraftForge.EVENT_BUS.register(EntityHitEventHandler.INSTANCE)
      MinecraftForge.EVENT_BUS.register(ForceEntityEventHandler.INSTANCE)
      MinecraftForge.EVENT_BUS.register(ConnectionHandlerServer.INSTANCE)
      FMLCommonHandler.instance().bus().register(ConnectionHandlerServer.INSTANCE)
      MinecraftForge.EVENT_BUS.register(ConnectionHandlerClient.INSTANCE)
      FMLCommonHandler.instance().bus().register(ConnectionHandlerClient.INSTANCE)
      com.gitlab.minecraft_defense_force.asm.recipe.ASMRecipe.Companion.registerRecipe()
      val var10000: FMLCommonHandler = FMLCommonHandler.instance()
      if (var10000.getSide() === Side.CLIENT
         )
       {
         proxy.registerRenderer()
         CableRenderId = RenderingRegistry.getNextAvailableRenderId()
         RenderingRegistry.registerBlockHandler(RenderCable())
      }

      proxy.init()
   }

   @EventHandler
   public fun missingMap(event: FMLMissingMappingsEvent) {
      val var3: java.util.Iterator = event.getAll().iterator()

      while (var3.hasNext()) {
         val missingMapping: MissingMapping = var3.next() as MissingMapping
         if (Intrinsics.areEqual(missingMapping.name, "AegisSystemMod:DummyBlockFire")) {
            missingMapping.ignore()
         }
      }
   }

   public companion object {
      public final lateinit var instance: ModAegisSystem

      public final lateinit var proxy: ASMProxy

      public final val ASMTabs: CreativeTabs

      public final var asmEnabled: Boolean
         internal set

      public final lateinit var a: BlockUYK43
         internal set

      public final lateinit var itemSM2: Item
         internal set

      public final lateinit var itemVLA: Item
         internal set

      public final lateinit var itemTcTM: Item
         internal set

      public final lateinit var itemESSM: Item
         internal set

      public final lateinit var itemSRBOC: Item
         internal set

      public final lateinit var itemSM3: Item
         internal set

      public final lateinit var itemSM2Block4: Item
         internal set

      public final lateinit var itemCan13: Item
         internal set

      public final lateinit var itemCan14: Item
         internal set

      public final lateinit var itemCan15: Item
         internal set

      public final lateinit var itemCan25: Item
         internal set

      public final lateinit var itemCan214: Item
         internal set

      public final lateinit var itemCan21: Item
         internal set

      public final lateinit var itemBulletCIWS: Item
         internal set

      public final lateinit var itemBullet127Mm: Item
         internal set

      public final var CableRenderId: Int
         internal set
   }
}
