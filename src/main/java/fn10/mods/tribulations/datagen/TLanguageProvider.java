package fn10.mods.tribulations.datagen;

import fn10.mods.tribulations.reg.TBlocks;
import fn10.mods.tribulations.reg.TCreativeModeTabs;
import fn10.mods.tribulations.reg.TItems;
import fn10.mods.tribulations.reg.TMobEffects;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider;
import net.minecraft.core.HolderLookup;

import java.util.concurrent.CompletableFuture;

public class TLanguageProvider extends FabricLanguageProvider {
    protected TLanguageProvider(FabricPackOutput packOutput, CompletableFuture<HolderLookup.Provider> registryLookup) {
        super(packOutput, "en_us", registryLookup);
    }

    @Override
    public void generateTranslations(HolderLookup.Provider registryLookup, TranslationBuilder translationBuilder) {
        TItems.enNames.forEach(translationBuilder::add);
        TBlocks.enNames.forEach(translationBuilder::add);
        TCreativeModeTabs.enNames.forEach(translationBuilder::add);
        TMobEffects.enNames.forEach(translationBuilder::add);
    }
}
