// Q-> Subtract the given 2 no.s by the user and print the diff in the given base.

package me.agastya.functions;

import java.util.Scanner;

public class AnyBaseSubtraction {

    public static int getDiff(int n1, int n2, int b){
        int res = 0;
        int c = 0;      // c-> if d2 < d1 => then we borrow i.e, c = -1, otherwise c = 0 (if d2 > d1)
        int i = 0;
        while(n2 > 0){
            int d1 = n1 % 10;
            int d2 = n2 % 10;
            n1 /= 10;
            n2 /= 10;

            int d = 0;
            d2 = d2 + c;

            if(d2 >= d1){
                c = 0;
                d = d2 - d1;
            } else{
                c = -1;
                d = d2 + b - d1;
            }

            res = res + d*(int)Math.pow(10,i);
            i++;
        }
        return res;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter small number: ");
        int n1 = sc.nextInt();
        System.out.println("Enter big number: ");
        int n2 = sc.nextInt();
        System.out.println("Enter the base of the given numbers: ");
        int b = sc.nextInt();

        int res = getDiff(n1, n2, b);
        System.out.println("Difference of "+ n1 + " and "+ n2 + " is: "+ res);
        sc.close();

    }
}
