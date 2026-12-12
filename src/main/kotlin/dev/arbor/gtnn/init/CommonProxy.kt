package dev.arbor.gtnn.init

import com.gregtechceu.gtceu.api.machine.MachineDefinition
import dev.arbor.gtnn.GTNNRegistries
import dev.arbor.gtnn.common.machine.EnderItemLinkCover
import dev.arbor.gtnn.data.GTNNDataGen
//? if forge {
import net.minecraftforge.common.MinecraftForge
import net.minecraftforge.eventbus.api.IEventBus
import net.minecraftforge.fml.common.Mod
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext
//?}
//? if neoforge {
/*
import net.neoforged.bus.api.IEventBus
import net.neoforged.neoforge.common.NeoForge
*/
//?}

open class CommonProxy(private val neoModBus: IEventBus? = null) {
    open fun init() {
        //? if forge {
        val modEventBus = FMLJavaModLoadingContext.get().modEventBus
        val register = Mod.EventBusSubscriber.Bus.MOD.bus().get()
        val events = MinecraftForge.EVENT_BUS
        serverGenericListener(modEventBus)
        serverEventBusSubscriberRegister(register)
        serverEventRegister(events)
        GTNNDataGen.init()
        GTNNRegistries.REGISTRATE.registerRegistrate()
        EnderItemLinkCover.VirtualBox.init()
        //?}
        //? if neoforge {
        /*
        val bus = neoModBus ?: error("NeoForge mod event bus is required")
        GTNNDataGen.init()
        GTNNRegistries.REGISTRATE.registerEventListeners(bus)
        EnderItemLinkCover.VirtualBox.init()
        */
        //?}
    }

    companion object {
        //? if forge {
        @JvmStatic
        fun serverGenericListener(modBus: IEventBus) {
            modBus.addListener(GTNNRegistries::registerGeometryLoaders)
            modBus.addListener(GTNNRegistries::onCommonSetup)
            modBus.addGenericListener(MachineDefinition::class.java, GTNNRegistries::registerMachines)
        }

        @JvmStatic
        fun serverEventBusSubscriberRegister(modBus: IEventBus) {
            modBus.addListener(GTNNRegistries::registerMaterials)
            modBus.addListener(GTNNRegistries::modifyMaterials)
            modBus.addListener(GTNNRegistries::registerRecipeHandler)
            modBus.addListener(GTNNRegistries::registerMaterialRegistryEvent)
        }

        @JvmStatic
        fun serverEventRegister(events: IEventBus) {
            events.addListener(GTNNRegistries::fmlCommonSetupEvent)
            events.addListener(GTNNRegistries::onServerStarting)
        }
        //?}
    }
}
