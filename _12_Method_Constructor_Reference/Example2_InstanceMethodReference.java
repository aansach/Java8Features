package _12_Method_Constructor_Reference;

interface Interf {
    public void m1(int i);
}

class Example2_InstanceMethodReference {
    public void m2(int i) {
        System.out.println("From Method Reference: " + i);
    }
    
    public static void main(String[] args) {
        // Using Lambda Expression
        Interf f1 = i -> System.out.println("From Lambda Expression: " + i);
        f1.m1(10);
        
        // Using Method Reference
        Example2_InstanceMethodReference obj = new Example2_InstanceMethodReference();
        Interf f2 = obj::m2;
        f2.m1(20);
    }
}