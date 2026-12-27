package com.astryxion.ironshulkerbox.neoforge;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.astryxion.ironshulkerbox.IronShulkerBoxes;
import com.astryxion.ironshulkerbox.common.block.CopperShulkerBoxBlock;
import com.astryxion.ironshulkerbox.common.block.CrystalShulkerBoxBlock;
import com.astryxion.ironshulkerbox.common.block.DiamondShulkerBoxBlock;
import com.astryxion.ironshulkerbox.common.block.GoldShulkerBoxBlock;
import com.astryxion.ironshulkerbox.common.block.IronShulkerBoxBlock;
import com.astryxion.ironshulkerbox.common.block.IronShulkerBoxesTypes;
import com.astryxion.ironshulkerbox.common.block.ObsidianShulkerBoxBlock;
import com.astryxion.ironshulkerbox.common.block.entity.AbstractIronShulkerBoxBlockEntity;
import com.astryxion.ironshulkerbox.common.block.entity.CopperShulkerBoxBlockEntity;
import com.astryxion.ironshulkerbox.common.block.entity.CrystalShulkerBoxBlockEntity;
import com.astryxion.ironshulkerbox.common.block.entity.DiamondShulkerBoxBlockEntity;
import com.astryxion.ironshulkerbox.common.block.entity.GoldShulkerBoxBlockEntity;
import com.astryxion.ironshulkerbox.common.block.entity.IronShulkerBoxBlockEntity;
import com.astryxion.ironshulkerbox.common.block.entity.ObsidianShulkerBoxBlockEntity;
import com.astryxion.ironshulkerbox.common.inventory.IronShulkerBoxMenu;
import com.astryxion.ironshulkerbox.common.item.IronShulkerBoxBlockItem;
import com.astryxion.ironshulkerbox.common.item.IronShulkerBoxUpgradeItem;
import com.astryxion.ironshulkerbox.common.item.IronShulkerBoxesUpgradeType;
import com.astryxion.ironshulkerbox.common.recipes.IronShulkerBoxCraftingRecipe;
import com.astryxion.ironshulkerbox.common.recipes.IronShulkerBoxesColoringRecipe;
import com.astryxion.ironshulkerbox.common.registraton.IronShulkerBoxesBlockEntityTypes;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.dispenser.DispenseBehaviorIds;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemContainerContents;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.event.BlockEntityTypeAddBlocksEvent;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.jetbrains.annotations.Nullable;

import java.util.Arrays;
import java.util.Locale;
import java.util.Set;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Collectors;

public final class IronShulkerBoxesNeoForgeRegistration {

