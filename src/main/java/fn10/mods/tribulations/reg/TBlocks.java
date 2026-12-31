package fn10.mods.tribulations.reg;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import oshi.util.tuples.Pair;
import oshi.util.tuples.Triplet;

import java.util.HashMap;
import java.util.function.Function;

import static fn10.mods.tribulations.Tribulations.id;

public class TBlocks {

    public static HashMap<Block, String> enNames = null;

    public static final Triplet<Block, ResourceKey<Block>, Pair<BlockItem, ResourceKey<Item>>>
            RED_TUFF = makeDeco( "Red Tuff",
                "red_tuff", Block::new, BlockBehaviour.Properties.ofFullCopy(Blocks.TUFF)),
            RED_TUFF_BRICKS = makeDeco("Red Tuff Bricks",
                "red_tuff_bricks", Block::new, BlockBehaviour.Properties.ofFullCopy(Blocks.TUFF)),
            POLISHED_RED_TUFF = makeDeco("Polished Red Tuff",
                "polished_red_tuff", Block::new, BlockBehaviour.Properties.ofFullCopy(Blocks.TUFF)),
            CHISELED_RED_TUFF = makeDeco("Chiseled Red Tuff",
                "chiseled_red_tuff", Block::new, BlockBehaviour.Properties.ofFullCopy(Blocks.TUFF)),
            CHISELED_RED_TUFF_BRICKS = makeDeco("Chiseled Red Tuff Bricks",
                "chiseled_red_tuff_bricks", Block::new, BlockBehaviour.Properties.ofFullCopy(Blocks.TUFF));


    //TODO: add the stairs and slabs and walls for red tuff
    //---------------------------------------------
    public static void reg() {

    }

    public static Triplet<Block, ResourceKey<Block>, Pair<BlockItem, ResourceKey<Item>>> makeDeco(String name, String id, Function<Block.Properties, Block> itemFactory, Block.Properties settings) {
        ResourceKey<Block> key = createKey(id);
        Block block = register(key, itemFactory, settings);
        ResourceKey<Item> itemKey = createItemKey(id);
        BlockItem blockItem = registerBlockItem(itemKey, block);

        if (Boolean.parseBoolean(System.getProperty("fabric.datagen"))) {
            if (enNames == null) enNames = new HashMap<>();
            enNames.put(block, name);
        }
TCreativeModeTabs.addDecoItem(blockItem);
        return new Triplet<>(block, key, new Pair<>(blockItem, itemKey));
    }

    public static Block register(ResourceKey<Block> blockKey, Function<Block.Properties, Block> blockFactory, Block.Properties settings) {
        Block block = blockFactory.apply(settings.setId(blockKey));

        Registry.register(BuiltInRegistries.BLOCK, blockKey, block);

        return block;
    }

    public static BlockItem registerBlockItem(ResourceKey<Item> itemKey, Block block) {
        BlockItem item = new BlockItem(block, new Item.Properties().useBlockDescriptionPrefix().requiredFeatures(block.requiredFeatures()).setId(itemKey));

        Registry.register(BuiltInRegistries.ITEM, itemKey, item);

        return item;
    }

    public static ResourceKey<Block> createKey(String name) {
        return ResourceKey.create(Registries.BLOCK, id(name));
    }

    public static ResourceKey<Item> createItemKey(String name) {
        return ResourceKey.create(Registries.ITEM, id(name));
    }
}
