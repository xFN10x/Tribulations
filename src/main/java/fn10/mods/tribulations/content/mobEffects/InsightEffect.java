package fn10.mods.tribulations.content.mobEffects;

import fn10.mods.tribulations.reg.TSoundEvents;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;

public class InsightEffect extends MobEffect {
    public InsightEffect() {
        super(MobEffectCategory.NEUTRAL, 0xB0D1EA);
        withSoundOnAdded(TSoundEvents.INSIGHT_EFFECT);
    }
}