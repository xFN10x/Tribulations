package fn10.mods.tribulations.content.items;

import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;

public class HalberdItem extends Item implements CustomArmPositionItem, UnOffhandableItem, CantMineWithItem {
    public HalberdItem(Properties props) {
        super(props);
    }

    @Override
    public void poseRArm(HumanoidModel<AvatarRenderState> model) {
        model.rightArm.xRot = (float)Math.toRadians(-80);
        model.leftArm.xRot = (float)Math.toRadians(-30);
    }

    @Override
    public float getAttackDamageBonus(Entity victim, float damage, DamageSource damageSource) {
        if (damageSource.getDirectEntity() instanceof LivingEntity attacker) {
            return (float) (attacker.fallDistance/3f);
        }
        return 0;
    }

    @Override
    public boolean lowerArmOnSwing() {
        return false;
    }
}
