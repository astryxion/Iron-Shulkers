package com.astryxion.ironshulkerbox.fabric.client;

import com.astryxion.ironshulkerbox.common.network.TopStacksSyncPacket;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;

public class IronShulkerBoxesFabricClient implements ClientModInitializer {

  @Override
  public void onInitializeClient() {
    ClientPlayNetworking.registerGlobalReceiver(TopStacksSyncPacket.TYPE, (msg, ctx) ->
        TopStacksSyncPacket.handleClient(msg, ctx.player().level()));
  }
}
