package fn10.mods.tribulations.mixin;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.llamalad7.mixinextras.sugar.Local;
import fn10.mods.tribulations.content.items.CantMineWithItem;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Debug;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Debug(export = true)
@Mixin(Minecraft.class)
public abstract class TMinecraftMixin {
    @WrapWithCondition(method = "startAttack", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/multiplayer/MultiPlayerGameMode;startDestroyBlock(Lnet/minecraft/core/BlockPos;Lnet/minecraft/core/Direction;)Z"))
    public boolean dontMineIfItemDoesntSupportIt(MultiPlayerGameMode instance, BlockPos pos, Direction direction, @Local(name = "heldItem") ItemStack heldItem) {
        return !(heldItem.getItem() instanceof CantMineWithItem);
    }

    @Inject(method = "continueAttack", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/ItemStack;getAttackAnimation()Lnet/minecraft/world/item/component/SwingAnimation;"), cancellable = true)
    public void dontContinueMineIfItemDoesntSupportIt(boolean down, CallbackInfo ci, @Local(name = "heldItem") ItemStack heldItem) {
        if (heldItem.getItem() instanceof CantMineWithItem)
            ci.cancel();
    }
}
