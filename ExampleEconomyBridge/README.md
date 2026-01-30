# Example Economy Bridge for HytaleTrade

This is a **template** showing developers how to integrate their economy mod with HytaleTrade.

## 🚀 Quick Start

1. **Copy this example** to create your own bridge
2. **Replace** the in-memory storage with calls to your actual economy mod's API
3. **Compile** and package as a JAR
4. **Install** alongside HytaleTrade on your server

## 📝 How It Works

This bridge implements the `EconomyProvider` interface from `HytaleTradeAPI`:

```java
public class YourEconomyBridge extends JavaPlugin implements EconomyProvider {
    
    @Override
    protected void setup() {
        // Register with HytaleTrade
        EconomyBridge.registerProvider(this);
    }
    
    @Override
    public boolean hasBalance(UUID playerUuid, double amount) {
        // Call YOUR economy mod's method
        return YourEconomyAPI.getBalance(playerUuid) >= amount;
    }
    
    @Override
    public boolean addBalance(UUID playerUuid, double amount) {
        // Call YOUR economy mod's method
        YourEconomyAPI.addMoney(playerUuid, amount);
        return true;
    }
    
    // ... implement other methods
}
```

## 🔧 Methods to Implement

| Method | Description |
|--------|-------------|
| `getName()` | Your economy mod's name |
| `getCurrencyName()` | Currency symbol (e.g., "Gold", "$") |
| `hasBalance(uuid, amount)` | Check if player has enough money |
| `getBalance(uuid)` | Get player's current balance |
| `addBalance(uuid, amount)` | Add money to player |
| `removeBalance(uuid, amount)` | Remove money from player |
| `format(amount)` | Format amount with currency |

## 📦 Dependencies

Add `HytaleTradeAPI.jar` to your build path:

```xml
<dependency>
    <groupId>com.sabo.hytaletrade</groupId>
    <artifactId>HytaleTradeAPI</artifactId>
    <version>1.0.0</version>
    <scope>provided</scope>
</dependency>
```

## ⚙️ Server Installation

1. Install `HytaleTrade.jar`
2. Install `HytaleTradeAPI.jar`
3. Install your economy mod
4. Install your bridge mod

**Load order doesn't matter** - the bridge will auto-register when available!

## 💡 Tips

- Only **one** economy provider can be active at a time
- HytaleTrade will automatically hide money fields if no provider is registered
- Test with `/testtradeui` command to verify integration

## 🐛 Debugging

Check server logs for:
```
[HytaleTradeAPI] Economy provider registered: YourEconomyName
```

If you see this, your integration is working! ✅
