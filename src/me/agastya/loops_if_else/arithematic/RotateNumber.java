/*
  Q-> Print rotated number of the given number and rotations by the user.
  + rot => last digits go in front from right to left
  - ve => front digits go in last place from left to right
*/


package me.agastya.loops_if_else.arithematic;

import java.util.Scanner;

public class RotateNumber{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int num = sc.nextInt();
        sc.nextLine();
        System.out.println("Enter number of rotations(- or +): ");
        int rot = sc.nextInt();

        int count = CountDigits.countDigits(num);

        if(rot < 0){            // for Negative rotations
            int x = rot % count;
            rot = x + count;
        }

        rot %= count;

        int n = num;
        int rotNum = num;

        for(int i = 0; i < rot; i++){
            int dig = n % 10;
            n /= 10;
            rotNum  = (dig * 10000) + n;
            n = rotNum;
        }
        System.out.println(num + " after " + rot + " rotations is: " + rotNum);

        sc.close();

    }
}
