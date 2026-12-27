package com.astryxion.ironshulkerbox.client;

import com.astryxion.ironshulkerbox.IronShulkerBoxes;
import com.astryxion.ironshulkerbox.client.render.IronShulkerBoxRenderer;
import com.astryxion.ironshulkerbox.client.render.special.IronShulkerBoxSpecialRenderer;
import com.astryxion.ironshulkerbox.client.screen.IronShulkerBoxScreen;
import com.astryxion.ironshulkerbox.common.registraton.IronShulkerBoxesBlockEntityTypes;
import com.astryxion.ironshulkerbox.common.registraton.IronShulkerBoxesMenuTypes;
import com.mojang.serialization.MapCodec;
import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.MenuAccess;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.client.renderer.special.SpecialModelRenderer;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.core.Registry;
import net.minecraft.core.WritableRegistry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;

public class IronShulkerBoxesClientRegistration {

  public static void registerMenuScreens(WritableRegistry<MenuScreens.ScreenConstructor<?, ?>> registry) {
    registerMenuScreen(registry, IronShulkerBoxesMenuTypes.IRON_SHULKER_BOX, IronShulkerBoxScreen::new);
    registerMenuScreen(registry, IronShulkerBoxesMenuTypes.GOLD_SHULKER_BOX, IronShulkerBoxScreen::new);
    registerMenuScreen(registry, IronShulkerBoxesMenuTypes.DIAMOND_SHULKER_BOX, IronShulkerBoxScreen::new);
    registerMenuScreen(registry, IronShulkerBoxesMenuTypes.CRYSTAL_SHULKER_BOX, IronShulkerBoxScreen::new);
    registerMenuScreen(registry, IronShulkerBoxesMenuTypes.COPPER_SHULKER_BOX, IronShulkerBoxScreen::new);
    registerMenuScreen(registry, IronShulkerBoxesMenuTypes.OBSIDIAN_SHULKER_BOX, IronShulkerBoxScreen::new);
  }

  public static void registerBlockEntityRenderers(WritableRegistry<BlockEntityRendererProvider<?, ?>> registry) {
    registerBlockEntityRenderer(registry, IronShulkerBoxesBlockEntityTypes.IRON_SHULKER_BOX, IronShulkerBoxRenderer::new);
    registerBlockEntityRenderer(registry, IronShulkerBoxesBlockEntityTypes.GOLD_SHULKER_BOX, IronShulkerBoxRenderer::new);
    registerBlockEntityRenderer(registry, IronShulkerBoxesBlockEntityTypes.DIAMOND_SHULKER_BOX, IronShulkerBoxRenderer::new);
    registerBlockEntityRenderer(registry, IronShulkerBoxesBlockEntityTypes.CRYSTAL_SHULKER_BOX, IronShulkerBoxRenderer::new);
    registerBlockEntityRenderer(registry, IronShulkerBoxesBlockEntityTypes.COPPER_SHULKER_BOX, IronShulkerBoxRenderer::new);
    registerBlockEntityRenderer(registry, IronShulkerBoxesBlockEntityTypes.OBSIDIAN_SHULKER_BOX, IronShulkerBoxRenderer::new);
  }

  public static void registerSpecialModelRenderers(WritableRegistry<MapCodec<? extends SpecialModelRenderer.Unbaked<?>>> registry) {
    Registry.register(registry, Identifier.fromNamespaceAndPath(IronShulkerBoxes.MODID, "shulker_box"), IronShulkerBoxSpecialRenderer.Unbaked.MAP_CODEC);
  }

  private static <T extends AbstractContainerMenu, U extends Screen & MenuAccess<T>> void registerMenuScreen(
      WritableRegistry<MenuScreens.ScreenConstructor<?, ?>> registry,
      MenuType<T> type,
      MenuScreens.ScreenConstructor<T, U> factory) {
    ResourceKey<MenuScreens.ScreenConstructor<?, ?>> key = ResourceKey.create(
        ClientRegistries.MENU_SCREEN,
        BuiltInRegistries.MENU.getKey(type));
    Registry.register(registry, key, factory);
  }

  private static <T extends BlockEntity, S extends BlockEntityRenderState> void registerBlockEntityRenderer(
      WritableRegistry<BlockEntityRendererProvider<?, ?>> registry,
      net.minecraft.world.level.block.entity.BlockEntityType<T> type,
      BlockEntityRendererProvider<T, S> provider) {
    ResourceKey<BlockEntityRendererProvider<?, ?>> key = ResourceKey.create(
        ClientRegistries.BLOCK_ENTITY_RENDERER,
        BuiltInRegistries.BLOCK_ENTITY_TYPE.getKey(type));
    Registry.register(registry, key, provider);
  }
}
