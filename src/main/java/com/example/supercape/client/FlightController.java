package com.example.supercape.client;

import com.example.supercape.ModItems;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;

public final class FlightController {
    /** Ticks allowed between two space presses (creative uses 7). */
    private static final int DOUBLE_TAP_TICKS = 10;
    /** Blocks per tick: 0.9 = 18 b/s, sprint 2.0 = 40 b/s. */
    private static final double CRUISE_SPEED = 0.9;
    private static final double SPRINT_SPEED = 2.0;
    /** 0..1, how quickly you speed up / slow to a hover. */
    private static final double SMOOTHING = 0.15;

    private static int tick;
    private static int lastPress = -1000;
    private static boolean wasDown;
    private static boolean armed;

    private FlightController() {}

    public static boolean isWearingCape(Player player) {
        return player.getItemBySlot(EquipmentSlot.CHEST).is(ModItems.RED_CAPE);
    }

    /** True only on the tick where space was pressed twice quickly. */
    public static boolean doubleTapArmed() {
        return armed;
    }

    public static void startTick(Minecraft mc) {
        tick++;
        armed = false;
        boolean down = mc.player != null && mc.screen == null && mc.options.keyJump.isDown();
        if (down && !wasDown) {
            if (tick - lastPress <= DOUBLE_TAP_TICKS) {
                armed = true;
                lastPress = -1000;
            } else {
                lastPress = tick;
            }
        }
        wasDown = down;
    }

    /** Creative-style flight: W/S forward/back, A/D strafe, SPACE up, SHIFT down, CTRL boost, no input = hover. */
    public static void fly(LocalPlayer player) {
        Minecraft mc = Minecraft.getInstance();
        var o = mc.options;

        double forward = (o.keyUp.isDown() ? 1 : 0) - (o.keyDown.isDown() ? 1 : 0);
        double left = (o.keyLeft.isDown() ? 1 : 0) - (o.keyRight.isDown() ? 1 : 0);
        double vertical = (o.keyJump.isDown() ? 1 : 0) - (o.keyShift.isDown() ? 1 : 0);

        Vec3 look = player.getLookAngle();
        Vec3 flatLook = new Vec3(look.x, 0, look.z);
        flatLook = flatLook.lengthSqr() > 1.0E-6 ? flatLook.normalize() : Vec3.ZERO;
        Vec3 leftVec = new Vec3(flatLook.z, 0, -flatLook.x);

        Vec3 wanted = look.scale(forward).add(leftVec.scale(left)).add(0, vertical, 0);
        double len = wanted.length();
        if (len > 1.0) {
            wanted = wanted.scale(1.0 / len);
        }
        wanted = wanted.scale(o.keySprint.isDown() ? SPRINT_SPEED : CRUISE_SPEED);

        Vec3 velocity = player.getDeltaMovement().lerp(wanted, SMOOTHING);
        player.setDeltaMovement(velocity);
        player.move(MoverType.SELF, velocity);
        player.resetFallDistance();
    }
}
