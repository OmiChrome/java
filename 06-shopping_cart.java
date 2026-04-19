// make a simple shopping cart programm
// take input 
// display how much is total price

import java.util.Scanner;

public class shopping_cart{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("What item would you like to buy?: ");
        String item = sc.nextLine();
        
        System.out.print("What is the price for each?: ");
        double price = sc.nextDouble();

        
        System.out.print("How many would you like?: \n");
        int quantity = sc.nextInt();
    
        double totalPrice = price * quantity;
        
        System.out.println("\nYou have bought " + quantity + " " + item + "/s");
        System.out.println("Your total is " + "$" + totalPrice);


    sc.close();
    }

}