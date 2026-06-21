package com.devops;

import java.util.Scanner;

public class App {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String p = sc.next();

        boolean n = false, s = false;

        for (char c : p.toCharArray()) {
            if (Character.isDigit(c))
                n = true;
            else if (!Character.isLetter(c))
                s = true;
        }

        if (p.length() >= 6 && n && s)
            System.out.println("Valid");
        else
            System.out.println("Not valid");

        
    }
}
