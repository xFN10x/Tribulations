package fn10.mods.tribulations.mixin;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import fn10.mods.tribulations.content.items.CustomArmPositionItem;
import fn10.mods.tribulations.reg.TItems;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.FirstPersonHandsAndItemsRenderer;
import net.minecraft.util.Ease;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SwingAnimationType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.Objects;

@Mixin(FirstPersonHandsAndItemsRenderer.class)
public abstract class TFPHAIR {
    @Shadow
    protected abstract void swingArmWithItem(float animation, PoseStack poseStack, int invert, HumanoidArm arm);

    @Unique
    private static float progress(final float time, final float start, final float end) {
        return Math.clamp(Mth.inverseLerp(time, start, end), 0.0F, 1.0F);
    }

    @Unique
    private LivingEntity.SwingDescription critSwing;

    @Unique
    private LivingEntity.SwingDescription sweepSwing;

    @Unique
    private static boolean sameSwing(LivingEntity.SwingDescription one, LivingEntity.SwingDescription two) {
        if (one == null || two == null) return false;
        return one == two;
    }

    //TODO: add a jab animation for later
    @Inject(at = @At("HEAD"), method = "applyItemSwingAnimation", cancellable = true)
    public void applyHalberdSwing(InteractionHand hand, float attack, PoseStack poseStack, LivingEntity.SwingDescription currentSwing, int invert, HumanoidArm arm, CallbackInfo ci) {
        LocalPlayer player = Minecraft.getInstance().player;
        ItemStack item = player.getItemInHand(hand);
        if (currentSwing != null && currentSwing.animation().type().equals(SwingAnimationType.STAB) && hand == currentSwing.hand() && item.is(TItems.HALBERD.getA())) {
            if (sameSwing(currentSwing, critSwing) ||
                    (player.fallDistance > 0.0
                    && !player.onGround()
                    && !player.onClimbable()
                    && !player.isInWater()
                    && !player.isMobilityRestricted()
                    && !player.isPassenger()
                    && !player.isSprinting()
                    && !sameSwing(currentSwing, sweepSwing)
                    )) {
                critSwing = currentSwing;
                //^ these are all the same conditions for critting.
                swingArmWithItem(attack, poseStack, invert, arm);
                ci.cancel();
                return;
            }
            sweepSwing = currentSwing;

            float prog1 = Ease.outSine(progress(attack, 0f, .2f))
                    - Ease.inOutSine(progress(attack, .7f, 1f));
            float prog2 = Ease.outSine(progress(attack, 0f, .7f))
                    - Ease.inOutSine(progress(attack, .7f, 1f));

            poseStack.translate(invert * -prog2 ,invert * Math.sin(prog2/Mth.PI/10),invert * Math.sin(prog2/Mth.PI/10) * 10);

            poseStack.rotateDegrees(Axis.YP, invert * prog2 * 140);
            poseStack.rotateDegrees(Axis.ZN, invert * prog1 * 45);

            ci.cancel();
        }
    }
//    @WrapWithCondition(method = "submitArmWithItem", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/FirstPersonHandsAndItemsRenderer;applyItemArmTransform(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/world/entity/HumanoidArm;F)V"))
//    public boolean dontResetHeightCheck(FirstPersonHandsAndItemsRenderer instance, PoseStack poseStack, HumanoidArm arm, float inverseArmHeight) {
//        ItemStack attackingItem = Minecraft.getInstance().player.getItemInHand(Inte);
//        boolean returning = !(attackingItem.getItem() instanceof CustomArmPositionItem capi && !capi.lowerArmOnSwing());
//        return returning;
//    }
}
