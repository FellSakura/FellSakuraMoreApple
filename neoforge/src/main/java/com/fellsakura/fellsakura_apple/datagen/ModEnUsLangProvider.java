package com.fellsakura.fellsakura_apple.datagen;

import com.fellsakura.fellsakura_apple.Apple;
import com.fellsakura.fellsakura_apple.item.AppleItems;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.LanguageProvider;

public class ModEnUsLangProvider extends LanguageProvider {
    public ModEnUsLangProvider(PackOutput output) {
        super(output, Apple.MOD_ID, "en_us");
    }

    @Override
    protected void addTranslations() {
        add(AppleItems.DIAMOND_APPLE.get(), "Diamond Apple");
        add(AppleItems.IRON_APPLE.get(), "Iron Apple");
        add(AppleItems.COPPER_APPLE.get(), "Copper Apple");
        add(AppleItems.EMERALD_APPLE.get(), "Emerald Apple");
        add(AppleItems.NETHERITE_APPLE.get(), "Netherite Apple");
        add(AppleItems.GLASS_APPLE.get(), "Glass Apple");
        add(AppleItems.SLIME_APPLE.get(), "Slime Apple");
        add(AppleItems.MAGMA_APPLE.get(), "Magma Apple");
        add(AppleItems.AMETHYST_APPLE.get(), "Amethyst Apple");

        add("itemGroup.fellsakura_apple", "FellSakura's apple");
    }
}
