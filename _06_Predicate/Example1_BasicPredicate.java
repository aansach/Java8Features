package _06_Predicate;

import java.util.function.*;

class Example1_BasicPredicate {
    public static void main(String[] args) {
        Predicate<Integer> p = i -> (i > 10);
        System.out.println(p.test(100));  // true
        System.out.println(p.test(7));    // false
    }
}