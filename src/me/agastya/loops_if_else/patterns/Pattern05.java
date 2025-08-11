/*
  Q-> PATTERN OUTPUT (ASSUMPTION => n = odd)
      n = 5
        *
      * * *
    * * * * *
      * * *
        *
*/

package me.agastya.loops_if_else.patterns;

import java.util.Scanner;

public class Pattern05{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter any odd number: ");
        int n = sc.nextInt();

        int st = 1;
        int sp = n/2;

        for(int i = 1; i <= n; i++){
            for(int j = 1; j <= sp; j++){
                System.out.print(" ");
            }

            for(int j = 1; j <= st; j++){
                System.out.print("*");
            }

            if(i <= n/2){
                sp--;
                st += 2;
            } else{
                sp++;
                st-=2;
            }
            System.out.println();
        }

        sc.close();
    }
}
