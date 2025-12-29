package _14_Date_Time_API;

import java.time.*;

class Example4_LocalDateTime {
    public static void main(String[] args) {
        LocalDateTime dt = LocalDateTime.now();
        System.out.println("Current DateTime: " + dt);
        
        // Create specific date and time
        LocalDateTime dt1 = LocalDateTime.of(1995, Month.APRIL, 28, 12, 45);
        System.out.println("Specific DateTime: " + dt1);
        
        // Using numeric month
        LocalDateTime dt2 = LocalDateTime.of(1995, 4, 28, 12, 45);
        System.out.println("Specific DateTime: " + dt2);
    }
}