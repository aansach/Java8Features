package _02_Lambda_Expressions_Functional_Interfaces;
@FunctionalInterface
interface Interf {
    public void m1();
}

class Example1_BasicFunctionalInterface {
    public static void main(String[] args) {
        Interf i = () -> System.out.println("MethodOne Execution");
        i.m1();
    }
}