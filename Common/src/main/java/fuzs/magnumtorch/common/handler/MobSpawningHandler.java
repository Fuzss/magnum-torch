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
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.level.StructureManager;
import net.minecraft.world.level.biome.MobSpawnSettings;
import net.minecraft.world.level.chunk.ChunkGenerator;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.jspecify.annotations.Nullable;

import java.util.Collection;
import java.util.EnumSet;
import java.util.List;
import java.util.Set;
import java.util.function.Predicate;

public class MobSpawningHandler {
    public static EventResult onEntityJoin(Entity entity, ServerLevel serverLevel, boolean isLoadedFromDisk, @Nullable EntitySpawnReason spawnReason) {
        if (isLoadedFromDisk || !(entity instanceof Mob mob) || !MagnumTorch.CONFIG.getHolder(ServerConfig.class)
                .isAvailable()) {
            return EventResult.PASS;
        }

        // Natural spawning is handled elsewhere via a dedicated event.
        if (spawnReason != null && spawnReason != EntitySpawnReason.NATURAL) {
            MutableBoolean preventSpawning = new MutableBoolean();
            preventSpawning(serverLevel, entity.blockPosition(), spawnReason, (MagnumTorchType type) -> {
                if (type.getConfig().preventSpawning(entity.getType())) {
                    preventSpawning.setTrue();
                    return true;
                } else {
                    return false;
                }
            });
            if (preventSpawning.isTrue()) {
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

        preventSpawning(serverLevel, blockPos, EntitySpawnReason.NATURAL, (MagnumTorchType type) -> {
            mobs.removeIf((Weighted<MobSpawnSettings.SpawnerData> spawnerData) -> {
                return type.getConfig().preventSpawning(spawnerData.value().type());
            });
            return false;
        });
    }

    private static void preventSpawning(ServerLevel serverLevel, BlockPos blockPos, EntitySpawnReason spawnReason, Predicate<MagnumTorchType> spawnBlocker) {
        TorchPositions torchPositions = ModRegistry.TORCH_POSITIONS_ATTACHMENT_TYPE.getOrDefault(serverLevel,
                TorchPositions.EMPTY);
        Set<MagnumTorchType> blockingTypes = getBlockingTypes(torchPositions, blockPos, spawnReason);
        for (MagnumTorchType type : blockingTypes) {
            if (spawnBlocker.test(type)) {
                break;
            }
        }
    }

    private static Set<MagnumTorchType> getBlockingTypes(TorchPositions torchPositions, BlockPos blockPos, EntitySpawnReason spawnReason) {
        Collection<? extends TypedBlockArea> torchesInColumn = torchPositions.getTorchesInChunkColumn(blockPos);
        if (torchesInColumn.isEmpty()) {
            return Set.of();
        }

        Set<MagnumTorchType> handledTypes = EnumSet.noneOf(MagnumTorchType.class);
        Set<MagnumTorchType> blockingTypes = EnumSet.noneOf(MagnumTorchType.class);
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
