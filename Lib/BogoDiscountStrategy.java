package Lib;

public class BogoDiscountStrategy implements DiscountStrategy {
    @Override
    public double calculatePrice(CartItem item) {
        int quantity = item.getQuantity();
        double price = item.getProduct().getPrice();
        return price * ((quantity / 2) + (quantity % 2));
    }
}
