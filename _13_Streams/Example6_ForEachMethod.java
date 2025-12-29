package _13_Streams;

import java.util.*;

class Example6_ForEachMethod {
    public static void main(String[] args) {
        ArrayList<String> l = new ArrayList<String>();
        l.add("Anshu");
        l.add("ravi");
        l.add("shiva");
        l.add("pavan");
        
        // Using lambda
        l.stream().forEach(s -> System.out.println(s));
        
        System.out.println();
        
        // Using method reference
        l.stream().forEach(System.out::println);
    }
}