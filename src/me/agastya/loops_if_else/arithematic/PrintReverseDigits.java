//Q-> print digits in reverse order of a given number by user.

package me.agastya.loops_if_else.arithematic;

import java.util.Scanner;

public class PrintReverseDigits {

    private void printReverse(int num){
        int dig;
        while(num > 0){
            dig = num%10;
            System.out.println(dig);
            num/=10;
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter any number: ");
        int num = sc.nextInt();

        PrintReverseDigits obj = new PrintReverseDigits();
        obj.printReverse(num);

        sc.close();
    }
}
