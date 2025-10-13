package oops;
import java.util.Scanner;
class Paymentss {
    void process(double amount) {
        System.out.println("Processing payment of ₹" + amount);
    }
}

// Overriding classes
class CardPaymentss extends Paymentss {
    @Override
    void process(double amount) {
        System.out.println("Processing Credit Card payment of ₹" + amount);
    }
}

class UpiPaymentss extends Paymentss {
    @Override
    void process(double amount) {
        System.out.println("Processing UPI payment of ₹" + amount);
    }
}

// Overloading 
class Discount {
    double apply(double price, double pct) {
        return price - price * pct / 100;
    }
    double apply(double price, double pct, double bonus) {
        return price - price * (pct + bonus) / 100;
    }
}

public class Polymorphism {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Overriding demo
        System.out.print("Amount: ₹");
        double amount = sc.nextDouble();
        System.out.print("Payment (1=Card, 2=UPI): ");
        Paymentss pay = (sc.nextInt() == 1) ? new CardPaymentss() : new UpiPaymentss();
        pay.process(amount);

        // Overloading demo
        System.out.print("\nPrice: ₹");
        double price = sc.nextDouble();
        System.out.print("Discount %: ");
        double pct = sc.nextDouble();
        System.out.print("Add 5% loyalty bonus? (y/n): ");
        double finalPrice = sc.next().equalsIgnoreCase("y")
                ? new Discount().apply(price, pct, 5)
                : new Discount().apply(price, pct);

        System.out.println("Final Price: ₹" + finalPrice);
        sc.close();
    }
}
