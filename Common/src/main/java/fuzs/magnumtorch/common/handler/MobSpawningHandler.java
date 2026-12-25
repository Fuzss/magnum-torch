package fuzs.magnumtorch.common.handler;

import fuzs.magnumtorch.common.MagnumTorch;
import fuzs.magnumtorch.common.attachment.TorchPositions;
import fuzs.magnumtorch.common.attachment.TypedBlockArea;
import fuzs.magnumtorch.common.config.ServerConfig;
import fuzs.magnumtorch.common.init.ModRegistry;
import fuzs.magnumtorch.common.world.level.block.MagnumTorchType;
import fuzs.puzzleslib.common.api.event.v1.core.EventResult;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.random.Weighted;
import net.minecraft.world.entity.*;
import net.minecraft.world.level.StructureManager;
import net.minecraft.world.level.biome.MobSpawnSettings;
import net.minecraft.world.level.chunk.ChunkGenerator;
import org.jspecify.annotations.Nullable;

import java.util.Collection;
import java.util.EnumSet;
import java.util.List;
import java.util.Set;

public class MobSpawningHandler {
    public static EventResult onEntityJoin(Entity entity, ServerLevel serverLevel, boolean isLoadedFromDisk, @Nullable EntitySpawnReason spawnReason) {
        if (isLoadedFromDisk || !(entity instanceof Mob mob) || !MagnumTorch.CONFIG.getHolder(ServerConfig.class)
                .isAvailable()) {
            return EventResult.PASS;
        }

        // Natural spawning is handled elsewhere via a dedicated event.
        if (spawnReason != null && spawnReason != EntitySpawnReason.NATURAL) {
            Set<MagnumTorchType> blockingTypes = getBlockingTypes(serverLevel, entity.blockPosition(), spawnReason);
            if (isBlockedByTypes(entity.getType(), blockingTypes)) {
                discardAllPassengers(serverLevel, entity);
                return EventResult.INTERRUPT;
            }
        }

        return EventResult.PASS;
    }

    private static void discardAllPassengers(ServerLevel serverLevel, Entity entity) {
        // collect for running at the end of this server tick, other passengers might still be added to the level after this,
        // and calling Entity::discard to early for them will log an annoying warning
        List<Entity> entities = entity.getRootVehicle()
                .getSelfAndPassengers()
                .distinct()
                .filter((Entity passenger) -> passenger != entity)
                .toList();
        if (!entities.isEmpty()) {
            serverLevel.getServer().execute(() -> {
                entities.forEach(Entity::discard);
            });
        }
    }

    public static void onGatherPotentialSpawns(ServerLevel serverLevel, StructureManager structureManager, ChunkGenerator chunkGenerator, MobCategory mobCategory, BlockPos blockPos, List<Weighted<MobSpawnSettings.SpawnerData>> mobs) {
        if (mobs.isEmpty() || !MagnumTorch.CONFIG.getHolder(ServerConfig.class).isAvailable()) {
            return;
        }

        Set<MagnumTorchType> blockingTypes = getBlockingTypes(serverLevel, blockPos, EntitySpawnReason.NATURAL);
        if (blockingTypes.isEmpty()) {
            return;
        }

        for (int i = mobs.size() - 1; i >= 0; i--) {
            if (isBlockedByTypes(mobs.get(i).value().type(), blockingTypes)) {
                mobs.remove(i);
            }
        }
    }

    private static boolean isBlockedByTypes(EntityType<?> entityType, Set<MagnumTorchType> blockingTypes) {
        for (MagnumTorchType type : blockingTypes) {
            if (type.getConfig().preventSpawning(entityType)) {
                return true;
            }
        }

        return false;
    }

    private static Set<MagnumTorchType> getBlockingTypes(ServerLevel serverLevel, BlockPos blockPos, EntitySpawnReason spawnReason) {
        Set<MagnumTorchType> blockingTypes = EnumSet.noneOf(MagnumTorchType.class);
        TorchPositions torchPositions = ModRegistry.TORCH_POSITIONS_ATTACHMENT_TYPE.getOrDefault(serverLevel,
                TorchPositions.EMPTY);
        Collection<? extends TypedBlockArea> torchesInColumn = torchPositions.getTorchesInChunkColumn(blockPos);
        if (torchesInColumn.isEmpty()) {
            return blockingTypes;
        }

        Set<MagnumTorchType> handledTypes = EnumSet.noneOf(MagnumTorchType.class);
        for (TypedBlockArea typedBlockArea : torchesInColumn) {
            MagnumTorchType type = typedBlockArea.type();
            if (handledTypes.contains(type)) {
                continue;
            }

            if (!type.getConfig().blockedSpawnReasons.contains(spawnReason)) {
                handledTypes.add(type);
                continue;
            }

            if (typedBlockArea.blockArea().isPositionInside(blockPos)) {
                handledTypes.add(type);
                blockingTypes.add(type);
            }
        }

        return blockingTypes;
    }
}
