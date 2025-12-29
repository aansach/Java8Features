package _07_Function;

import java.util.function.*;

class Example2_RemoveSpaces {
    public static void main(String[] args) {
        String s = "Anshu is a Java Programmer";
        Function<String, String> f = s1 -> s1.replaceAll(" ", "");
        System.out.println(f.apply(s));
    }
}