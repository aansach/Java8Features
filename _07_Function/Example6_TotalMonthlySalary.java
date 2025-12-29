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

class Example6_TotalMonthlySalary {
    public static void main(String[] args) {
        ArrayList<Employee> l = new ArrayList<Employee>();
        populate(l);
        
        Function<ArrayList<Employee>, Double> f = l1 -> {
            double total = 0;
            for(Employee e : l1) {
                total = total + e.salary;
            }
            return total;
        };
        
        System.out.println("Total salary: " + f.apply(l));
    }
    
    public static void populate(ArrayList<Employee> l) {
        l.add(new Employee("Sunny", 1000));
        l.add(new Employee("Bunny", 2000));
        l.add(new Employee("Chinny", 3000));
        l.add(new Employee("Pinny", 4000));
        l.add(new Employee("Vinny", 5000));
    }
}