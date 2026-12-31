package fn10.mods.tribulations.reg;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import fn10.mods.tribulations.content.mobEffects.InsightEffect;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.item.consume_effects.ConsumeEffect;

import java.util.HashMap;
import java.util.function.Supplier;

import static fn10.mods.tribulations.Tribulations.id;

public class TMobEffects {

    public static final Holder<MobEffect> INSIGHT_EFFECT = make("Insight", "insight", InsightEffect::new);

    //---------------------------------------------
    public static HashMap<MobEffect, String> enNames = null;

    public static void reg() {

    }

    public static Holder<MobEffect> make(String name, String id, Supplier<MobEffect> supp) {
        ResourceKey<MobEffect> key = create(id);
        MobEffect effect = supp.get();
        if (Boolean.parseBoolean(System.getProperty("fabric.datagen"))) {
            if (enNames == null) enNames = new HashMap<>();
            enNames.put(effect, name);
        }
        return register(key, effect);
    }

    public static Holder.Reference<MobEffect> register(ResourceKey<MobEffect> MobEffectKey, MobEffect effect) {
        // Register the MobEffect.
        return Registry.registerForHolder(BuiltInRegistries.MOB_EFFECT, MobEffectKey, effect);
    }

    public static ResourceKey<MobEffect> create(String name) {
        // Create the MobEffect key.
        return ResourceKey.create(Registries.MOB_EFFECT, id(name));
    }
}