  public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(IronShulkerBoxes.MODID);
  public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(IronShulkerBoxes.MODID);
  public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES = DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, IronShulkerBoxes.MODID);
  public static final DeferredRegister<MenuType<?>> MENU_TYPES = DeferredRegister.create(Registries.MENU, IronShulkerBoxes.MODID);
  public static final DeferredRegister<RecipeSerializer<?>> RECIPE_SERIALIZERS = DeferredRegister.create(Registries.RECIPE_SERIALIZER, IronShulkerBoxes.MODID);
  public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, IronShulkerBoxes.MODID);

  private static final BlockBehaviour.StatePredicate POSITION_PREDICATE = (state, level, pos) -> {
    BlockEntity blockEntity = level.getBlockEntity(pos);
    if (!(blockEntity instanceof AbstractIronShulkerBoxBlockEntity shulkerBoxBlockEntity)) {
      return true;
    }
    return shulkerBoxBlockEntity.isClosed();
  };

  public static final ImmutableMap<IronShulkerBoxesUpgradeType, DeferredItem<IronShulkerBoxUpgradeItem>> UPGRADES =
      ImmutableMap.copyOf(Arrays.stream(IronShulkerBoxesUpgradeType.values()).collect(Collectors.toMap(Function.identity(),
          type -> ITEMS.registerItem(type.name().toLowerCase(Locale.ROOT) + "_shulker_box_upgrade",
              props -> new IronShulkerBoxUpgradeItem(type, props),
              props -> props.stacksTo(1)))));

  public static final DeferredBlock<IronShulkerBoxBlock> IRON_SHULKER_BOX = registerBlock("iron_shulker_box", p -> new IronShulkerBoxBlock(p, null), IronShulkerBoxesNeoForgeRegistration::standardProperties, IronShulkerBoxesTypes.IRON, null);
  public static final DeferredBlock<GoldShulkerBoxBlock> GOLD_SHULKER_BOX = registerBlock("gold_shulker_box", p -> new GoldShulkerBoxBlock(p, null), IronShulkerBoxesNeoForgeRegistration::standardProperties, IronShulkerBoxesTypes.GOLD, null);
  public static final DeferredBlock<DiamondShulkerBoxBlock> DIAMOND_SHULKER_BOX = registerBlock("diamond_shulker_box", p -> new DiamondShulkerBoxBlock(p, null), IronShulkerBoxesNeoForgeRegistration::standardProperties, IronShulkerBoxesTypes.DIAMOND, null);
  public static final DeferredBlock<CopperShulkerBoxBlock> COPPER_SHULKER_BOX = registerBlock("copper_shulker_box", p -> new CopperShulkerBoxBlock(p, null), IronShulkerBoxesNeoForgeRegistration::standardProperties, IronShulkerBoxesTypes.COPPER, null);
  public static final DeferredBlock<CrystalShulkerBoxBlock> CRYSTAL_SHULKER_BOX = registerBlock("crystal_shulker_box", p -> new CrystalShulkerBoxBlock(p, null), IronShulkerBoxesNeoForgeRegistration::standardProperties, IronShulkerBoxesTypes.CRYSTAL, null);
  public static final DeferredBlock<ObsidianShulkerBoxBlock> OBSIDIAN_SHULKER_BOX = registerBlock("obsidian_shulker_box", p -> new ObsidianShulkerBoxBlock(p, null), IronShulkerBoxesNeoForgeRegistration::reinforcedProperties, IronShulkerBoxesTypes.OBSIDIAN, null);

  public static final ImmutableMap<DyeColor, DeferredBlock<IronShulkerBoxBlock>> IRON_SHULKER_BOXES = colored("iron_shulker_box_", type -> registerBlock("iron_shulker_box_" + type.name().toLowerCase(Locale.ROOT), p -> new IronShulkerBoxBlock(p, type), IronShulkerBoxesNeoForgeRegistration::standardProperties, IronShulkerBoxesTypes.IRON, type));
  public static final ImmutableMap<DyeColor, DeferredBlock<GoldShulkerBoxBlock>> GOLD_SHULKER_BOXES = colored("gold_shulker_box_", type -> registerBlock("gold_shulker_box_" + type.name().toLowerCase(Locale.ROOT), p -> new GoldShulkerBoxBlock(p, type), IronShulkerBoxesNeoForgeRegistration::standardProperties, IronShulkerBoxesTypes.GOLD, type));
  public static final ImmutableMap<DyeColor, DeferredBlock<DiamondShulkerBoxBlock>> DIAMOND_SHULKER_BOXES = colored("diamond_shulker_box_", type -> registerBlock("diamond_shulker_box_" + type.name().toLowerCase(Locale.ROOT), p -> new DiamondShulkerBoxBlock(p, type), IronShulkerBoxesNeoForgeRegistration::standardProperties, IronShulkerBoxesTypes.DIAMOND, type));
  public static final ImmutableMap<DyeColor, DeferredBlock<CopperShulkerBoxBlock>> COPPER_SHULKER_BOXES = colored("copper_shulker_box_", type -> registerBlock("copper_shulker_box_" + type.name().toLowerCase(Locale.ROOT), p -> new CopperShulkerBoxBlock(p, type), IronShulkerBoxesNeoForgeRegistration::standardProperties, IronShulkerBoxesTypes.COPPER, type));
  public static final ImmutableMap<DyeColor, DeferredBlock<CrystalShulkerBoxBlock>> CRYSTAL_SHULKER_BOXES = colored("crystal_shulker_box_", type -> registerBlock("crystal_shulker_box_" + type.name().toLowerCase(Locale.ROOT), p -> new CrystalShulkerBoxBlock(p, type), IronShulkerBoxesNeoForgeRegistration::standardProperties, IronShulkerBoxesTypes.CRYSTAL, type));
  public static final ImmutableMap<DyeColor, DeferredBlock<ObsidianShulkerBoxBlock>> OBSIDIAN_SHULKER_BOXES = colored("obsidian_shulker_box_", type -> registerBlock("obsidian_shulker_box_" + type.name().toLowerCase(Locale.ROOT), p -> new ObsidianShulkerBoxBlock(p, type), IronShulkerBoxesNeoForgeRegistration::reinforcedProperties, IronShulkerBoxesTypes.OBSIDIAN, type));

  public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<IronShulkerBoxBlockEntity>> IRON_SHULKER_BOX_BE = BLOCK_ENTITIES.register("iron_shulker_box", () -> new BlockEntityType<>(IronShulkerBoxBlockEntity::new, Set.of()));
  public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<GoldShulkerBoxBlockEntity>> GOLD_SHULKER_BOX_BE = BLOCK_ENTITIES.register("gold_shulker_box", () -> new BlockEntityType<>(GoldShulkerBoxBlockEntity::new, Set.of()));
  public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<DiamondShulkerBoxBlockEntity>> DIAMOND_SHULKER_BOX_BE = BLOCK_ENTITIES.register("diamond_shulker_box", () -> new BlockEntityType<>(DiamondShulkerBoxBlockEntity::new, Set.of()));
  public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<CopperShulkerBoxBlockEntity>> COPPER_SHULKER_BOX_BE = BLOCK_ENTITIES.register("copper_shulker_box", () -> new BlockEntityType<>(CopperShulkerBoxBlockEntity::new, Set.of()));
  public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<CrystalShulkerBoxBlockEntity>> CRYSTAL_SHULKER_BOX_BE = BLOCK_ENTITIES.register("crystal_shulker_box", () -> new BlockEntityType<>(CrystalShulkerBoxBlockEntity::new, Set.of()));
  public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<ObsidianShulkerBoxBlockEntity>> OBSIDIAN_SHULKER_BOX_BE = BLOCK_ENTITIES.register("obsidian_shulker_box", () -> new BlockEntityType<>(ObsidianShulkerBoxBlockEntity::new, Set.of()));

  public static final DeferredHolder<MenuType<?>, MenuType<IronShulkerBoxMenu>> IRON_SHULKER_BOX_MENU = MENU_TYPES.register("iron_shulker_box", () -> new MenuType<>(IronShulkerBoxMenu::createIronContainer, FeatureFlags.REGISTRY.allFlags()));
  public static final DeferredHolder<MenuType<?>, MenuType<IronShulkerBoxMenu>> GOLD_SHULKER_BOX_MENU = MENU_TYPES.register("gold_shulker_box", () -> new MenuType<>(IronShulkerBoxMenu::createGoldContainer, FeatureFlags.REGISTRY.allFlags()));
  public static final DeferredHolder<MenuType<?>, MenuType<IronShulkerBoxMenu>> DIAMOND_SHULKER_BOX_MENU = MENU_TYPES.register("diamond_shulker_box", () -> new MenuType<>(IronShulkerBoxMenu::createDiamondContainer, FeatureFlags.REGISTRY.allFlags()));
  public static final DeferredHolder<MenuType<?>, MenuType<IronShulkerBoxMenu>> CRYSTAL_SHULKER_BOX_MENU = MENU_TYPES.register("crystal_shulker_box", () -> new MenuType<>(IronShulkerBoxMenu::createCrystalContainer, FeatureFlags.REGISTRY.allFlags()));
  public static final DeferredHolder<MenuType<?>, MenuType<IronShulkerBoxMenu>> COPPER_SHULKER_BOX_MENU = MENU_TYPES.register("copper_shulker_box", () -> new MenuType<>(IronShulkerBoxMenu::createCopperContainer, FeatureFlags.REGISTRY.allFlags()));
  public static final DeferredHolder<MenuType<?>, MenuType<IronShulkerBoxMenu>> OBSIDIAN_SHULKER_BOX_MENU = MENU_TYPES.register("obsidian_shulker_box", () -> new MenuType<>(IronShulkerBoxMenu::createObsidianContainer, FeatureFlags.REGISTRY.allFlags()));

  public static final DeferredHolder<RecipeSerializer<?>, RecipeSerializer<IronShulkerBoxesColoringRecipe>> SHULKER_BOX_COLORING = RECIPE_SERIALIZERS.register(
      "shulker_box_coloring",
      () -> new RecipeSerializer<>(IronShulkerBoxesColoringRecipe.MAP_CODEC, IronShulkerBoxesColoringRecipe.STREAM_CODEC));
  public static final DeferredHolder<RecipeSerializer<?>, RecipeSerializer<IronShulkerBoxCraftingRecipe>> SHULKER_BOX_CRAFTING = RECIPE_SERIALIZERS.register(
      "shulker_box_crafting",
      () -> new RecipeSerializer<>(IronShulkerBoxCraftingRecipe.CODEC, IronShulkerBoxCraftingRecipe.STREAM_CODEC));

  public static final DeferredHolder<CreativeModeTab, CreativeModeTab> IRON_SHULKER_BOX_TAB = CREATIVE_MODE_TABS.register("ironshulkerbox", () -> CreativeModeTab.builder(CreativeModeTab.Row.TOP, 0)
      .title(Component.translatable("itemGroup.ironshulkerbox"))
      .icon(() -> new ItemStack(IRON_SHULKER_BOX.get()))
      .displayItems((parameters, output) -> {
        for (IronShulkerBoxesUpgradeType type : IronShulkerBoxesUpgradeType.values()) {
          output.accept(UPGRADES.get(type).get());
        }
        output.accept(IRON_SHULKER_BOX.get());
        output.accept(GOLD_SHULKER_BOX.get());
        output.accept(DIAMOND_SHULKER_BOX.get());
        output.accept(COPPER_SHULKER_BOX.get());
        output.accept(CRYSTAL_SHULKER_BOX.get());
        output.accept(OBSIDIAN_SHULKER_BOX.get());
        for (DyeColor color : DyeColor.values()) {
          output.accept(IRON_SHULKER_BOXES.get(color).get());
        }
        for (DyeColor color : DyeColor.values()) {
          output.accept(GOLD_SHULKER_BOXES.get(color).get());
        }
        for (DyeColor color : DyeColor.values()) {
          output.accept(DIAMOND_SHULKER_BOXES.get(color).get());
        }
        for (DyeColor color : DyeColor.values()) {
          output.accept(COPPER_SHULKER_BOXES.get(color).get());
        }
        for (DyeColor color : DyeColor.values()) {
          output.accept(CRYSTAL_SHULKER_BOXES.get(color).get());
        }
        for (DyeColor color : DyeColor.values()) {
          output.accept(OBSIDIAN_SHULKER_BOXES.get(color).get());
        }
      })
      .build());

  private IronShulkerBoxesNeoForgeRegistration() {
  }

  public static void register(IEventBus modEventBus) {
    BLOCKS.register(modEventBus);
    ITEMS.register(modEventBus);
    BLOCK_ENTITIES.register(modEventBus);
    MENU_TYPES.register(modEventBus);
    RECIPE_SERIALIZERS.register(modEventBus);
    CREATIVE_MODE_TABS.register(modEventBus);
    modEventBus.addListener(IronShulkerBoxesNeoForgeRegistration::addValidBlocks);
  }

  public static void bindCommonFields() {
    IronShulkerBoxes.bindFromRegistry();
  }

  private static void addValidBlocks(BlockEntityTypeAddBlocksEvent event) {
    bindCommonFields();
    event.modify(IRON_SHULKER_BOX_BE.get(), blocksFrom(IronShulkerBoxBlockEntity::buildBlocks));
    event.modify(GOLD_SHULKER_BOX_BE.get(), blocksFrom(GoldShulkerBoxBlockEntity::buildBlocks));
    event.modify(DIAMOND_SHULKER_BOX_BE.get(), blocksFrom(DiamondShulkerBoxBlockEntity::buildBlocks));
    event.modify(COPPER_SHULKER_BOX_BE.get(), blocksFrom(CopperShulkerBoxBlockEntity::buildBlocks));
    event.modify(CRYSTAL_SHULKER_BOX_BE.get(), blocksFrom(CrystalShulkerBoxBlockEntity::buildBlocks));
    event.modify(OBSIDIAN_SHULKER_BOX_BE.get(), blocksFrom(ObsidianShulkerBoxBlockEntity::buildBlocks));
  }

  private static BlockBehaviour.Properties standardProperties() {
    return BlockBehaviour.Properties.of()
        .mapColor(MapColor.METAL)
        .strength(3.0F)
        .dynamicShape()
        .noOcclusion()
        .isSuffocating(POSITION_PREDICATE)
        .isViewBlocking((state, level, pos, aabb) -> POSITION_PREDICATE.test(state, level, pos))
        .pushReaction(PushReaction.POPPED);
  }

  private static BlockBehaviour.Properties reinforcedProperties() {
    return BlockBehaviour.Properties.of()
        .mapColor(MapColor.METAL)
        .strength(3.0F, 10000.0F)
        .dynamicShape()
        .noOcclusion()
        .isSuffocating(POSITION_PREDICATE)
        .isViewBlocking((state, level, pos, aabb) -> POSITION_PREDICATE.test(state, level, pos))
        .pushReaction(PushReaction.POPPED);
  }

  private static <T extends Block> ImmutableMap<DyeColor, DeferredBlock<T>> colored(String prefix, Function<DyeColor, DeferredBlock<T>> mapper) {
    return ImmutableMap.copyOf(Arrays.stream(DyeColor.values()).collect(Collectors.toMap(Function.identity(), mapper)));
  }

  private static <T extends Block> DeferredBlock<T> registerBlock(
      String name,
      Function<BlockBehaviour.Properties, ? extends T> blockFactory,
      Supplier<BlockBehaviour.Properties> blockProps,
      IronShulkerBoxesTypes shulkerBoxesType,
      @Nullable DyeColor color) {
    DeferredBlock<T> ret = BLOCKS.registerBlock(name, blockFactory, blockProps);
    ITEMS.registerItem(
        name,
        props -> new IronShulkerBoxBlockItem(ret.get(), props, shulkerBoxesType, color),
        props -> props.useBlockDescriptionPrefix().stacksTo(1).component(DataComponents.CONTAINER, ItemContainerContents.EMPTY).dispensed(DispenseBehaviorIds.SHULKER_BOX));
    return ret;
  }

  private static Block[] blocksFrom(Consumer<ImmutableSet.Builder<Block>> blockCollector) {
    ImmutableSet.Builder<Block> builder = ImmutableSet.builder();
    blockCollector.accept(builder);
    return builder.build().toArray(Block[]::new);
  }
}
