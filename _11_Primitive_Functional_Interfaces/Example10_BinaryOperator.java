package _11_Primitive_Functional_Interfaces;

import java.util.function.*;

class Example10_BinaryOperator {
    public static void main(String[] args) {
        // Using BiFunction
        BiFunction<String, String, String> f1 = (s1, s2) -> s1 + s2;
        System.out.println(f1.apply("Anshu", "Acharya"));
        
        // Using BinaryOperator (cleaner)
        BinaryOperator<String> b1 = (s1, s2) -> s1 + s2;
        System.out.println(b1.apply("Anshu", "Acharya"));
        
        // Using IntBinaryOperator
        IntBinaryOperator b2 = (i1, i2) -> i1 + i2;
        System.out.println(b2.applyAsInt(10, 20));  // 30
    }
}