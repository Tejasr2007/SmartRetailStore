
import model.*;
import payment.*;

public class Main {

    public static void main(String[] args) {

        // Inheritance
        User admin = new Admin(1, "Teju");
        User employee = new StoreEmployee(2, "Rahul");

        admin.displayRole();
        employee.displayRole();

        System.out.println("--------------------");

        // Polymorphism
        Payment p;

        p = new CashPayment();
        p.processPayment(1000);

        p = new UpiPayment();
        p.processPayment(2000);

        p = new CardPayment();
        p.processPayment(3000);
    }
}
