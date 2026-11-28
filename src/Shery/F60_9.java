package Shery;

import java.util.Scanner;

public class F60_9 {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Before Swapping: ");
        System.out.print("Enter the firts number: ");
        int first = sc.nextInt();

        System.out.print("Enter the second number: ");
        int second = sc.nextInt();

        int temp;

        temp = first;
        first = second;
        second = temp;

        System.out.println("");
        System.out.println("After Swapping:  ");
        System.out.println("The first number is :" + first);
        System.out.print("The second number is :" + second);
    }
}




