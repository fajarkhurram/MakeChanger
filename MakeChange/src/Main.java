import SalesManagement.Cashier;
import  SalesManagement.Customer;
public class Main {
    public static void main(String[] args) {

        Cashier uncle = new Cashier();
        int bill = uncle.generateBill();

        Customer fajar = new Customer();
        fajar.name();
        fajar.viewBill(bill);
        int cash = fajar.payCash();

        uncle.returnChange(bill,cash);

    }
}