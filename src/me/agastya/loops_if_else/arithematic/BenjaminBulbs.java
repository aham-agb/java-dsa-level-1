package me.agastya.loops_if_else.arithematic;

import java.util.Scanner;

public class BenjaminBulbs{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number of bulbs: ");
        int n = sc.nextInt();

        boolean bulbs[] = new boolean[n];

        for(int i = 1; i <= n; i++){        // for no.of fluctuations
            for(int j = 0; j < n; j++){       // for bulbs traversal
                try{
                    bulbs[i*j] = !bulbs[i*j];
                }
                catch(Exception e){
                    continue;
                }
            }
        }

        int count = 0;
        for(boolean bulb: bulbs){
            if(bulb == true)
                count++;
        }

        System.out.println("After " + n + " fluctuations, " + count + " bulbs reamined ON.");


        sc.close();
    }
}
