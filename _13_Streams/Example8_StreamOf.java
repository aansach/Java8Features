package _13_Streams;

import java.util.stream.*;

class Example8_StreamOf {
    public static void main(String[] args) {
        // Stream of integers
        Stream<Integer> s = Stream.of(99, 999, 9999, 99999);
        s.forEach(System.out::println);
        
        System.out.println();
        
        // Stream of doubles
        Double[] d = {10.0, 10.1, 10.2, 10.3};
        Stream<Double> s1 = Stream.of(d);
        s1.forEach(System.out::println);
    }
}