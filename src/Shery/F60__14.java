package Shery;

import java.util.Scanner;

public class F60__14 {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number: ");
        int number = sc.nextInt();

        if(number>0 && number%2 == 0)
        {
            System.out.println( number + " is positive and even number");
        }
        else if(number>0 && number%2 != 0)
        {
            System.out.print(number+ " is positive and odd number");
        }
        else if(number<0 && number%2 == 0)
        {
            System.out.print(number+ " is negative and even number");
        }
        else if(number<0 && number%2 != 0)
        {
            System.out.print(number+ " is negative and odd number");
        }

        else {
            System.out.print(number+" Zero ");
        }
    }
}
