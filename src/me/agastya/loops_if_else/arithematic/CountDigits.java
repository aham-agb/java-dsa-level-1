// Q-> count number of digits in a given number by user.

package me.agastya.loops_if_else.arithematic;

import java.util.Scanner;

public class CountDigits {

    public static int countDigits(int num){

        int count = 0;
        while(num > 0){
            num/=10;
            count++;
        }
        return count;
    }

    public static void main(String[] args) {
        CountDigits obj = new CountDigits();

        System.out.println("Enter any number: ");
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int n = num;

        int count = obj.countDigits(num);
        System.out.println("Number of digits in "+ n + " is: "+ count);

        sc.close();
    }
}

