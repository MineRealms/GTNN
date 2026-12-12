package dev.arbor.gtnn.worldgen

import com.gregtechceu.gtceu.GTCEu
//? if forge {
import com.gregtechceu.gtceu.api.registry.GTRegistries
//?}

object GTOreVein {
    //? if forge {
    private val oreVeinsRemoved = setOf(
        GTCEu.id("banded_iron_vein"),
        GTCEu.id("manganese_vein"),
        GTCEu.id("monazite_vein"),
        GTCEu.id("redstone_vein"),
        GTCEu.id("topaz_vein"),
        GTCEu.id("bauxite_vein_end"),
        GTCEu.id("magnetite_vein_end"),
        GTCEu.id("naquadah_vein"),
        GTCEu.id("pitchblende_vein_end"),
        GTCEu.id("scheelite_vein"),
        GTCEu.id("sheldonite_vein"),
    )

    fun oreRemove() {
        for (id in oreVeinsRemoved) {
            GTRegistries.ORE_VEINS.remove(id)
        }
    }
    //?}
    //? if neoforge {
    /*
    // GTM 1.21 stores ore veins in a datapack registry instead of a mutable map.
    // Removal is handled by datapack JSON, not by mutating the registry here.
    fun oreRemove() = Unit
    */
    //?}
}
