package _13_Streams;

import java.util.*;
import java.util.stream.*;

class Example2_MapToUpperCase {
    public static void main(String[] args) {
        ArrayList<String> l = new ArrayList<String>();
        l.add("rvk");
        l.add("rk");
        l.add("rkv");
        l.add("rvki");
        l.add("rvkir");
        
        System.out.println("Original: " + l);
        
        List<String> l2 = l.stream()
                          .map(s -> s.toUpperCase())
                          .collect(Collectors.toList());
        
        System.out.println("Uppercase: " + l2);
    }
}