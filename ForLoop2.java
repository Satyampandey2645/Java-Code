public class ForLoop2 {
    public static void main(String[] args) {
        for (int i = 1; i <= 5; i++) {
            System.out.println("Day: " +i);

            for (int j = 9; j <= 12 ; j++) {
                System.out.println(j +" AM");
            }
            
            for (int j = 1; j <= 6; j++) {
                System.out.println(j +" PM");
            }
            System.out.println();
        }
    }
}
