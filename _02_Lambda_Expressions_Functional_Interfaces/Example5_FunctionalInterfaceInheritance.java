package _02_Lambda_Expressions_Functional_Interfaces;
@FunctionalInterface
interface A {
    public void methodOne();
}

@FunctionalInterface
interface B extends A {
    // Inherits methodOne() - still functional interface
}

class Example5_FunctionalInterfaceInheritance {
    public static void main(String[] args) {
        B b = () -> System.out.println("Method executed");
        b.methodOne();
    }
}
