package fn10.mods.tribulations.content.items;

import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ToolMaterial;

public class HalberdItem extends Item implements CustomArmPositionItem{
    public HalberdItem(Properties props) {
        super(props);
    }

    @Override
    public void poseRArm(HumanoidModel<AvatarRenderState> model) {
        model.rightArm.xRot = 74;
        model.leftArm.xRot = 238;
    }

    @Override
    public boolean lowerArmOnSwing() {
        return false;
    }
}
