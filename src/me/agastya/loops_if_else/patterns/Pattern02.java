/*
  Q-> PATTERN OUTPUT
      n = 5
      * * * * *
      * * * *
      * * *
      * *
      *
*/

package me.agastya.loops_if_else.patterns;

import java.util.Scanner;

public class Pattern02{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter any number: ");
        int n = sc.nextInt();

        for(int i = 1; i <= n; i++){
            for(int j = 1; j <= (n + 1 - i); j++){
                System.out.print("* ");
            }
            System.out.println();
        }

        sc.close();
    }
}


/*
  ALTERNATE CODE

  for(int i = n; i >= 1; i--){
    for(int j = 1; j <= i; j++){
      System.out.print("* ");
    }
    System.out.println();
  }
*/
