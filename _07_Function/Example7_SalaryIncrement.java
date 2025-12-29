package _07_Function;

import java.util.function.*;
import java.util.*;

class Employee {
    String name;
    double salary;
    
    Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }
    
    public String toString() {
        return name + ":" + salary;
    }
}

class Example7_SalaryIncrement {
    public static void main(String[] args) {
        ArrayList<Employee> l = new ArrayList<Employee>();
        populate(l);
        
        System.out.println("Before Increment: " + l);
        
        Predicate<Employee> p = e -> e.salary < 3500;
        Function<Employee, Employee> f = e -> {
            e.salary = e.salary + 477;
            return e;
        };
        
        ArrayList<Employee> l2 = new ArrayList<Employee>();
        for(Employee e : l) {
            if(p.test(e)) {
                l2.add(f.apply(e));
            }
        }
        
        System.out.println("After Increment: " + l);
        System.out.println("Incremented employees: " + l2);
    }
    
    public static void populate(ArrayList<Employee> l) {
        l.add(new Employee("Sunny", 1000));
        l.add(new Employee("Bunny", 2000));
        l.add(new Employee("Chinny", 3000));
        l.add(new Employee("Pinny", 4000));
        l.add(new Employee("Vinny", 5000));
        l.add(new Employee("Anshu", 10000));
    }
}