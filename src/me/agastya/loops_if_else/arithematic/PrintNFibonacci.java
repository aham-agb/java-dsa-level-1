// Q -> Print N Fibonnaci numbers given by the user.

package me.agastya.loops_if_else.arithematic;

import java.util.Scanner;

public class PrintNFibonacci {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number : ");
        int n = sc.nextInt();

        int a = 0, b = 1, sum;

        for(int i = 1; i <= n; i++){
            System.out.println(a);
            sum = a+b;
            a = b;
            b = sum;
        }

        sc.close();
    }
}

