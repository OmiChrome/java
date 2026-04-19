// int = integer
// double = float ( decimals )


public class variable {
    public static void main(String[] args) {
        
        // defining  variable  " type variable_name = value "
        int age =  20 ;
        System.out.println(age); // 15

// INT
        System.out.println("// INT ///");
    
        // int can not be double ( float )

        double pi = 3.14; // int wont work need double 
        System.out.println(pi);

        int year = 2026;
        System.out.println("this is year "+ year);
        
// Double
            System.out.println("// Double ///");
    
        float temp = -1.5f;
        System.out.println("today temprature is " + temp+"*C");
        double price = 10.5;
        System.out.println("$"+price); // $10.5

// Char   
            System.out.println("// CHAR ///");
    
        // char are put in '' single quote  
        char letter = 'o';
        System.out.println(letter);
        char currency = '$';
        System.out.println(currency);
        // adding 'char' gives accsi value 97 + 98
        System.out.println('a'+'b');


// Boolean 
        System.out.println("// Boolean ///");

    boolean isStudent = true;
    System.out.println("student: " + isStudent);

    boolean isEmployed = false;
    System.out.println("has job: "+ isEmployed);
    
    
// String 
        System.out.println("// Strings ///");

        String name = "Omi"; // single '' quotes will give error
        String color = "Pink";
        String car = "Mustang";
        System.out.println("Your name is " + name + " And your age is " + age + " you like " + color + " "+ car );


        



    
    }
}


