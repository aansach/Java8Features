package _11_Primitive_Functional_Interfaces;

import java.util.function.*;

class Example1_IntPredicateVsPredicate {
    public static void main(String[] args) {
        int[] x = {0, 5, 10, 15, 20, 25};
        
        // Without primitive interface (autoboxing happens)
        Predicate<Integer> p1 = i -> i % 2 == 0;
        System.out.println("Using Predicate:");
        for(int x1 : x) {
            if(p1.test(x1)) {  // Autoboxing occurs here
                System.out.println(x1);
            }
        }
        
        System.out.println("\nUsing IntPredicate:");
        // With primitive interface (no autoboxing)
        IntPredicate p2 = i -> i % 2 == 0;
        for(int x1 : x) {
            if(p2.test(x1)) {  // No autoboxing
                System.out.println(x1);
            }
        }
    }
}