package SalesManagement;

import java.util.*;

public class Customer implements Person {
    private int cash;

    public Customer (){
        this.cash = 0;
    }

    @Override
    public void name(){
        System.out.println("Enter your name");
        Scanner sc = new Scanner(System.in);
        String name = sc.nextLine();
        System.out.println(name);
    }

    public void viewBill(int bill){
        Cashier uncle = new Cashier();
        System.out.println("YOUR TOTAL BILL IS : "+bill);

    }

    public int payCash(){
        Scanner sc = new Scanner(System.in);
        System.out.println("PAY THE BILL!");
        this.cash = sc.nextInt();
        return this.cash;
    }
}
