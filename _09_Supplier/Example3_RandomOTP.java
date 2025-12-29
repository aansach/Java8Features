package _09_Supplier;

import java.util.function.*;

class Example3_RandomOTP {
    public static void main(String[] args) {
        Supplier<String> otps = () -> {
            String otp = "";
            for(int i = 1; i <= 6; i++) {
                otp = otp + (int)(Math.random() * 10);
            }
            return otp;
        };
        
        System.out.println(otps.get());
        System.out.println(otps.get());
        System.out.println(otps.get());
        System.out.println(otps.get());
    }
}