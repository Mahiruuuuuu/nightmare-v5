package com.nightmare;

import net.minecraft.core.BlockPos;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.Difficulty;
import net.minecraft.world.entity.EntitySpawnReason;

/** Decides when the Hollow One comes. */
public class Director {
	private int countdown = 20 * 60;

	private int mutantCountdown = 20 * 150;

	private void tickMutant(MinecraftServer server) {
		if (--mutantCountdown > 0) return;
		mutantCountdown = 100;
		for (ServerPlayer player : server.getPlayerList().getPlayers()) {
			ServerLevel level = player.level();
			if (player.isSpectator() || !player.isAlive() || level.getDifficulty() == Difficulty.PEACEFUL) continue;
			if (!level.getEntitiesOfClass(MutantEntity.class, player.getBoundingBox().inflate(96)).isEmpty()) continue;

			double angle = level.getRandom().nextDouble() * Math.PI * 2;
			BlockPos pos = player.blockPosition().offset((int) (Math.cos(angle) * 26), 6, (int) (Math.sin(angle) * 26));
			if (!level.hasChunkAt(pos)) continue;
			// Walk down to the ground.
			for (int i = 0; i < 16 && level.getBlockState(pos.below()).isAir(); i++) pos = pos.below();
			if (level.getBlockState(pos.below()).isAir() || !level.getBlockState(pos).isAir()) continue;
			if (Nightmare.MUTANT.spawn(level, pos, EntitySpawnReason.EVENT) != null) {
				mutantCountdown = 20 * (240 + level.getRandom().nextInt(180));
			}
		}
	}

	private int swarmCountdown = 20 * 200;

	private void tickSwarm(MinecraftServer server) {
		if (--swarmCountdown > 0) return;
		swarmCountdown = 20 * (300 + (int) (Math.random() * 120));
		for (ServerPlayer player : server.getPlayerList().getPlayers()) {
			ServerLevel level = player.level();
			if (player.isSpectator() || level.getDifficulty() == Difficulty.PEACEFUL) continue;
			BlockPos pos = player.blockPosition().offset(20, 3, level.getRandom().nextInt(21) - 10);
			for (int i = 0; i < 3; i++) Nightmare.PARASITE.spawn(level, pos, EntitySpawnReason.EVENT);
		}
	}

	public void tick(MinecraftServer server) {
		tickSwarm(server);
		tickMutant(server);
		if (--countdown > 0) return;
		countdown = 100;

		for (ServerPlayer player : server.getPlayerList().getPlayers()) {
			ServerLevel level = player.level();
			if (player.isSpectator() || !player.isAlive() || level.getDifficulty() == Difficulty.PEACEFUL) continue;
			if (!level.getEntitiesOfClass(HollowEntity.class, player.getBoundingBox().inflate(96)).isEmpty()) continue;

			BlockPos pos = player.blockPosition().offset(level.getRandom().nextInt(17) - 8, 0, 12);
			if (Nightmare.HOLLOW.spawn(level, pos, EntitySpawnReason.EVENT) != null) {
				// Next visit in 3 to 6 minutes (the visit itself lasts 2.5).
				countdown = 20 * (180 + level.getRandom().nextInt(180));
			}
		}
	}
}
