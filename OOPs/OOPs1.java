package OOPs;

class Calculator{
    public int add(){
        System.out.println("in add");
        return 0;
    }
}

public class OOPs1 {
    public static void main(String[] args) {
        int num1 = 4;
        int num2 = 5;
        
        Calculator calc = new Calculator();
        
        calc.add();
        
    }
    
}
