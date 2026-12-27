package com.astryxion.ironshulkerbox.fabric;

import com.astryxion.ironshulkerbox.IronShulkerBoxes;
import com.astryxion.ironshulkerbox.common.block.IronShulkerBoxesTypes;
import com.astryxion.ironshulkerbox.common.network.TopStacksSyncPacket;
import com.astryxion.ironshulkerbox.common.registraton.IronShulkerBoxesBlocks;
import com.astryxion.ironshulkerbox.common.registraton.IronShulkerBoxesRecipes;
import com.google.common.collect.ImmutableMap;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.recipe.v1.sync.RecipeSynchronization;
import net.fabricmc.fabric.api.transfer.v1.item.ItemStorage;
import net.fabricmc.fabric.impl.transfer.item.ItemContainerContentsStorage;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

import java.util.ArrayList;
import java.util.List;

public class IronShulkerBoxesFabric implements ModInitializer {

  @Override
  public void onInitialize() {
    PayloadTypeRegistry.clientboundPlay().register(TopStacksSyncPacket.TYPE, TopStacksSyncPacket.STREAM_CODEC);

    IronShulkerBoxes.init();
    RecipeSynchronization.synchronizeRecipeSerializer(IronShulkerBoxesRecipes.SHULKER_BOX_CRAFTING);

    registerItemStorages();
  }

  private static void registerItemStorages() {
    ItemStorage.ITEM.registerForItems((stack, ctx) -> new ItemContainerContentsStorage(ctx, IronShulkerBoxesTypes.IRON.size), itemsForType(IronShulkerBoxesBlocks.IRON_SHULKER_BOX, IronShulkerBoxesBlocks.IRON_SHULKER_BOXES));
    ItemStorage.ITEM.registerForItems((stack, ctx) -> new ItemContainerContentsStorage(ctx, IronShulkerBoxesTypes.GOLD.size), itemsForType(IronShulkerBoxesBlocks.GOLD_SHULKER_BOX, IronShulkerBoxesBlocks.GOLD_SHULKER_BOXES));
    ItemStorage.ITEM.registerForItems((stack, ctx) -> new ItemContainerContentsStorage(ctx, IronShulkerBoxesTypes.DIAMOND.size), itemsForType(IronShulkerBoxesBlocks.DIAMOND_SHULKER_BOX, IronShulkerBoxesBlocks.DIAMOND_SHULKER_BOXES));
    ItemStorage.ITEM.registerForItems((stack, ctx) -> new ItemContainerContentsStorage(ctx, IronShulkerBoxesTypes.COPPER.size), itemsForType(IronShulkerBoxesBlocks.COPPER_SHULKER_BOX, IronShulkerBoxesBlocks.COPPER_SHULKER_BOXES));
    ItemStorage.ITEM.registerForItems((stack, ctx) -> new ItemContainerContentsStorage(ctx, IronShulkerBoxesTypes.CRYSTAL.size), itemsForType(IronShulkerBoxesBlocks.CRYSTAL_SHULKER_BOX, IronShulkerBoxesBlocks.CRYSTAL_SHULKER_BOXES));
    ItemStorage.ITEM.registerForItems((stack, ctx) -> new ItemContainerContentsStorage(ctx, IronShulkerBoxesTypes.OBSIDIAN.size), itemsForType(IronShulkerBoxesBlocks.OBSIDIAN_SHULKER_BOX, IronShulkerBoxesBlocks.OBSIDIAN_SHULKER_BOXES));
  }

  private static Item[] itemsForType(Block base, ImmutableMap<DyeColor, ? extends Block> colored) {
    List<Item> list = new ArrayList<>();
    list.add(base.asItem());
    colored.values().forEach(b -> list.add(b.asItem()));
    return list.toArray(Item[]::new);
  }
}
