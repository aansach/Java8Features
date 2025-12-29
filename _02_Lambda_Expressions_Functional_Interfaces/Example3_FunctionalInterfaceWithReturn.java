package _02_Lambda_Expressions_Functional_Interfaces;
interface Interf3 {
    public int square(int x);
}

class Example3_FunctionalInterfaceWithReturn {
    public static void main(String[] args) {
        Interf3 i = x -> x*x;
        System.out.println("The Square of 5 is:" + i.square(5));
    }
}