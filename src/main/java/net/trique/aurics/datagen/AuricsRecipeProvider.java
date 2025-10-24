package net.trique.aurics.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.data.recipe.RecipeExporter;
import net.minecraft.data.recipe.RecipeGenerator;
import net.minecraft.item.Items;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.util.Identifier;
import net.trique.aurics.item.AuricsItems;
import net.trique.aurics.trim.AuricsTrims;

import java.util.concurrent.CompletableFuture;

public class AuricsRecipeProvider extends FabricRecipeProvider {

    public AuricsRecipeProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected RecipeGenerator getRecipeGenerator(RegistryWrapper.WrapperLookup wrapperLookup, RecipeExporter exporter) {
        return new RecipeGenerator(wrapperLookup, exporter) {
            @Override
            public void generate() {
                offerSmithingTemplateCopyingRecipe(
                        AuricsItems.ANCIENT_OVERLAY_ARMOR_TRIM_SMITHING_TEMPLATE,
                        Items.GOLD_INGOT
                );

                offerSmithingTrimRecipe(
                        AuricsItems.ANCIENT_OVERLAY_ARMOR_TRIM_SMITHING_TEMPLATE,
                        AuricsTrims.ANCIENT_OVERLAY,
                        RegistryKey.of(
                                RegistryKeys.RECIPE,
                                Identifier.of("aurics", "ancient_overlay_smithing_trim")
                        )
                );
            }
        };
    }

    @Override
    public String getName() {
        return "Aurics Recipes";
    }
}