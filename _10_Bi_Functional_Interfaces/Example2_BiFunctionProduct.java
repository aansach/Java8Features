package _10_Bi_Functional_Interfaces;

import java.util.function.*;

class Example2_BiFunctionProduct {
    public static void main(String[] args) {
        BiFunction<Integer, Integer, Integer> f = (a, b) -> a * b;
        System.out.println(f.apply(10, 20));    // 200
        System.out.println(f.apply(100, 200));  // 20000
    }
}