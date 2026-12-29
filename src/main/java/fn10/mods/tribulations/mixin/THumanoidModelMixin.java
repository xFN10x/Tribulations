package fn10.mods.tribulations.mixin;

import fn10.mods.tribulations.content.items.CustomArmPositionItem;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import net.minecraft.world.item.Item;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(HumanoidModel.class)
public class THumanoidModelMixin<T extends HumanoidRenderState> {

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
}
