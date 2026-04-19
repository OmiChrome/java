
import java.util.Arrays;

public class arr {
    public static void main(String[] args) {

        // array is a collection of values with same data-types
        // refrence data-type
        // array of sting
        String[] fruits = {"banana","apple","orange","grape"};

        System.out.println(fruits); // Ljava.lang.String;@68ceda24

        System.out.println(fruits[0]);

        // fruits[0] = "Litchi" ;

        // System.out.println(fruits[0]);

        System.out.println(fruits.length);
        
        System.out.println("// LOOOP //");
        for (int i = 0 ; i < fruits.length ; i++ ) {
            System.out.println( fruits[i]);
        }


        // First sort the array

        Arrays.sort(fruits); // sort alphabetically 


        System.out.println("// Enhacned-forloop // ");
        for(String fruit : fruits){
            System.out.println(fruit);
        }



    // int arrya

    int[] nums = { 3, 8, 5, 4, 2, 7, 1, 9};

    for ( int i = 0 ; i < nums.length ; i++) {
        System.out.println(nums[i]);
    }

    // sort them numrically

    Arrays.sort(nums);
    System.out.println("enhanced loop and sorted numericaly");
    for(int n : nums ){
        System.out.println(n);
    }

    // make a new empty array of length x
    String[] foods = new String[3];

    for ( String food : foods ){
        System.out.println(food);
    }

    }
}