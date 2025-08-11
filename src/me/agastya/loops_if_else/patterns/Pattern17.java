/*
  PATTERN OUTPUT
  n = 5 (odd input)
  (Arrow representation)

      *
      * *
  * * * * *
       * *
       *

*/

package me.agastya.loops_if_else.patterns;

import java.util.Scanner;

public class Pattern17{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter any number: ");
        int n = sc.nextInt();

        int st = 1;
        int sp = 2;

        for(int i = 1; i <= n; i++){
            if(i == n/2+1){       // for middle row, print stars
                for(int j = 1; j <= sp; j++){
                    System.out.print("*\t");
                }
            } else{             //otherwise print spaces
                for(int j = 1; j <= sp; j++){
                    System.out.print("\t");
                }
            }

            // prints stars
            for(int j = 1; j <= st; j++){
                System.out.print("*\t");
            }

            if(i <= n/2){
                st++;
            } else{
                st--;
            }

            System.out.println();
        }


        sc.close();
    }
}
