package _05_Default_Methods_and_Static_Methods;

interface Interf3 {
    public static void sum(int a, int b) {
        System.out.println("The Sum:" + (a+b));
    }
}

class Example3_StaticMethodsInInterface implements Interf3 {
    public static void main(String[] args) {
        // Must call using interface name
        Interf3.sum(10, 20);
    }
}