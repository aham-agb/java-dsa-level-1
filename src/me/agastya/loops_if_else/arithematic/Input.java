// Q -> Print name, numbers starting from 1 to the given input number.

package me.agastya.loops_if_else.arithematic;

import java.util.Scanner;

public class Input{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number: ");
        int n= sc.nextInt();
        sc.nextLine();

        System.out.println("Enter your name: ");
        String name = sc.nextLine();
        System.out.println("Hello "+name);

        for(int i= 1; i<=n; i++){
            System.out.println(i);
        }

        sc.close();
    }
}
