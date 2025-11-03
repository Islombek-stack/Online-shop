import java.util.List;

public class Order {
    private int orderId;
    private User user;
    private List<Product> productList;
    private double totalAmount;

    public Order(int orderId, User user, List<Product> productList, double totalAmount) {
        this.orderId = orderId;
        this.user = user;
        this.productList = productList;
        this.totalAmount = totalAmount;
    }

    public void placeOrder() {
        System.out.println("Order is placed with ID: " + orderId);
    }

    public void showOrderDetails() {
        System.out.println("Order ID: " + orderId);
        System.out.println("User: " + user.getUsername());
        System.out.println("Products:");
        for (Product p : productList) {
            System.out.println(p);
        }
        System.out.println("Summary: " + totalAmount);
        System.out.println("--------------------");
    }
}
