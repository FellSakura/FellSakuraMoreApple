package com.fellsakura.fellsakura_apple.datagen;

import com.fellsakura.fellsakura_apple.Apple;
import com.fellsakura.fellsakura_apple.item.AppleItems;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.core.Holder;
import net.minecraft.data.PackOutput;
import net.minecraft.world.item.Item;

import java.util.stream.Stream;

public class ModModelsProvider extends ModelProvider {
    public ModModelsProvider(PackOutput output) {
        super(output, Apple.MOD_ID);
    }

    @Override
    protected void registerModels(BlockModelGenerators blockModels, ItemModelGenerators itemModels) {
        itemModels.generateFlatItem(AppleItems.DIAMOND_APPLE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(AppleItems.IRON_APPLE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(AppleItems.COPPER_APPLE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(AppleItems.NETHERITE_APPLE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(AppleItems.EMERALD_APPLE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(AppleItems.GLASS_APPLE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(AppleItems.SLIME_APPLE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(AppleItems.MAGMA_APPLE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(AppleItems.AMETHYST_APPLE.get(),ModelTemplates.FLAT_ITEM);
    }

    @Override
    protected Stream<? extends Holder<Item>> getKnownItems() {
        return AppleItems.ITEMS.getEntries().stream();
    }
}
