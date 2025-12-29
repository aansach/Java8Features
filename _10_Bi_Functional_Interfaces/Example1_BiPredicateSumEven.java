package _10_Bi_Functional_Interfaces;

import java.util.function.*;

class Example1_BiPredicateSumEven {
    public static void main(String[] args) {
        BiPredicate<Integer, Integer> p = (a, b) -> (a + b) % 2 == 0;
        System.out.println(p.test(10, 20));  // true
        System.out.println(p.test(15, 20));  // false
    }
}