package _11_Primitive_Functional_Interfaces;

import java.util.function.*;

class Example7_IntSupplier {
    public static void main(String[] args) {
        IntSupplier s = () -> (int)(Math.random() * 10);
        String otp = "";
        for(int i = 0; i < 6; i++) {
            otp = otp + s.getAsInt();
        }
        System.out.println("The 6 digit OTP: " + otp);
    }
}