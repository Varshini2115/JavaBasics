package oops;
import java.util.Scanner;
public class Encapsulation {
    private String customerId;
    private String name;
    private String email;
    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Encapsulation customer = new Encapsulation();

        System.out.println("=== Enter Customer Details ===");
        System.out.print("Enter Customer ID: ");
        customer.setCustomerId(sc.nextLine());

        System.out.print("Enter Name: ");
        customer.setName(sc.nextLine());

        System.out.print("Enter Email: ");
        customer.setEmail(sc.nextLine());

        System.out.println("\n🧾 Customer Details:");
        System.out.println("Customer ID: " + customer.getCustomerId());
        System.out.println("Name: " + customer.getName());
        System.out.println("Email: " + customer.getEmail());

        sc.close();
    }
}
