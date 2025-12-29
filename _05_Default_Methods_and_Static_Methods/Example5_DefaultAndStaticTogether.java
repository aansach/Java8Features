package _05_Default_Methods_and_Static_Methods;

interface MyInterface {
    // Abstract method
    void abstractMethod();
    
    // Default method
    default void defaultMethod() {
        System.out.println("Default method implementation");
    }
    
    // Static method
    static void staticMethod() {
        System.out.println("Static method in interface");
    }
}

class Example5_DefaultAndStaticTogether implements MyInterface {
    public void abstractMethod() {
        System.out.println("Abstract method implementation");
    }
    
    public static void main(String[] args) {
        Example5_DefaultAndStaticTogether t = new Example5_DefaultAndStaticTogether();
        t.abstractMethod();
        t.defaultMethod();
        MyInterface.staticMethod();
    }
}