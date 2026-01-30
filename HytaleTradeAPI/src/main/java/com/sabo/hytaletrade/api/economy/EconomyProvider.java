package com.sabo.hytaletrade.api.economy;

import java.util.UUID;

/**
 * Interface for economy system integration with HytaleTrade.
 * 
 * Third-party economy mods should implement this interface
 * and register via EconomyBridge.registerProvider()
 * 
 * @author HytaleTrade API
 * @version 1.0.0
 */
public interface EconomyProvider {

    /**
     * Get the name of this economy provider
     * 
     * @return Provider name (e.g., "VaultEconomy", "PlayerPoints")
     */
    String getName();

    /**
     * Get the currency name/symbol
     * 
     * @return Currency name (e.g., "Gold", "Coins", "$")
     */
    String getCurrencyName();

    /**
     * Check if a player has at least the specified amount
     * 
     * @param playerUuid Player's UUID
     * @param amount     Amount to check
     * @return true if player has enough balance
     */
    boolean hasBalance(UUID playerUuid, double amount);

    /**
     * Get a player's current balance
     * 
     * @param playerUuid Player's UUID
     * @return Current balance
     */
    double getBalance(UUID playerUuid);

    /**
     * Add money to a player's account
     * 
     * @param playerUuid Player's UUID
     * @param amount     Amount to add
     * @return true if successful
     */
    boolean addBalance(UUID playerUuid, double amount);

    /**
     * Remove money from a player's account
     * 
     * @param playerUuid Player's UUID
     * @param amount     Amount to remove
     * @return true if successful
     */
    boolean removeBalance(UUID playerUuid, double amount);

    /**
     * Format an amount with currency symbol
     * 
     * @param amount Amount to format
     * @return Formatted string (e.g., "100 Gold", "$50.00")
     */
    default String format(double amount) {
        return String.format("%.2f %s", amount, getCurrencyName());
    }
}
