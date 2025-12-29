package _11_Primitive_Functional_Interfaces;

import java.util.function.*;

class Example3_ToIntFunction {
    public static void main(String[] args) {
        ToIntFunction<String> f = s -> s.length();
        System.out.println(f.applyAsInt("Anshu"));  // 5
    }
}