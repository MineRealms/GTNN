package dev.arbor.gtnn

import dev.arbor.gtnn.config.GTNNConfigHandler
import dev.arbor.gtnn.extension.StringExtension.rl
//? if forge {
import dev.arbor.gtnn.init.ClientProxy
import dev.arbor.gtnn.init.CommonProxy
import net.minecraftforge.fml.DistExecutor
//?}
//? if neoforge {
/*
import com.lowdragmc.lowdraglib.Platform
import dev.arbor.gtnn.init.ClientProxy
import dev.arbor.gtnn.init.CommonProxy
import net.neoforged.bus.api.IEventBus
*/
//?}
import net.minecraft.resources.ResourceLocation
import org.apache.logging.log4j.LogManager
import org.apache.logging.log4j.Logger
import java.util.function.Supplier

object GTNN {
    const val MOD_ID = "gtnn"

    val LOGGER: Logger by lazy { LogManager.getLogger(MOD_ID) }

    @JvmStatic
    @JvmOverloads
    fun init(modBus: Any? = null) {
        //? if forge {
        DistExecutor.unsafeRunForDist({
            Supplier { ClientProxy() }
        }, {
            Supplier { CommonProxy() }
        }).init()
        //?}
        //? if neoforge {
        /*
        val bus = modBus as? IEventBus ?: error("NeoForge mod event bus is required")
        val proxy = if (Platform.isClient()) ClientProxy(bus) else CommonProxy(bus)
        proxy.init()
        */
        //?}
    }

    @JvmStatic
    fun getClientConfig(): GTNNConfigHandler.ClientConfigs {
        return GTNNConfigHandler.INSTANCE.Client
    }

    @JvmStatic
    fun getServerConfig(): GTNNConfigHandler.ServerConfigs {
        return GTNNConfigHandler.INSTANCE.Server
    }

    fun id(path: String): ResourceLocation {
        return path.lowercase().rl(MOD_ID)
    }
}
