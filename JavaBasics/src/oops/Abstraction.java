package oops;
import java.util.Scanner;
abstract class Payment {
    abstract void makePayment(double amount); 
    void showPaymentSuccess() {
        System.out.println(" Payment processed successfully!");
    }
}
class CreditCardPayment extends Payment {
    @Override
    void makePayment(double amount) {
        System.out.println("Processing Credit Card payment of ₹" + amount + "...");
    }
}
class UpiPayment extends Payment {
    @Override
    void makePayment(double amount) {
        System.out.println("Processing UPI payment of ₹" + amount + "...");
    }
}
public class Abstraction {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println(" E-Commerce Payment System ");
        System.out.print("Enter amount to pay: ₹");
        double amount = sc.nextDouble();
        System.out.print("Choose payment method (1. Credit Card  2. UPI): ");
        int choice = sc.nextInt();
        Payment payment; 
        if (choice == 1) {
            payment = new CreditCardPayment();
        } else {
            payment = new UpiPayment();
        }
        payment.makePayment(amount);  
        payment.showPaymentSuccess();

        sc.close();
    }
}
