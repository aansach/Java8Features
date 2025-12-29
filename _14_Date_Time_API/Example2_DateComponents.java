package _14_Date_Time_API;

import java.time.*;

class Example2_DateComponents {
    public static void main(String[] args) {
        LocalDate date = LocalDate.now();
        System.out.println("Current Date: " + date);
        
        int dd = date.getDayOfMonth();
        int mm = date.getMonthValue();
        int yy = date.getYear();
        
        System.out.println(dd + "..." + mm + "..." + yy);
        System.out.printf("%d-%d-%d\n", dd, mm, yy);
    }
}