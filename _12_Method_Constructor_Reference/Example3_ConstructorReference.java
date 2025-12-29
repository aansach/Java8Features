package _12_Method_Constructor_Reference;

class Sample {
    private String s;
    
    Sample(String s) {
        this.s = s;
        System.out.println("Constructor Executed: " + s);
    }
}

interface Interf1 {
    public Sample get(String s);
}

class Example3_ConstructorReference {
    public static void main(String[] args) {
        // Using Lambda Expression
        Interf1 f1 = s -> new Sample(s);
        f1.get("From Lambda Expression");
        
        // Using Constructor Reference
        Interf1 f2 = Sample::new;
        f2.get("From Constructor Reference");
    }
}