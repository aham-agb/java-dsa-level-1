/*
Q->  Print the difference of max and min values of the given array of no.s
        span - > max - min
*/

package me.agastya.functions.arrays;

import java.util.Scanner;

public class PrintSpan {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter any value of n: ");
        int n = sc.nextInt();
        System.out.println("Enter the numbers: ");
        int[] num = new int[n];
        for(int i = 0; i < n; i++){
            num[i] = sc.nextInt();
        }

        int min = num[0];
        int max = num[0];

        for(int i = 0; i < num.length; i++){
            if(num[i] < min)
                min = num[i];
            else if(num[i] > max)
                max = num[i];
        }
//        System.out.println(max + " + " + min);
        int span = max - min;
        System.out.println("Span of the given numbers is: " + span);

        sc.close();
    }

}
