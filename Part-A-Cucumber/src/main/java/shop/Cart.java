
package shop;

import java.util.HashMap;
import java.util.Map;

public class Cart {

    private final Map<String, Integer> items = new HashMap<>();

    private final Map<String, Double> prices = Map.of(
        "Pen", 2.0,
        "Notebook", 5.0,
        "Backpack", 40.0,
        "Headphones", 60.0
    );

    private String discountCode = "";

    // Add item
    public void addItem(String item, int quantity) {

        if (quantity < 1) {
            throw new IllegalArgumentException(
                "Quantity must be at least 1"
            );
        }

        if (quantity > 10 - getQuantity(item)) {
            throw new IllegalArgumentException(
                "Maximum quantity is 10"
            );
        }

        items.put(item, getQuantity(item) + quantity);
    }

    // Get quantity
    public int getQuantity(String item) {
        return items.getOrDefault(item, 0);
    }

    // Remove item
    public void removeItem(String item) {
        items.remove(item);
    }

    // Check item existence
    public boolean containsItem(String item) {
        return items.containsKey(item);
    }

    // Calculate subtotal
    public double getSubtotal() {

        double subtotal = 0.0;

        for (String item : items.keySet()) {
            subtotal += prices.get(item) * items.get(item);
        }

        return subtotal;
    }

    // Apply discount code
    public void applyDiscount(String code) {

        if (!code.equals("SAVE10") &&
            !code.equals("SAVE20")) {

            throw new IllegalArgumentException(
                "Invalid code"
            );
        }

        discountCode = code;
    }

    // Calculate discounted subtotal
    public double getDiscountedSubtotal() {

        double subtotal = getSubtotal();

        if (discountCode.equals("SAVE10")) {
            return Math.round(subtotal * 0.90 * 100) / 100.0;
        }

        if (discountCode.equals("SAVE20")
                && subtotal >= 100.0) {

            return Math.round(subtotal * 0.80 * 100) / 100.0;
        }

        return subtotal;
    }

    // Calculate shipping
    public double getShipping() {

        if (items.isEmpty()) {
            return 0.0;
        }

        if (getDiscountedSubtotal() >= 50.0) {
            return 0.0;
        }

        return 5.0;
    }

    // Calculate final total
    public double getTotal() {
        return getDiscountedSubtotal() + getShipping();
    }
}
