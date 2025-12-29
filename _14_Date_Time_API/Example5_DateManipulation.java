package _14_Date_Time_API;

import java.time.*;

class Example5_DateManipulation {
    public static void main(String[] args) {
        LocalDateTime dt = LocalDateTime.now();
        System.out.println("Current DateTime: " + dt);
        
        System.out.println("After 6 months: " + dt.plusMonths(6));
        System.out.println("Before 6 months: " + dt.minusMonths(6));
        
        System.out.println("After 10 days: " + dt.plusDays(10));
        System.out.println("Before 10 days: " + dt.minusDays(10));
        
        System.out.println("After 5 years: " + dt.plusYears(5));
    }
}