package _13_Streams;

import java.util.*;
import java.util.stream.*;

class Example5_MinMaxMethods {
    public static void main(String[] args) {
        ArrayList<String> l = new ArrayList<String>();
        l.add("Anshu");
        l.add("ravi");
        l.add("shiva");
        l.add("pavan");
        
        String min = l.stream()
                      .min((s1, s2) -> s1.compareTo(s2))
                      .get();
        System.out.println("Minimum value: " + min);
        
        String max = l.stream()
                      .max((s1, s2) -> s1.compareTo(s2))
                      .get();
        System.out.println("Maximum value: " + max);
    }
}