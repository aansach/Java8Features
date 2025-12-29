package _13_Streams;

import java.util.*;
import java.util.stream.*;

class Example9_CompleteDemo {
    public static void main(String[] args) {
        ArrayList<Integer> l1 = new ArrayList<Integer>();
        l1.add(0);
        l1.add(15);
        l1.add(10);
        l1.add(5);
        l1.add(30);
        l1.add(25);
        l1.add(20);
        
        System.out.println("Original list: " + l1);
        
        // Map operation
        ArrayList<Integer> l2 = l1.stream()
                                  .map(i -> i + 10)
                                  .collect(Collectors.toCollection(ArrayList::new));
        System.out.println("After adding 10: " + l2);
        
        // Count operation
        long count = l1.stream().filter(i -> i % 2 == 0).count();
        System.out.println("Even numbers count: " + count);
        
        // Sorted operation
        List<Integer> l3 = l1.stream().sorted().collect(Collectors.toList());
        System.out.println("Sorted: " + l3);
        
        // Custom sorting
        Comparator<Integer> comp = (i1, i2) -> i1.compareTo(i2);
        List<Integer> l4 = l1.stream()
                             .sorted(comp)
                             .collect(Collectors.toList());
        System.out.println("Custom sorted: " + l4);
        
        // Min and Max
        Integer min = l1.stream().min(comp).get();
        System.out.println("Minimum: " + min);
        
        Integer max = l1.stream().max(comp).get();
        System.out.println("Maximum: " + max);
        
        // forEach
        System.out.println("Using forEach:");
        l3.stream().forEach(System.out::println);
    }
}