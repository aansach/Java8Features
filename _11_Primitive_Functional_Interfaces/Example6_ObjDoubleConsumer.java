package _11_Primitive_Functional_Interfaces;

import java.util.function.*;
import java.util.*;

class Employee {
    String name;
    double salary;
    
    Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }
}

class Example6_ObjDoubleConsumer {
    public static void main(String[] args) {
        ArrayList<Employee> l = new ArrayList<Employee>();
        populate(l);
        
        ObjDoubleConsumer<Employee> c = (e, d) -> e.salary = e.salary + d;
        
        for(Employee e : l) {
            c.accept(e, 500.0);
        }
        
        for(Employee e : l) {
            System.out.println("Name: " + e.name + ", Salary: " + e.salary);
        }
    }
    
    public static void populate(ArrayList<Employee> l) {
        l.add(new Employee("Anshu", 1000));
        l.add(new Employee("Sunny", 2000));
        l.add(new Employee("Bunny", 3000));
    }
}