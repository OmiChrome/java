// if statements -- perform code if certain codition is true

import java.util.Scanner;


public class if_ {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        int age;
        String name;

        System.out.print("What is your name?: ");
        name = sc.nextLine();

        System.out.print("What is your age? :");
        age = sc.nextInt();



        System.out.println(""); 
        

        // Group age
        if (age >= 18){
            System.out.println("you are a adult "); 
        }
        else if (age >= 50){
            System.out.println("you are a senior!");
        }
        else if (age < 0 ) {
            System.out.println("you are not born yet");
        }
        else if (age < 18 ){
            System.out.println("you are a minor ");
        }
        else {
            System.out.println("you did not provide your age 😡");
        }


        // Group name

        if ( name.isEmpty() ) { 
            System.out.println("\nyou did not provide name 😡");
        }
        else {
            System.out.println("hello " + name + "!");
        }


    sc.close();
    }
}