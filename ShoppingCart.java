import java.util.*;
import Lib.*;

public class ShoppingCart {
    private final List<CartItem> items = new ArrayList<>();
    private final PricingService pricingService;
    private final ProductCatalog productCatalog;

    public ShoppingCart(PricingService pricingService, ProductCatalog productCatalog) {
        this.pricingService = pricingService;
        this.productCatalog = productCatalog;
        checkRep();
    }

    public void addItem(String productId, int quantity) {
        if (quantity <= 0) throw new IllegalArgumentException("Invalid quantity");
        Product product = productCatalog.findById(productId);
        if (product == null) throw new IllegalArgumentException("Product not found");

        for (CartItem item : items) {
            if (item.getProduct().equals(product)) {
                item.increaseQuantity(quantity);
                checkRep();
                return;
            }
        }

        items.add(new CartItem(product, quantity));
        checkRep();
    }

    public void removeItem(String productId) {
        items.removeIf(item -> item.getProduct().getProductId().equals(productId));
        checkRep();
    }

    public double getTotalPrice() {
        double total = 0;
        for (CartItem item : items) {
            total += pricingService.calculateItemPrice(item);
        }
        return total;
    }

    public void clear() {
        items.clear();
        checkRep();
    }

    private void checkRep() {
        Set<String> seen = new HashSet<>();
        for (CartItem item : items) {
            String pid = item.getProduct().getProductId();
            if (seen.contains(pid)) {
                throw new IllegalStateException("Duplicate product in cart");
            }
            seen.add(pid);
        }
    }
}
