package Shery;

import java.util.Scanner;

public class F60__13 {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the first number: ");
        int a = sc.nextInt();

        System.out.print("Enter the second number: ");
        int b = sc.nextInt();

        System.out.print("Enter the third number: ");
        int c = sc.nextInt();

        if(a>b && a>c)
        {
            System.out.print("The largest among three number is a i.e: " + a);

        }
        else if (a<b && b>c)
        {
            System.out.print("The largest among three number is b i.e: " + b);
        }
        else{
            System.out.print("The largest among three number is c i.e: " + c );
        }
    }
}
