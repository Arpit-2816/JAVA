package Shery;

import java.util.Scanner;

public class F60___24 {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = sc.nextInt();

        int factorial= 1;

        for (int i=number; i>=1; i--)
        {
           factorial= factorial*i;
        }
        System.out.println("The factorial of a number " + number +" = "+ factorial);
    }
}
