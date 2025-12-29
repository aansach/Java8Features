package _03_Lambda_Expressions_with_Collections;

import java.util.*;

class Example4_TreeMapDescending {
    public static void main(String[] args) {
        TreeMap<Integer, String> m = new TreeMap<Integer, String>((I1, I2) -> (I1 < I2) ? 1 : (I1 > I2) ? -1 : 0);
        m.put(100, "Anshu");
        m.put(600, "Sunny");
        m.put(300, "Bunny");
        m.put(200, "Chinny");
        m.put(700, "Vinny");
        m.put(400, "Pinny");
        System.out.println(m);
    }
}