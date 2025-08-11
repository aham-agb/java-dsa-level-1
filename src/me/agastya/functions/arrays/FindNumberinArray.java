// Q-> Find the given no. is present in the given array of no.s and print its location.

package me.agastya.functions.arrays;

import java.util.Scanner;

public class FindNumberinArray {

    public static int checkInArray(int x, int[] nums){
        int pos;
        for(int i = 0; i < nums.length; i++){
            if(nums[i] == x){
                pos = i;
                return pos;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter value of n: ");
        int n = sc.nextInt();

        int[] nums = new int[n];

        System.out.println("Enter the numbers: ");
        for(int i = 0; i < nums.length; i++){
            nums[i] = sc.nextInt();
        }

        System.out.println("Enter the number that is to be checked: ");
        int x = sc.nextInt();

        int isPresent = checkInArray(x, nums);
        if(isPresent == -1)
            System.out.println(x + " is not present is the given array.");
        else
            System.out.println(x + " is present in the array at position: " + (isPresent+1));

        sc.close();
    }
}
