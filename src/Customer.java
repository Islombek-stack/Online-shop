import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Customer extends User {
    private Cart cart = new Cart();
    private List<Order> orders = new ArrayList<Order>();

    public Customer(int id, String username, String password) {
        super(id, username, password, "user");
    }

    @Override
    public void showMenu(Shop shop, Scanner scanner) {
        while (true) {
            System.out.println("""
                    ===Customer Menu===
                    1. Show Products
                    2. Add to Cart
                    3. Remove from Cart
                    4. Show Cart
                    5. Order Details
                    6. Show Orders
                    7. Exit
                    """);
            System.out.println("Enter your choice : ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    shop.showAllProduct();
                    break;
                case 2:
                    System.out.println("Enter name of Product : ");
                    String addName = scanner.nextLine();
                    Product addProduct = shop.findProductByName(addName);
                    if (addProduct != null && addProduct.getStock() > 0) {
                        cart.addProduct(addProduct);
                        addProduct.setStock(addProduct.getStock() - 1);
                        System.out.println("Product Added Successfully");
                    } else {
                        System.out.println("Product not found or doesn't exist");
                    }
                    break;
                case 3:
                    System.out.println("Enter name of Product : ");
                    String removeName = scanner.nextLine();
                    Product removeProduct = shop.findProductByName(removeName);
                    if (removeProduct != null) {
                        if (cart.removeProduct(removeProduct)) {
                            removeProduct.setStock(removeProduct.getStock() + 1);
                            System.out.println("Product Removed Successfully from Cart");
                        }
                    } else {
                        System.out.println("Product Not found or not in Cart");
                    }
                    break;
                case 4:
                    cart.showCart();
                    System.out.println("Umumiy narx (Общая стоимость):" + cart.getTotalPrice());
                    break;
                case 5:
                    if (!cart.getItems().isEmpty()) {
                        Order order = new Order(orders.size() + 1, this, new ArrayList<>(cart.getItems()),cart.getTotalPrice());
                        order.placeOrder();
                        orders.add(order);
                        cart.getItems().clear();
                        System.out.println("Order Placed Successfully");
                    } else {
                        System.out.println("The cart is empty");
                    }
                    break;
                case 6:
                    for (Order order : orders) {
                        order.showOrderDetails();
                    }
                    break;
                case 7:
                    logout();
                    return;
                default:
                    System.out.println("Invalid choice");
                    break;
            }
        }
    }
}
