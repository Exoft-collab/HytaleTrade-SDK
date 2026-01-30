package com.example.economybridge;

import com.sabo.hytaletrade.api.economy.EconomyProvider;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/**
 * Simple Example Economy (Without JavaPlugin - For Testing Only)
 * 
 * This is a minimal example for documentation purposes.
 * Real bridges should extend JavaPlugin.
 */
public class SimpleEconomyExample implements EconomyProvider {

    private final Map<UUID, Double> balances = new HashMap<>();
    private final double STARTING_BALANCE = 1000.0;

    @Override
    public String getName() {
        return "SimpleEconomy";
    }

    @Override
    public String getCurrencyName() {
        return "Gold";
    }

    @Override
    public boolean hasBalance(UUID playerUuid, double amount) {
        return getBalance(playerUuid) >= amount;
    }

    @Override
    public double getBalance(UUID playerUuid) {
        return balances.getOrDefault(playerUuid, STARTING_BALANCE);
    }

    @Override
    public boolean addBalance(UUID playerUuid, double amount) {
        if (amount <= 0)
            return false;
        double current = getBalance(playerUuid);
        balances.put(playerUuid, current + amount);
        return true;
    }

    @Override
    public boolean removeBalance(UUID playerUuid, double amount) {
        if (amount <= 0)
            return false;
        if (!hasBalance(playerUuid, amount))
            return false;
        double current = getBalance(playerUuid);
        balances.put(playerUuid, current - amount);
        return true;
    }

    @Override
    public String format(double amount) {
        return String.format("%.0f %s", amount, getCurrencyName());
    }
}
