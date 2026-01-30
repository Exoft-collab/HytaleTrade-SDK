package com.example.economybridge;

import com.hypixel.hytale.server.core.plugin.JavaPlugin;
import com.sabo.hytaletrade.api.economy.EconomyProvider;
import com.sabo.hytaletrade.api.economy.EconomyBridge;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/**
 * Example Economy Bridge for HytaleTrade
 * 
 * This is a template showing how to integrate your economy mod with
 * HytaleTrade.
 * Replace the simple in-memory storage with calls to your actual economy mod's
 * API.
 */
public class ExampleEconomyBridgePlugin extends JavaPlugin implements EconomyProvider {

    // Simple in-memory storage (REPLACE THIS with your economy mod's API!)
    private final Map<UUID, Double> balances = new HashMap<>();
    private final double STARTING_BALANCE = 1000.0;

    public ExampleEconomyBridgePlugin() {
        super("manifest.json");
    }

    @Override
    protected void setup() {
        super.setup();

        // Register with HytaleTrade
        if (EconomyBridge.registerProvider(this)) {
            System.out.println("[ExampleEconomy] Successfully connected to HytaleTrade!");
        } else {
            System.err.println("[ExampleEconomy] Failed to register - another economy provider is already active");
        }
    }

    // ========== EconomyProvider Implementation ==========

    @Override
    public String getName() {
        return "ExampleEconomy";
    }

    @Override
    public String getCurrencyName() {
        return "Gold";
    }

    @Override
    public boolean hasBalance(UUID playerUuid, double amount) {
        double balance = getBalance(playerUuid);
        return balance >= amount;
    }

    @Override
    public double getBalance(UUID playerUuid) {
        // REPLACE: Call your economy mod's getBalance method
        return balances.getOrDefault(playerUuid, STARTING_BALANCE);
    }

    @Override
    public boolean addBalance(UUID playerUuid, double amount) {
        if (amount <= 0)
            return false;

        // REPLACE: Call your economy mod's addMoney method
        double current = getBalance(playerUuid);
        balances.put(playerUuid, current + amount);

        // Logging removed for simplicity
        return true;
    }

    @Override
    public boolean removeBalance(UUID playerUuid, double amount) {
        if (amount <= 0)
            return false;
        if (!hasBalance(playerUuid, amount))
            return false;

        // REPLACE: Call your economy mod's removeMoney method
        double current = getBalance(playerUuid);
        balances.put(playerUuid, current - amount);

        // Logging removed for simplicity
        return true;
    }

    @Override
    public String format(double amount) {
        return String.format("%.0f %s", amount, getCurrencyName());
    }
}
