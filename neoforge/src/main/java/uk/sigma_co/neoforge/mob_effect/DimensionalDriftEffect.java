package uk.sigma_co.neoforge.mob_effect;

import net.minecraft.core.Holder;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
import net.neoforged.neoforge.event.entity.living.MobEffectEvent;
import uk.sigma_co.neoforge.rendering.TintPostProcessor;

public class DimensionalDriftEffect extends MobEffect {
    protected DimensionalDriftEffect(MobEffectCategory category, int color) {
        super(category, color);
    }
    @Override
    public boolean applyEffectTick(LivingEntity entity, int amplifier) {
        TintPostProcessor.INSTANCE.setActive(true);
        entity.setInvisible(true);
        return true;
    }

    @Override
    public boolean shouldApplyEffectTickThisTick(int tickCount, int amplifier) {
        return tickCount % 2 == 0;
    }

    public static void onEffectEnd(MobEffectEvent event){
        Holder<MobEffect> effect = event.getEffectInstance().getEffect();
        if (effect.is(GatecrashEffects.DIMENSIONAL_DRIFT))
        {
            TintPostProcessor.INSTANCE.setActive(false);
        }
    }
}
