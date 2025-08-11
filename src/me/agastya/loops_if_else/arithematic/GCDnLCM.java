// Q-> Print GCD/HCF and LCM of any 2 numbers given by the user.

package me.agastya.loops_if_else.arithematic;

import java.util.Scanner;

public class GCDnLCM{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter any 2 numbers: ");
        int num1 = sc.nextInt();
        int num2 = sc.nextInt();
        //GCD
        int gcd = 1;
        for(int i = 1; i <= ((num1<num2)?num1:num2); i++){
            if(num1 % i == 0 && num2 % i == 0){
                gcd = i;
            }
        }
        System.out.println("GCD of "+ num1 + " and " + num2 + " is: " + gcd);

        //LCM
        int lcm = (num1 * num2)/gcd;
        System.out.println("LCM of "+ num1 + " and " + num2 + " is: " + lcm);

        sc.close();
    }
}
