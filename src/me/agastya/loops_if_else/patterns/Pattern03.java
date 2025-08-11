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

public class Pattern03{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter any number: ");
        int n = sc.nextInt();

        for(int i = 1; i <= n; i++){
            for(int j = 1; j <= n; j++){
                if(j >= n+1-i)
                    System.out.print("*");
                else
                    System.out.print(" ");
            }
            System.out.println();
        }

        sc.close();
    }
}


/*
  ALTERNATE OUTPUT

  int sp = n-1;
  int st = 1;

  // st => no.of stars, sp => no.of spaces

  for(int i = 1; i <= n; i++){
    for(int j = 1; j <= sp; j++){     // prints the no.of spaces
      System.out.print(" ");
    }

    for(int j = 1; j <= st; j++){      // prints the no.of stars
      System.out.print("*");
    }

    sp--;
    st++;
    System.out.println();
  }
*/
