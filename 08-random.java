// random number in java

import java.util.Random;


public class random_ {
    public static void main(String[] args) {
    
    Random random = new Random();

    // nextInt(x,y)  x is inclusive, y is exclusive
    int n1 ;    
    
    n1 = random.nextInt(1,6+1); // genrate num between 1-6

    System.out.println(n1);


    double d1 ;

    d1 = random.nextDouble(); // gen randome between 0 to 1 to precision.f 15
    System.out.println(d1);


    boolean b1 ;
    b1 = random.nextBoolean(); // get either true or false 
    System.out.println(b1);
    



    }

}

