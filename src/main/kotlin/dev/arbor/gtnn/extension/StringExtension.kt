package dev.arbor.gtnn.extension

import dev.arbor.gtnn.GTNN
import net.minecraft.resources.ResourceLocation

object StringExtension {
    fun String.rl(): ResourceLocation {
        //? if forge {
        return ResourceLocation(this)
        //?} else {
        /*
        return ResourceLocation.parse(this)
        */
        //?}
    }

    fun String.rl(namespace: String): ResourceLocation {
        //? if forge {
        return ResourceLocation(namespace, this)
        //?} else {
        /*
        return ResourceLocation.fromNamespaceAndPath(namespace, this)
        */
        //?}
    }

    fun String.gt(): ResourceLocation {
        return this.rl("gtceu")
    }

    fun String.nn(): ResourceLocation {
        return this.rl(GTNN.MOD_ID)
    }
}