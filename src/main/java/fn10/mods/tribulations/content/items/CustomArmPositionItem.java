package fn10.mods.tribulations.content.items;

import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;

public interface CustomArmPositionItem {

    void poseRArm(HumanoidModel<AvatarRenderState> model);
    default void poseLArm(HumanoidModel<AvatarRenderState> model) {}

    default boolean lowerArmOnSwing() {return true;};
}
