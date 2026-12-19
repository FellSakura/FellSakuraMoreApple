package com.fellsakura.fellsakura_apple.item;

import com.fellsakura.fellsakura_apple.Apple;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class AppleItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(Apple.MOD_ID);


    public static final DeferredItem<Item> DIAMOND_APPLE = ITEMS.registerSimpleItem("diamond_apple",
            () -> new Item.Properties().food(AppleFoods.DIAMOND_APPLE, AppleConsumables.DIAMOND_APPLE));
    public static final DeferredItem<Item> IRON_APPLE = ITEMS.registerSimpleItem("iron_apple",
            () -> new Item.Properties().food(AppleFoods.IRON_APPLE, AppleConsumables.IRON_APPLE));
    public static final DeferredItem<Item> COPPER_APPLE = ITEMS.registerSimpleItem("copper_apple",
            () -> new Item.Properties().food(AppleFoods.COPPER_APPLE, AppleConsumables.COPPER_APPLE));
    public static final DeferredItem<Item> NETHERITE_APPLE = ITEMS.registerSimpleItem("netherite_apple",
            () -> new Item.Properties().food(AppleFoods.NETHERITE_APPLE, AppleConsumables.NETHERITE_APPLE));

    public static final DeferredItem<Item> EMERALD_APPLE = ITEMS.registerSimpleItem("emerald_apple",
            () -> new Item.Properties().food(AppleFoods.EMERALD_APPLE, AppleConsumables.EMERALD_APPLE));

    public static final DeferredItem<Item> GLASS_APPLE = ITEMS.registerSimpleItem("glass_apple",
            () -> new Item.Properties().food(AppleFoods.GLASS_APPLE, AppleConsumables.GLASS_APPLE));

    public static final DeferredItem<Item> SLIME_APPLE = ITEMS.registerSimpleItem("slime_apple",
            () -> new Item.Properties().food(AppleFoods.SLIME_APPLE, AppleConsumables.SLIME_APPLE));

    public static final DeferredItem<Item> MAGMA_APPLE = ITEMS.registerSimpleItem("magma_apple"
           , () -> new Item.Properties().food(AppleFoods.MAGMA_APPLE, AppleConsumables.MAGMA_APPLE));

    public static final DeferredItem<Item> AMETHYST_APPLE = ITEMS.registerSimpleItem("amethyst_apple",
            () -> new Item.Properties().food(AppleFoods.AMETHYST_APPLE, AppleConsumables.AMETHYST_APPLE));

    public static void register(IEventBus eventBus){
        ITEMS.register(eventBus); // Register the items
    }
}
