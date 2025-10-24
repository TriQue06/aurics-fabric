package net.trique.aurics.item;

import net.minecraft.item.Item;
import net.minecraft.item.SmithingTemplateItem;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;
import net.minecraft.util.Rarity;
import net.trique.aurics.Aurics;

import java.util.function.Function;

public class AuricsItems {

    public static final SmithingTemplateItem ANCIENT_OVERLAY_ARMOR_TRIM_SMITHING_TEMPLATE = registerSmithingTemplateItem("ancient_overlay_armor_trim_smithing_template", settings -> SmithingTemplateItem.of(settings.rarity(Rarity.EPIC)));

    private static SmithingTemplateItem registerSmithingTemplateItem(String name, Function<Item.Settings, SmithingTemplateItem> function) {
        Identifier id = Identifier.of(Aurics.MOD_ID, name);
        return Registry.register(Registries.ITEM, id,
                function.apply(new Item.Settings().registryKey(RegistryKey.of(RegistryKeys.ITEM,
                        Identifier.of(Aurics.MOD_ID, name)))));
    }

    public static Item register(String name, Function<Item.Settings, Item> itemFactory, Item.Settings settings) {
        RegistryKey<Item> itemKey = RegistryKey.of(RegistryKeys.ITEM, Identifier.of(Aurics.MOD_ID, name));
        Item item = itemFactory.apply(settings.registryKey(itemKey));
        return Registry.register(Registries.ITEM, itemKey, item);
    }

    public static void registerAll() {
        Aurics.LOGGER.info("Registering Aurics items...");
    }
}