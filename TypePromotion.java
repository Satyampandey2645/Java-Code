public class TypePromotion {
    public static void main(String[] args) {
        // type promotion

        byte a = 10;
        byte b = 30;
        // Here byte * byte will be out of range of byte, that's why we store it in `int` form, this is called type promotion
        int result = a * b;
        
        System.out.println(result);
    }
}
