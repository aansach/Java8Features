package _08_Consumer;

import java.util.function.*;

class Movie {
    String name;
    String result;
    
    Movie(String name, String result) {
        this.name = name;
        this.result = result;
    }
}

class Example4_ConsumerChaining {
    public static void main(String[] args) {
        Consumer<Movie> c1 = m -> 
            System.out.println("Movie: " + m.name + " is ready to release");
        
        Consumer<Movie> c2 = m -> 
            System.out.println("Movie: " + m.name + " is just Released and it is: " + m.result);
        
        Consumer<Movie> c3 = m -> 
            System.out.println("Movie: " + m.name + " information storing in database");
        
        Consumer<Movie> chainedC = c1.andThen(c2).andThen(c3);
        
        Movie m1 = new Movie("Bahubali", "Hit");
        chainedC.accept(m1);
        
        System.out.println();
        
        Movie m2 = new Movie("Spider", "Flop");
        chainedC.accept(m2);
    }
}