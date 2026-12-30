package fn10.mods.tribulations.mixin;

import fn10.mods.tribulations.content.items.UnOffhandableItem;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.network.ServerGamePacketListenerImpl;
import net.minecraft.world.InteractionHand;
import org.spongepowered.asm.mixin.Debug;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Debug(export = true)
@Mixin(ServerGamePacketListenerImpl.class)
public class TServerPacketListenerMixin {
    @Shadow
    public ServerPlayer player;

    @Inject(method = "handlePlayerAction", at = @At(value = "INVOKE", shift = At.Shift.AFTER, target = "Lnet/minecraft/server/level/ServerPlayer;isSpectator()Z", ordinal = 1), cancellable = true)
    public void dontSwapOffhandCheck(ServerboundPlayerActionPacket packet, CallbackInfo ci) {
        if (player.getItemInHand(InteractionHand.MAIN_HAND).getItem() instanceof UnOffhandableItem)
            ci.cancel();
    }
}
