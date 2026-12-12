package dev.arbor.gtnn

import com.gregtechceu.gtceu.api.addon.GTAddon
import com.gregtechceu.gtceu.api.addon.IGTAddon
import com.gregtechceu.gtceu.api.registry.registrate.GTRegistrate
import dev.arbor.gtnn.api.registry.GTRecipeManager
import dev.arbor.gtnn.data.*
import dev.arbor.gtnn.data.block.GTNNBlocks
import dev.arbor.gtnn.data.item.GTNNItems
//? if forge {
import dev.arbor.gtnn.data.recipes.AdAstraRecipes
//?}
import dev.arbor.gtnn.data.recipes.DefaultRecipes
import net.minecraft.data.recipes.FinishedRecipe
import net.minecraft.resources.ResourceLocation
import java.util.function.Consumer

@GTAddon
class GTNNAddon : IGTAddon {
    override fun getRegistrate(): GTRegistrate {
        return GTNNRegistries.REGISTRATE
    }

    //? if forge {
    override fun initializeAddon() {
        GTNNMaterialIconTypes.init()
        GTRecipeManager.onGTPostInitialization()
        GTNNItems.init()
        GTNNBlocks.init()
        GTNN.LOGGER.info("GTNN Loaded!")
    }

    override fun addonModId(): String {
        return GTNN.MOD_ID
    }

    override fun registerTagPrefixes() {
        GTNNTagPrefix.init()
    }

    override fun registerElements() {
        GTNNElement.init()
    }
    //?}

    //? if neoforge {
    /*override fun gtInitComplete() {
        GTNNMaterialIconTypes.init()
        GTNNTagPrefix.init()
        GTNNElement.init()
        GTNNMaterials.init()
        GTNNMaterials.modify()
        GTRecipeManager.onGTPostInitialization()
        GTNNItems.init()
        GTNNBlocks.init()
        GTNNMachines.init()
        GTPPMachines.init()
        GTNNCovers.init()
        GTNNWorld.GTNNWorldGenLayers.init()
        GTNNOres.init()
        GTNN.LOGGER.info("GTNN Loaded on NeoForge!")
    }
    */
    //?}

    override fun addRecipes(provider: Consumer<FinishedRecipe>) {
        GTRecipeManager.onGTRecipeAddition(provider)
        GTNNRecipes.init(provider)
    }

    override fun removeRecipes(consumer: Consumer<ResourceLocation>) {
        DefaultRecipes.Misc.removeRecipes(consumer)
        //? if forge {
        if (GTNNIntegration.isAdAstraLoaded()) AdAstraRecipes.remove(consumer)
        //?}
    }

    //? if forge {
    override fun registerOreVeins() {
        GTNNOres.init()
    }

    override fun registerWorldgenLayers() {
        GTNNWorld.GTNNWorldGenLayers.init()
    }

    override fun registerCovers() {
        GTNNCovers.init()
    }
    //?}
}
