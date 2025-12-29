package _07_Function;

import java.util.function.*;

class Example3_CountSpaces {
    public static void main(String[] args) {
        String s = "Anshu is a Java Programmer ";
        Function<String, Integer> f = s1 -> s1.length() - s1.replaceAll(" ", "").length();
        System.out.println(f.apply(s));  // 3
    }
}