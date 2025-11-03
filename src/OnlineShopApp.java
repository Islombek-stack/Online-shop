import java.util.Scanner;

public class OnlineShopApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Shop shop = new Shop();

        shop.addUser(new Admin(1, "admin", "adminpass"));
        shop.addUser(new Customer(2, "user1", "userpass"));
        shop.addUser(new Customer(3, "user2", "userpass"));
        shop.addUser(new Customer(4, "user3", "userpass"));
        shop.addUser(new Customer(5, "user4", "userpass"));
        shop.addUser(new Customer(6, "user5", "userpass"));
        shop.addUser(new Customer(7, "user6", "userpass"));
        shop.addUser(new Customer(8, "user7", "userpass"));
        shop.addUser(new Customer(9, "user8", "userpass"));
        shop.addUser(new Customer(10, "user9", "userpass"));
        shop.addUser(new Customer(11, "user10", "userpass"));
        shop.addUser(new Customer(12, "user11", "userpass"));
        shop.addUser(new Customer(13, "user12", "userpass"));
        shop.addUser(new Customer(14, "user13", "userpass"));
        shop.addUser(new Customer(15, "user14", "userpass"));
        shop.addUser(new Customer(16, "user15", "userpass"));
        shop.addUser(new Customer(17, "user16", "userpass"));
        shop.addUser(new Customer(18, "user17", "userpass"));
        shop.addUser(new Customer(19, "user18", "userpass"));
        shop.addUser(new Customer(20, "user20", "userpass"));


        shop.addProduct(new Product(1, "Notebook", 39.99, "Electrics", 10));
        shop.addProduct(new Product(2, "Book", 19.99, "Books", 50));
        shop.addProduct(new Product(3, "Phone", 399.99, "Electrics", 20));
        shop.addProduct(new Product(4, "Watch", 89.99, "Electrics", 20));
        shop.addProduct(new Product(5, "Lap-top", 599.99, "Electrics", 20));
        shop.addProduct(new Product(6, "AirPods", 79.99, "Electrics", 20));
        shop.addProduct(new Product(7, "Sunglasses", 99.99, "Electrics", 20));
        shop.addProduct(new Product(8, "Computer", 799.99, "Electrics", 20));
        shop.addProduct(new Product(9, "Car", 999.99, "Cars", 20));
        shop.addProduct(new Product(10, "Pen", 29.99, "Pens", 20));
        shop.addProduct(new Product(11, "Dog", 499.99, "Pets", 20));
        shop.addProduct(new Product(12, "Bike", 299.99, "Electrics", 20));
        shop.addProduct(new Product(13, "Motorbike", 799.99, "Electrics", 20));
        shop.addProduct(new Product(14, "Phone", 499.99, "Electrics", 20));
        shop.addProduct(new Product(15, "Phone", 499.99, "Electrics", 20));
        shop.addProduct(new Product(16, "Phone", 499.99, "Electrics", 20));
        shop.addProduct(new Product(17, "Phone", 499.99, "Electrics", 20));
        shop.addProduct(new Product(18, "Phone", 499.99, "Electrics", 20));
        shop.addProduct(new Product(19, "Phone", 499.99, "Electrics", 20));
        shop.addProduct(new Product(20, "Phone", 499.99, "Electrics", 20));

        while (true) {
            System.out.println("Welcome to our shop");
            System.out.println("1. Log in");
            System.out.println("2. Log out");
            System.out.println("Choose an option: ");
            int mainChoice = scanner.nextInt();
            scanner.nextLine();

            if (mainChoice == 2) {
                System.out.println("Exiting... ");
                break;
            } else if (mainChoice == 1) {
                System.out.println("Enter username: ");
                String username = scanner.nextLine();
                System.out.println("Enter password: ");
                String password = scanner.nextLine();

                User loggedUser = null;
                for (User user : shop.getUserList()) {
                    if (user.login(username, password)) {
                        loggedUser = user;
                        break;
                    }
                }
                if (loggedUser != null) {
                    System.out.println("Log in successfully Role:" + loggedUser.getRole());
                    loggedUser.showMenu(shop, scanner);
                } else {
                    System.out.println("Invalid username or password.");
                }
            } else {
                System.out.println("Invalid choice.");
            }
        }
        scanner.close();
    }
}
