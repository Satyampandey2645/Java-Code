public class IfElse2 {
    public static void main(String[] args) {
        int x = 8;
        int y = 7;
        int z = 9;

        if (x>y && x>z) {
            System.out.println("x: "+x);
        }else if(y>z){
            System.out.println("y: "+y);
        }else{
            System.out.println("z: "+z);
        }
    }
}
