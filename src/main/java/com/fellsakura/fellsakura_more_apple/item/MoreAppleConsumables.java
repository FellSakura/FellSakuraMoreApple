package com.fellsakura.fellsakura_more_apple.item;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.item.component.Consumables;
import net.minecraft.world.item.consume_effects.ApplyStatusEffectsConsumeEffect;

import java.util.List;

public class MoreAppleConsumables {
    public static final Consumable DIAMOND_APPLE = Consumables.defaultFood()
            .onConsume(new ApplyStatusEffectsConsumeEffect(
                    List.of(
                            new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 1200),
                            new MobEffectInstance(MobEffects.REGENERATION, 200, 2),
                            new MobEffectInstance(MobEffects.ABSORPTION, 4800, 1),
                            new MobEffectInstance(MobEffects.RESISTANCE, 1200, 0)
                    )
            )).build();
    public static final Consumable EMERALD_APPLE = Consumables.defaultFood()
            .onConsume(new ApplyStatusEffectsConsumeEffect(
                    List.of(
                            new MobEffectInstance(MobEffects.REGENERATION, 600, 2),
                            new MobEffectInstance(MobEffects.ABSORPTION, 4800, 2),
                            new MobEffectInstance(MobEffects.HASTE, 1200, 1),
                            new MobEffectInstance(MobEffects.HERO_OF_THE_VILLAGE, 2400, 1)
                    )
            )).build();
    public static final Consumable NETHERITE_APPLE = Consumables.defaultFood()
            .onConsume(new ApplyStatusEffectsConsumeEffect(
                    List.of(
                            new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 8400),
                            new MobEffectInstance(MobEffects.REGENERATION, 2400, 2),
                            new MobEffectInstance(MobEffects.ABSORPTION, 6000, 4),
                            new MobEffectInstance(MobEffects.RESISTANCE, 8400, 4),
                            new MobEffectInstance(MobEffects.STRENGTH, 6000, 4)
                    )
            )).build();
    public static final Consumable IRON_APPLE = Consumables.defaultFood()
            .onConsume(new ApplyStatusEffectsConsumeEffect(
                    List.of(
                            new MobEffectInstance(MobEffects.REGENERATION, 200, 0),
                            new MobEffectInstance(MobEffects.ABSORPTION, 600, 1)
                    )
            )).build();

    public static final Consumable COPPER_APPLE = Consumables.defaultFood()
            .onConsume(new ApplyStatusEffectsConsumeEffect(
                    List.of(
                            new MobEffectInstance(MobEffects.REGENERATION, 600, 1),
                            new MobEffectInstance(MobEffects.RESISTANCE, 2400, 0)
                    )
            )).build();

    public static final Consumable GLASS_APPLE = Consumables.defaultFood()
            .onConsume(new ApplyStatusEffectsConsumeEffect(
                    new MobEffectInstance(MobEffects.INVISIBILITY, 2400)))
            .build();
    public static final Consumable SLIME_APPLE = Consumables.defaultFood()
            .onConsume(new ApplyStatusEffectsConsumeEffect(
                    List.of(
                            new MobEffectInstance(MobEffects.JUMP_BOOST, 2400, 1),
                            new MobEffectInstance(MobEffects.SLOW_FALLING, 2400, 1)
                    )
        )).build();

    public static final Consumable MAGMA_APPLE = Consumables.defaultFood()
            .onConsume(new ApplyStatusEffectsConsumeEffect(
                    List.of(
                            new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 12000),
                            new MobEffectInstance(MobEffects.RESISTANCE, 2400)
                    )
            )).build();

    public static final Consumable AMETHYST_APPLE = Consumables.defaultFood()
            .onConsume(new ApplyStatusEffectsConsumeEffect(
                    List.of(
                            new MobEffectInstance(MobEffects.GLOWING, 2400),
                            new MobEffectInstance(MobEffects.STRENGTH, 2400),
                            new MobEffectInstance(MobEffects.NIGHT_VISION, 3600)
                    )
            )).build();
}
