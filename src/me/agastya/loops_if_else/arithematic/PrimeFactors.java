// Q-> Print prime factors of a given number by user.

package me.agastya.loops_if_else.arithematic;

import java.util.Scanner;

public class PrimeFactors{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter any number: ");
        int n = sc.nextInt();

        System.out.print("Prime Factors of " + n + " is: ");

        int i = 2;
        while(n != 1){
            if(n % i == 0){
                System.out.print(i + " ");
                n /= i;
            }
            else
                i++;
        }

        sc.close();
    }
}
