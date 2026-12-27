package com.astryxion.ironshulkerbox.mixin;

import com.astryxion.ironshulkerbox.client.IronShulkerBoxesClientRegistration;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.core.WritableRegistry;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MenuScreens.class)
public class MenuScreensMixin {

  @Inject(method = "bootstrap", at = @At("TAIL"))
  private static void ironshulkerbox$register(WritableRegistry<MenuScreens.ScreenConstructor<?, ?>> registry, CallbackInfo ci) {
    IronShulkerBoxesClientRegistration.registerMenuScreens(registry);
  }
}
