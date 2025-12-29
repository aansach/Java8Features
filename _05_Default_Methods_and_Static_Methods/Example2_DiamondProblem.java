package _05_Default_Methods_and_Static_Methods;

interface Left {
    default void m1() {
        System.out.println("Left Default Method");
    }
}

interface Right {
    default void m1() {
        System.out.println("Right Default Method");
    }
}

class Example2_DiamondProblem implements Left, Right {
    // Must override to resolve conflict
    public void m1() {
        System.out.println("Test Class Method");
        // OR call specific interface method:
        // Left.super.m1();
        // Right.super.m1();
    }
    
    public static void main(String[] args) {
        Example2_DiamondProblem t = new Example2_DiamondProblem();
        t.m1();
    }
}