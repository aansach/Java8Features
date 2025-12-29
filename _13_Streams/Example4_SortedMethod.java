package _13_Streams;

import java.util.*;
import java.util.stream.*;

class Example4_SortedMethod {
    public static void main(String[] args) {
        ArrayList<String> l = new ArrayList<String>();
        l.add("Anshu");
        l.add("ravi");
        l.add("shiva");
        l.add("pavan");
        
        // Natural sorting order
        List<String> l3 = l.stream()
                          .sorted()
                          .collect(Collectors.toList());
        System.out.println("Natural sorting: " + l3);
        
        // Customized sorting order (reverse)
        List<String> l4 = l.stream()
                          .sorted((s1, s2) -> -s1.compareTo(s2))
                          .collect(Collectors.toList());
        System.out.println("Reverse sorting: " + l4);
    }
}