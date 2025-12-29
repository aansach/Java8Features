package _11_Primitive_Functional_Interfaces;

import java.util.function.*;

class Example8_UnaryOperator {
    public static void main(String[] args) {
        // Using Function
        Function<Integer, Integer> f1 = i -> i * i;
        System.out.println(f1.apply(5));
        
        // Using UnaryOperator (cleaner when input and output are same type)
        UnaryOperator<Integer> f2 = i -> i * i;
        System.out.println(f2.apply(6));
    }
}