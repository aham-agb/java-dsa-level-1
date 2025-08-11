/*  Q -> check prime no. input from user, also take no.of times to take input
from user to check different no.s are prime or not
*/

package me.agastya.loops_if_else.arithematic;

import java.util.Scanner;

public class IsPrime {

    public boolean checkIsPrime(int num){
        int i;
        for(i = 2; i < num ; i++){
            if(num % i == 0)  //remainder is zero, hence num is not prime.
                break;
        }
        if(i == num)
            return true;
        else
            return false;

    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number of times to check: ");
        int t = sc.nextInt();

        IsPrime obj = new IsPrime();

        for(int i = 1; i <= t; i++){
            System.out.println("Enter a number to check: ");
            int num = sc.nextInt();


            if(obj.checkIsPrime(num)){
                System.out.println(num + " is prime.");
            }
            else{
                System.out.println(num + " is not prime.");
            }
        }
        sc.close();

    }
}

/*
 * ANOTHER CONCEPT TO CHECK PRIME(WITH LSS TIME COMPLEXITY)
 *
 *
 * int count = 0;
 * for(int i = 2; i*i <= num; i++){
 *  if(num % i == o){
 *    count++;
 *    break;
 *  }
 * }
 * if(count == 0)
 *  return true;
 * else
 *  return false;
 */

