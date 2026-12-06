package com.fellsakura.fellsakura_more_apple.item;

import com.fellsakura.fellsakura_more_apple.MoreApple;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class MoreAppleItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MoreApple.MOD_ID);


    public static final DeferredItem<Item> DIAMOND_APPLE = ITEMS.registerSimpleItem("diamond_apple",
            () -> new Item.Properties().food(MoreAppleFoods.DIAMOND_APPLE, MoreAppleConsumables.DIAMOND_APPLE));
    public static final DeferredItem<Item> IRON_APPLE = ITEMS.registerSimpleItem("iron_apple",
            () -> new Item.Properties().food(MoreAppleFoods.IRON_APPLE, MoreAppleConsumables.IRON_APPLE));
    public static final DeferredItem<Item> COPPER_APPLE = ITEMS.registerSimpleItem("copper_apple",
            () -> new Item.Properties().food(MoreAppleFoods.COPPER_APPLE, MoreAppleConsumables.COPPER_APPLE));
    public static final DeferredItem<Item> NETHERITE_APPLE = ITEMS.registerSimpleItem("netherite_apple",
            () -> new Item.Properties().food(MoreAppleFoods.NETHERITE_APPLE, MoreAppleConsumables.NETHERITE_APPLE));

    public static final DeferredItem<Item> EMERALD_APPLE = ITEMS.registerSimpleItem("emerald_apple",
            () -> new Item.Properties().food(MoreAppleFoods.EMERALD_APPLE, MoreAppleConsumables.EMERALD_APPLE));

    public static final DeferredItem<Item> GLASS_APPLE = ITEMS.registerSimpleItem("glass_apple",
            () -> new Item.Properties().food(MoreAppleFoods.GLASS_APPLE, MoreAppleConsumables.GLASS_APPLE));

    public static final DeferredItem<Item> SLIME_APPLE = ITEMS.registerSimpleItem("slime_apple",
            () -> new Item.Properties().food(MoreAppleFoods.SLIME_APPLE, MoreAppleConsumables.SLIME_APPLE));

    public static final DeferredItem<Item> MAGMA_APPLE = ITEMS.registerSimpleItem("magma_apple"
           , () -> new Item.Properties().food(MoreAppleFoods.MAGMA_APPLE, MoreAppleConsumables.MAGMA_APPLE));

    public static final DeferredItem<Item> AMETHYST_APPLE = ITEMS.registerSimpleItem("amethyst_apple",
            () -> new Item.Properties().food(MoreAppleFoods.AMETHYST_APPLE, MoreAppleConsumables.AMETHYST_APPLE));

    public static void register(IEventBus eventBus){
        ITEMS.register(eventBus); // Register the items
    }
}
