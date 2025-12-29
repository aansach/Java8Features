package _12_Method_Constructor_Reference;

import java.util.*;
import java.util.function.*;

class Example4_MethodReferenceComparison {
    public static void main(String[] args) {
        List<String> names = Arrays.asList("Anshu", "Ravi", "Shiva", "Pavan");
        
        // Lambda expression
        names.forEach(name -> System.out.println(name));
        
        // Method reference (cleaner)
        names.forEach(System.out::println);
        
        // Another example with Function
        Function<String, Integer> f1 = s -> s.length();
        Function<String, Integer> f2 = String::length;
        
        System.out.println(f1.apply("Anshu"));  // 5
        System.out.println(f2.apply("Anshu"));  // 5
    }
}