package e_commerce_platform;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class Cart {
    private final Map<Integer, Item> items = new LinkedHashMap<>();

    public record Item(Product product, int quantity) {
        public double subtotal() {
            return product.getPrice() * quantity;
        }
    }

    public boolean addProduct(Product product) {
        if (product == null) {
            return false;
        }
        Item item = items.get(product.getId());
        int quantity = item == null ? 0 : item.quantity();
        return quantity < product.getQuantity() && setQuantity(product, quantity + 1);
    }

    public boolean setQuantity(Product product, int quantity) {
        if (quantity < 1 || quantity > product.getQuantity()) {
            return false;
        }
        items.put(product.getId(), new Item(product, quantity));
        return true;
    }

    public void removeProduct(Product product) {
        items.remove(product.getId());
    }

    public List<Item> getItems() {
        return List.copyOf(items.values());
    }

    public double getTotalPrice() {
        return items.values().stream().mapToDouble(Item::subtotal).sum();
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }

    public void clearCart() {
        items.clear();
    }
}
