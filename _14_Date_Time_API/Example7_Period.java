package _14_Date_Time_API;

import java.time.*;

class Example7_Period {
    public static void main(String[] args) {
        LocalDate today = LocalDate.now();
        LocalDate birthday = LocalDate.of(1989, 6, 15);
        
        Period p = Period.between(birthday, today);
        
        System.out.printf("Age is %d years %d months %d days\n", 
                         p.getYears(), p.getMonths(), p.getDays());
    }
}