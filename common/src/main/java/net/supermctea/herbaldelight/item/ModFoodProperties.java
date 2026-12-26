package net.supermctea.herbaldelight.item;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Items;

public final class ModFoodProperties {
    public static final FoodProperties GREEN_TEA_CUP_PROPERTIES = new FoodProperties.Builder()
            .nutrition(3).saturationModifier(0.2f)
            .fast().alwaysEdible()
            .effect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 300, 0), 0.5f)
            .usingConvertsTo(Items.GLASS_BOTTLE)
            .build();
    public static final FoodProperties BLACK_TEA_CUP_PROPERTIES = new FoodProperties.Builder()
            .nutrition(4).saturationModifier(0.3f)
            .fast().alwaysEdible()
            .effect(new MobEffectInstance(MobEffects.DIG_SPEED, 400, 0), 0.5f)
            .usingConvertsTo(Items.GLASS_BOTTLE)
            .build();
    public static final FoodProperties HIBISCUS_TEA_CUP_PROPERTIES = new FoodProperties.Builder()
            .nutrition(3).saturationModifier(0.2f)
            .fast().alwaysEdible()
            .effect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 300, 0), 0.5f)
            .usingConvertsTo(Items.GLASS_BOTTLE)
            .build();
}
