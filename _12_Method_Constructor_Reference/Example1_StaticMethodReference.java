package _12_Method_Constructor_Reference;

class Example1_StaticMethodReference {
    public static void m1() {
        for(int i = 0; i <= 10; i++) {
            System.out.println("Child Thread");
        }
    }
    
    public static void main(String[] args) {
        // Using Lambda Expression
        Runnable r1 = () -> {
            for(int i = 0; i <= 10; i++) {
                System.out.println("Child Thread");
            }
        };
        
        // Using Method Reference
        Runnable r2 = Example1_StaticMethodReference::m1;
        Thread t = new Thread(r2);
        t.start();
        
        for(int i = 0; i <= 10; i++) {
            System.out.println("Main Thread");
        }
    }
}
