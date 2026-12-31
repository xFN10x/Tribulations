package fn10.mods.tribulations.mixin;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import fn10.mods.tribulations.reg.TItems;
import net.minecraft.client.model.ArmedModel;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.layers.ItemInHandLayer;
import net.minecraft.client.renderer.entity.state.ArmedEntityRenderState;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.util.Ease;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SwingAnimationType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ItemInHandLayer.class)
public class TItemInHandLayerMixin<S extends ArmedEntityRenderState, M extends EntityModel<S> & ArmedModel<S>> {
    @Unique
    private static float progress(final float time, final float start, final float end) {
        return Math.clamp(Mth.inverseLerp(time, start, end), 0.0F, 1.0F);
    }

    @Inject(method = "submitArmWithItem", at = @At(value = "INVOKE", target = "Lcom/mojang/blaze3d/vertex/PoseStack;translate(FFF)V"))
    public void checkHalberdSwingItem(S state, ItemStackRenderState item, ItemStack itemStack, HumanoidArm arm, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, int lightCoords, CallbackInfo ci) {
        if (state.currentSwing != null && state.currentSwing.hand().asArm(state.mainArm) == arm && state.getMainHandItemStack().is(TItems.HALBERD.getA())){
            float swingAnimation = state.swingAnimation;
            float lessprog1 = Ease.outSine(progress(swingAnimation, 0f, 0.25f));
            float prog1 = Ease.inSine(progress(swingAnimation, 0f, 0.7f));
            float prog2 = Ease.inOutSine(progress(swingAnimation, 0.7f, 1f));
            poseStack.rotateDegrees(Axis.ZP, (prog1-prog2) * 50);
            poseStack.rotateDegrees(Axis.YP, (lessprog1-prog2) * 50);
            //poseStack.rotateDegrees(Axis.ZN, (lessprog1-lessprog2) * 20);
            poseStack.translate((lessprog1 - prog2) * 1.2,(lessprog1 - prog2) * 0.3,(lessprog1 - prog2) * .1);
        }
    }

    @WrapWithCondition(method = "submitArmWithItem", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/model/effects/SpearAnimations;thirdPersonAttackItem(Lnet/minecraft/client/renderer/entity/state/ArmedEntityRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;)V"))
    public boolean dontDoSpearAnimationsIfHalberd(S state, PoseStack poseStack) {
        ItemStack held = state.getMainHandItemStack();
        return !held.is(TItems.HALBERD.getA());
    }
}
