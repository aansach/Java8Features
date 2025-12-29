package _10_Bi_Functional_Interfaces;

import java.util.function.*;

class Example5_BiConsumerConcatenation {
    public static void main(String[] args) {
        BiConsumer<String, String> c = (s1, s2) -> System.out.println(s1 + s2);
        c.accept("Anshu", "Acharya");
    }
}