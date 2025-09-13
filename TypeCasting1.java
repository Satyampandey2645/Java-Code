public class TypeCasting1 {
    public static void main(String[] args) {
        // implicit type conversion

        byte p = 127;
        int q = p;  // 127
        System.out.println(q);

        int myInt = 100;
        double myDouble = myInt;  // 100.0
        System.out.println(myDouble);
    }
}
