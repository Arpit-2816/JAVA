package Shery;

import java.util.Scanner;

public class F60_9B {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Before Swapping: ");
        System.out.print("Enter the firts number: ");
        int a = sc.nextInt();

        System.out.print("Enter the second number: ");
        int b = sc.nextInt();

        a = a + b;
        b = a - b ;
        a = a - b;


        System.out.println("");
        System.out.println("After Swapping:  ");
        System.out.println("The first number is :" + a);
        System.out.print("The second number is :" + b);
    }
}
