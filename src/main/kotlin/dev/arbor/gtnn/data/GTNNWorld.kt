package dev.arbor.gtnn.data

import com.gregtechceu.gtceu.api.data.worldgen.IWorldGenLayer
import com.gregtechceu.gtceu.api.data.worldgen.WorldGeneratorUtils
import dev.arbor.gtnn.data.tags.GTNNTags
import dev.arbor.gtnn.extension.StringExtension.rl
//? if neoforge {
/*
import net.minecraft.core.registries.Registries
import net.minecraft.resources.ResourceKey
import net.minecraft.world.level.Level
*/
//?}
import net.minecraft.resources.ResourceLocation
import net.minecraft.tags.BlockTags
import net.minecraft.util.StringRepresentable
import net.minecraft.world.level.levelgen.structure.templatesystem.RuleTest
import net.minecraft.world.level.levelgen.structure.templatesystem.TagMatchTest

object GTNNWorld {
    val TWILIGHT_FOREST: ResourceLocation = "twilight_forest".rl("twilightforest")
    val MOON: ResourceLocation = "moon".rl("ad_astra")
    val VENUS: ResourceLocation = "venus".rl("ad_astra")
    val MARS: ResourceLocation = "mars".rl("ad_astra")
    val MERCURY: ResourceLocation = "mercury".rl("ad_astra")
    val GLACIO: ResourceLocation = "glacio".rl("ad_astra")

    enum class GTNNWorldGenLayers(
        private val id: String, private val target: RuleTest, private val levels: Set<ResourceLocation>
    ) : IWorldGenLayer, StringRepresentable {
        AD("ad", TagMatchTest(GTNNTags.AD_ASTRA_STONES), setOf(MOON, MARS, MERCURY, VENUS, GLACIO)),
        TF("tf", TagMatchTest(BlockTags.STONE_ORE_REPLACEABLES), setOf(TWILIGHT_FOREST));

        init {
            WorldGeneratorUtils.WORLD_GEN_LAYERS[id] = this
        }

        override fun getLevels(): Set<ResourceLocation> {
            return levels
        }

        override fun getTarget(): RuleTest {
            return target
        }

        override fun isApplicableForLevel(level: ResourceLocation): Boolean {
            return levels.contains(level)
        }

        override fun getSerializedName(): String {
            return id
        }

        companion object {
            fun init() {
            }
        }
    }
}
