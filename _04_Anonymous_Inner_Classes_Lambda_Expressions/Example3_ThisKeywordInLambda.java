package _04_Anonymous_Inner_Classes_Lambda_Expressions;

interface Interf {
    public void m1();
}

class Example3_ThisKeywordInLambda {
    int x = 777;
    
    public void m2() {
        Interf i = () -> {
            int x = 888;
            System.out.println(x);        // 888
            System.out.println(this.x);   // 777
        };
        i.m1();
    }
    
    public static void main(String[] args) {
        Example3_ThisKeywordInLambda t = new Example3_ThisKeywordInLambda();
        t.m2();
    }
}
