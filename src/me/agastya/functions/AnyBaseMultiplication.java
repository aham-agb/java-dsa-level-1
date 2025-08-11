// Q-> Multiply the given 2 no.s by the user and print the product in the given base.

package me.agastya.functions;

import java.util.Scanner;

public class AnyBaseMultiplication {

    public static int getProduct(int n1, int n2, int b){
        int res = 0;
        int c = 0;      // c-> carry digit
        int i = 0;
        while(n2 > 0){
            int d2 = n2 % 10;
            n2 /= 10;

            int sprd = getProductWithSingleDigit(n1, b, d2);        // sprd -> Single Product
            res = AnyBaseAddition.getSum(res, sprd * (int)Math.pow(10,i), b);
        }
        return res;
    }

    public static int getProductWithSingleDigit(int n1, int b, int d2){
        int res = 0;

        int c = 0;
        int i = 0;
        while(n1 > 0 || c > 0){
            int d1 = n1 % 10;
            n1 /= 10;

            int d = d1*d2 + c;
            c = d / b;
            d = d % b;

            res = res + d*(int)Math.pow(10, i);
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

        int res = getProduct(n1, n2, b);
        System.out.println("Sum of "+ n1 + " and "+ n2 + " is: "+ res);
        sc.close();

    }
}

