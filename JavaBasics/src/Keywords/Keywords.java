package Keywords;
class Product {
    String name = "Generic Product";
    static int productCount = 0; // static variable
    Product() {
        productCount++;
    }
    void showDetails() {
        System.out.println("Product: " + name);
    }
    final void showCompany() { // final method
        System.out.println("Sold by: E-Shop Pvt. Ltd.");
    }
}
class Electronics extends Product {
    String name = "Electronic Product";
    Electronics(String name) {
        this.name = name;
    }
    void showDetails() {
        System.out.println("Child Name (using this): " + this.name);
        System.out.println("Parent Name (using super): " + super.name);
        super.showDetails(); 
    }
}
public class Keywords {
    static void displayCount() { // static method
        System.out.println("Total products created: " + Product.productCount);
    }
    public static void main(String[] args) {
        Electronics e1 = new Electronics("Laptop");
        e1.showDetails();
        e1.showCompany();
        Electronics e2 = new Electronics("Smartphone");
        e2.showDetails();
        Keywords.displayCount();
    }
}
