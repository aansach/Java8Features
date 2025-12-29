package _11_Primitive_Functional_Interfaces;

import java.util.function.*;

class Example5_IntConsumer {
    public static void main(String[] args) {
        IntConsumer c = i -> System.out.println("The Square of i: " + (i * i));
        c.accept(10);  // The Square of i: 100
    }
}