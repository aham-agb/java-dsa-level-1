// Q-> Add the given 2 no.s by the user and print the sum in the given base.

package me.agastya.functions;

import java.util.Scanner;

public class AnyBaseAddition {

    public static int getSum(int n1, int n2, int b){
        int res = 0;
        int c = 0;      // c-> carry digit
        int i = 0;
        while(n1 > 0 || n2 > 0 || c > 0){
            int d1 = n1 % 10;
            int d2 = n2 % 10;
            n1 /= 10;
            n2 /= 10;

            int d = d1 + d2 + c;
            c = d / b;
            d = d % b;

            res = res + d*(int)Math.pow(10,i);
            i++;
        }
        return res;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter any 2 numbers: ");
        int n1 = sc.nextInt();
        int n2 = sc.nextInt();
        System.out.println("Enter the base of the given numbers: ");
        int b = sc.nextInt();

        int res = getSum(n1, n2, b);
        System.out.println("Sum of "+ n1 + " and "+ n2 + " is: "+ res);
        sc.close();

    }
}
