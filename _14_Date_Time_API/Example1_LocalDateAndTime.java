package _14_Date_Time_API;

import java.time.*;

class Example1_LocalDateAndTime {
    public static void main(String[] args) {
        LocalDate date = LocalDate.now();
        System.out.println("Current Date: " + date);
        
        LocalTime time = LocalTime.now();
        System.out.println("Current Time: " + time);
    }
}