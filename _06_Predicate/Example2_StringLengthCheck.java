package _06_Predicate;

import java.util.function.*;

class Example2_StringLengthCheck {
    public static void main(String[] args) {
        Predicate<String> p = s -> (s.length() > 3);
        System.out.println(p.test("rvkb"));  // true
        System.out.println(p.test("rk"));    // false
    }
}