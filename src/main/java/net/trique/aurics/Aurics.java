package net.trique.aurics;

import net.fabricmc.api.ModInitializer;
import net.trique.aurics.item.AuricsItems;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Aurics implements ModInitializer {

    public static final String MOD_ID = "aurics";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        AuricsItems.registerAll();
    }
}
