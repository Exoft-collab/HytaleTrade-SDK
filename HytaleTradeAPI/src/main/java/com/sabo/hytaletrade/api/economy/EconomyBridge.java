package com.sabo.hytaletrade.api.economy;

/**
 * Central registry for economy providers.
 * 
 * Third-party economy mods register themselves here.
 * HytaleTrade checks for registered providers to enable currency features.
 * 
 * @author HytaleTrade API
 * @version 1.0.0
 */
public class EconomyBridge {

    private static EconomyProvider currentProvider = null;

    /**
     * Register an economy provider.
     * Only one provider can be active at a time (first-come-first-serve)
     * 
     * @param provider The economy provider to register
     * @return true if registered successfully, false if another provider is already
     *         registered
     */
    public static boolean registerProvider(EconomyProvider provider) {
        if (currentProvider != null) {
            System.err.println("[HytaleTradeAPI] Economy provider already registered: "
                    + currentProvider.getName()
                    + ". Cannot register: " + provider.getName());
            return false;
        }

        currentProvider = provider;
        System.out.println("[HytaleTradeAPI] Economy provider registered: " + provider.getName());
        return true;
    }

    /**
     * Unregister the current provider
     */
    public static void unregisterProvider() {
        if (currentProvider != null) {
            System.out.println("[HytaleTradeAPI] Unregistered economy provider: " + currentProvider.getName());
            currentProvider = null;
        }
    }

    /**
     * Check if an economy provider is registered
     * 
     * @return true if a provider is available
     */
    public static boolean hasProvider() {
        return currentProvider != null;
    }

    /**
     * Get the current economy provider
     * 
     * @return Current provider, or null if none registered
     */
    public static EconomyProvider getProvider() {
        return currentProvider;
    }

    /**
     * Get the name of the current provider
     * 
     * @return Provider name, or "None" if not available
     */
    public static String getProviderName() {
        return currentProvider != null ? currentProvider.getName() : "None";
    }
}
