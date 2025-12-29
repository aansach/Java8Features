package _13_Streams;

import java.util.*;
import java.util.stream.*;

class Example3_CountMethod {
    public static void main(String[] args) {
        ArrayList<String> l = new ArrayList<String>();
        l.add("Anshu");
        l.add("ravi");
        l.add("shiva");
        l.add("pavan");
        l.add("rama");
        
        long count = l.stream()
                      .filter(s -> s.length() == 5)
                      .count();
        
        System.out.println("Number of 5-length strings: " + count);
    }
}