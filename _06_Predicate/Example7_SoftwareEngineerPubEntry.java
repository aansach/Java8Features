package _06_Predicate;

import java.util.function.*;

class SoftwareEngineer {
    String name;
    int age;
    boolean isHavingGf;
    
    SoftwareEngineer(String name, int age, boolean isHavingGf) {
        this.name = name;
        this.age = age;
        this.isHavingGf = isHavingGf;
    }
    
    public String toString() {
        return name;
    }
}

class Example7_SoftwareEngineerPubEntry {
    public static void main(String[] args) {
        SoftwareEngineer[] list = {
            new SoftwareEngineer("Anshu", 60, false),
            new SoftwareEngineer("Sunil", 25, true),
            new SoftwareEngineer("Sayan", 26, true),
            new SoftwareEngineer("Subbu", 28, false),
            new SoftwareEngineer("Ravi", 17, true)
        };
        
        Predicate<SoftwareEngineer> allowed = se -> se.age >= 18 && se.isHavingGf;
        
        System.out.println("Allowed members:");
        for(SoftwareEngineer se : list) {
            if(allowed.test(se)) {
                System.out.println(se);
            }
        }
    }
}
