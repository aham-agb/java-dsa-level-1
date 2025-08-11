/*
  PATTERN OUTPUT
  n = 4 (No.s printed in Fibonacci sequence)

  0
  1 1
  2 3 5
  8 13 21 34

*/

package me.agastya.loops_if_else.patterns;

import java.util.Scanner;

public class Pattern12{

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter any number: ");
        int n = sc.nextInt();

        int a = 0, b = 1, sum;

        for(int i = 1; i <= n; i++){
            for(int j = 1; j <= i; j++){

                //printing Fibonacci no.s

                System.out.print(a + "\t");
                sum = a + b;
                a = b;
                b = sum;
            }
            System.out.println();
        }
        sc.close();
    }
}

