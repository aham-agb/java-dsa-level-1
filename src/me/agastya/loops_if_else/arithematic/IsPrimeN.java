// Q -> check prime numbers given between a range of numbers(including the range) by the user.

package me.agastya.loops_if_else.arithematic;

import java.util.Scanner;

public class IsPrimeN {

    public void checkIsPrimeN(int low, int high){
        for(int i = low; i <= high; i++){
            int j;
            for(j = 2; j < i; j++){
                if(i % j == 0)        // i is not prime
                    break;
            }
            if(j == i)
                System.out.println(i + " is prime.");
            else
                System.out.println(i + " is not prime.");
        }
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter starting number: ");
        int low = sc.nextInt();

        System.out.println("Enter last/ending number: ");
        int high = sc.nextInt();

        IsPrimeN obj = new IsPrimeN();
        obj.checkIsPrimeN(low, high);

        sc.close();
    }
}
