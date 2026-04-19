public class meth{
public static void main(String[] args){

    String name = "Omi";
    String mood = "tense";
    happy(name,mood);

    String fullname = getFullName("Omaru", "Chan");
    System.out.println(fullname);

    int sqr = square(9);
    System.out.println(sqr); // 81
    
    // method overload
    sqr = square(2,3);
    System.out.println(sqr); // 8

    double cube = cube(3);
    System.out.println(cube) ; // 27.0
}

static void happy(String name, String mood) {
    System.out.println(name+" is very "+ mood);
}

static String getFullName(String first, String last){
    return first + " "+ last ; 
}

static int square (int number ){
    return number * number ; }

// overload method
static int square (int n1, int n2 ){
    int res = 1;
    for ( int i = 0  ; i < n2 ; i++ ) {
        res *= n1 ;   }
    return res ;
}

static double cube (double number) {
    return number * number * number ;
}


}
