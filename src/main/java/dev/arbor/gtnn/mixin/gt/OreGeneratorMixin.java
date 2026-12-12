package dev.arbor.gtnn.mixin.gt;

import com.gregtechceu.gtceu.GTCEu;
import com.gregtechceu.gtceu.api.data.worldgen.GTOreDefinition;
import com.gregtechceu.gtceu.api.data.worldgen.WorldGeneratorUtils;
import com.gregtechceu.gtceu.api.data.worldgen.ores.GeneratedVeinMetadata;
import com.gregtechceu.gtceu.api.data.worldgen.ores.OreGenerator;
import com.gregtechceu.gtceu.api.registry.GTRegistries;
import com.gregtechceu.gtceu.config.ConfigHolder;

import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.XoroshiroRandomSource;
import net.minecraft.world.level.levelgen.placement.PlacementContext;
//? if neoforge {
/*
import net.minecraft.core.Holder;
import com.gregtechceu.gtceu.api.data.worldgen.ores.OreVeinUtil;
*/
//?}

import dev.arbor.gtnn.GTNN;
import dev.arbor.gtnn.api.vein.VeinConfiguration;
import org.jetbrains.annotations.NotNull;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.*;
import java.util.stream.Stream;

@Mixin(value = OreGenerator.class, remap = false)
public abstract class OreGeneratorMixin {

    //? if forge {
    @Unique
    @NotNull
    private static Optional<BlockPos> gtnn$computeVeinOrigin(WorldGenLevel level, ChunkGenerator generator,
                                                             RandomSource random, BlockPos veinCenter,
                                                             GTOreDefinition entry) {
        int layerSeed = WorldGeneratorUtils.getWorldGenLayerKey(entry.layer()).map(String::hashCode).orElse(0);
        var layeredRandom = new XoroshiroRandomSource(random.nextLong() ^ ((long) layerSeed));

        return entry.range()
                .getPositions(new PlacementContext(level, generator, Optional.empty()), layeredRandom, veinCenter)
                .findFirst();
    }
    //?} else {
    /*
    @Unique
    @NotNull
    private static Optional<BlockPos> gtnn$computeVeinOrigin(WorldGenLevel level, ChunkGenerator generator,
                                                             ChunkPos pos, RandomSource random, BlockPos veinCenter,
                                                             Holder<GTOreDefinition> holder) {
        GTOreDefinition entry = holder.value();
        int layerSeed = WorldGeneratorUtils.getWorldGenLayerKey(entry.layer()).map(String::hashCode).orElse(0);
        var layeredRandom = new XoroshiroRandomSource(random.nextLong() ^ ((long) layerSeed));

        veinCenter = OreVeinUtil.getVeinCenter(pos, layeredRandom).orElse(veinCenter);
        return entry.heightRange()
                .getPositions(new PlacementContext(level, generator, Optional.empty()), layeredRandom, veinCenter)
                .findFirst();
    }
    */
    //?}

    @Unique
    private static VeinConfiguration gtnn$logVeinGeneration(VeinConfiguration config) {
        if (ConfigHolder.INSTANCE.dev.debugWorldgen) {
            //? if forge {
            GTCEu.LOGGER.debug("Generating vein {} at {}", config.data().id(), config.data().center());
            //?} else {
            /*
            GTCEu.LOGGER.debug("Generating vein {} at {}",
                    config.data().definition().getKey() == null ? "unknown" : config.data().definition().getKey().location(),
                    config.data().center());
            */
            //?}
        }

        return config;
    }

    @Unique
    private static Optional<BlockPos> gtnn$getVeinCenter(ChunkPos chunkPos) {
        int gridSize = ConfigHolder.INSTANCE.worldgen.oreVeins.oreVeinGridSize;
        if (chunkPos.x % gridSize == 0 && chunkPos.z % gridSize == 0) {
            BlockPos chunkCenter = chunkPos.getMiddleBlockPosition(0);
            return Optional.of(chunkCenter);
        } else {
            return Optional.empty();
        }
    }

    @Inject(method = "generateMetadata", at = @At("HEAD"), cancellable = true)
    private void generateMetadata(WorldGenLevel level, ChunkGenerator chunkGenerator, ChunkPos chunkPos,
                                  CallbackInfoReturnable<List<GeneratedVeinMetadata>> cir) {
        if (GTNN.getServerConfig().timesOreVeins != 1) {
            cir.setReturnValue(gtnn$createConfigs(level, chunkGenerator, chunkPos).stream()
                    .map(OreGeneratorMixin::gtnn$logVeinGeneration).map(VeinConfiguration::data).toList());
        }
    }

    //? if forge {
    @Shadow
    protected abstract Stream<GTOreDefinition> getEntries(WorldGenLevel level, BlockPos veinCenter,
                                                          XoroshiroRandomSource random);
    //?} else {
    /*
    @Shadow
    protected abstract Stream<Holder<GTOreDefinition>> getEntries(WorldGenLevel level, BlockPos veinCenter,
                                                                 XoroshiroRandomSource random);
    */
    //?}

    @Unique
    private List<VeinConfiguration> gtnn$createConfigs(WorldGenLevel level, ChunkGenerator generator,
                                                       ChunkPos chunkPos) {
        List<VeinConfiguration> list = new ArrayList<>();
        //? if forge {
        Set<GTOreDefinition> oreVeins = new HashSet<>();
        //?} else {
        /*
        Set<Holder<GTOreDefinition>> oreVeins = new HashSet<>();
        */
        //?}
        for (int i = 0; i < GTNN.getServerConfig().timesOreVeins; i++) {
            var random = new XoroshiroRandomSource(level.getSeed() ^ chunkPos.toLong() + i);

            list.addAll(gtnn$getVeinCenter(chunkPos).stream().flatMap(veinCenter -> {
                var oreVeinList = getEntries(level, veinCenter, random).toList();
                while (oreVeins.containsAll(oreVeinList)) {
                    oreVeinList = getEntries(level, veinCenter, new XoroshiroRandomSource(random.nextLong())).toList();
                }
                oreVeins.addAll(oreVeinList);
                return oreVeinList.stream().map(entry -> {
                    //? if forge {
                    var id = GTRegistries.ORE_VEINS.getKey(entry);
                    if (entry == null) return null;
                    BlockPos origin = gtnn$computeVeinOrigin(level, generator, random, veinCenter, entry)
                            .orElseThrow(() -> new IllegalStateException(
                                    "Cannot determine y coordinate for the vein at " + veinCenter));
                    return new VeinConfiguration(new GeneratedVeinMetadata(id, chunkPos, origin, entry), random);
                    //?} else {
                    /*
                    if (entry == null) return null;
                    BlockPos origin = gtnn$computeVeinOrigin(level, generator, chunkPos, random, veinCenter, entry)
                            .orElseThrow(() -> new IllegalStateException(
                                    "Cannot determine y coordinate for the vein at " + veinCenter));
                    return new VeinConfiguration(new GeneratedVeinMetadata(chunkPos, origin, entry), random);
                    */
                    //?}
                });
            }).toList());
        }
        return list;
    }
}
