# HytaleTrade API

Public API for integrating economy systems with HytaleTrade.

## 📦 For Developers

If you want to create a bridge between HytaleTrade and your economy mod, implement the `EconomyProvider` interface and register it.

### Example Implementation

```java
package com.example.myeconomy;

import com.sabo.hytaletrade.api.economy.EconomyProvider;
import com.sabo.hytaletrade.api.economy.EconomyBridge;
import com.hypixel.hytale.server.core.plugin.JavaPlugin;

public class MyEconomyBridge extends JavaPlugin implements EconomyProvider {
    
    @Override
    protected void setup() {
        super.setup();
        
        // Register with HytaleTrade
        if (EconomyBridge.registerProvider(this)) {
            getLogger().info("MyEconomy connected to HytaleTrade!");
        }
    }
    
    @Override
    public String getName() {
        return "MyEconomy";
    }
    
    @Override
    public String getCurrencyName() {
        return "Gold";
    }
    
    @Override
    public boolean hasBalance(UUID playerUuid, double amount) {
        return MyEconomyAPI.getBalance(playerUuid) >= amount;
    }
    
    @Override
    public double getBalance(UUID playerUuid) {
        return MyEconomyAPI.getBalance(playerUuid);
    }
    
    @Override
    public boolean addBalance(UUID playerUuid, double amount) {
        MyEconomyAPI.addMoney(playerUuid, amount);
        return true;
    }
    
    @Override
    public boolean removeBalance(UUID playerUuid, double amount) {
        MyEconomyAPI.removeMoney(playerUuid, amount);
        return true;
    }
}
```

### Dependency Setup

Add this to your `pom.xml`:

```xml
<dependency>
    <groupId>com.sabo.hytaletrade</groupId>
    <artifactId>HytaleTradeAPI</artifactId>
    <version>1.0.0</version>
    <scope>provided</scope>
</dependency>
```

## 📋 API Reference

### `EconomyProvider` Interface

| Method | Description |
|--------|-------------|
| `String getName()` | Get provider name |
| `String getCurrencyName()` | Get currency symbol/name |
| `boolean hasBalance(UUID, double)` | Check if player has enough money |
| `double getBalance(UUID)` | Get player's balance |
| `boolean addBalance(UUID, double)` | Add money to player |
| `boolean removeBalance(UUID, double)` | Remove money from player |
| `String format(double)` | Format amount with currency |

### `EconomyBridge` Class

| Method | Description |
|--------|-------------|
| `registerProvider(EconomyProvider)` | Register your economy provider |
| `unregisterProvider()` | Unregister current provider |
| `hasProvider()` | Check if a provider is registered |
| `getProvider()` | Get current provider instance |
| `getProviderName()` | Get current provider name |

## 🔧 Building

```bash
mvn clean package
```

Output: `target/HytaleTradeAPI-1.0.0.jar`

## 📄 License

MIT License - Feel free to use in your mods!
