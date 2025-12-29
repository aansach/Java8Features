package _09_Supplier;

import java.util.function.*;
import java.util.*;

class Example2_SystemDate {
    public static void main(String[] args) {
        Supplier<Date> s = () -> new Date();
        System.out.println(s.get());
        System.out.println(s.get());
        System.out.println(s.get());
    }
}