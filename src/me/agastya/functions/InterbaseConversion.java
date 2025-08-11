package me.agastya.functions;

import java.util.Scanner;

public class InterbaseConversion{
    public static int interbaseConversion(int n, int b1, int b2){
        int conv;
        n = BasetoDecimal.basetoDec(n, b1);     //Step-1: convert given base no. into decimal no.
        conv = DecimaltoBase.dectoBase(n, b2);    //Step-2: convert decimal no. into required base no.
        return conv;
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter any number: ");
        int n = sc.nextInt();
        System.out.println("Enter the base of the number: ");
        int b1 = sc.nextInt();
        System.out.println("Enter the base in which the number is to be converted: ");
        int b2 = sc.nextInt();

        System.out.println(interbaseConversion(n, b1, b2));

        sc.close();

    }
}
