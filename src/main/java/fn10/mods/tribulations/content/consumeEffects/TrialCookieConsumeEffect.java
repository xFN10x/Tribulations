package fn10.mods.tribulations.content.consumeEffects;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import fn10.mods.tribulations.reg.TConsumeEffects;
import fn10.mods.tribulations.reg.TMobEffects;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.util.RandomSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.consume_effects.ConsumeEffect;
import net.minecraft.world.level.Level;
import org.jspecify.annotations.NonNull;

public record TrialCookieConsumeEffect(float random) implements ConsumeEffect {
    public static final MapCodec<TrialCookieConsumeEffect> CODEC = RecordCodecBuilder.mapCodec(
            i -> i.group(Codec.FLOAT.fieldOf("random").forGetter(TrialCookieConsumeEffect::random)).apply(i, TrialCookieConsumeEffect::new)
    );
    public static final StreamCodec<RegistryFriendlyByteBuf, TrialCookieConsumeEffect> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.FLOAT, TrialCookieConsumeEffect::random, TrialCookieConsumeEffect::new
    );

    @Override
    public ConsumeEffect.@NonNull Type<TrialCookieConsumeEffect> getType() {
        return TConsumeEffects.TRIAL_COOKIE_CONSUME.getA();
    }

    public static TrialCookieConsumeEffect make() {
        return new TrialCookieConsumeEffect(RandomSource.create().nextFloat());
    }

    @Override
    public boolean apply(final Level level, final @NonNull ItemStack stack, final LivingEntity user) {
        float random = RandomSource.create().nextFloat();
        if (random > 0.9) {
            user.addEffect(new MobEffectInstance(TMobEffects.INSIGHT_EFFECT, MobEffectInstance.INFINITE_DURATION, 2));
            return true;
        } else if (random > 0.6) {
            user.addEffect(new MobEffectInstance(TMobEffects.INSIGHT_EFFECT, MobEffectInstance.INFINITE_DURATION, 1));
            return true;
        }  else if (random > 0.1) {
            user.addEffect(new MobEffectInstance(MobEffects.TRIAL_OMEN, 20 * 60 * 60, 4));
            return true;
        }
        return false;
    }
}
