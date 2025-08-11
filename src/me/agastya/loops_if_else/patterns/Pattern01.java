/*
  Q-> PATTERN OUTPUT
      n = 5
      *
      * *
      * * *
      * * * *
      * * * * *
*/

package me.agastya.loops_if_else.patterns;

import java.util.Scanner;

public class Pattern01{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter any number: ");
        int n = sc.nextInt();

        for(int i = 0; i < n; i++){     // for rows
            for(int j = 0; j <= i; j++){    // for columns
                System.out.print("* ");
            }
            System.out.println();
        }


        sc.close();
    }
}
