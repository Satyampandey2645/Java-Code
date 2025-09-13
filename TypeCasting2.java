public class TypeCasting2 {
    public static void main(String[] args) {
        // explicit type conversion

        int a = 12;
        byte b = 127;
        b = (byte)a;  // 12
        System.out.println(b);

        int x = 257;
        byte y = (byte)x;  // 1  // Eplanation is in Imp_Java_Notes.txt file from line 118 - 127
        System.out.println(y);

        float f = 5.6f;
        int t = (int)f;  // 5
        System.out.println(t);

        double d = 12.28;
        int i = (int)d;  // 12
        System.out.println(i);

        double myDouble = 10.55;
        int myInt = (int) myDouble; // Explicit conversion from double to int (truncates decimal)
        System.out.println(myInt); // Output: 10

        long myLong = 1234567890123L;
        int anotherInt = (int) myLong; // Explicit conversion with potential data loss
        System.out.println(anotherInt);
    }
}
