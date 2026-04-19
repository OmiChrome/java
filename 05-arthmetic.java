// Basic math Operations
// java follows ( P-E-M-D-A-S )

public class arthmetic {
    public static void main(String[] args){

        // Basic Math
        int a = 10 ;
        int b = 3 ;

        int add = a + b ; // 13
        int sub = a - b ; // 3 
        int mul = a * b ; // 30
        int div = a / b ; // 3   ( use double if want decimal 3.33)
        int mod = a % b ; // 1 

        System.out.println("// Arthmetic // " + "A = "+ a + " & B = "+ b ) ;
        System.out.println("a + b = " + add );
        System.out.println("a - b = " + sub );
        System.out.println("a * b = " + mul );
        System.out.println("a / b = " + div );
        System.out.println("a % b = " + mod);
        

        // Short-Hand math
        int x = 7 ;
        int y = 11 ;
        // becuase is x,y is getting updated in place we have to reset x 

        x = 7 ; int AugAdd = x += y ; // 18
        x = 7 ; int Augsub = x -= y ; // -4
        x = 7 ; int Augmul = x *= y ; // 77 
        x = 7 ; int Augmod = x %= y ; // 7
        x = 7 ; double Augdiv = (double)x / y ; // 0.6363
        
        System.out.println("// Augmeneted Assigment Operator // " + "( X = " + x + " & Y = " + y +" )" );
        System.out.println("X += Y = " + AugAdd);
        System.out.println("X -= Y = " + Augsub);
        System.out.println("X *= Y = " + Augmul);
        System.out.println("X %= Y = " + Augmod);
        System.out.println("X /= Y = " + Augdiv);





    }


}