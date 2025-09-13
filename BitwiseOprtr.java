public class BitwiseOprtr {
    public static void main(String[] args) {
        // Bitwise Operator ( &, |, ^, ~, <<, >>, >>> )

        int a = 5;  // 0101
        int b = 3;  // 0011

        System.out.println("a & b = " + (a & b));  // 1
        System.out.println("a | b = " + (a | b));  // 7
        System.out.println("a ^ b = " + (a ^ b));  // 6
        System.out.println("~a = " + (~a));        // -6
        System.out.println("a << 1 = " + (a << 1)); // 10
        System.out.println("a >> 1 = " + (a >> 1)); // 2
        System.out.println("-8 >>> 1 = " + (-8 >>> 1)); // large positive number
    }
}
