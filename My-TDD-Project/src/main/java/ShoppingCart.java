import java.util.HashMap;
import java.util.Map;

public class ShoppingCart {
    private final Map<String, Double> items = new HashMap<>();

    public void addItem(String name, double price) {
        items.put(name, price);
    }

    public void removeItem(String name) {
        items.remove(name);
    }

    public double calculateTotal() {
        return items.values().stream().mapToDouble(Double::doubleValue).sum();
    }

    public int getItemCount() {
        return items.size();
    }
}
