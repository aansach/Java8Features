package _14_Date_Time_API;

import java.time.*;

class Example6_ZoneId {
    public static void main(String[] args) {
        // System default zone
        ZoneId zone = ZoneId.systemDefault();
        System.out.println("System Zone: " + zone);
        
        // Specific zone
        ZoneId la = ZoneId.of("America/Los_Angeles");
        ZonedDateTime zt = ZonedDateTime.now(la);
        System.out.println("LA Time: " + zt);
        
        // Other zones
        ZoneId tokyo = ZoneId.of("Asia/Tokyo");
        ZonedDateTime tokyoTime = ZonedDateTime.now(tokyo);
        System.out.println("Tokyo Time: " + tokyoTime);
    }
}