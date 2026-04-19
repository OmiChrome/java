// for ( index value ; the condiiton ; change index )

import java.util.Scanner;

public class floop {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the Number untill to print: ");
        
        int max = sc.nextInt();
        for (int i = 1 ; i <= max ; i++ ){
            System.out.println(i);
        }

        System.out.println("// in reverse now // ");
    // print in reverse order from 10 to 1
    for ( int i = 10; i > 0 ; i--)        {
        System.out.println(i);
    }

    };
};