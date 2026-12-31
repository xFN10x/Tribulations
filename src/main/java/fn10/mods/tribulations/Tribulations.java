package fn10.mods.tribulations;

import com.mojang.serialization.Lifecycle;
import fn10.mods.tribulations.reg.TBlocks;
import fn10.mods.tribulations.reg.TCreativeModeTabs;
import fn10.mods.tribulations.reg.TItems;
import fn10.mods.tribulations.reg.TMobEffects;
import net.fabricmc.api.ModInitializer;

import net.minecraft.resources.Identifier;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Tribulations implements ModInitializer {
	public static final String MOD_ID = "tribulations";

	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		TItems.reg();
		TBlocks.reg();
		TMobEffects.reg();
		TCreativeModeTabs.reg();
		LOGGER.info("Initialized Tribulations! Happy trialing!");
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
