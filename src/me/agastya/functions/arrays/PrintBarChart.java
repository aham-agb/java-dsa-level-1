/*
    Q-> Print bar chart for the values of the given array of no.s
    SAMPLE OUTPUT
    n = 5
    nums = [1, 0, 2, 4, 6]
                    *
                    *
                *   *
                *   *
            *   *   *
    *       *   *   *

 */

package me.agastya.functions.arrays;

import java.util.Scanner;

public class PrintBarChart {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter value of n: ");
        int n = sc.nextInt();
        int[] nums = new int[n];

        System.out.println("Enter the numbers: ");
        for(int i = 0; i < nums.length; i++)
            nums[i] = sc.nextInt();

        int max = nums[0];
        for(int num : nums){
            if(num > max)
                max = num;
        }

        for(int floor = max; floor >= 1; floor--){
            for(int i = 0; i < n; i++){
                if(nums[i] >= floor){
                    System.out.print("*\t");
                }else{
                    System.out.print("\t");
                }
            }
            System.out.println();
        }

        sc.close();
    }
}
