/*
    Q-> Find the sum of 2 given arrays and print the sum array.
    SAMPLE OUTPUT
    a = [1, 2, 4]
    b = [2, 4, 7, 8]
    sum = [2, 6, 0, 2]  // add the carry
 */

package me.agastya.functions.arrays;

import java.util.Scanner;

public class ArraySum {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of elements in 1st array: ");
        int n1 = sc.nextInt();
        System.out.println("Enter the numbers: ");
        int[] a = new int[n1];
        for(int i = 0; i < a.length; i++)
            a[i] = sc.nextInt();

        System.out.println("Enter number of elements in 2nd array: ");
        int n2 = sc.nextInt();
        System.out.println("Enter the numbers: ");
        int[] b = new int[n2];
        for(int i = 0; i < b.length; i++)
            b[i] = sc.nextInt();

        int[] sum = new int[n1 > n2 ? n1 : n2];
        int c = 0;
        int i = a.length - 1;
        int j = b.length - 1;
        int k = sum.length - 1;

        while(k >= 0){
            int d = c;
            if(i >= 0){
                d += a[i];
            }
            if(j >= 0){
                d += b[j];
            }
            c = d / 10;
            d %= 10;

            sum[k] = d;
            i--;
            j--;
            k--;
        }

        System.out.println(" Sum of given 2 arrays are: ");
        if(c != 0){
            System.out.println(c);
        }

        for(int val: sum){
            System.out.println(val);
        }

        sc.close();
    }
}
