package com.pluralsight;

public class App {
    public static void main(String[] args) {
        System.out.println("DB_PASSWORD set: " + (System.getenv("DB_PASSWORD") != null));
        String password = System.getenv("DB_PASSWORD");
//        System.out.println(password);


//        if(password)
    }
}
