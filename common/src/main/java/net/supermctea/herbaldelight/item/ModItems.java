package net.supermctea.herbaldelight.item;

import net.minecraft.world.item.Item;
import net.supermctea.herbaldelight.Constants;
import net.supermctea.herbaldelight.block.ModBlocks;
import net.supermctea.herbaldelight.platform.Services;
import net.supermctea.herbaldelight.platform.util.RegistryHandle;

public class ModItems {

    public static void load() {
        Constants.LOG.info("Loaded items!");
    }

    public static final RegistryHandle<Item> SMART_SPECS = Services.REGISTRY.registerItem("smart_specs", properties -> new Item(properties));

//    // Food Items
//    public static final Item GREEN_TEA_CUP = registerItem("green_tea_cup", new GreenTeaCupItem(new FabricItemSettings()
//            .food(ModFoodComponents.GREEN_TEA_CUP).recipeRemainder(Items.GLASS_BOTTLE).maxCount(16)));
//    public static final Item BLACK_TEA_CUP = registerItem("black_tea_cup", new BlackTeaCupItem(new FabricItemSettings()
//            .food(ModFoodComponents.BLACK_TEA_CUP).recipeRemainder(Items.GLASS_BOTTLE).maxCount(16)));
//    public static final Item HIBISCUS_TEA_CUP = registerItem("hibiscus_tea_cup", new HibiscusTeaCupItem(new FabricItemSettings()
//            .food(ModFoodComponents.HIBISCUS_TEA_CUP).recipeRemainder(Items.GLASS_BOTTLE).maxCount(16)));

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
