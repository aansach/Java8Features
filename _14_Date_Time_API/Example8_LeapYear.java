package _14_Date_Time_API;

import java.time.*;

class Example8_LeapYear {
    public static void main(String[] args) {
        int n = Integer.parseInt(args[0]);
        Year y = Year.of(n);
        
        if(y.isLeap()) {
            System.out.printf("%d is a Leap year\n", n);
        } else {
            System.out.printf("%d is not a Leap year\n", n);
        }
    }
}