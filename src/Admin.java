import java.util.Scanner;

public class Admin extends User {
    public Admin(int id, String username, String password) {
        super(id, username, password, "admin");
    }
    @Override
    public void showMenu(Shop shop, Scanner scanner) {
        while (true) {
            System.out.println("""
                    ===Admin Menu===
                    1. Show Products
                    2. Add Product
                    3. Edit Product
                    4. Delete Product
                    5. Exit
                    """);
            System.out.println("Enter your choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine();
            switch (choice) {
                case 1:
                    shop.showAllProduct();
                    break;
                case 2:
                    System.out.println("Enter product ID : ");
                    int id = scanner.nextInt();
                    scanner.nextLine();
                    System.out.println("Enter product name : ");
                    String name = scanner.nextLine();
                    System.out.println("Enter product's price : ");
                    double price = scanner.nextDouble();
                    scanner.nextLine();
                    System.out.println("Select product category : ");
                    String category = scanner.nextLine();
                    System.out.println("Enter sum of product's in stock: ");
                    int stock = scanner.nextInt();
                    scanner.nextLine();
                    Product newProduct = new Product(id, name, price, category, stock);
                    shop.addProduct(newProduct);
                    System.out.println("Product added successfully");
                    break;
                case 3:
                    System.out.println("Enter product name to edit : ");
                    String editName = scanner.nextLine();
                    Product editProduct = shop.findProductByName(editName);
                    if (editProduct != null) {
                        System.out.println("Enter new price :");
                        double newPrice = scanner.nextDouble();
                        scanner.nextLine();
                        System.out.println("Enter new sum of product's in stock : ");
                        int newStock = scanner.nextInt();
                        scanner.nextLine();
                        editProduct.setPrice(newPrice);
                        editProduct.setStock(newStock);
                        System.out.println("Product edited successfully");
                    } else {
                        System.out.println("Product not found");
                    }
                    break;
                case 4:
                    System.out.println("Enter product ID to delete :    ");
                    int removeId = scanner.nextInt();
                    scanner.nextLine();
                    shop.removeProduct(removeId);
                    break;
                case 5:
                    logout();
                    return;
                default:
                    System.out.println("Invalid choice");
                    break;
            }
        }

    }
}
