package _04_Anonymous_Inner_Classes_Lambda_Expressions;

interface Interf {
    public void m1();
}

class Example4_VariableAccessFromLambda {
    int x = 10;
    
    public void m2() {
        int y = 20;
        Interf i = () -> {
            System.out.println(x);   // 10
            System.out.println(y);   // 20
            x = 888;
            // y = 999;  // Compilation Error - local variables are effectively final
        };
        i.m1();
        // y = 777;  // Error if uncommented
    }
    
    public static void main(String[] args) {
        Example4_VariableAccessFromLambda t = new Example4_VariableAccessFromLambda();
        t.m2();
    }
}

