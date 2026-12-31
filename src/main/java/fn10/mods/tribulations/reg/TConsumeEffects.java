package fn10.mods.tribulations.reg;

import com.mojang.serialization.MapCodec;
import fn10.mods.tribulations.content.consumeEffects.TrialCookieConsumeEffect;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.consume_effects.ConsumeEffect;
import oshi.util.tuples.Pair;

import static fn10.mods.tribulations.Tribulations.id;

public class TConsumeEffects {

    public final static Pair<ConsumeEffect.Type<TrialCookieConsumeEffect>, ResourceKey<ConsumeEffect.Type<?>>> TRIAL_COOKIE_CONSUME =
            make("trial_cookie_consume", TrialCookieConsumeEffect.CODEC, TrialCookieConsumeEffect.STREAM_CODEC);
    //---------------------------------------------
    public static void reg() {

    }

    public static <T extends ConsumeEffect> Pair<ConsumeEffect.Type<T>, ResourceKey<ConsumeEffect.Type<?>>> make(String id, MapCodec<T> codec, StreamCodec<RegistryFriendlyByteBuf, T> streamCodec) {
        ResourceKey<ConsumeEffect.Type<?>> key = create(id);
        return new Pair<>(register(key, codec, streamCodec), key);
    }

    public static <T extends ConsumeEffect> ConsumeEffect.Type<T> register(ResourceKey<ConsumeEffect.Type<?>> key, MapCodec<T> codec, StreamCodec<RegistryFriendlyByteBuf, T> streamCodec) {
        // Register the MobEffect.
        return Registry.register(BuiltInRegistries.CONSUME_EFFECT_TYPE, key, new ConsumeEffect.Type<>(codec, streamCodec));
    }

    public static ResourceKey<ConsumeEffect.Type<?>> create(String name) {
        // Create the MobEffect key.
        return ResourceKey.create(Registries.CONSUME_EFFECT_TYPE, id(name));
    }
}
