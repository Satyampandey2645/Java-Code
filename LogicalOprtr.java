public class LogicalOprtr {
    public static void main(String[] args) {
        // Logical Operator ( &&, ||, ! )

        int x = 7;
        int y = 5;
        int a = 5;
        int b = 9;

        boolean AND = x < y && a < b;
        boolean OR = x > y || a > b;
        boolean NOT = !AND;

        System.out.println(AND);  // false
        System.out.println(OR);  // true
        System.out.println(NOT);  // true

    }
}
