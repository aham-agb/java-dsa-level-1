/*Q-> find the inverse of a given number.
      Concept of Inverse of a number -> interchange the values of digits with their corresponding positions
      eg - 1324 -> 4 on 1st pos, 2 on 2nd pos, 3 on 3rd pos, 1 on 4th pos
           inverse of 1324 -> 1 on 4rd pos, 2 on 2nd pos, 3 on 3st pos, 4 on 1st pos = 1324
*/

package me.agastya.loops_if_else.arithematic;

import java.util.Scanner;

public class PrintInverseNumber {

    private int isValidNumber(int num, int count){
        int dig;
        while(num > 0){
            dig = num % 10;
            if(dig>count || dig == 0)
            {
                return 0;
            }
            num/=10;
        }
        return 1;
    }

    private void printInverse(int num, int count){

        int max_pos = 0,dig,inv = 0, pow = count-1;

        for(int n = num ;count > 0; count--, n = num){             // Traverse through given number
            int div = (int)Math.pow(10, pow);

            for(int i = pow+1; i>0; i--){                  // Find the position of the max digit in number
                dig = n/div;
                if(dig == count){
                    max_pos = i;
                    break;
                }
                else{
                    n %= div;
                }
                div/=10;
            }
            inv = inv*10 + max_pos;
        }
        System.out.println("Inverse of "+ num + " is: "+ inv);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a valid number: ");
        int num = sc.nextInt();

        //ckecking if input number is valid or not

        CountDigits obj1 = new CountDigits();
        int count = obj1.countDigits(num);

        PrintInverseNumber obj2 = new PrintInverseNumber();
        int res = obj2.isValidNumber(num, count);

        if(res == 0)
            System.out.println("Invalid input number :(");
        else
            obj2.printInverse(num, count);

        sc.close();
    }
}



/*
ALTERNATIVE METHOD
Scanner sc = new Scanner(System.in);
int n = sc.nextInt();

int inv = 0;
int op = 1;

while(n != 0){             //inv = inverted number, od/id = original/inverted digit, op/ip = original/inverted pos
  int od = n % 10;
  int ip = od;
  int id = op;

  inv = inv + id * (int)Math.pow(10,ip - 1);

  n/= 10;
  op++;
}

System.out.println(inv);
*/

