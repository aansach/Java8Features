package _05_Default_Methods_and_Static_Methods;

interface Interf6 {
    public static void m1() {
        System.out.println("Interface static method");
    }
}

class Example6_OverridingStaticMethod implements Interf6 {
    // This is NOT overriding, just a new method
    public static void m1() {
        System.out.println("Class static method");
    }
    
    public static void main(String[] args) {
        Interf6.m1();  // Interface static method
        Example6_OverridingStaticMethod.m1();    // Class static method
    }
}
