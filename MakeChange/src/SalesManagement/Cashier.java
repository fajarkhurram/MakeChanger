package SalesManagement;
import  java.util.*;

public class Cashier {
    private int bill;
    private final int[] notes ;
    private final int [] coins;

    public Cashier (){
       this.notes = new int[]{ 5000, 1000, 500, 100, 50, 20, 10 };
       this.coins = new int[] {5, 2 , 1};
       this.bill = 0;
    }

    public int generateBill(){
        Scanner sc = new Scanner(System.in);
        int amount;
        int choice = 1;
        System.out.println("GROCERY LIST; \n1. Bread = 100rs \n 2.Milk 1kg = 220Rs \n 3.Eggs = 300Rs per dozen \n 4.Butter = 140Rs \n 5.Chicken = 570rs per Kg");
        System.out.println("ENTER 0 TO END YOUR LIST");
        while(choice != 0){
            choice = sc.nextInt();
            switch (choice){
                case 1 :
                    amount = 100;
                    this.bill = this.bill + amount;
                    System.out.println(this.bill);
                    break;
                case 2 :
                    amount = 220;
                    this.bill = this.bill + amount;
                    System.out.println(this.bill);
                    break;
                case 3 :
                    amount = 300;
                    this.bill = this.bill + amount;
                    System.out.println(this.bill);
                    break;
                case 4 :
                    amount = 140;
                    this.bill = this.bill + amount;
                    System.out.println(this.bill);
                    break;
                case 5 :
                    amount = 570;
                    this.bill = this.bill + amount;
                    System.out.println(this.bill);
                    break;
                    default:
                    System.out.println("NOT AVAILABLE IN MENU");
//                    System.out.println("YOUR TOTAL BILL IS: "+ total);
                    break;
            }
        }
        return this.bill;
    }

    public void returnChange(int bill , int cash){
        int change = cash - bill;
        System.out.println("CHANGE TO BE RETURN IS: "+ change);
        if(change <= 0){
            System.out.println("Not enough amount paid");
            return;
        }
        for( int money :  notes){
            if(change >= money){
                int countOfNotes = change / money;
                change = change % money;
                System.out.println(countOfNotes+" notes of "+money+"Rs" );
            }
        }
        for(int money : coins){
            if(change >= money){
                int countOfNotes = change / money;
                change = change % money;
                System.out.println(countOfNotes+" coins of "+money+"Rs" );
            }
        }
        System.out.println("THANK YOU FOR SHOPPING\nPLEASE COME AGAIN");



    }


}
