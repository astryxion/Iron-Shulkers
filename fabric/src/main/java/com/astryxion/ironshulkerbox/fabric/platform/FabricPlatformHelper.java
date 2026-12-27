package com.astryxion.ironshulkerbox.fabric.platform;

import com.astryxion.ironshulkerbox.platform.services.IPlatformHelper;
import net.fabricmc.fabric.api.networking.v1.PlayerLookup;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.core.BlockPos;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;

public class FabricPlatformHelper implements IPlatformHelper {

  @Override
  public void sendToPlayersTrackingChunk(ServerLevel level, BlockPos pos, CustomPacketPayload payload) {
    for (ServerPlayer player : PlayerLookup.tracking(level, level.getChunkAt(pos).getPos())) {
      ServerPlayNetworking.send(player, payload);
    }
  }
}
