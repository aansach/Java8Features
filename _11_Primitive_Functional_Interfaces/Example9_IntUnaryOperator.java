package _11_Primitive_Functional_Interfaces;

import java.util.function.*;

class Example9_IntUnaryOperator {
    public static void main(String[] args) {
        IntUnaryOperator f1 = i -> i + 1;
        System.out.println(f1.applyAsInt(4));  // 5
        
        IntUnaryOperator f2 = i -> i * i;
        System.out.println(f2.applyAsInt(4));  // 16
        
        // Chaining
        System.out.println(f1.andThen(f2).applyAsInt(4));  // 25
    }
}