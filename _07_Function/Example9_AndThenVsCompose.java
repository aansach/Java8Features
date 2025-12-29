package _07_Function;

import java.util.function.*;

class Example9_AndThenVsCompose {
    public static void main(String[] args) {
        Function<Integer, Integer> f1 = i -> i + i;
        Function<Integer, Integer> f2 = i -> i * i * i;
        
        System.out.println(f1.andThen(f2).apply(2));  // 64: (2+2)^3
        System.out.println(f1.compose(f2).apply(2));  // 16: 2^3 + 2^3
    }
}