package com.astryxion.ironshulkerbox;

import com.astryxion.ironshulkerbox.common.block.AbstractIronShulkerBoxBlock;
import com.astryxion.ironshulkerbox.common.block.IronShulkerBoxesTypes;
import com.astryxion.ironshulkerbox.common.creativetabs.IronShulkerBoxesCreativeTabs;
import com.astryxion.ironshulkerbox.common.registraton.IronShulkerBoxesBlockEntityTypes;
import com.astryxion.ironshulkerbox.common.registraton.IronShulkerBoxesBlocks;
import com.astryxion.ironshulkerbox.common.registraton.IronShulkerBoxesItems;
import com.astryxion.ironshulkerbox.common.registraton.IronShulkerBoxesMenuTypes;
import com.astryxion.ironshulkerbox.common.registraton.IronShulkerBoxesRecipes;
import net.minecraft.core.cauldron.CauldronInteraction;
import net.minecraft.core.cauldron.CauldronInteractions;
import net.minecraft.stats.Stats;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUtils;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LayeredCauldronBlock;

public class IronShulkerBoxes {

  public static final String MODID = "ironshulkerbox";

  private static boolean fabricRegistered;

  private static final boolean NEOFORGE = isNeoForge();

  public static final CauldronInteraction SHULKER_BOX = (blockState, level, blockPos, player, interactionHand, itemStack) -> {
    Block block = Block.byItem(itemStack.getItem());

    if (!(block instanceof AbstractIronShulkerBoxBlock)) {
      return InteractionResult.PASS;
    }

    if (!level.isClientSide()) {
      IronShulkerBoxesTypes type = AbstractIronShulkerBoxBlock.getTypeFromBlock(block);
      ItemStack newItemStack = itemStack.transmuteCopy(Blocks.SHULKER_BOX, 1);

      if (type != null) {
        newItemStack = switch (type) {
          case IRON -> itemStack.transmuteCopy(IronShulkerBoxesBlocks.IRON_SHULKER_BOX, 1);
          case GOLD -> itemStack.transmuteCopy(IronShulkerBoxesBlocks.GOLD_SHULKER_BOX, 1);
          case DIAMOND -> itemStack.transmuteCopy(IronShulkerBoxesBlocks.DIAMOND_SHULKER_BOX, 1);
          case COPPER -> itemStack.transmuteCopy(IronShulkerBoxesBlocks.COPPER_SHULKER_BOX, 1);
          case CRYSTAL -> itemStack.transmuteCopy(IronShulkerBoxesBlocks.CRYSTAL_SHULKER_BOX, 1);
          case OBSIDIAN -> itemStack.transmuteCopy(IronShulkerBoxesBlocks.OBSIDIAN_SHULKER_BOX, 1);
          case VANILLA -> itemStack.transmuteCopy(Blocks.SHULKER_BOX, 1);
        };
      }

      player.setItemInHand(interactionHand, ItemUtils.createFilledResult(itemStack, player, newItemStack, false));
      player.awardStat(Stats.CLEAN_SHULKER_BOX);

      LayeredCauldronBlock.lowerFillLevel(blockState, level, blockPos);
    }

    return InteractionResult.SUCCESS;
  };

  public static void init() {
    registerFabric();
    registerCauldronInteractions();
  }

  public static void registerFabric() {
    if (NEOFORGE || fabricRegistered) {
      return;
    }
    fabricRegistered = true;
    IronShulkerBoxesItems.registerFabric();
    IronShulkerBoxesBlocks.registerFabric();
    IronShulkerBoxesCreativeTabs.registerFabric();
    IronShulkerBoxesBlockEntityTypes.registerFabric();
    IronShulkerBoxesMenuTypes.registerFabric();
    IronShulkerBoxesRecipes.registerFabric();
  }

  private static boolean isNeoForge() {
    try {
      Class.forName("net.neoforged.neoforge.common.NeoForge");
      return true;
    } catch (ClassNotFoundException ignored) {
      return false;
    }
  }

  public static void bindFromRegistry() {
    IronShulkerBoxesItems.bindFromRegistry();
    IronShulkerBoxesBlocks.bindFromRegistry();
    IronShulkerBoxesBlockEntityTypes.bindFromRegistry();
    IronShulkerBoxesMenuTypes.bindFromRegistry();
    IronShulkerBoxesRecipes.bindFromRegistry();
  }

  public static void registerCauldronInteractions() {
    CauldronInteractions.WATER.put(IronShulkerBoxesBlocks.IRON_SHULKER_BOX.asItem(), SHULKER_BOX);
    CauldronInteractions.WATER.put(IronShulkerBoxesBlocks.GOLD_SHULKER_BOX.asItem(), SHULKER_BOX);
    CauldronInteractions.WATER.put(IronShulkerBoxesBlocks.DIAMOND_SHULKER_BOX.asItem(), SHULKER_BOX);
    CauldronInteractions.WATER.put(IronShulkerBoxesBlocks.COPPER_SHULKER_BOX.asItem(), SHULKER_BOX);
    CauldronInteractions.WATER.put(IronShulkerBoxesBlocks.CRYSTAL_SHULKER_BOX.asItem(), SHULKER_BOX);
    CauldronInteractions.WATER.put(IronShulkerBoxesBlocks.OBSIDIAN_SHULKER_BOX.asItem(), SHULKER_BOX);

    for (DyeColor color : DyeColor.values()) {
      CauldronInteractions.WATER.put(IronShulkerBoxesBlocks.IRON_SHULKER_BOXES.get(color).asItem(), SHULKER_BOX);
      CauldronInteractions.WATER.put(IronShulkerBoxesBlocks.GOLD_SHULKER_BOXES.get(color).asItem(), SHULKER_BOX);
      CauldronInteractions.WATER.put(IronShulkerBoxesBlocks.DIAMOND_SHULKER_BOXES.get(color).asItem(), SHULKER_BOX);
      CauldronInteractions.WATER.put(IronShulkerBoxesBlocks.COPPER_SHULKER_BOXES.get(color).asItem(), SHULKER_BOX);
      CauldronInteractions.WATER.put(IronShulkerBoxesBlocks.CRYSTAL_SHULKER_BOXES.get(color).asItem(), SHULKER_BOX);
      CauldronInteractions.WATER.put(IronShulkerBoxesBlocks.OBSIDIAN_SHULKER_BOXES.get(color).asItem(), SHULKER_BOX);
    }
  }
}
