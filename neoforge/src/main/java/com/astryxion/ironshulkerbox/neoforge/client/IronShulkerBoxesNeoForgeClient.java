package com.astryxion.ironshulkerbox.neoforge.client;

import com.astryxion.ironshulkerbox.IronShulkerBoxes;
import com.astryxion.ironshulkerbox.client.render.IronShulkerBoxRenderer;
import com.astryxion.ironshulkerbox.client.render.special.IronShulkerBoxSpecialRenderer;
import com.astryxion.ironshulkerbox.client.screen.IronShulkerBoxScreen;
import com.astryxion.ironshulkerbox.common.block.entity.AbstractIronShulkerBoxBlockEntity;
import com.astryxion.ironshulkerbox.common.inventory.IronShulkerBoxMenu;
import com.astryxion.ironshulkerbox.common.network.TopStacksSyncPacket;
import com.mojang.serialization.MapCodec;
import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.special.SpecialModelRenderer;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.network.event.RegisterClientPayloadHandlersEvent;
import net.neoforged.neoforge.client.registries.DependentDeferredRegister;
import net.neoforged.neoforge.registries.DeferredRegister;

@EventBusSubscriber(modid = IronShulkerBoxes.MODID, value = Dist.CLIENT)
public class IronShulkerBoxesNeoForgeClient {

  public static final DependentDeferredRegister.BlockEntityRenderers BLOCK_ENTITY_RENDERERS =
      DependentDeferredRegister.createBlockEntityRenderers(IronShulkerBoxes.MODID);
  public static final DependentDeferredRegister.MenuScreen MENU_SCREENS =
      DependentDeferredRegister.createMenuScreens(IronShulkerBoxes.MODID);
  public static final DeferredRegister<MapCodec<? extends SpecialModelRenderer.Unbaked<?>>> SPECIAL_MODEL_RENDERERS =
      DeferredRegister.create(ClientRegistries.SPECIAL_MODEL_RENDERER_TYPE, IronShulkerBoxes.MODID);

  static {
    BLOCK_ENTITY_RENDERERS.register("iron_shulker_box", () -> renderer("iron_shulker_box"));
    BLOCK_ENTITY_RENDERERS.register("gold_shulker_box", () -> renderer("gold_shulker_box"));
    BLOCK_ENTITY_RENDERERS.register("diamond_shulker_box", () -> renderer("diamond_shulker_box"));
    BLOCK_ENTITY_RENDERERS.register("crystal_shulker_box", () -> renderer("crystal_shulker_box"));
    BLOCK_ENTITY_RENDERERS.register("copper_shulker_box", () -> renderer("copper_shulker_box"));
    BLOCK_ENTITY_RENDERERS.register("obsidian_shulker_box", () -> renderer("obsidian_shulker_box"));

    MENU_SCREENS.register("iron_shulker_box", () -> screen("iron_shulker_box"));
    MENU_SCREENS.register("gold_shulker_box", () -> screen("gold_shulker_box"));
    MENU_SCREENS.register("diamond_shulker_box", () -> screen("diamond_shulker_box"));
    MENU_SCREENS.register("crystal_shulker_box", () -> screen("crystal_shulker_box"));
    MENU_SCREENS.register("copper_shulker_box", () -> screen("copper_shulker_box"));
    MENU_SCREENS.register("obsidian_shulker_box", () -> screen("obsidian_shulker_box"));

    SPECIAL_MODEL_RENDERERS.register("shulker_box", () -> IronShulkerBoxSpecialRenderer.Unbaked.MAP_CODEC);
  }

  private static BlockEntityRendererProvider<AbstractIronShulkerBoxBlockEntity, IronShulkerBoxRenderer.IronShulkerBoxRenderState> renderer(String id) {
    return context -> {
      if (id.isEmpty()) {
        throw new IllegalStateException(id);
      }
      return new IronShulkerBoxRenderer(context);
    };
  }

  private static MenuScreens.ScreenConstructor<IronShulkerBoxMenu, IronShulkerBoxScreen> screen(String id) {
    return (menu, inventory, title) -> {
      if (id.isEmpty()) {
        throw new IllegalStateException(id);
      }
      return new IronShulkerBoxScreen(menu, inventory, title);
    };
  }

  public static void register(IEventBus modEventBus) {
    BLOCK_ENTITY_RENDERERS.register(modEventBus);
    MENU_SCREENS.register(modEventBus);
    SPECIAL_MODEL_RENDERERS.register(modEventBus);
  }

  @SubscribeEvent
  public static void registerClientPayloads(RegisterClientPayloadHandlersEvent event) {
    event.register(TopStacksSyncPacket.TYPE, (payload, context) -> context.enqueueWork(() ->
        TopStacksSyncPacket.handleClient(payload, context.player().level())));
  }
}
