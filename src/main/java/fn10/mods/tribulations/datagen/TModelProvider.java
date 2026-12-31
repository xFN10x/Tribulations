package fn10.mods.tribulations.datagen;

import fn10.mods.tribulations.reg.TBlocks;
import fn10.mods.tribulations.reg.TItems;
import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.client.data.models.model.TexturedModel;

public class TModelProvider extends FabricModelProvider {
    public TModelProvider(FabricPackOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockModelGenerators blockModelGenerators) {
        blockModelGenerators.createTrivialCube(TBlocks.RED_TUFF.getA());
        blockModelGenerators.createTrivialCube(TBlocks.RED_TUFF_BRICKS.getA());
        blockModelGenerators.createTrivialCube(TBlocks.POLISHED_RED_TUFF.getA());
        blockModelGenerators.createTrivialBlock(TBlocks.CHISELED_RED_TUFF.getA(), TexturedModel.COLUMN);
        blockModelGenerators.createTrivialBlock(TBlocks.CHISELED_RED_TUFF_BRICKS.getA(), TexturedModel.COLUMN);
    }

    @Override
    public void generateItemModels(ItemModelGenerators itemModelGenerators) {
        itemModelGenerators.generateFlatItem(TItems.TRIAL_COOKIE.getA(), ModelTemplates.FLAT_ITEM);
    }
}
