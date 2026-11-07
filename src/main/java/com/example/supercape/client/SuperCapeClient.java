package com.example.supercape.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;

public class SuperCapeClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        // Runs before the player's own tick, so the double tap is known when vanilla checks for gliding.
        ClientTickEvents.START_CLIENT_TICK.register(FlightController::startTick);
    }
}
