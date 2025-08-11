/*
  PATTERN OUTPUT
  Print table of any number no. given by the user
  x * 1 = x
  x * 2 = 2x
  .
  .
  .
  x * 10 = 10x
*/

package me.agastya.loops_if_else.patterns;

import java.util.Scanner;

public class Pattern14{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter any number: ");
        int n = sc.nextInt();

        for(int i = 1; i <= 10; i++){
            System.out.println(n + " * " + i + " = " + n*i);
        }

        sc.close();
    }
}
