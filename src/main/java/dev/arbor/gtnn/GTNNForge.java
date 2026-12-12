package dev.arbor.gtnn;

import net.minecraftforge.fml.common.Mod;
//? if neoforge {
/*
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
*///?}

@Mod(GTNN.MOD_ID)
public class GTNNForge {

    //? if forge {
    public GTNNForge() {
        GTNN.init();
    }
    //?}
    //? if neoforge {
    /*
    public GTNNForge(IEventBus modBus, ModContainer container) {
        GTNN.init(modBus);
    }
    *///?}
}
