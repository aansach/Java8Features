package _07_Function;

import java.util.function.*;

class Example1_StringLength {
    public static void main(String[] args) {
        Function<String, Integer> f = s -> s.length();
        System.out.println(f.apply("Anshu"));  // 5
        System.out.println(f.apply("Acharya"));   // 7
    }
}