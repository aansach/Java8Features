package _11_Primitive_Functional_Interfaces;

import java.util.function.*;

class Example4_IntToDoubleFunction {
    public static void main(String[] args) {
        IntToDoubleFunction f = i -> Math.sqrt(i);
        System.out.println(f.applyAsDouble(9));  // 3.0
    }
}