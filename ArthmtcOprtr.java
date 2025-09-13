public class ArthmtcOprtr {
    public static void main(String[] args) {

        // Arithmetic Operators  ( +, -, *, /, % )

        int num1 = 7;
        int num2 = 5;

        int sum = num1 + num2;
        int sub = num1 - num2;
        int mult = num1 * num2;
        double div = (double)num1/(double)num2;
        int remain = num1 % num2;

        num1 += 2;

        System.out.println(sum); 
        System.out.println(sub); 
        System.out.println(mult); 
        System.out.println(div); 
        System.out.println(remain); 
        System.out.println(num1);
    }
}
