
package oops;
//1️ Single Inheritance 
class Product {
 void displayProduct() {
     System.out.println("This is a general product.");
 }
}

class ElectronicProduct extends Product {
 void displayElectronic() {
     System.out.println("This is an electronic product.");
 }
}

//2️ Multilevel Inheritance
class Mobile extends ElectronicProduct {
 void displayMobile() {
     System.out.println("This is a mobile phone.");
 }
}

//3️ Hierarchical Inheritance 
class Clothing extends Product {
 void displayClothing() {
     System.out.println("This is a clothing item.");
 }
}

//4️ Multiple Inheritance 
interface Discountable {
 void applyDiscount();
}

interface Returnable {
 void returnProduct();
}

class OnlineOrder implements Discountable, Returnable {
 public void applyDiscount() {
     System.out.println("Discount applied on online order.");
 }
 public void returnProduct() {
     System.out.println("Product return initiated.");
 }
}
public class Inheritance {
 public static void main(String[] args) {
     System.out.println("\n Single Inheritance ");
     ElectronicProduct ep = new ElectronicProduct();
     ep.displayProduct();
     ep.displayElectronic();

     System.out.println("\n Multilevel Inheritance ");
     Mobile m = new Mobile();
     m.displayProduct();
     m.displayElectronic();
     m.displayMobile();

     System.out.println("\n Hierarchical Inheritance ");
     Clothing c = new Clothing();
     c.displayProduct();
     c.displayClothing();

     System.out.println("\n Multiple Inheritance (using Interfaces) ");
     OnlineOrder order = new OnlineOrder();
     order.applyDiscount();
     order.returnProduct();
 }
}
