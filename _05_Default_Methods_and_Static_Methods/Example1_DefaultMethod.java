package _05_Default_Methods_and_Static_Methods;

interface Interf1 {
    default void m1() {
        System.out.println("Default Method");
    }
}

class Example1_DefaultMethod implements Interf1 {
    public static void main(String[] args) {
        Example1_DefaultMethod t = new Example1_DefaultMethod();
        t.m1();
    }
}