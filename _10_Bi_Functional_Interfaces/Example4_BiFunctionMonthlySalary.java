package _10_Bi_Functional_Interfaces;

import java.util.function.*;

class Employee {
    int eno;
    String name;
    double dailyWage;
    
    Employee(int eno, String name, double dailyWage) {
        this.eno = eno;
        this.name = name;
        this.dailyWage = dailyWage;
    }
}

class TimeSheet {
    int eno;
    int days;
    
    TimeSheet(int eno, int days) {
        this.eno = eno;
        this.days = days;
    }
}

class Example4_BiFunctionMonthlySalary {
    public static void main(String[] args) {
        BiFunction<Employee, TimeSheet, Double> f = 
            (e, t) -> e.dailyWage * t.days;
        
        Employee e = new Employee(101, "Anshu", 1500);
        TimeSheet t = new TimeSheet(101, 25);
        
        System.out.println("Employee Monthly Salary: " + f.apply(e, t));
    }
}