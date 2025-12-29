package _12_Method_Constructor_Reference;

import java.util.*;

class Example5_ArbitraryObjectMethod {
    public static void main(String[] args) {
        List<String> names = Arrays.asList("Anshu", "Ravi", "Shiva", "Pavan");
        
        // Lambda expression
        names.sort((s1, s2) -> s1.compareToIgnoreCase(s2));
        System.out.println(names);
        
        // Method reference on arbitrary object
        List<String> names2 = Arrays.asList("Zebra", "Apple", "Mango", "Banana");
        names2.sort(String::compareToIgnoreCase);
        System.out.println(names2);
    }
}