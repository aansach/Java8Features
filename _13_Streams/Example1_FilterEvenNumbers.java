package _13_Streams;

import java.util.*;
import java.util.stream.*;

class Example1_FilterEvenNumbers {
    public static void main(String[] args) {
        // Without Streams
        ArrayList<Integer> l1 = new ArrayList<Integer>();
        for(int i = 0; i <= 10; i++) {
            l1.add(i);
        }
        System.out.println("Original: " + l1);
        
        ArrayList<Integer> l2 = new ArrayList<Integer>();
        for(Integer i : l1) {
            if(i % 2 == 0)
                l2.add(i);
        }
        System.out.println("Even numbers (without streams): " + l2);
        
        // With Streams
        List<Integer> l3 = l1.stream()
                             .filter(i -> i % 2 == 0)
                             .collect(Collectors.toList());
        System.out.println("Even numbers (with streams): " + l3);
    }
}