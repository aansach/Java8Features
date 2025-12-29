package _04_Anonymous_Inner_Classes_Lambda_Expressions;

class Example2_LambdaExpression {
    public static void main(String[] args) {
        Thread t = new Thread(() -> {
            for(int i=0; i<10; i++) {
                System.out.println("Child Thread");
            }
        });
        t.start();
        for(int i=0; i<10; i++) {
            System.out.println("Main Thread");
        }
    }
}