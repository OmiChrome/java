// Math tools in built in java 
import java.util.Scanner;
public class _math_09 {
    public static void main(String[] args) {

    System.out.println("Pi: " + Math.PI);
    System.out.println("Euler: " + Math.E);

    double res = Math.pow(2,3);
    System.out.println("Exponent: " + res); // 8.0

    double absolute = Math.abs(-1.2);
    System.out.println("Absolute: " + absolute); // 1.2

    double sqr = Math.sqrt(121);
    System.out.println("Square root: " + sqr); // 11.0

    double rnd = Math.round(3.14);
    System.out.println("Round: " + rnd); // 3.0
    double flr = Math.floor(3.14);
    System.out.println("Floor:" + flr); // 3.0
    double cil = Math.ceil(3.99);
    System.out.println("Ceil: " + cil); // 4.0

    double mx = Math.max(10,30);
    System.out.println("Max: " + mx); // 30.0
    
    double mn = Math.min(10,30);
    System.out.println("Min: " + mn); // 10.0

    // HYPOTENUSE c =  Math.sqrt ( a^2 + b^2 )
    Scanner sc = new Scanner(System.in);
    
    double a ; double b ; double c ;
    System.out.print("Enter value of Side A : ");
    a = sc.nextDouble();
    System.out.print("Enter value of Side B : ");
    b = sc.nextDouble();

    c = Math.sqrt( Math.pow(a,2) + Math.pow(b,2) ) ;

    System.out.printf("Hyponetuse: %.1f cm \n ", c);







    }
}