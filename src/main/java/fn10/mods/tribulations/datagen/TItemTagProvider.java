package fn10.mods.tribulations.datagen;

import fn10.mods.tribulations.reg.TItems;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.tags.ItemTags;

import java.util.concurrent.CompletableFuture;

public class TItemTagProvider extends FabricTagsProvider.ItemTagsProvider {
    public TItemTagProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registryLookupFuture) {
        super(output, registryLookupFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider registries) {
        builder(ItemTags.MELEE_WEAPON_ENCHANTABLE)
                .add(TItems.HALBERD.getB());

        builder(ItemTags.PARROT_POISONOUS_FOOD)
                .add(TItems.TRIAL_COOKIE.getB());
    }
}
