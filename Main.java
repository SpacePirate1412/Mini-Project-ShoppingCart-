import Lib.*;

public class Main {
    public static void main(String[] args) {
        Product p1 = new Product("SKU1", "Apple", 100);
        Product p2 = new Product("SKU2", "Banana", 50);
        Product p3 = new Product("SKU3", "Cereal", 200);

        ProductCatalog catalog = new ProductCatalog();
        catalog.addProduct(p1);
        catalog.addProduct(p2);
        catalog.addProduct(p3);

        PricingService pricingService = new PricingService();
        pricingService.addStrategy("SKU1", new BogoDiscountStrategy());
        pricingService.addStrategy("SKU2", new BulkDiscountStrategy(5, 10));

        ShoppingCart cart = new ShoppingCart(pricingService, catalog);
        cart.addItem("SKU1", 3);
        cart.addItem("SKU2", 6);
        cart.addItem("SKU3", 1);

        System.out.println("Total price: " + cart.getTotalPrice());
        cart.removeItem("SKU2");
        System.out.println("After removing Banana: " + cart.getTotalPrice());

        cart.clear();
        System.out.println("After clearing cart: " + cart.getTotalPrice());
    }
}
