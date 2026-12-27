package com.astryxion.ironshulkerbox.common.registraton;

import com.google.common.collect.ImmutableSet;
import com.astryxion.ironshulkerbox.IronShulkerBoxes;
import com.astryxion.ironshulkerbox.common.block.entity.CopperShulkerBoxBlockEntity;
import com.astryxion.ironshulkerbox.common.block.entity.CrystalShulkerBoxBlockEntity;
import com.astryxion.ironshulkerbox.common.block.entity.DiamondShulkerBoxBlockEntity;
import com.astryxion.ironshulkerbox.common.block.entity.GoldShulkerBoxBlockEntity;
import com.astryxion.ironshulkerbox.common.block.entity.IronShulkerBoxBlockEntity;
import com.astryxion.ironshulkerbox.common.block.entity.ObsidianShulkerBoxBlockEntity;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;

import java.util.Set;
import java.util.function.Consumer;

public class IronShulkerBoxesBlockEntityTypes {

  public static BlockEntityType<IronShulkerBoxBlockEntity> IRON_SHULKER_BOX;
  public static BlockEntityType<GoldShulkerBoxBlockEntity> GOLD_SHULKER_BOX;
  public static BlockEntityType<DiamondShulkerBoxBlockEntity> DIAMOND_SHULKER_BOX;
  public static BlockEntityType<CopperShulkerBoxBlockEntity> COPPER_SHULKER_BOX;
  public static BlockEntityType<CrystalShulkerBoxBlockEntity> CRYSTAL_SHULKER_BOX;
  public static BlockEntityType<ObsidianShulkerBoxBlockEntity> OBSIDIAN_SHULKER_BOX;

  static {
    IronShulkerBoxes.registerFabric();
  }

  public static void registerFabric() {
    IRON_SHULKER_BOX = Registry.register(
        BuiltInRegistries.BLOCK_ENTITY_TYPE,
        Identifier.fromNamespaceAndPath(IronShulkerBoxes.MODID, "iron_shulker_box"),
        new BlockEntityType<>(IronShulkerBoxBlockEntity::new, blocksFrom(IronShulkerBoxBlockEntity::buildBlocks)));

    GOLD_SHULKER_BOX = Registry.register(
        BuiltInRegistries.BLOCK_ENTITY_TYPE,
        Identifier.fromNamespaceAndPath(IronShulkerBoxes.MODID, "gold_shulker_box"),
        new BlockEntityType<>(GoldShulkerBoxBlockEntity::new, blocksFrom(GoldShulkerBoxBlockEntity::buildBlocks)));

    DIAMOND_SHULKER_BOX = Registry.register(
        BuiltInRegistries.BLOCK_ENTITY_TYPE,
        Identifier.fromNamespaceAndPath(IronShulkerBoxes.MODID, "diamond_shulker_box"),
        new BlockEntityType<>(DiamondShulkerBoxBlockEntity::new, blocksFrom(DiamondShulkerBoxBlockEntity::buildBlocks)));

    COPPER_SHULKER_BOX = Registry.register(
        BuiltInRegistries.BLOCK_ENTITY_TYPE,
        Identifier.fromNamespaceAndPath(IronShulkerBoxes.MODID, "copper_shulker_box"),
        new BlockEntityType<>(CopperShulkerBoxBlockEntity::new, blocksFrom(CopperShulkerBoxBlockEntity::buildBlocks)));

    CRYSTAL_SHULKER_BOX = Registry.register(
        BuiltInRegistries.BLOCK_ENTITY_TYPE,
        Identifier.fromNamespaceAndPath(IronShulkerBoxes.MODID, "crystal_shulker_box"),
        new BlockEntityType<>(CrystalShulkerBoxBlockEntity::new, blocksFrom(CrystalShulkerBoxBlockEntity::buildBlocks)));

    OBSIDIAN_SHULKER_BOX = Registry.register(
        BuiltInRegistries.BLOCK_ENTITY_TYPE,
        Identifier.fromNamespaceAndPath(IronShulkerBoxes.MODID, "obsidian_shulker_box"),
        new BlockEntityType<>(ObsidianShulkerBoxBlockEntity::new, blocksFrom(ObsidianShulkerBoxBlockEntity::buildBlocks)));
  }

  @SuppressWarnings("unchecked")
  public static void bindFromRegistry() {
    IRON_SHULKER_BOX = (BlockEntityType<IronShulkerBoxBlockEntity>) BuiltInRegistries.BLOCK_ENTITY_TYPE.getValue(Identifier.fromNamespaceAndPath(IronShulkerBoxes.MODID, "iron_shulker_box"));
    GOLD_SHULKER_BOX = (BlockEntityType<GoldShulkerBoxBlockEntity>) BuiltInRegistries.BLOCK_ENTITY_TYPE.getValue(Identifier.fromNamespaceAndPath(IronShulkerBoxes.MODID, "gold_shulker_box"));
    DIAMOND_SHULKER_BOX = (BlockEntityType<DiamondShulkerBoxBlockEntity>) BuiltInRegistries.BLOCK_ENTITY_TYPE.getValue(Identifier.fromNamespaceAndPath(IronShulkerBoxes.MODID, "diamond_shulker_box"));
    COPPER_SHULKER_BOX = (BlockEntityType<CopperShulkerBoxBlockEntity>) BuiltInRegistries.BLOCK_ENTITY_TYPE.getValue(Identifier.fromNamespaceAndPath(IronShulkerBoxes.MODID, "copper_shulker_box"));
    CRYSTAL_SHULKER_BOX = (BlockEntityType<CrystalShulkerBoxBlockEntity>) BuiltInRegistries.BLOCK_ENTITY_TYPE.getValue(Identifier.fromNamespaceAndPath(IronShulkerBoxes.MODID, "crystal_shulker_box"));
    OBSIDIAN_SHULKER_BOX = (BlockEntityType<ObsidianShulkerBoxBlockEntity>) BuiltInRegistries.BLOCK_ENTITY_TYPE.getValue(Identifier.fromNamespaceAndPath(IronShulkerBoxes.MODID, "obsidian_shulker_box"));
  }

  public static Set<Block> blocksFrom(Consumer<ImmutableSet.Builder<Block>> blockCollector) {
    ImmutableSet.Builder<Block> builder = ImmutableSet.builder();
    blockCollector.accept(builder);
    return builder.build();
  }
}
