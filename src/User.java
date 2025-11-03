import java.util.Scanner;

public abstract class User {
    private int id;
    private String  username;
    private String password;
    private String role;
    public User(int id, String username, String password, String role) {
        this.id = id;
        this.username = username;
        this.password = password;
        this.role = role;
    }
    public User() {
    }
    public int getId() {
        return id;
    }
    public String getUsername() {
        return username;
    }
    public String getPassword() {
        return password;
    }
    public String getRole() {
        return role;
    }
    public abstract void showMenu(Shop shop, Scanner scanner);
    public boolean login(String inputUsername, String inputPassword) {
        return username.equals(inputUsername) && password.equals(inputPassword);
    }
    public void logout(){
        System.out.println("You are logged out");
    }
}
