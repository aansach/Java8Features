package _11_Primitive_Functional_Interfaces;

import java.util.function.*;

class Example2_IntFunction {
    public static void main(String[] args) {
        IntFunction<Integer> f = i -> i * i;
        System.out.println(f.apply(5));  // 25
    }
}