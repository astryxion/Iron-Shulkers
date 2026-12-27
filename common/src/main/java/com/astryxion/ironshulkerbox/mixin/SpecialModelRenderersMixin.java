package com.astryxion.ironshulkerbox.mixin;

import com.astryxion.ironshulkerbox.client.IronShulkerBoxesClientRegistration;
import com.mojang.serialization.MapCodec;
import net.minecraft.client.renderer.special.SpecialModelRenderer;
import net.minecraft.client.renderer.special.SpecialModelRenderers;
import net.minecraft.core.WritableRegistry;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(SpecialModelRenderers.class)
public class SpecialModelRenderersMixin {

  @Inject(method = "bootstrap", at = @At("TAIL"))
  private static void ironshulkerbox$register(WritableRegistry<MapCodec<? extends SpecialModelRenderer.Unbaked<?>>> registry, CallbackInfo ci) {
    IronShulkerBoxesClientRegistration.registerSpecialModelRenderers(registry);
  }
}
