package dev.arbor.gtnn

//? if forge {
import com.gregtechceu.gtceu.api.GTCEuAPI
import com.gregtechceu.gtceu.api.data.chemical.material.event.MaterialEvent
import com.gregtechceu.gtceu.api.data.chemical.material.event.MaterialRegistryEvent
import com.gregtechceu.gtceu.api.data.chemical.material.event.PostMaterialEvent
import com.gregtechceu.gtceu.api.data.chemical.material.registry.MaterialRegistry
import com.gregtechceu.gtceu.api.machine.MachineDefinition
import dev.arbor.gtnn.client.renderer.ExtraHeartRenderHandler
import net.minecraft.resources.ResourceLocation
import net.minecraft.server.packs.FilePackResources
import net.minecraft.server.packs.PackResources
import net.minecraftforge.common.MinecraftForge
import org.apache.commons.io.FileUtils
import java.io.File
//?}
import dev.arbor.gtnn.api.registry.GTRecipeEvent
import dev.arbor.gtnn.api.registry.GTRecipeManager
import dev.arbor.gtnn.api.registry.NNRegistrate
import dev.arbor.gtnn.client.GTNNCommands.register
import dev.arbor.gtnn.client.renderer.StructureSelectRenderer
//? if forge {
import dev.arbor.gtnn.client.renderer.item.ItemCustomLayerModel
//?}
import dev.arbor.gtnn.data.GTNNMachines
import dev.arbor.gtnn.data.GTNNMaterials
import dev.arbor.gtnn.data.GTNNRecipes
import dev.arbor.gtnn.data.block.NNBlockMaps
import net.minecraftforge.client.event.ModelEvent.RegisterGeometryLoaders
import net.minecraftforge.client.event.RenderLevelStageEvent
import net.minecraftforge.client.event.RenderLevelStageEvent.Stage
import net.minecraftforge.event.RegisterCommandsEvent
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent

@Suppress("unused")
object GTNNRegistries {
    //? if forge {
    private lateinit var MATERIAL_REGISTRY: MaterialRegistry
    //?}

    val REGISTRATE: NNRegistrate = NNRegistrate(GTNN.MOD_ID)

    @JvmStatic
    fun registerRecipeHandler(event: GTRecipeEvent.RegisterHandler) {
        GTNNRecipes.register(event)
    }

    @JvmStatic
    fun registerGeometryLoaders(event: RegisterGeometryLoaders) {
        //? if forge {
        event.register(GTNN.id("item_custom_layers").toString(), ItemCustomLayerModel.INSTANCE)
        //?}
    }

    @JvmStatic
    fun fmlCommonSetupEvent(event: FMLCommonSetupEvent) {
        //? if forge {
        MinecraftForge.EVENT_BUS.register(ExtraHeartRenderHandler())
        //?}
        GTRecipeManager.onCommonSetup()
    }

    @JvmStatic
    fun onRenderWorldLast(event: RenderLevelStageEvent) {
        val stage = event.stage
        if (stage === Stage.AFTER_TRIPWIRE_BLOCKS) {
            StructureSelectRenderer.renderStructureSelect(event.poseStack, event.camera)
        }
    }

    @JvmStatic
    fun onServerStarting(event: RegisterCommandsEvent) {
        register(event.dispatcher)
    }

    //? if forge {
    @JvmStatic
    fun registerMachines(event: GTCEuAPI.RegisterEvent<ResourceLocation, MachineDefinition>) {
        GTNNMachines.init()
        GTNN.LOGGER.info("register GTNN Machines")
    }
    //?}

    @JvmStatic
    fun onCommonSetup(modBus: FMLCommonSetupEvent) {
        NNBlockMaps.initBlocks()
    }

    //? if forge {
    @JvmStatic
    fun registerMaterialRegistryEvent(event: MaterialRegistryEvent) {
        MATERIAL_REGISTRY = GTCEuAPI.materialManager.createRegistry(GTNN.MOD_ID)
        GTNN.LOGGER.info("register GTNN Materials")
    }

    @JvmStatic
    fun registerMaterials(event: MaterialEvent) {
        GTNNMaterials.init()
    }

    @JvmStatic
    fun modifyMaterials(event: PostMaterialEvent) {
        GTNNMaterials.modify()
    }

    @JvmStatic
    fun getAllPackResources(): List<PackResources> {
        val packResources = ArrayList<PackResources>()
        if (GTNNIntegration.isAdAstraLoaded()) {
            this::class.java.getResourceAsStream("/data/gtnn/ad_astra.zip").use {
                val tempFile = File.createTempFile("gtnn_resource_pack", ".tmp")
                FileUtils.copyInputStreamToFile(it, tempFile)
                packResources.add(FilePackResources(tempFile.getName(), tempFile, false))
            }
        }
        return packResources
    }
    //?}
}
