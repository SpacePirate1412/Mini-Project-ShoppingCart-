package Lib;

import java.util.*;

public class PricingService {
    private final Map<String, DiscountStrategy> strategyMap = new HashMap<>();

    public void addStrategy(String sku, DiscountStrategy strategy) {
        strategyMap.put(sku, strategy);
    }

    public double calculateItemPrice(CartItem item) {
        DiscountStrategy strategy = strategyMap.get(item.getProduct().getProductId());
        if (strategy == null) {
            strategy = new DefaultPricingStrategy();
        }
        return strategy.calculatePrice(item);
    }
}
