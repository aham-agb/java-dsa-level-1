// Q-> Convert given no. of any base into its corresponding decimal no.

package me.agastya.functions;

import java.util.Scanner;

public class BasetoDecimal{
    public static int basetoDec(int n, int b){
        int conv = 0;
        for(int i = 0; n != 0; i++){
            int q = n / 10;
            int r = n % 10;
            int dig = r * (int)Math.pow(b, i);
            conv += dig;
            n = q;
        }
        return conv;
    }


    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter any number: ");
        int n = sc.nextInt();
        System.out.println("Enter the base of the number: ");
        int b = sc.nextInt();
        System.out.println(basetoDec(n, b));

        sc.close();
    }
}
