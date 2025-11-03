import java.util.ArrayList;
import java.util.List;

public class Cart {
    private List<Product> items = new ArrayList<>();
    public void addProduct(Product product) {
        items.add(product);
    }
    public boolean removeProduct(Product product) {
        return items.remove(product);
    }
    public void showCart() {
        if (items.isEmpty()) {
            System.out.println("Корзина пуста.");
        } else {
            for (Product p : items) {
                System.out.println(p);
            }
        }
    }
    public double getTotalPrice() {
        double total = 0;
        for (Product p : items) {
            total += p.getPrice();
        }
        return total;

    }
    public List<Product> getItems() {
        return items;
    }
}
