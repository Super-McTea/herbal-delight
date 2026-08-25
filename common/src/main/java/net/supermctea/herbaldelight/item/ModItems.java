package net.supermctea.herbaldelight.item;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.supermctea.herbaldelight.Constants;
import net.supermctea.herbaldelight.platform.Services;
import net.supermctea.herbaldelight.platform.util.RegistryHandle;

public final class ModItems {
    public static void load() {
        Constants.LOG.info("Loaded Herbal Delight items!");
    }

    public static final RegistryHandle<Item> SMART_SPECS = Services.REGISTRY.registerItem("smart_specs", properties -> new Item(properties));

    // Food Items
    public static final RegistryHandle<Item> GREEN_TEA_CUP = Services.REGISTRY.registerItem("green_tea_cup", properties -> new ModDrinkableBottle(properties
            .food(ModFoodProperties.GREEN_TEA_CUP_PROPERTIES).craftRemainder(Items.GLASS_BOTTLE).stacksTo(16)));
    public static final RegistryHandle<Item> BLACK_TEA_CUP = Services.REGISTRY.registerItem("black_tea_cup", properties -> new ModDrinkableBottle(properties
            .food(ModFoodProperties.BLACK_TEA_CUP_PROPERTIES).craftRemainder(Items.GLASS_BOTTLE).stacksTo(16)));
    public static final RegistryHandle<Item> HIBISCUS_TEA_CUP = Services.REGISTRY.registerItem("hibiscus_tea_cup", properties -> new ModDrinkableBottle(properties
            .food(ModFoodProperties.HIBISCUS_TEA_CUP_PROPERTIES).craftRemainder(Items.GLASS_BOTTLE).stacksTo(16)));

    // Raw Leaf Crop
    public static final RegistryHandle<Item> GREEN_TEA_LEAF = Services.REGISTRY.registerItem("green_tea_leaf", properties -> new Item(properties));
    public static final RegistryHandle<Item> BLACK_TEA_LEAF = Services.REGISTRY.registerItem("black_tea_leaf", properties -> new Item(properties));
    public static final RegistryHandle<Item> HIBISCUS_TEA_LEAF = Services.REGISTRY.registerItem("hibiscus_tea_leaf", properties -> new Item(properties));

    // Dried Leaf (to craft with)
    public static final RegistryHandle<Item> DRIED_GREEN_TEA_LEAF = Services.REGISTRY.registerItem("dried_green_tea_leaf", properties -> new Item(properties));
    public static final RegistryHandle<Item> DRIED_BLACK_TEA_LEAF = Services.REGISTRY.registerItem("dried_black_tea_leaf", properties -> new Item(properties));
    public static final RegistryHandle<Item> DRIED_HIBISCUS_TEA_LEAF = Services.REGISTRY.registerItem("dried_hibiscus_tea_leaf", properties -> new Item(properties));

//    // Crop Seeds
//    public static final Item GREEN_TEA_SEEDS = registerItem("green_tea_seeds",
//            new AliasedBlockItem(ModBlocks.GREEN_TEA_CROP, new FabricItemSettings()));
//    public static final Item BLACK_TEA_SEEDS = registerItem("black_tea_seeds",
//            new AliasedBlockItem(ModBlocks.BLACK_TEA_CROP, new FabricItemSettings()));
//    public static final Item HIBISCUS_TEA_SEEDS = registerItem("hibiscus_tea_seeds",
//            new AliasedBlockItem(ModBlocks.HIBISCUS_TEA_CROP, new FabricItemSettings()));
}
