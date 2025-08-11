// Q-> print digits from left to right of a given number by user.

package me.agastya.loops_if_else.arithematic;

import java.util.Scanner;

public class PrintLeftToRight{
    private void printDigitsLtoR(int num){

        CountDigits obj2 = new CountDigits();       //countDigits function is used and called from different class.
        int count = obj2.countDigits(num);
        int dig, x;


        /*NOTE - int he while loop condn, we have to put count>0 not num>0 bcz it will not print number input of 10/100/1000/...so on*/

        while(count>0){
            if(count == 1){
                System.out.println(num);
                break;
            }
            else
            {
                x = (int)Math.pow(10, (count-1));
                dig = num/x;
                num = num%x;
                System.out.println(dig);
                count--;
            }
        }
    }
    public static void main(String[] args){
        PrintLeftToRight obj1 = new PrintLeftToRight();

        System.out.println("Enter any number: ");
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();

        obj1.printDigitsLtoR(num);
        sc.close();
    }
}

