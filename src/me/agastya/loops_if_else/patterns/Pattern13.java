/*
  PATTERN OUTPUT
  n = 6

  1
  1   1
  1   2   1
  1   3   3   1
  1   4   6   4   1
  1   5   10  10  5   1

*/

/*
  Here, concept of numbers pattern is - nC0 is equal to nC1

  Hence, we use a formula:- nCk+1 = nCk * (n-k)/ (k+1)
*/

package me.agastya.loops_if_else.patterns;

import java.util.Scanner;

public class Pattern13{

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter any number: ");
        int n = sc.nextInt();


        for(int i = 0; i < n; i++){
            int iCj = 1;
            for(int j = 0; j <= i; j++){
                System.out.print(iCj + "\t");
                int iCjp1 = iCj * (i - j)/ (j + 1);     //iCjp1 => iCj+1
                iCj = iCjp1;
            }
            System.out.println();
        }
        sc.close();
    }
}
