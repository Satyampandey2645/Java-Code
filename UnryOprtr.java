public class UnryOprtr {
    public static void main(String[] args) {
        
        // Unary Operator ( -, !, ++, --, ~ )
        
        int x = 5;
        
        System.out.println("Postfix: " + x++); // prints 5, then x becomes 6
        System.out.println("Now x = " + x);    // prints 6
        
        System.out.println("Prefix: " + ++x);  // x becomes 7, then prints 7
        System.out.println("Now x = " + x);    // prints 7
        

        int y = 5;

        System.out.println("Postfix: " + y--); // prints 5, then x becomes 4
        System.out.println("Now x = " + y);    // prints 4

        System.out.println("Prefix: " + --y);  // x becomes 3, then prints 3
        System.out.println("Now x = " + y);    // prints 3

        int a = 10;
        System.out.println("~x = " + (~a));     // ~10 = -11 (bitwise NOT)
    }
}
