package com.astryxion.ironshulkerbox.common.registraton;

import com.astryxion.ironshulkerbox.IronShulkerBoxes;
import com.astryxion.ironshulkerbox.common.inventory.IronShulkerBoxMenu;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.inventory.MenuType;

public class IronShulkerBoxesMenuTypes {

  public static MenuType<IronShulkerBoxMenu> IRON_SHULKER_BOX;
  public static MenuType<IronShulkerBoxMenu> GOLD_SHULKER_BOX;
  public static MenuType<IronShulkerBoxMenu> DIAMOND_SHULKER_BOX;
  public static MenuType<IronShulkerBoxMenu> CRYSTAL_SHULKER_BOX;
  public static MenuType<IronShulkerBoxMenu> COPPER_SHULKER_BOX;
  public static MenuType<IronShulkerBoxMenu> OBSIDIAN_SHULKER_BOX;

  static {
    IronShulkerBoxes.registerFabric();
  }

  public static void registerFabric() {
    IRON_SHULKER_BOX = Registry.register(BuiltInRegistries.MENU, Identifier.fromNamespaceAndPath(IronShulkerBoxes.MODID, "iron_shulker_box"), new MenuType<>(IronShulkerBoxMenu::createIronContainer, FeatureFlags.REGISTRY.allFlags()));
    GOLD_SHULKER_BOX = Registry.register(BuiltInRegistries.MENU, Identifier.fromNamespaceAndPath(IronShulkerBoxes.MODID, "gold_shulker_box"), new MenuType<>(IronShulkerBoxMenu::createGoldContainer, FeatureFlags.REGISTRY.allFlags()));
    DIAMOND_SHULKER_BOX = Registry.register(BuiltInRegistries.MENU, Identifier.fromNamespaceAndPath(IronShulkerBoxes.MODID, "diamond_shulker_box"), new MenuType<>(IronShulkerBoxMenu::createDiamondContainer, FeatureFlags.REGISTRY.allFlags()));
    CRYSTAL_SHULKER_BOX = Registry.register(BuiltInRegistries.MENU, Identifier.fromNamespaceAndPath(IronShulkerBoxes.MODID, "crystal_shulker_box"), new MenuType<>(IronShulkerBoxMenu::createCrystalContainer, FeatureFlags.REGISTRY.allFlags()));
    COPPER_SHULKER_BOX = Registry.register(BuiltInRegistries.MENU, Identifier.fromNamespaceAndPath(IronShulkerBoxes.MODID, "copper_shulker_box"), new MenuType<>(IronShulkerBoxMenu::createCopperContainer, FeatureFlags.REGISTRY.allFlags()));
    OBSIDIAN_SHULKER_BOX = Registry.register(BuiltInRegistries.MENU, Identifier.fromNamespaceAndPath(IronShulkerBoxes.MODID, "obsidian_shulker_box"), new MenuType<>(IronShulkerBoxMenu::createObsidianContainer, FeatureFlags.REGISTRY.allFlags()));
  }

  @SuppressWarnings("unchecked")
  public static void bindFromRegistry() {
    IRON_SHULKER_BOX = (MenuType<IronShulkerBoxMenu>) BuiltInRegistries.MENU.getValue(Identifier.fromNamespaceAndPath(IronShulkerBoxes.MODID, "iron_shulker_box"));
    GOLD_SHULKER_BOX = (MenuType<IronShulkerBoxMenu>) BuiltInRegistries.MENU.getValue(Identifier.fromNamespaceAndPath(IronShulkerBoxes.MODID, "gold_shulker_box"));
    DIAMOND_SHULKER_BOX = (MenuType<IronShulkerBoxMenu>) BuiltInRegistries.MENU.getValue(Identifier.fromNamespaceAndPath(IronShulkerBoxes.MODID, "diamond_shulker_box"));
    CRYSTAL_SHULKER_BOX = (MenuType<IronShulkerBoxMenu>) BuiltInRegistries.MENU.getValue(Identifier.fromNamespaceAndPath(IronShulkerBoxes.MODID, "crystal_shulker_box"));
    COPPER_SHULKER_BOX = (MenuType<IronShulkerBoxMenu>) BuiltInRegistries.MENU.getValue(Identifier.fromNamespaceAndPath(IronShulkerBoxes.MODID, "copper_shulker_box"));
    OBSIDIAN_SHULKER_BOX = (MenuType<IronShulkerBoxMenu>) BuiltInRegistries.MENU.getValue(Identifier.fromNamespaceAndPath(IronShulkerBoxes.MODID, "obsidian_shulker_box"));
  }
}
