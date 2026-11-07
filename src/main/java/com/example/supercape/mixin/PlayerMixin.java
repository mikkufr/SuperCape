package com.example.supercape.mixin;

import com.example.supercape.client.FlightController;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Player.class)
public abstract class PlayerMixin {
    /**
     * Vanilla starts gliding on a single jump press in the air.
     * With the red cape on, require a double tap of space instead.
     */
    @Inject(method = "tryToStartFallFlying", at = @At("HEAD"), cancellable = true)
    private void supercape$requireDoubleTap(CallbackInfoReturnable<Boolean> cir) {
        if ((Object) this instanceof LocalPlayer player
                && FlightController.isWearingCape(player)
                && !FlightController.doubleTapArmed()) {
            cir.setReturnValue(false);
        }
    }
}
