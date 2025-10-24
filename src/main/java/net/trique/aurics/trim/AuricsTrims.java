package net.trique.aurics.trim;

import net.minecraft.item.equipment.trim.ArmorTrimPattern;
import net.minecraft.registry.Registerable;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;
import net.trique.aurics.Aurics;

public class AuricsTrims {

    public static final RegistryKey<ArmorTrimPattern> ANCIENT_OVERLAY = of("ancient_overlay");

    public static void bootstrap(Registerable<ArmorTrimPattern> context) {
        register(context, ANCIENT_OVERLAY);
    }

    private static void register(Registerable<ArmorTrimPattern> context, RegistryKey<ArmorTrimPattern> key) {
        ArmorTrimPattern pattern = new ArmorTrimPattern(
                key.getValue(),
                Text.translatable(Util.createTranslationKey("trim_pattern", key.getValue())),
                false
        );
        context.register(key, pattern);
    }

    private static RegistryKey<ArmorTrimPattern> of(String name) {
        return RegistryKey.of(RegistryKeys.TRIM_PATTERN, Identifier.of(Aurics.MOD_ID, name));
    }
}