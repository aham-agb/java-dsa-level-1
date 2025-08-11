/*
  PATTERN OUTPUT
  n = 5

      *
    *   *
  *   *   *
    *   *
      *

*/

package me.agastya.loops_if_else.patterns;

import java.util.Scanner;

public class Pattern10{
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter any number: ");
        int n = sc.nextInt();

        int os = n/2;         // os-> Outer spaces
        int is = -1;          // is-> Inner spaces

        for(int i = 1; i <= n; i++){
            for(int j = 1; j <= os; j++){     //prints outer spaces
                System.out.print(" ");
            }

            System.out.print("*");            //prints stars in b/w

            for(int j = 1; j <= is; j++){       // prints inner spaces
                System.out.print(" ");
            }

            if(i > 1 && i < n)                //prints another star after inner spaces
                System.out.print("*");

            if(i <= n/2){
                os--;
                is += 2;
            } else{
                os++;
                is -= 2;
            }

            System.out.println();
        }
        sc.close();
    }
}

