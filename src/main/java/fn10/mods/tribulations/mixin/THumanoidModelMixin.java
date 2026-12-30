package fn10.mods.tribulations.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import fn10.mods.tribulations.content.items.CustomArmPositionItem;
import fn10.mods.tribulations.reg.TItems;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.item.Item;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Debug;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Debug(export = true)
@Mixin(HumanoidModel.class)
public abstract class THumanoidModelMixin<T extends HumanoidRenderState> {

    @Unique
    private static float progress(final float time, final float start, final float end) {
        return Math.clamp(Mth.inverseLerp(time, start, end), 0.0F, 1.0F);
    }

    @Shadow
    public abstract ModelPart getArm(HumanoidArm arm);

    @Inject(at = @At("HEAD"), cancellable = true, method = "poseRightArm")
    public void poseRMixin(T state, CallbackInfo ci) {
        Item held = state.rightHandItemStack.getItem();
        if (held instanceof CustomArmPositionItem) {
            ((CustomArmPositionItem) held).poseRArm((HumanoidModel<AvatarRenderState>) (Object) this);
            ci.cancel();
        }
    }

    @Inject(at = @At("HEAD"), cancellable = true, method = "poseLeftArm")
    public void posLRMixin(T state, CallbackInfo ci) {
        Item held = state.leftHandItemStack.getItem();
        if (held instanceof CustomArmPositionItem) {
            ((CustomArmPositionItem) held).poseLArm((HumanoidModel<AvatarRenderState>) (Object) this);
            ci.cancel();
        }
    }

    @Inject(at = @At(value = "FIELD", shift = At.Shift.AFTER, opcode = Opcodes.PUTFIELD, target = "Lnet/minecraft/client/model/geom/ModelPart;xRot:F"), cancellable = true, method = "setupAttackAnimation")
    public void halberdAttackThirdPerson(T state, CallbackInfo ci, @Local(name = "swingArm") HumanoidArm swingArm, @Local(name = "swingAnimation") float swingAnimation) {
        if (state.rightHandItemStack.is(TItems.HALBERD.getA())) {
            ModelPart attackArm = getArm(swingArm);
            ModelPart otherArm = getArm(swingArm.getOpposite());
            float lessprog1 = progress(swingAnimation, 0f, 0.25f);
            float lessprog2 = progress(swingAnimation, 0.7f, 1f);
            float prog1 = progress(swingAnimation, 0f, 0.7f);
            float prog2 = progress(swingAnimation, 0.7f, 1f);
            attackArm.yRot = (float)Math.toRadians(0 + ((prog1 - prog2) * -100));
            otherArm.yRot = (float)Math.toRadians(0 + ((prog1 - prog2) * -20));
            otherArm.xRot = (float) Mth.lerp(lessprog1-lessprog2, Math.toRadians(-30), attackArm.xRot);

            ci.cancel();
        }
    }
}
