package cart;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import product.Product;

public class Cart {

    private List<CartItem> items = new ArrayList<>();

    public void addProduct(Product product, int quantity) {

        for (CartItem item : items) {
            if (item.getProduct().getId()
                    .equals(product.getId())) {

                item.setQuantity(item.getQuantity() + quantity);
                return;
            }
        }

        items.add(new CartItem(product, quantity));
    }

    public void removeProduct(String productId) {

        items.removeIf(item ->
                item.getProduct().getId().equals(productId));
    }

    public void updateQuantity(String productId, int quantity) {

        for (CartItem item : items) {

            if (item.getProduct().getId().equals(productId)) {

                if (quantity <= 0) {
                    removeProduct(productId);
                } else {
                    item.setQuantity(quantity);
                }

                return;
            }
        }
    }

    public List<CartItem> getItems() {
        return Collections.unmodifiableList(items);
    }

    public BigDecimal getSubtotal() {

        BigDecimal subtotal = BigDecimal.ZERO;

        for (CartItem item : items) {
            subtotal = subtotal.add(item.getLineTotal());
        }

        return subtotal;
    }
}