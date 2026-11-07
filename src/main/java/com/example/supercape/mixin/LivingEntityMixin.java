package com.example.supercape.mixin;

import com.example.supercape.client.FlightController;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LivingEntity.class)
public abstract class LivingEntityMixin {
    /** Replace elytra physics with creative-style flying while the cape is gliding. */
    @Inject(method = "travel", at = @At("HEAD"), cancellable = true)
    private void supercape$travel(Vec3 input, CallbackInfo ci) {
        if ((Object) this instanceof LocalPlayer player
                && player.isFallFlying()
                && FlightController.isWearingCape(player)) {
            FlightController.fly(player);
            ci.cancel();
        }
    }
}
