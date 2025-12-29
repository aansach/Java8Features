package _06_Predicate;

import java.util.function.*;
import java.util.*;

class User {
    String username;
    String pwd;
    
    User(String username, String pwd) {
        this.username = username;
        this.pwd = pwd;
    }
}

class Example6_UserAuthentication {
    public static void main(String[] args) {
        Predicate<User> p = u -> u.username.equals("anshu") && u.pwd.equals("java");
        
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter User Name:");
        String username = sc.next();
        System.out.println("Enter Password:");
        String pwd = sc.next();
        
        User user = new User(username, pwd);
        if(p.test(user)) {
            System.out.println("Valid user");
        } else {
            System.out.println("Invalid user");
        }
        sc.close();
    }
}