/*
  PATTERN OUTPUT
  n = 5

  *        *
    *   *
      *
    *   *
  *       *

*/

package me.agastya.loops_if_else.patterns;

import java.util.Scanner;

public class Pattern09{
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter any number: ");
        int n = sc.nextInt();

        for(int i = 1; i <= n; i++){
            for(int j = 1; j <= n; j++){
                if((i == j) || (i+j == n+1))
                    System.out.print("*");
                else
                    System.out.print(" ");
            }
            System.out.println();
        }
        sc.close();
    }
}
