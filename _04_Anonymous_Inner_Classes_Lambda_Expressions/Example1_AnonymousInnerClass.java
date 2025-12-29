package _04_Anonymous_Inner_Classes_Lambda_Expressions;

class Example1_AnonymousInnerClass {
    public static void main(String[] args) {
        Thread t = new Thread(new Runnable() {
            public void run() {
                for(int i=0; i<10; i++) {
                    System.out.println("Child Thread");
                }
            }
        });
        t.start();
        for(int i=0; i<10; i++)
            System.out.println("Main thread");
    }
}