package com.astryxion.ironshulkerbox.platform.services;

import net.minecraft.core.BlockPos;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.server.level.ServerLevel;

public interface IPlatformHelper {

  void sendToPlayersTrackingChunk(ServerLevel level, BlockPos pos, CustomPacketPayload payload);
}
