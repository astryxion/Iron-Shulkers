package com.astryxion.ironshulkerbox.neoforge;

import com.astryxion.ironshulkerbox.IronShulkerBoxes;
import com.astryxion.ironshulkerbox.common.block.IronShulkerBoxesTypes;
import com.astryxion.ironshulkerbox.common.network.TopStacksSyncPacket;
import com.astryxion.ironshulkerbox.common.registraton.IronShulkerBoxesBlockEntityTypes;
import com.astryxion.ironshulkerbox.common.registraton.IronShulkerBoxesBlocks;
import com.astryxion.ironshulkerbox.neoforge.client.IronShulkerBoxesNeoForgeClient;
import net.minecraft.core.component.DataComponents;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.fml.loading.FMLEnvironment;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;
import net.neoforged.neoforge.transfer.item.ItemAccessItemHandler;
import net.neoforged.neoforge.transfer.item.WorldlyContainerWrapper;

@Mod(IronShulkerBoxes.MODID)
public class IronShulkerBoxesNeoForge {

  public IronShulkerBoxesNeoForge(IEventBus modEventBus) {
    IronShulkerBoxesNeoForgeRegistration.register(modEventBus);

    if (FMLEnvironment.getDist() == Dist.CLIENT) {
      IronShulkerBoxesNeoForgeClient.register(modEventBus);
    }

    modEventBus.addListener(this::setup);
    modEventBus.addListener(this::setupPackets);
    modEventBus.addListener(this::registerCapabilities);
  }

  private void setup(FMLCommonSetupEvent event) {
    event.enqueueWork(() -> {
      IronShulkerBoxesNeoForgeRegistration.bindCommonFields();
      IronShulkerBoxes.registerCauldronInteractions();
    });
  }

  public void setupPackets(RegisterPayloadHandlersEvent event) {
    PayloadRegistrar registrar = event.registrar("1.0.0").optional();
    registrar.playToClient(TopStacksSyncPacket.TYPE, TopStacksSyncPacket.STREAM_CODEC);
  }

  public void registerCapabilities(RegisterCapabilitiesEvent event) {
    IronShulkerBoxesNeoForgeRegistration.bindCommonFields();

    event.registerBlockEntity(Capabilities.Item.BLOCK, IronShulkerBoxesBlockEntityTypes.IRON_SHULKER_BOX, WorldlyContainerWrapper::new);
    event.registerBlockEntity(Capabilities.Item.BLOCK, IronShulkerBoxesBlockEntityTypes.GOLD_SHULKER_BOX, WorldlyContainerWrapper::new);
    event.registerBlockEntity(Capabilities.Item.BLOCK, IronShulkerBoxesBlockEntityTypes.DIAMOND_SHULKER_BOX, WorldlyContainerWrapper::new);
    event.registerBlockEntity(Capabilities.Item.BLOCK, IronShulkerBoxesBlockEntityTypes.COPPER_SHULKER_BOX, WorldlyContainerWrapper::new);
    event.registerBlockEntity(Capabilities.Item.BLOCK, IronShulkerBoxesBlockEntityTypes.CRYSTAL_SHULKER_BOX, WorldlyContainerWrapper::new);
    event.registerBlockEntity(Capabilities.Item.BLOCK, IronShulkerBoxesBlockEntityTypes.OBSIDIAN_SHULKER_BOX, WorldlyContainerWrapper::new);

    IronShulkerBoxesBlocks.IRON_SHULKER_BOXES.forEach((dyeColor, block) -> event.registerItem(Capabilities.Item.ITEM, (stack, access) -> new ItemAccessItemHandler(access, DataComponents.CONTAINER, IronShulkerBoxesTypes.IRON.size), block));
    IronShulkerBoxesBlocks.GOLD_SHULKER_BOXES.forEach((dyeColor, block) -> event.registerItem(Capabilities.Item.ITEM, (stack, access) -> new ItemAccessItemHandler(access, DataComponents.CONTAINER, IronShulkerBoxesTypes.GOLD.size), block));
    IronShulkerBoxesBlocks.DIAMOND_SHULKER_BOXES.forEach((dyeColor, block) -> event.registerItem(Capabilities.Item.ITEM, (stack, access) -> new ItemAccessItemHandler(access, DataComponents.CONTAINER, IronShulkerBoxesTypes.DIAMOND.size), block));
    IronShulkerBoxesBlocks.COPPER_SHULKER_BOXES.forEach((dyeColor, block) -> event.registerItem(Capabilities.Item.ITEM, (stack, access) -> new ItemAccessItemHandler(access, DataComponents.CONTAINER, IronShulkerBoxesTypes.COPPER.size), block));
    IronShulkerBoxesBlocks.CRYSTAL_SHULKER_BOXES.forEach((dyeColor, block) -> event.registerItem(Capabilities.Item.ITEM, (stack, access) -> new ItemAccessItemHandler(access, DataComponents.CONTAINER, IronShulkerBoxesTypes.CRYSTAL.size), block));
    IronShulkerBoxesBlocks.OBSIDIAN_SHULKER_BOXES.forEach((dyeColor, block) -> event.registerItem(Capabilities.Item.ITEM, (stack, access) -> new ItemAccessItemHandler(access, DataComponents.CONTAINER, IronShulkerBoxesTypes.OBSIDIAN.size), block));

    event.registerItem(Capabilities.Item.ITEM, (stack, access) -> new ItemAccessItemHandler(access, DataComponents.CONTAINER, IronShulkerBoxesTypes.IRON.size), IronShulkerBoxesBlocks.IRON_SHULKER_BOX);
    event.registerItem(Capabilities.Item.ITEM, (stack, access) -> new ItemAccessItemHandler(access, DataComponents.CONTAINER, IronShulkerBoxesTypes.GOLD.size), IronShulkerBoxesBlocks.GOLD_SHULKER_BOX);
    event.registerItem(Capabilities.Item.ITEM, (stack, access) -> new ItemAccessItemHandler(access, DataComponents.CONTAINER, IronShulkerBoxesTypes.DIAMOND.size), IronShulkerBoxesBlocks.DIAMOND_SHULKER_BOX);
    event.registerItem(Capabilities.Item.ITEM, (stack, access) -> new ItemAccessItemHandler(access, DataComponents.CONTAINER, IronShulkerBoxesTypes.COPPER.size), IronShulkerBoxesBlocks.COPPER_SHULKER_BOX);
    event.registerItem(Capabilities.Item.ITEM, (stack, access) -> new ItemAccessItemHandler(access, DataComponents.CONTAINER, IronShulkerBoxesTypes.CRYSTAL.size), IronShulkerBoxesBlocks.CRYSTAL_SHULKER_BOX);
    event.registerItem(Capabilities.Item.ITEM, (stack, access) -> new ItemAccessItemHandler(access, DataComponents.CONTAINER, IronShulkerBoxesTypes.OBSIDIAN.size), IronShulkerBoxesBlocks.OBSIDIAN_SHULKER_BOX);
  }
}
