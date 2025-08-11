// Q-> Convert given decimal no. into the given base no.

package me.agastya.functions;

import java.util.Scanner;

public class DecimaltoBase{

    public static int dectoBase(int n, int b){
        int conv = 0;
        for(int  i = 0; n != 0; i++){
            int q = n / b;
            int r = n % b;
            int dig = r * (int)Math.pow(10, i);
            conv = conv + dig;
            n = q;
        }
        return conv;
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter any decimal number: ");
        int n = sc.nextInt();
        System.out.println("Enter the base: ");
        int b = sc.nextInt();
        System.out.println(dectoBase(n , b));

        sc.close();
    }
}
