// Find the triangle Area ( 1/2 x length x height)
import java.util.Scanner;

public class input {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("For calculating area of Triangle enter the values");
        
        System.out.print("Length  : ");
        double length = sc.nextDouble();

        System.out.print("Height : ");
        double height = sc.nextDouble();

        double area = length  * height * 0.5 ; 
        System.out.println("Area of Triangle is : " + area + "cm²"); 

        sc.close();

    }


}