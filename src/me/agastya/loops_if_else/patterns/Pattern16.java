/*
  PATTERN OUTPUT
  n = 4

  1           1
  1 2       2 1
  1 2 3   3 2 1
  1 2 3 4 3 2 1

*/

package me.agastya.loops_if_else.patterns;

import java.util.Scanner;

public class Pattern16{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter any number: ");
        int n = sc.nextInt();

        int isp = 2*n - 3;
        int st = 1;

        //this loop prints the no.s before inner spaces
        for(int i = 1; i <= n; i++){
            int val = 1;
            for(int j = 1; j <= st; j++){
                System.out.print(val + "\t");
                val++;
            }


            // this loop prints the inner spaces
            for(int j = 1; j <= isp; j++){
                System.out.print("\t");
            }


            // this loop prints the no.s after inner spaces
            if(i == n){     // condition to avoid printing extra value in last row
                st--;
                val--;
            }
            for(int j = 1; j <= st; j++){
                val--;
                System.out.print(val + "\t");
            }

            if(i < n){
                isp -= 2;
                st++;
            }
            System.out.println();
        }
        sc.close();
    }
}
