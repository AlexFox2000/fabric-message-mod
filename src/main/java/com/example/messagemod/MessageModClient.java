package com.example.messagemod;

import net.fabricmc.api.ClientModInitializer;

public class MessageModClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        System.out.println("Message Mod Client initialized!");
    }
}
