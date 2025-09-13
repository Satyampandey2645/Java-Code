public class WhileLoop2 {
    public static void main(String[] args) {
        int i = 1;
        while (i<=4) {
            System.out.println("Hi " +i);
            int j = 1;
            while (j <= 3) {
                System.out.println("Hello " +i +" "+j);
                j++;
            }
            i++;
            System.out.println("Value of j outside loop: " +j);
        }
        System.out.println("Value of i outside loop: " +i);
    }
}
