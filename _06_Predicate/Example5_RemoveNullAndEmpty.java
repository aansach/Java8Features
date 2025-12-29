package _06_Predicate;

import java.util.function.*;
import java.util.*;

class Example5_RemoveNullAndEmpty {
    public static void main(String[] args) {
        String[] names = {"Anshu", "", null, "Ravi", "", "Shiva", null};
        Predicate<String> p = s -> s != null && s.length() != 0;
        
        ArrayList<String> list = new ArrayList<String>();
        for(String s : names) {
            if(p.test(s)) {
                list.add(s);
            }
        }
        System.out.println("Valid Names: " + list);
    }
}