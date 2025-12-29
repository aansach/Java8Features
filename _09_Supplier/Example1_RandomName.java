package _09_Supplier;

import java.util.function.Supplier;

class Example1_RandomName {
    public static void main(String[] args) {
        Supplier<String> s = () -> {
            String[] names = {"Sunny", "Bunny", "Chinny", "Pinny"};
            int x = (int)(Math.random() * 4);
            return names[x];
        };
        
        System.out.println(s.get());
        System.out.println(s.get());
        System.out.println(s.get());
    }
}