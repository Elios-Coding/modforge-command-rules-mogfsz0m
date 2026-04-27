package com.modforge.commandrules;

import net.fabricmc.api.ClientModInitializer;

/**
 * Client-only initializer.
 *
 * This mod file currently only logs a message on client init.
 */
public class CommandRulesMod implements ClientModInitializer {
    private static final org.slf4j.Logger LOGGER = org.slf4j.LoggerFactory.getLogger("command-rules-mogfsz0m");

    @Override
    public void onInitializeClient() {
        try {
            LOGGER.info("DropMultiplier (command-rules) client mod loaded.");
        } catch (Throwable t) {
            try {
                org.slf4j.LoggerFactory.getLogger("command-rules-mogfsz0m").error("Failed to initialize client mod", t);
            } catch (Throwable ignored) {
                // Intentionally swallowed to avoid crashing client init.
            }
        }
    }
}
