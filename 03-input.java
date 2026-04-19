// take user input
// a Scanner is object that allowes use to access user input in java


import java.util.Scanner;

public class input {
    public static void main(String[] args){

    Scanner scanner = new Scanner(System.in);

    // print asks input on same line. while println asks input on next line
    System.out.print("Enter your name: ");
    String name = scanner.next();  // wont take anythign after space 

    
    System.out.print("enter your age: ");
    int age = scanner.nextInt();


    System.out.println("hello " + name + " you are " + age + " year old");
    scanner.close();
    }

    
    

    

  
    }
    
}

