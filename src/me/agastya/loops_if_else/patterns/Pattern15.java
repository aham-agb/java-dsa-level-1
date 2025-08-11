/*
  PATTERN OUTPUT
  n = 5

      1
    2 3 2
  3 4 5 4 3
    2 3 2
      1

*/

package me.agastya.loops_if_else.patterns;

import java.util.Scanner;

public class Pattern15{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter any number: ");
        int n = sc.nextInt();

        int sp = 2;
        int st = 1;

        for(int i = 1, count = 1; i <= n; i++){
            for(int j = 1; j <= sp; j++){
                System.out.print("\t");
            }

            for(int j = 1, k = count; j <= st; j++){
                System.out.print(k + "\t");
                if(j <= st/2){
                    k++;
                } else{
                    k--;
                }
            }


            if(i <= n/2){
                sp--;
                st += 2;
                count++;
            } else{
                sp++;
                st -= 2;
                count--;
            }
            System.out.println();
        }


        sc.close();
    }
}
