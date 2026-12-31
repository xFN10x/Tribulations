package fn10.mods.tribulations.reg;

import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.fabricmc.fabric.impl.creativetab.FabricCreativeModeTabBuilderImpl;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import oshi.util.tuples.Pair;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.function.Function;

import static fn10.mods.tribulations.Tribulations.id;

public class TCreativeModeTabs {
    public static HashMap<String, String> enNames = null;
    protected static ArrayList<ItemStack> buildingBlocks = new ArrayList<>();
    protected static ArrayList<ItemStack> normal = new ArrayList<>();

    public static void addNormalItem(ItemLike item) {
        normal.add(new ItemStack(item));
    }

    public static void addNormalItemStack(ItemStack stack) {
        normal.add(stack);
    }

    public static void addDecoItem(ItemLike item) {
        buildingBlocks.add(new ItemStack(item));
    }

    public static void addDecoItemStack(ItemStack stack) {
        buildingBlocks.add(stack);
    }

    //--------------------------------------------------

    public static final Pair<CreativeModeTab, ResourceKey<CreativeModeTab>> NORMAL_TAB = make("Tribulations", "tribulations",
            FabricCreativeModeTab.builder()
                    .icon(() -> new ItemStack(TItems.TRIAL_COOKIE.getA()))
                    .displayItems(((parameters, output) -> {
                        normal.forEach(output::accept);
                    }))
    );

    public static final Pair<CreativeModeTab, ResourceKey<CreativeModeTab>> DECO_TAB = make("Tribulations Building Blocks", "tribulations_deco",
            FabricCreativeModeTab.builder()
                    .icon(() -> new ItemStack(TBlocks.CHISELED_RED_TUFF.getA()))
                    .displayItems(((parameters, output) -> {
                        buildingBlocks.forEach(output::accept);
                    }))
    );

    //--------------------------------------------------
    public static void reg() {}

    public static Pair<CreativeModeTab, ResourceKey<CreativeModeTab>> make(String name, String id, CreativeModeTab.Builder builder) {
        ResourceKey<CreativeModeTab> key = create(id);
        String nameid = "creativeTab.tribulations." + id;
        CreativeModeTab built = register(key, builder.title(Component.translatable(nameid)));
        if (Boolean.parseBoolean(System.getProperty("fabric.datagen"))) {
            if (enNames == null) enNames = new HashMap<>();
            enNames.put(nameid, name);
        }
        return new Pair<>(built, key);
    }

    public static CreativeModeTab register(ResourceKey<CreativeModeTab> key, CreativeModeTab.Builder builder) {
        // Register the item.
        CreativeModeTab built = builder.build();
        Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, key, built);

        return built;
    }

    public static ResourceKey<CreativeModeTab> create(String name) {
        // Create the item key.
        return ResourceKey.create(Registries.CREATIVE_MODE_TAB, id(name));
    }
}
