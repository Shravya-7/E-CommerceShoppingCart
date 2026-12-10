package inventory;

import java.util.HashMap;
import java.util.Map;

public class Inventory {

    private Map<String, Integer> stock = new HashMap<>();

    public void restock(String productId, int quantity) {

        stock.put(
                productId,
                stock.getOrDefault(productId, 0) + quantity
        );
    }

    public boolean checkStock(String productId, int quantity) {

        return stock.getOrDefault(productId, 0) >= quantity;
    }

    public void reserve(String productId, int quantity) {

        if (!checkStock(productId, quantity)) {
            throw new RuntimeException("Out of stock");
        }

        stock.put(
                productId,
                stock.get(productId) - quantity
        );
    }

    public void release(String productId, int quantity) {

        stock.put(
                productId,
                stock.getOrDefault(productId, 0) + quantity
        );
    }

    public int getAvailableStock(String productId) {

        return stock.getOrDefault(productId, 0);
    }
}