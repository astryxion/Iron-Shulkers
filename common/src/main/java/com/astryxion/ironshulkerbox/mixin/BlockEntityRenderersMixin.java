package com.astryxion.ironshulkerbox.mixin;

import com.astryxion.ironshulkerbox.client.IronShulkerBoxesClientRegistration;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderers;
import net.minecraft.core.WritableRegistry;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(BlockEntityRenderers.class)
public class BlockEntityRenderersMixin {

  @Inject(method = "bootstrap", at = @At("TAIL"))
  private static void ironshulkerbox$register(WritableRegistry<BlockEntityRendererProvider<?, ?>> registry, CallbackInfo ci) {
    IronShulkerBoxesClientRegistration.registerBlockEntityRenderers(registry);
  }
}
