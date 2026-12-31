package com.fellsakura.fellsakura_apple.datagen;

import com.fellsakura.fellsakura_apple.Apple;
import com.fellsakura.fellsakura_apple.item.AppleItems;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.LanguageProvider;

public class ModZhCnLangProvider extends LanguageProvider {
    public ModZhCnLangProvider(PackOutput output) {
        super(output, Apple.MOD_ID, "zh_cn");
    }

    @Override
    protected void addTranslations() {
        add(AppleItems.DIAMOND_APPLE.get(), "钻石苹果");
        add(AppleItems.IRON_APPLE.get(), "铁苹果");
        add(AppleItems.COPPER_APPLE.get(), "铜苹果");
        add(AppleItems.NETHERITE_APPLE.get(), "下界合金苹果");
        add(AppleItems.EMERALD_APPLE.get(), "绿宝石苹果");
        add(AppleItems.GLASS_APPLE.get(), "玻璃苹果");
        add(AppleItems.SLIME_APPLE.get(), "黏液苹果");
        add(AppleItems.MAGMA_APPLE.get(), "熔岩苹果");
        add(AppleItems.AMETHYST_APPLE.get(), "紫水晶苹果");

        add("itemGroup.fellsakura_apple", "FellSakura的苹果");
    }
}
