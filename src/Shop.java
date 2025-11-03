import java.util.ArrayList;
import java.util.List;

public class Shop implements ShopBase {
    private List<Product> productList = new ArrayList<>();
    private List<User> userList = new ArrayList<>();

    @Override
    public void showAllProduct() {
        if (productList.isEmpty()) {
            System.out.println("Product list is empty.");
        } else {
            for (Product p : productList) {
                System.out.println(p);
            }
        }
    }

    public Product findProductByName(String name) {
        for (Product p : productList) {
            if (p.getName().equalsIgnoreCase(name)) {
                return p;
            }
        }
        return null;
    }

    public void addProduct(Product p) {
        productList.add(p);
    }

    public void removeProduct(int id) {
        Product toRemove = null;
        for (Product p : productList) {
            if (p.getId() == id) {
                toRemove = p;
                break;
            }
        }
        if (toRemove != null) {
            productList.remove(toRemove);
            System.out.println("Product is deleted.");
        } else {
            System.out.println("Product is not found.");
        }
    }

    @Override
    public List<User> getUserList() {
        return userList;
    }

    public void addUser(User user) {
        userList.add(user);
    }
}
