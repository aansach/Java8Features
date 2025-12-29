package _08_Consumer;

import java.util.function.Consumer;

class Example1_BasicConsumer {
    public static void main(String[] args) {
        Consumer<String> c = s -> System.out.println(s);
        c.accept("Hello");
        c.accept("Anshu");
    }
}