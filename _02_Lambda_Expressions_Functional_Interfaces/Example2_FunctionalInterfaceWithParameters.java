package _02_Lambda_Expressions_Functional_Interfaces;
interface Interf2 {
    public void sum(int a, int b);
}

class Example2_FunctionalInterfaceWithParameters {
    public static void main(String[] args) {
        Interf2 i = (a, b) -> System.out.println("The Sum:" + (a+b));
        i.sum(5, 10);
    }
}