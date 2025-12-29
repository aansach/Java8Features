package _07_Function;

import java.util.function.*;

class Example10_IdentityMethod {
    public static void main(String[] args) {
        Function<String, String> f1 = Function.identity();
        String s2 = f1.apply("Anshu");
        System.out.println(s2);  // Anshu
    }
}
