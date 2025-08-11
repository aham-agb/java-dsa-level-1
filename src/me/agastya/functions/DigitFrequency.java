//  Q-> Count no.of times a digit occurs in a given number.

package me.agastya.functions;

import java.util.Scanner;

public class DigitFrequency{

    public static void digitFrequency(int n, int dig){
        int num = n;
        int count = 0;
        while(num != 0){
            if(dig == num%10)
                count++;
            num /= 10;
        }
        if(count != 0)
            System.out.println("Frequency of " + dig + " = " + count);
        else
            System.out.println(dig + " is not present in the given number " + n);
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter any number: ");
        int n = sc.nextInt();
        System.out.println("Enter the digit you want to check: ");
        int dig = sc.nextInt();

        digitFrequency(n, dig);

        sc.close();
    }
}
