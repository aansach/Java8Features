package _07_Function;

import java.util.function.*;

class Example8_FunctionChaining {
    public static void main(String[] args) {
        Function<String, String> f1 = s -> s.toUpperCase();
        Function<String, String> f2 = s -> s.substring(0, 9);
        
        System.out.println("f1 result: " + f1.apply("AishwaryaAbhi"));
        System.out.println("f2 result: " + f2.apply("AishwaryaAbhi"));
        System.out.println("f1.andThen(f2): " + f1.andThen(f2).apply("AishwaryaAbhi"));
        System.out.println("f1.compose(f2): " + f1.compose(f2).apply("AishwaryaAbhi"));
    }
}