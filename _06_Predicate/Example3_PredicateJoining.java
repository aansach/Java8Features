package _06_Predicate;

import java.util.function.*;

class Example3_PredicateJoining {
    public static void main(String[] args) {
        int[] x = {0, 5, 10, 15, 20, 25, 30};
        Predicate<Integer> p1 = i -> i > 10;
        Predicate<Integer> p2 = i -> i % 2 == 0;
        
        System.out.println("Numbers Greater Than 10:");
        m1(p1, x);
        
        System.out.println("Even Numbers:");
        m1(p2, x);
        
        System.out.println("Numbers NOT Greater Than 10:");
        m1(p1.negate(), x);
        
        System.out.println("Numbers Greater Than 10 AND Even:");
        m1(p1.and(p2), x);
        
        System.out.println("Numbers Greater Than 10 OR Even:");
        m1(p1.or(p2), x);
    }
    
    public static void m1(Predicate<Integer> p, int[] x) {
        for(int x1 : x) {
            if(p.test(x1))
                System.out.println(x1);
        }
    }
}