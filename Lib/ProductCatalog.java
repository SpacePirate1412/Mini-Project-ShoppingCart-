package Lib;

import java.util.*;


public class ProductCatalog {
    private final List<Product> products = new ArrayList<>();

    public void addProduct(Product product) {
        for (Product p : products) {
            if (p.equals(product)) return;
        }
        products.add(product);
    }

    public Product findById(String productId) {
        for (Product product : products) {
            if (product.getProductId().equals(productId)) return product;
        }
        return null;
    }
}
