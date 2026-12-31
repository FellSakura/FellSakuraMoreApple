package com.fellsakura.fellsakura_apple.item;

import com.fellsakura.fellsakura_apple.Apple;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class AppleCreativeModeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB,Apple.MOD_ID);

    public static final DeferredHolder<CreativeModeTab,CreativeModeTab> MORE_APPLE_TAB =
            CREATIVE_MODE_TABS.register("more_apple_tab", () -> CreativeModeTab.builder()
            .title(Component.translatable("itemGroup.fellsakura_apple"))
            .icon(() -> new ItemStack(AppleItems.DIAMOND_APPLE.get()))
                    .displayItems((Parameters, output) -> {
                            output.accept(AppleItems.DIAMOND_APPLE.get());
                            output.accept(AppleItems.IRON_APPLE.get());
                            output.accept(AppleItems.COPPER_APPLE.get());
                            output.accept(AppleItems.NETHERITE_APPLE.get());
                            output.accept(AppleItems.EMERALD_APPLE.get());
                            output.accept(AppleItems.GLASS_APPLE.get());
                            output.accept(AppleItems.SLIME_APPLE.get());
                            output.accept(AppleItems.MAGMA_APPLE.get());
                            output.accept(AppleItems.AMETHYST_APPLE.get());
    }).build());

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}
