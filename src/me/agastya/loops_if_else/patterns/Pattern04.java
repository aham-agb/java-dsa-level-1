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

public class Pattern04{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter any number: ");
        int n = sc.nextInt();


        int st = n;
        int sp = 0;
        for(int i = 1; i <= n; i++){
            for(int j = 1; j <= sp; j++){
                System.out.print(" ");          // prints the no.of spaces
            }

            for(int j = 1; j <= st; j++){
                System.out.print("*");         // prints the no.of stars
            }

            sp++;
            st--;
            System.out.println();
        }

        sc.close();
    }
}
