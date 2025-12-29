package _06_Predicate;

import java.util.function.*;

class Example4_NamesStartingWithK {
    public static void main(String[] args) {
        String[] names = {"Sunny", "Kajal", "Mallika", "Katrina", "Kareena"};
        Predicate<String> startsWithK = s -> s.charAt(0) == 'K';
        
        System.out.println("Names starting with K:");
        for(String s : names) {
            if(startsWithK.test(s)) {
                System.out.println(s);
            }
        }
    }
}