// Q-> Check whether the given triplets are Pythagoras triplets or not.

package me.agastya.loops_if_else.arithematic;

import java.util.Scanner;

public class PythagorasTriplets{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter any 3 numbers: ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        if(a > b && a > c)
            if(a*a == (b*b + c*c))
                System.out.println("Given numbers are Pythagoras triplets.");
            else
                System.out.println("Given numbers are not Pythagoras triplets.");
        else if(b > c)
            if(b*b == (a*a + c*c))
                System.out.println("Given numbers are Pythagoras triplets.");
            else
                System.out.println("Given numbers are not Pythagoras triplets.");
        else
        if(c*c == (a*a + b*b))
            System.out.println("Given numbers are Pythagoras triplets.");
        else
            System.out.println("Given numbers are not Pythagoras triplets.");

        sc.close();
    }
}
