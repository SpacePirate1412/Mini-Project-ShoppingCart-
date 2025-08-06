package Lib;

public class BulkDiscountStrategy implements DiscountStrategy {
    private final int minimumQuantity;
    private final double discountPercentage;

    public BulkDiscountStrategy(int minimumQuantity, double discountPercentage) {
        this.minimumQuantity = minimumQuantity;
        this.discountPercentage = discountPercentage;
    }

    @Override
    public double calculatePrice(CartItem item) {
        double price = item.getProduct().getPrice() * item.getQuantity();
        if (item.getQuantity() >= minimumQuantity) {
            price *= (1 - discountPercentage / 100.0);
        }
        return price;
    }
}
