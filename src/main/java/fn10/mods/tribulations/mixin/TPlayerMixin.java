package fn10.mods.tribulations.mixin;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.llamalad7.mixinextras.sugar.Local;
import fn10.mods.tribulations.reg.TItems;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Debug;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.Objects;

@Debug(export = true)
@Mixin(Player.class)
public abstract class TPlayerMixin extends LivingEntity {
    protected TPlayerMixin(EntityType<? extends LivingEntity> type, Level level) {
        super(type, level);
    }

    @Shadow
    protected abstract void playServerSideSound(SoundEvent sound);

    @Shadow
    protected abstract void attackVisualEffects(Entity entity, boolean criticalAttack, boolean sweepAttack, boolean fullStrengthAttack, boolean stabAttack, float magicBoost);

    @Shadow
    protected abstract void itemAttackInteraction(Entity entity, ItemStack attackingItemStack, DamageSource damageSource, boolean applyToTarget);

    @Shadow
    protected abstract void damageStatsAndHearts(Entity entity, float oldLivingEntityHealth);

    @Shadow
    public abstract void causeFoodExhaustion(float amount);

    @WrapWithCondition(at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/player/Player;causeExtraKnockback(Lnet/minecraft/world/entity/Entity;FLnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/damagesource/DamageSource;FZ)V"), method = "attack")
    public boolean doNormalExtraKnockbackCheck(Player instance, Entity entity, float knockbackAmount, Vec3 oldMovement, DamageSource damageSource, float damage, boolean comesFromEffect, @Local(name = "attackingItemStack") ItemStack attackingItemStack) {
        return !attackingItemStack.is(TItems.HALBERD.getA());
        //normally, with the knockback enchantment, it just knocks it back away from the player, but for the halberd, we want to do this ourselves in the doHalberdSweep
    }

    @Inject(at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/player/Player;attackVisualEffects(Lnet/minecraft/world/entity/Entity;ZZZZF)V"), method = "attack")
    public void checkIfHalberdSweep(Entity entity, CallbackInfo ci, @Local(name = "attackingItemStack") ItemStack attackingItemStack, @Local(name = "criticalAttack") boolean criticalAttack, @Local(name = "damageSource") DamageSource damageSource, @Local(name = "attackStrengthScale") float attackStrengthScale, @Local(name = "totalDamage") float totalDamage, @Local(name = "magicBoost") float magicBoost) {
        if (attackingItemStack.is(TItems.HALBERD.getA()) && !criticalAttack) {
            doHalberdSweep(entity, totalDamage, damageSource, attackStrengthScale, magicBoost);
        }
    }

    @Unique
    public void doHalberdSweep(final Entity entity, final float damage, final DamageSource damageSource, final float attackStrengthScale, final float magicDamage) {
        this.playServerSideSound(SoundEvents.PLAYER_ATTACK_SWEEP);
        if (this.level() instanceof ServerLevel serverLevel) {
            for (LivingEntity nearby : this.level().getEntitiesOfClass(LivingEntity.class, entity.getBoundingBox().inflate(4.0, 0.5, 4.0))) {
                if (nearby != this
                        //&& nearby != entity (here we want to knockback the target)
                        && !this.isAlliedTo(nearby)
                        && !(nearby instanceof ArmorStand armorStand && armorStand.isMarker())
                        && this.distanceToSqr(nearby) < 12.0) {
                    boolean currentlyTargettingInitalEntity = nearby == entity;
                    float oldHealth = nearby.getHealth();
                    if (currentlyTargettingInitalEntity || nearby.hurtServer(serverLevel, damageSource, damage)) {
                        Vec2 looking = new Vec2(this.getYRot(), this.getXRot());
                        if (!currentlyTargettingInitalEntity) {
                            //cause this already does it to the inital entity
                            this.attackVisualEffects(nearby, false, false, true, false, magicDamage);
                            this.setLastHurtMob(nearby);
                            this.itemAttackInteraction(nearby, damageSource.getWeaponItem(), damageSource, true);
                            this.damageStatsAndHearts(nearby, oldHealth);
                        }

                        //knock it back to the left
                        Vec2 knockbackDir = looking.add(new Vec2(-90, 0));
                        nearby.knockback(
                                EnchantmentHelper.modifyKnockback(serverLevel, Objects.requireNonNull(damageSource.getWeaponItem()), nearby, damageSource, 1F), Mth.sin(Math.toRadians(knockbackDir.x)), -Mth.cos(Math.toRadians(knockbackDir.x)), damageSource, damage
                        );
                        EnchantmentHelper.doPostAttackEffects(serverLevel, nearby, damageSource);
                    }
                }
            }

            double dx = -Mth.sin(this.getYRot() * (float) (Math.PI / 180.0));
            double dz = Mth.cos(this.getYRot() * (float) (Math.PI / 180.0));
            serverLevel.sendParticles(ParticleTypes.SWEEP_ATTACK, this.getX() + dx, this.getY(0.5), this.getZ() + dz, 0, dx, 0.0, dz, 0.0);

            this.causeFoodExhaustion(0.5F); // + 0.1f
        }
    }
}
